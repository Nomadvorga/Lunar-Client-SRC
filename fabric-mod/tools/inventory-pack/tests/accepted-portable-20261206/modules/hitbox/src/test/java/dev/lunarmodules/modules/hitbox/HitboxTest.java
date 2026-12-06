package dev.lunarmodules.modules.hitbox;

import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

public final class HitboxTest {
    private static int assertions;
    private static void check(boolean value) { assertions++; if (!value) throw new AssertionError("check " + assertions); }
    private static void eq(Object actual,Object expected) { assertions++; if(!Objects.equals(actual,expected))throw new AssertionError(actual+" != "+expected); }
    private static void fails(Class<? extends Throwable> type,Runnable action) { assertions++;try{action.run();}catch(Throwable e){if(type.isInstance(e))return;throw e;}throw new AssertionError("Expected "+type); }
    private record Entity(Set<Hitbox.Trait> traits,int blockX,int blockY,int blockZ) implements Hitbox.Entity {
        public boolean has(Hitbox.Trait trait){return traits.contains(trait);}
    }
    private static Entity e(int x,int y,int z,Hitbox.Trait...traits){return new Entity(Set.of(traits),x,y,z);}
    private static final class Dispatcher implements Hitbox.DebugBoundingBoxes {
        boolean enabled; List<Boolean> writes=new ArrayList<>();
        public boolean showDebugBoundingBox(){return enabled;}
        public void setDebugBoundingBox(boolean value){enabled=value;writes.add(value);}
    }
    private static void defaultsAndClassification(){
        var m=new Hitbox(); check(!m.isEnabled()); eq(m.settings().hitboxLinePattern,Hitbox.LinePattern.SOLID);
        check(!m.settings().maxDistanceToggle); eq(m.settings().maxDistance,64);
        String[] types={"Player","Item","ExpOrb","ItemFrame","Firework","WitherSkull","Snowball","Fireball","Arrow","Projectile","Monster","Passive","Other"};
        eq(m.configs().stream().map(Hitbox.Config::type).toList(),List.of(types));
        eq(m.mobConfig().type(),"Mob"); check(!m.configs().contains(m.mobConfig()));
        for(String type:types){
            var c=m.config(type); eq(c.type(),type); eq(c.lineWidth,1.0f); eq(c.lineColor.at(0),-1); check(c.show); check(!c.lookVector);
            eq(c.lineWidthKey(),"hitbox"+type+"LineWidth");eq(c.lineColorKey(),"hitbox"+type+"LineColor");
            eq(c.lookVectorKey(),"hitbox"+type+"LookVector");eq(c.showKey(),"hitbox"+type+"Show");
        }
        eq(m.config("player"),null);eq(m.config("unknown"),null);eq(m.config("Mob"),m.mobConfig());
        for(int i=0;i<Hitbox.Trait.values().length;i++){
            Hitbox.Trait t=Hitbox.Trait.values()[i];
            eq(m.classify(e(0,0,0,t)).type(),i<11?types[i]:"Passive");
        }
        eq(m.classify(e(0,0,0)).type(),"Other");
        for(int earlier=0;earlier<11;earlier++)for(int later=earlier+1;later<13;later++){
            eq(m.classify(e(0,0,0,Hitbox.Trait.values()[earlier],Hitbox.Trait.values()[later])).type(),types[earlier]);
        }
        fails(NullPointerException.class,()->m.classify(null));
        var originalPlayer=m.configs().get(0);var second=new Hitbox();
        check(m.config("Player")==second.configs().get(0));check(originalPlayer!=m.config("Player"));
    }
    private static void distanceAndFilters(){
        var m=new Hitbox();var c=m.config("Player");var p=e(-7,64,2,Hitbox.Trait.PLAYER);
        check(!c.shouldRender(null,p));check(!c.shouldRender(p,null));check(c.shouldRender(p,e(10000,10000,10000)));
        c.show=false;check(!c.shouldRender(p,p));c.show=true;m.settings().maxDistanceToggle=true;
        // Source integer operands: delta (3,4,0) has squared norm 25, inclusive at radius 5.
        m.settings().maxDistance=5;check(c.shouldRender(p,e(-10,60,2)));check(!c.shouldRender(p,e(-10,60,3)));
        check(c.shouldRender(p,e(-4,68,2)));m.settings().maxDistance=1;
        check(c.shouldRender(p,e(-8,64,2)));check(!c.shouldRender(p,e(-8,65,2)));
        m.settings().maxDistance=128;check(c.shouldRender(p,e(-135,64,2)));check(!c.shouldRender(p,e(-136,64,2)));
        // Deliberately keep Java int overflow: do not silently widen the recovered arithmetic.
        m.settings().maxDistance=1;check(c.shouldRender(e(0,0,0),e(65536,0,0)));
        check(c.shouldRender(e(0,0,0),e(46341,0,0)));
        var unreadable=new Hitbox.Entity(){public boolean has(Hitbox.Trait t){return false;}public int blockX(){throw new AssertionError();}public int blockY(){throw new AssertionError();}public int blockZ(){throw new AssertionError();}};
        m.settings().maxDistanceToggle=false;check(c.shouldRender(unreadable,unreadable));
        m.settings().maxDistanceToggle=true;c.show=false;check(!c.shouldRender(unreadable,unreadable));
        // shouldRender does not re-run this config's classification predicate.
        c.show=true;check(c.shouldRender(e(0,0,0),e(0,0,0,Hitbox.Trait.MONSTER)));
        check(m.mobConfig().shouldRender(e(0,0,0),e(0,0,0)));
        c.setLineWidth(2.375f);eq(c.lineWidth,2.375f);c.setLineWidth(0);eq(c.lineWidth,1.0f);
        c.setLineWidth(Float.NaN);eq(c.lineWidth,5.0f);c.setLineWidth(Float.POSITIVE_INFINITY);eq(c.lineWidth,5.0f);
        m.settings().setMaxDistance(0);eq(m.settings().maxDistance,1);m.settings().setMaxDistance(129);eq(m.settings().maxDistance,128);
    }
    private static void patternsAndLifecycle(){
        eq(Hitbox.LinePattern.SOLID.factor(),1);eq(Hitbox.LinePattern.SOLID.pattern(),65535);
        eq(Hitbox.LinePattern.DASHED.factor(),3);eq(Hitbox.LinePattern.DASHED.pattern(),65280);
        eq(Hitbox.LinePattern.DOTTED.factor(),1);eq(Hitbox.LinePattern.DOTTED.pattern(),43690);
        Locale saved=Locale.getDefault();try{Locale.setDefault(Locale.forLanguageTag("tr-TR"));eq(Hitbox.LinePattern.SOLID.id(),"hitbox.solid");}finally{Locale.setDefault(saved);}
        var m=new Hitbox();var d=new Dispatcher();List<Boolean> requests=new ArrayList<>();
        check(!m.synchronizeFromDispatcher(d,null));d.enabled=true;
        check(m.synchronizeFromDispatcher(d,requests::add));eq(requests,List.of(true));check(!m.isEnabled());
        m.setEnabled(true,d);eq(d.writes,List.of(true));check(m.isEnabled());
        check(!m.synchronizeFromDispatcher(d,null));d.enabled=false;
        check(m.synchronizeFromDispatcher(d,requests::add));eq(requests,List.of(true,false));
        m.setEnabled(false,d);eq(d.writes,List.of(true,false));check(!m.isEnabled());
        var config=m.configs().get(0);config.lineWidth=4;config.lookVector=true;
        m.setEnabled(true,d);m.setEnabled(false,d);eq(config.lineWidth,4.0f);check(config.lookVector);
        fails(UnsupportedOperationException.class,m::renderNativeHitbox);
        fails(NullPointerException.class,()->m.setEnabled(true,null));
    }
    private static void evidence()throws Exception{
        for(String row:Files.readAllLines(Path.of("evidence/SHA256SUMS"))){String[]p=row.split("  ",2);eq(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of(p[1])))),p[0]);}
        String source=Files.readString(Path.of("reference/source/Hitbox.java"));
        check(source.contains("var4 * var4 + var5 * var5 + var6 * var6 <= var3 * var3"));
        check(source.contains("DASHED(3, 65280)"));check(source.contains("DOTTED(1, 43690)"));
        String census=Files.readString(Path.of("evidence/consumers.tsv"));
        check(census.contains("All 17432 original JAR classfiles"));
        for(String method:List.of("m_16887","m_16888","m_16904","m_16905","m_16906","m_16907","getHitboxLinePattern"))
            check(!census.contains("Hitbox."+method+"\t")&&!census.contains("Hitbox$C_03219."+method+"\t"));
        check(census.lines().noneMatch(l->l.startsWith("IMPLEMENTS/EXTENDS\t")&&l.endsWith("/C_00401")));
        check(Files.readString(Path.of("evidence/Hitbox$C_03219.javap.txt")).contains("imul"));
    }
    public static void main(String[]args)throws Exception{
        defaultsAndClassification();distanceAndFilters();patternsAndLifecycle();evidence();
        System.out.println("HitboxTest: "+assertions+" assertions passed; native box/look geometry explicitly unavailable.");
    }
}
