package dev.lunarmodules.modules.shinypots;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicInteger;

public final class ShinyPotsTest {
    private static int checks;
    private record Item(String displayName,int itemDamage) implements ShinyPotsModule.Item {}
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object expected,Object actual){check(expected.equals(actual),"expected "+expected+" got "+actual);}
    private static void unsupported(Runnable run,String fragment){checks++;try{run.run();}catch(UnsupportedOperationException ex){if(ex.getMessage().contains(fragment))return;throw new AssertionError(ex);}throw new AssertionError("expected unsupported boundary");}
    public static void main(String[] args)throws Exception{
        ShinyPotsModule m=new ShinyPotsModule();
        check(!m.settings.enabled&&!m.settings.coloredPotions&&!m.settings.renderEntireSlot&&!m.settings.renderGlintBehindPotion,"exact false defaults");check(m.squareGlint(),"square default");
        eq("SQUARE",m.settings.glintShape.id());eq("squareGlint",m.settings.glintShape.translationKey);eq("bottleGlint",ShinyPotsModule.GlintShape.BOTTLE.translationKey);
        eq(-8372020,m.color((int[])null));eq(-8372020,m.color(null,28,null)); // default branch does not inspect version/input
        check(m.request((int[])null).isEmpty(),"disabled request has no tint access");
        m.settings.coloredPotions=true;
        eq(0,m.color(new int[]{}));eq(0x12010203,m.color(new int[]{0x12010203,0xFF998877}));eq(-1,m.color(new int[]{-1}));
        AtomicInteger nativeCalls=new AtomicInteger();
        ShinyPotsModule.ItemColors colors=(item,tint)->{eq(0,tint);nativeCalls.incrementAndGet();return item.itemDamage()==7?0x00112233:0x7F445566;};
        Item first=new Item("Healing",7),sameDamage=new Item("Other potion",7),sameName=new Item("Healing",9);
        eq(0xFF112233,m.color(first,4,colors));eq(0xFF112233,m.color(sameDamage,4,colors));eq(1,nativeCalls.get());eq(1,m.damageCacheSize());eq(0,m.nameCacheSize());
        eq(0xFF112233,m.color(first,5,colors));eq(0xFF112233,m.color(sameName,27,colors));eq(2,nativeCalls.get());eq(1,m.nameCacheSize());
        eq(0xFF112233,m.color(sameDamage,5,colors));eq(3,nativeCalls.get());eq(2,m.nameCacheSize());
        eq(0xFF445566,m.color(new Item("different",9),27,colors));eq(4,nativeCalls.get());
        unsupported(()->m.color(null,28,null),"Layer States");unsupported(()->m.color(first,33,colors),"1.21.4+");eq(4,nativeCalls.get());
        // Cache hits require no native bridge; cache keys retain original collision behavior.
        eq(0xFF112233,m.color(new Item("Healing",99),5,null));eq(0xFF112233,m.color(new Item("Anything",7),4,null));
        m.settings.enabled=true;m.settings.renderGlintBehindPotion=true;m.settings.renderEntireSlot=true;m.settings.glintShape=ShinyPotsModule.GlintShape.BOTTLE;
        check(!m.squareGlint(),"bottle shape");ShinyPotsModule.GlintRequest request=m.request(new int[]{0x01020304}).orElseThrow();
        eq(0x01020304,request.color());check(request.renderBehindPotion()&&request.entireSlot(),"hook flags retained");eq(ShinyPotsModule.GlintShape.BOTTLE,request.shape());
        // No state mutation/render commands may occur when the exact native compositor is unavailable.
        unsupported(()->m.renderUnavailable(request),"C_00428.bridge$getShinyPotion(int)");
        ShinyPotsModule restored=new ShinyPotsModule();restored.load(m.save());eq(m.save(),restored.save());
        m.reset();check(!m.settings.enabled&&!m.settings.coloredPotions&&m.squareGlint(),"reset options");eq(1,m.damageCacheSize());eq(3,m.nameCacheSize());
        m.settings.coloredPotions=true;eq(0xFF112233,m.color(sameName,5,null));eq(4,nativeCalls.get());
        m.settings.enabled=false;check(m.request(null,33,null).isEmpty(),"disabled before modern color rejection");
        // Native tint failures do not poison either source cache with a fake color.
        int cached=m.nameCacheSize();
        try{m.color(new Item("missing native tint",321),5,(i,t)->{throw new IllegalStateException("tint unavailable");});throw new AssertionError("missing native failure");}
        catch(IllegalStateException expected){check(expected.getMessage().equals("tint unavailable"),"native tint failure propagated");}
        eq(cached,m.nameCacheSize());
        Path source=Path.of("evidence/source/ShinyPots.java");String text=Files.readString(source);
        check(text.contains("var1[0]")&&text.contains("C_04834.MC_VERSION >= 28")&&text.contains("0xFF000000"),"source fixtures");
        String hash=java.util.HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(source)));
        check(Files.readString(Path.of("evidence/provenance.json")).contains(hash),"local source hash");
        check(Files.readString(Path.of("evidence/bytecode/ShinyPots.javap.txt")).contains("ior"),"static alpha OR evidence");
        String refs=Files.readString(Path.of("evidence/exact-class-references.json"));
        check(refs.contains("\"shinyPotionMethodReferences\": []")&&refs.contains("\"directBridgeImplementorsOrSubinterfaces\": []"),"exact static absent-target evidence retained locally");
        System.out.println("ShinyPotsTest PASS ("+checks+" assertions; native glint compositor explicitly unavailable)");
    }
}
