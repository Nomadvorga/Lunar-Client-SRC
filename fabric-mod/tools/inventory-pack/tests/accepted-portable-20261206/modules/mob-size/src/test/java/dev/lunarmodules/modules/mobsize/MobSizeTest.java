package dev.lunarmodules.modules.mobsize;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.UUID;

public final class MobSizeTest {
    private static int checks;
    public static void main(String[] args) throws Exception {
        defaultsAndRegistration(); names(); scaleEvents(); npcs(); callbacks(); labels(); persistence(); evidence();
        System.out.println("MobSizeTest PASS ("+checks+" assertions; source-derived predicates/arithmetic/callback fixtures)");
    }
    private static void check(boolean result,String message){checks++;if(!result)throw new AssertionError(message);}
    private static void eq(Object expected,Object actual){check(expected.equals(actual),"expected "+expected+" got "+actual);}
    private static void bits(float expected,float actual){check(Float.floatToRawIntBits(expected)==Float.floatToRawIntBits(actual),"float bits "+expected+" != "+actual);}
    private static void doubleBits(double expected,double actual){check(Double.doubleToRawLongBits(expected)==Double.doubleToRawLongBits(actual),"double bits "+expected+" != "+actual);}
    private record Section(String value) implements MobSizeModule.SectionPosition {}
    private static class OtherEntity implements MobSizeModule.Entity {
        final Section section=new Section("section");public MobSizeModule.SectionPosition renderSectionPosition(){return section;}
    }
    private static class Mob extends OtherEntity implements MobSizeModule.LivingEntity {
        float scale=9;public float lunarScale(){return scale;}public void lunarScale(float value){scale=value;}
    }
    private static class Cow extends Mob {}
    private static final class Calf extends Cow {}
    private static final class Pig extends Mob {}
    private static class Player extends Mob implements MobSizeModule.PlayerEntity {
        boolean self,dummySelf,dummyMannequin;String name="Player";UUID uuid=UUID.fromString("00000000-0000-4000-8000-000000000001");
        public boolean self(){return self;}public boolean dummySelf(){return dummySelf;}public boolean dummyMannequin(){return dummyMannequin;}
        public String name(){return name;}public UUID uniqueId(){return uuid;}
    }
    private static final class ClientPlayer extends Player implements MobSizeModule.ClientPlayerEntity {
        String team;public Optional<String> teamName(){return Optional.ofNullable(team);}
    }
    private static final class Context implements MobSizeModule.NativeContext {
        int version=8;boolean skyblock,hypixel,turboEnabled=true,worldExists=true;
        final List<MobSizeModule.Entity> entities=new ArrayList<>();final List<MobSizeModule.SectionPosition> queued=new ArrayList<>();
        public int version(){return version;}public boolean skyblockPredicate_C_04237_m_23931(){return skyblock;}public boolean onHypixel(){return hypixel;}
        public MobSizeModule.World world(){return worldExists?()->entities:null;}
        public MobSizeModule.TurboEntities turboEntities(){return turboEnabled?(section,priority)->{check(!priority,"source queues with priority=false");queued.add(section);}:null;}
    }
    private static MobSizeModule module(Context context) {
        HashMap<String,Class<? extends MobSizeModule.Entity>> registry=new HashMap<>();
        registry.put("Mob",Mob.class);registry.put("Cow",Cow.class);registry.put("Pig",Pig.class);registry.put("Player",Player.class);registry.put("client_player",ClientPlayer.class);registry.put("Painting",OtherEntity.class);
        return new MobSizeModule(registry,context);
    }
    private static void defaultsAndRegistration(){
        MobSizeModule m=module(new Context());
        check(!m.settings.enabled&&!m.settings.changeNpcSize&&!m.settings.playerSizeSkyblockOnly,"defaults false");bits(1,m.settings.playerSize.get());bits(1,m.settings.otherPlayerSize.get());
        eq(2,m.eligibleRegistry().size());check(m.mobOptions().isEmpty(),"options initialized separately");
        List<MobSizeModule.FloatOption> options=m.initializeMobOptions();eq(List.of("Cow Size","Pig Size"),options.stream().map(MobSizeModule.FloatOption::id).toList());
        check(options.stream().allMatch(o->o.sourceFlag_m_12619),"source option marker");
        m.settings.playerSize.set(-1);bits(.5F,m.settings.playerSize.get());m.settings.playerSize.set(2);bits(1,m.settings.playerSize.get());
        m.settings.playerSize.set(Float.NaN);bits(1,m.settings.playerSize.get());m.settings.playerSize.set(Float.NEGATIVE_INFINITY);bits(.5F,m.settings.playerSize.get());
        m.settings.otherPlayerSize.set(.7777778F);bits(.7777778F,m.settings.otherPlayerSize.get());
    }
    private static void names(){
        Map<String,String> fixtures=Map.of("EntityHorse","Horse Size","Ozelot","Ocelot Size","LavaSlime","Magma Cube Size","WitherBoss","Wither Size","VillagerGolem","Iron Golem Size","PigZombie","Zombie Pigman Size","CreakingTransient","Creaking Size","MushroomCow","Mooshroom Size","zombie_horse","Zombie Horse Size","ABC","A BC Size");
        fixtures.forEach((source,target)->eq(target,MobSizeModule.displayOptionId(source)));
        eq("Red  Fox Size",MobSizeModule.displayOptionId("red__FOX"));
        Locale old=Locale.getDefault();try{Locale.setDefault(Locale.forLanguageTag("tr-TR"));eq("Iron Golem Size",MobSizeModule.displayOptionId("iron_GOLEM"));}finally{Locale.setDefault(old);}
    }
    private static void scaleEvents(){
        Context c=new Context();MobSizeModule m=module(c);Cow cow=new Cow();
        MobSizeModule.ScaleEvent event=new MobSizeModule.ScaleEvent(cow,2.25F);bits(1,cow.scale);bits(2.25F,event.scale());
        m.onScale(event);bits(2.25F,event.scale());m.settings.enabled=true;
        m.onScale(event);bits(2.25F,event.scale()); // mob class absent before source options init
        m.initializeMobOptions();m.mobOption(Cow.class).set(.625F);m.onScale(event);bits(2.25F*.625F,event.scale());bits(.625F,cow.scale);
        event.multiply(.8F);bits((2.25F*.625F)*.8F,event.scale());bits(.625F*.8F,cow.scale);
        event.setScale(.7F);bits(.7F,event.scale());bits(.7F,cow.scale);
        Calf calf=new Calf();MobSizeModule.ScaleEvent child=new MobSizeModule.ScaleEvent(calf,3);m.onScale(child);bits(3,child.scale());bits(1,calf.scale);
        Player self=new Player();self.self=true;m.settings.playerSize.set(.5F);m.settings.otherPlayerSize.set(.75F);
        MobSizeModule.ScaleEvent mine=new MobSizeModule.ScaleEvent(self,2);m.onScale(mine);bits(1,mine.scale());bits(.5F,self.scale);
        Player other=new Player();MobSizeModule.ScaleEvent theirs=new MobSizeModule.ScaleEvent(other,2);m.onScale(theirs);bits(1.5F,theirs.scale());bits(.75F,other.scale);
        for(boolean dummySelf:List.of(true,false)){
            Player dummy=new Player();dummy.dummySelf=dummySelf;dummy.dummyMannequin=!dummySelf;
            MobSizeModule.ScaleEvent e=new MobSizeModule.ScaleEvent(dummy,3);m.onScale(e);bits(3,e.scale());bits(1,dummy.scale);
        }
        m.settings.playerSizeSkyblockOnly=true;MobSizeModule.ScaleEvent outside=new MobSizeModule.ScaleEvent(cow,3);m.onScale(outside);bits(3,outside.scale());
        c.skyblock=true;m.onScale(outside);bits(3*.625F,outside.scale());
        // No independent preview/replay clock: effective enabled state and supplied entity snapshot govern both.
        m.settings.enabled=false;MobSizeModule.ScaleEvent disabled=new MobSizeModule.ScaleEvent(cow,3);m.onScale(disabled);bits(3,disabled.scale());
    }
    private static void npcs(){
        UUID v4=UUID.fromString("00000000-0000-4000-8000-000000000001"),v1=UUID.fromString("00000000-0000-1000-8000-000000000001"),v3=UUID.fromString("00000000-0000-3000-8000-000000000001");
        check(!MobSizeModule.invalidPlayerIdentity("Player",v4,false),"v4 player");check(MobSizeModule.invalidPlayerIdentity("Two Words",v4,false),"space");
        check(MobSizeModule.invalidPlayerIdentity("",v4,false)&&MobSizeModule.invalidPlayerIdentity("\t",v4,false),"blank");
        check(MobSizeModule.invalidPlayerIdentity("§aPlayer",v4,false),"format char");check(MobSizeModule.invalidPlayerIdentity("Player",v1,false),"v1 off hypixel");
        check(!MobSizeModule.invalidPlayerIdentity("Player",v1,true),"v1 on hypixel");check(MobSizeModule.invalidPlayerIdentity("Player",v3,true),"v3 always NPC");
        ClientPlayer p=new ClientPlayer();p.team="npc123";check(MobSizeModule.isNpc(p,false),"npc team");p.team="CIT-X";check(MobSizeModule.isNpc(p,false),"CIT team");
        p.team="NPC";check(!MobSizeModule.isNpc(p,false),"case-sensitive npc");p.team="xCIT-Y";check(!MobSizeModule.isNpc(p,false),"CIT prefix only");p.team="npc";p.self=true;check(!MobSizeModule.isNpc(p,false),"self bypass");
        Context c=new Context();MobSizeModule m=module(c);m.settings.enabled=true;m.settings.otherPlayerSize.set(.5F);p.self=false;
        MobSizeModule.ScaleEvent e=new MobSizeModule.ScaleEvent(p,2);m.onScale(e);bits(2,e.scale());m.settings.changeNpcSize=true;m.onScale(e);bits(1,e.scale());
    }
    private static void callbacks(){
        Context c=new Context();MobSizeModule m=module(c);m.initializeMobOptions();Cow cow=new Cow();Calf calf=new Calf();Pig pig=new Pig();c.entities.addAll(List.of(cow,calf,pig));
        m.mobOption(Cow.class).set(.7F);eq(List.of(cow.section,calf.section),c.queued);c.queued.clear();m.mobOption(Cow.class).set(.7F);check(c.queued.isEmpty(),"unchanged setting has no notification");
        m.mobOption(Cow.class).set(.4F);eq(2,c.queued.size());c.queued.clear();m.mobOption(Cow.class).set(.1F);check(c.queued.isEmpty(),"same clamped value has no notification");
        c.version=7;m.mobOption(Cow.class).set(.6F);check(c.queued.isEmpty(),"version 7 callback gate");
        c.version=8;c.worldExists=false;m.mobOption(Cow.class).set(.7F);check(c.queued.isEmpty(),"no world callback");
        c.worldExists=true;c.turboEnabled=false;m.mobOption(Cow.class).set(.8F);check(c.queued.isEmpty(),"no turbo callback");
        c.turboEnabled=true;m.settings.playerSize.set(.7F);check(c.queued.isEmpty(),"player option has no mob cache callback");
        // Setting changes invalidate even when module is disabled; source callback has no enabled/Skyblock check.
        m.settings.playerSizeSkyblockOnly=true;m.mobOption(Cow.class).set(.9F);eq(2,c.queued.size());
        MobSizeModule.SectionInvalidationQueue queue=new MobSizeModule.SectionInvalidationQueue();
        Section a=new Section("a"),b=new Section("b"),d=new Section("d");
        queue.enqueueSection(a,false);queue.enqueueSection(b,false);queue.enqueueSection(a,true);queue.enqueueSection(d,true);
        eq(List.of(d,a,b),queue.snapshot());eq(d,queue.pollFirst());queue.clear();check(queue.snapshot().isEmpty(),"source queue clear");
    }
    private static void labels(){
        // Other scale listeners can multiply the entity below the module option's .5 minimum.
        Context c=new Context();MobSizeModule m=module(c);final float lunar=.20000002F;final double height=1.7999999523162842;
        MobSizeModule.LabelEntity entity=new MobSizeModule.LabelEntity(){public double height(){return height;}public float lunarScale(){return lunar;}};
        MobSizeModule.LabelEvent e=new MobSizeModule.LabelEvent(entity,19.123456789);m.onLabel(e);doubleBits(19.123456789,e.y());
        m.settings.enabled=true;m.onLabel(e);doubleBits(19.123456789-height*(1.0F-lunar),e.y());
        check(Double.doubleToRawLongBits(e.y())!=Double.doubleToRawLongBits(19.123456789-height*(1.0-(double)lunar)),"float-before-double order matters");
        m.settings.playerSizeSkyblockOnly=true;MobSizeModule.LabelEvent blocked=new MobSizeModule.LabelEvent(entity,-12);m.onLabel(blocked);doubleBits(-12,blocked.y());
        c.skyblock=true;m.onLabel(blocked);doubleBits(-12-height*(1.0F-lunar),blocked.y());
        MobSizeModule.LabelEvent unchanged=new MobSizeModule.LabelEvent(new MobSizeModule.LabelEntity(){public double height(){return 100;}public float lunarScale(){return 1;}},7);m.onLabel(unchanged);doubleBits(7,unchanged.y());
    }
    private static void persistence(){
        Context c=new Context();MobSizeModule first=module(c);first.initializeMobOptions();first.settings.enabled=true;first.settings.playerSizeSkyblockOnly=true;first.settings.changeNpcSize=true;
        first.settings.playerSize.set(.75F);first.settings.otherPlayerSize.set(.6F);first.mobOption(Cow.class).set(.8F);
        Properties p=first.save();MobSizeModule second=module(c);second.initializeMobOptions();second.load(p);eq(p,second.save());
        second.reset();check(!second.settings.enabled&&!second.settings.playerSizeSkyblockOnly&&!second.settings.changeNpcSize,"reset flags");bits(1,second.settings.playerSize.get());bits(1,second.mobOption(Cow.class).get());
    }
    private static void evidence()throws Exception{
        Path source=Path.of("evidence/source/MobSize.java");check(Files.readString(source).contains("var3 - var5 * (1.0F - var2.bridge$getLunarScale())"),"source label operand evidence");
        String hash=java.util.HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(source)));
        check(Files.readString(Path.of("evidence/provenance.json")).contains(hash),"source hash");
        check(Files.readString(Path.of("evidence/bytecode/MobSize.javap.txt")).contains("fsub"),"static bytecode float subtraction");
    }
}
