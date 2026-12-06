package dev.lunarmodules.modules.shields;

import dev.lunarmodules.core.ChromaColor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.UUID;

public final class ShieldsTest {
    private static int checks;
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void eq(double a,double b,String message) { check(Double.doubleToLongBits(a)==Double.doubleToLongBits(b), message+": "+a+" != "+b); }
    private record Item(String registryName,int maxUseDuration,boolean axe) implements Shields.Item {}
    private static final Item SHIELD=new Item("minecraft:shield",72000,false), EMPTY=new Item("minecraft:air",0,false), FOOD=new Item("minecraft:apple",32,false), AXE=new Item("native:axe",0,true);
    private static final class Player implements Shields.Player {
        final UUID id; Shields.Position position = new Shields.Position(1.25,2.5,-3.75);
        boolean alive=true,blocking=true,using=true,attackable=true; Item main=EMPTY,off=SHIELD;
        String mainRender="minecraft:air",offRender="minecraft:shield";
        Shields.Item used; int remaining,mutations; double[] attackedFrom;
        Player(int id) {this.id=new UUID(0,id);}
        public UUID id(){return id;} public Shields.Position position(){return position;} public boolean alive(){return alive;}
        public boolean blocking(){return blocking;} public boolean usingItem(){return using;} public Item equipment(Shields.Hand hand){return hand==Shields.Hand.MAINHAND?main:off;}
        public String mainHandRenderRegistryName(){return mainRender;} public String offHandRenderRegistryName(){return offRender;}
        public void setUseItem(Shields.Item value){used=value;mutations++;} public void setUseItemRemaining(int value){remaining=value;}
        public boolean canShieldBeAttacked(double x,double y,double z){attackedFrom=new double[]{x,y,z};return attackable;}
    }
    private record Sound(double x,double y,double z,String id,float volume,float pitch,boolean delay) {}
    private static final class World implements Shields.World {
        List<Shields.Entity> entities=new ArrayList<>(); List<Shields.Player> players=new ArrayList<>();
        List<Sound> sounds=new ArrayList<>(); Shields.Box lastBox;
        public List<? extends Shields.Entity> entities(Shields.Box box){lastBox=box;return entities;}
        public List<? extends Shields.Player> players(){return players;}
        public void playSound(double x,double y,double z,String id,float volume,float pitch,boolean delay){sounds.add(new Sound(x,y,z,id,volume,pitch,delay));}
    }
    private static Shields.Configuration config(boolean enabled,boolean colors,boolean animate,boolean inactiveSound,boolean useSound,boolean ignore,boolean better) {
        return new Shields.Configuration(enabled,colors,animate,0xff00ff00,0xffff0000,inactiveSound,useSound,ignore,better);
    }
    private static void evidence() throws Exception {
        String inventory=Files.readString(Path.of("evidence/inventory.json"));
        check(inventory.contains("\"unitStatus\": \"MISMATCH\"") && inventory.contains("code-length"),"MISMATCH status not promoted");
        String bytecode=Files.readString(Path.of("evidence/com_moonsworth_lunar_client_p_62_p_09_p_64_Shields.mapped.javap.txt"));
        for(String method:List.of("m_17239","m_17240")) {
            int start=bytecode.indexOf("boolean "+method);String body=bytecode.substring(start,bytecode.indexOf("ireturn",start));
            check(body.contains("39: aload_3") && body.contains("40: pop") && body.contains("51: ifgt"),"actual differing countdown bytecode "+method);
        }
        for(String line:Files.readAllLines(Path.of("evidence/manifest.sha256"))) {
            String[] p=line.split("\t",2);check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of("evidence",p[1])))).equals(p[0]),"local hash "+p[1]);
        }
    }
    public static void main(String[] args) throws Exception {
        evidence(); Player local=new Player(1),remote=new Player(2),other=new Player(3); World world=new World(),sounds=new World();
        world.entities.addAll(List.of(local,remote,other));world.players.addAll(List.of(local,remote,other));
        Shields.Context c=new Shields.Context(local,world,sounds,false);Shields s=new Shields(5,true,()->0.5);
        check(s.save().equals(Shields.Configuration.defaults()),"defaults including disabled and chroma off");check(s.nativeRenderState()==-1,"unknown integer default");
        s.entityStatus(c,remote,30);check(s.inactiveTicks().isEmpty()&&sounds.sounds.isEmpty(),"disabled listener");
        s.load(config(true,true,false,true,true,true,true));
        check(s.shieldColor(c,remote.id())==0xff00ff00,"active green default");check(s.shieldColor(c,local.id())==-1,"local excluded by UUID");
        s.entityStatus(c,local,30);check(s.inactiveTicks().isEmpty(),"status local identity excluded");
        remote.blocking=false;s.entityStatus(c,remote,30);check(s.inactiveTicks().isEmpty(),"status must block");remote.blocking=true;
        s.entityStatus(c,remote,29);check(s.inactiveTicks().isEmpty(),"ignore5 true excludes 29");
        s.entityStatus(c,remote,30);check(s.inactiveTicks().get(remote.id())==100,"status30 100 ticks");
        check(world.sounds.isEmpty()&&sounds.sounds.size()==1,"sound uses distinct local player world");
        Sound sound=sounds.sounds.get(0);check(sound.id().equals(Shields.BREAK)&&!sound.delay(),"break id and no distance delay");eq(sound.volume(),1,"volume");eq(sound.pitch(),(double)(float)(0.8F+0.5*0.4F),"float-double pitch order");eq(sound.x(),1.25,"native entity sound X");
        check(s.shieldColor(c,remote.id())==0xffff0000,"inactive red");
        s.tick(c);check(s.inactiveTicks().get(remote.id())==99,"countdown tests new value");check(remote.used==SHIELD&&remote.remaining==72000,"offhand use first frame");
        s.tick(c);check(remote.remaining==71999,"use countdown decrements before native setter");check(local.mutations==0,"local never re-equipped");
        remote.main=SHIELD;remote.mainRender="minecraft:shield";s.tick(c);check(remote.used==SHIELD&&remote.remaining==71998,"main shield wins");
        remote.main=FOOD;s.tick(c);check(!s.useTicks().containsKey(remote.id()),"main usable food blocks forced offhand shield");
        remote.main=EMPTY;remote.using=false;s.tick(c);check(!s.useTicks().containsKey(remote.id()),"not using removes timer");remote.using=true;
        s.load(config(true,true,false,true,true,false,true));s.entityStatus(c,remote,29);check(s.inactiveTicks().get(remote.id())>5,"short notification cannot reduce long cooldown");
        s.soundEvent(c,Shields.BLOCK,4.25,5.5,6.75);check(world.lastBox.equals(new Shields.Box(3.75,5,6.25,4.75,6,7.25)),"sound AABB exact +/-0.5");
        check(!s.inactiveTicks().containsKey(other.id()),"only first matching entity in native query order");
        s.load(config(true,true,true,true,true,false,false));
        for(int i=0;i<45;i++)s.tick(c); // 95 -> 50.
        check(s.inactiveTicks().get(remote.id())==50,"fixture countdown to50");check(s.shieldColor(c,remote.id())==0xffff0000,"50/50 factor1");
        for(int i=0;i<25;i++)s.tick(c);check(s.inactiveTicks().get(remote.id())==25,"countdown25");check(s.shieldColor(c,remote.id())==0xff7f7f00,"half blend truncates both channels");
        for(int i=0;i<10;i++)s.tick(c);check(s.inactiveTicks().get(remote.id())==15,"countdown15");check(s.shieldColor(c,remote.id())==0xff4cb200,"0.3 floor source float arithmetic");
        for(int i=0;i<14;i++)s.tick(c);check(s.inactiveTicks().get(remote.id())==1,"last live tick");check(s.shieldColor(c,remote.id())==0xff4cb200,"floor stays0.3 at1");
        s.tick(c);check(!s.inactiveTicks().containsKey(remote.id())&&s.shieldColor(c,remote.id())==0xff00ff00,"remove exactly new zero");
        s.soundEvent(c,Shields.BLOCK,0,0,0);check(s.inactiveTicks().get(remote.id())==5,"sound block5 enabled");
        s.soundEvent(c,Shields.BREAK,0,0,0);check(s.inactiveTicks().get(remote.id())==100,"sound break100");
        var frozen=s.inactiveTicks();s.load(config(false,true,false,true,true,false,true));s.tick(c);check(s.inactiveTicks().equals(frozen),"disabled preserves countdown source has no disable clear");
        check(s.shieldColor(c,remote.id())==0xffff0000,"raw color hook no enabled guard");check(s.cosmeticTint(c,Shields.CosmeticType.SHIELDS,remote.id())==-1,"consumer supplies enabled guard");
        s.load(config(true,true,false,true,true,false,true));s.nativeRenderState(42);s.resetConfiguration();check(s.nativeRenderState()==42&&s.inactiveTicks().equals(frozen),"reset settings retains source runtime state");s.load(config(true,true,false,true,true,false,true));
        check(s.shieldColor(new Shields.Context(local,world,sounds,true),remote.id())==-1,"C02163 screen predicate");check(s.shieldColor(new Shields.Context(null,world,sounds,false),remote.id())==-1,"no local player");
        s.load(config(true,false,false,true,true,false,true));check(s.shieldColor(c,remote.id())==-1,"colors toggle");s.load(config(true,true,false,true,true,false,true));
        sounds.sounds.clear();local.main=AXE;s.preAttack(c,remote);check(sounds.sounds.isEmpty(),"axe suppresses shield-use sound");local.main=EMPTY;
        remote.attackable=false;s.preAttack(c,remote);check(sounds.sounds.isEmpty(),"native attackability false");remote.attackable=true;s.preAttack(c,remote);check(sounds.sounds.size()==1,"native attackability true");eq(remote.attackedFrom[0],local.position.x(),"native predicate local coordinate");
        sounds.sounds.clear();other.alive=false;s.areaEvent(c,10,20,30,0.1F);double radius=(double)(0.1F*2.0F)+0.5;
        check(world.lastBox.equals(new Shields.Box(10-radius,20-radius,30-radius,10+radius,20+radius,30+radius)),"area radius float then double");check(sounds.sounds.size()==1,"alive blocking shield filter");
        s.tick(new Shields.Context(local,null,sounds,false));check(s.inactiveTicks().get(remote.id())==99,"world absence still decrements");
        for(int version:new int[]{1,4,5,28,29,33}){
            Shields v=new Shields(version,true,()->0);v.load(config(true,true,false,true,true,false,true));
            check(v.legacyEventsRegistered()==(version<29),"event version boundary "+version);check(v.soundOptionsVisible()==(version<=28),"sound option boundary "+version);
            check(v.hasShieldRenderState(remote)==(version>=5),"shield render state gate "+version);v.entityStatus(c,remote,30);check(v.inactiveTicks().containsKey(remote.id())==(version<29),"status registration gate "+version);
        }
        Shields unsupported=new Shields(5,false,()->0);unsupported.load(config(true,true,false,true,true,false,true));unsupported.entityStatus(c,remote,30);check(!unsupported.enabled()&&unsupported.inactiveTicks().isEmpty(),"unknown support predicate retained as explicit input");
        var fx=new Shields.ColorEffects(true,40,ChromaColor.Type.SHIFT,1,1);s.load(new Shields.Configuration(true,true,false,0xff00ff00,0xffff0000,true,true,false,true,fx,fx));
        boolean failed=false;try{s.shieldColor(c,other.id());}catch(NullPointerException e){failed=true;}check(failed,"chroma requires real clock/resolution");
        int[] samples={0};int tint=s.shieldColor(c,other.id(),new Shields.ColorFrame(800,600,()->{samples[0]++;return 0;}));check(tint==0xffff0000&&samples[0]==2,"both source color samples evaluated in order");
        check(Shields.blend(0x00112233,0x00445566,1)==0xff112233,"blend always opaque");
        check(!Shields.shouldRenderCosmetic(new Shields.RenderVisibility(true,false,false,true),Shields.CosmeticType.SHIELDS),"spectator filter");
        check(Shields.shouldRenderCosmetic(new Shields.RenderVisibility(false,true,true,true),Shields.CosmeticType.SHIELDS),"invisible held cosmetics allowed");
        check(!Shields.shouldRenderCosmetic(new Shields.RenderVisibility(false,true,true,true),Shields.CosmeticType.HAND),"invisible hand excluded");
        check(!Shields.shouldRenderCosmetic(new Shields.RenderVisibility(false,true,false,false),Shields.CosmeticType.OTHER),"invisible ordinary cosmetic excluded");
        check(Shields.missingNativeShieldRenderer().getMessage().contains("absent"),"native rendering gap explicit");
        failed=false;try{s.renderNativeShield();}catch(UnsupportedOperationException expected){failed=true;}check(failed,"unrecovered native render actually rejects invocation");
        Shields renewal=new Shields(5,true,()->0);renewal.load(config(true,true,false,false,false,false,true));
        World timerWorld=new World();Player timerPlayer=new Player(8);timerWorld.players.add(timerPlayer);Shields.Context timerContext=new Shields.Context(local,timerWorld,sounds,false);
        renewal.tick(timerContext);check(timerPlayer.remaining==72000,"fresh use timer starts72000");
        renewal.load(config(true,true,false,false,false,false,false));for(int i=0;i<71999;i++)renewal.tick(timerContext);
        check(renewal.useTicks().get(timerPlayer.id())==1,"use timer decrements while betterBlocking off");
        renewal.load(config(true,true,false,false,false,false,true));renewal.tick(timerContext);check(timerPlayer.remaining==72000&&renewal.useTicks().get(timerPlayer.id())==72000,"new-zero removal precedes same-tick active reinitialization");
        failed=false;try{renewal.preAttack(new Shields.Context(local,timerWorld,null,false),remote);}catch(NullPointerException expected){failed=true;}check(!failed,"disabled sound option needs no sound service");
        renewal.load(config(true,true,false,false,true,false,true));failed=false;try{renewal.preAttack(new Shields.Context(local,timerWorld,null,false),remote);}catch(NullPointerException expected){failed=true;}check(failed,"real sound requires local sound-world service");
        var first=new ShieldCosmetics.Texture("lunar","shield/a.png");var second=new ShieldCosmetics.Texture("lunar","shield/b.png");
        check(ShieldCosmetics.normalizeTexture(first).equals(new ShieldCosmetics.Texture("lunar-jit","shield/a.png")),"JIT texture domain rewrite");
        var dev=new ShieldCosmetics.Texture("test","some/dev_cosmetics/shield.png");check(ShieldCosmetics.normalizeTexture(dev)==dev,"dev_cosmetics domain retained");
        check(ShieldCosmetics.normalizeTexture(null)==null,"null texture retained");
        var candidates=List.of(new ShieldCosmetics.Candidate(first,"first"),new ShieldCosmetics.Candidate(second,"second"));
        check(ShieldCosmetics.selectResource(candidates,null)==first,"no evaluator falls back first");
        check(ShieldCosmetics.selectResource(candidates,expression->expression.equals("first")?0.999999:1.0)==second,"Molang predicate requires exact1");
        check(ShieldCosmetics.selectResource(candidates,expression->2.0)==first,"positive non1 is not a matching predicate");
        check(ShieldCosmetics.selectResource(candidates,expression->Double.NaN)==first,"NaN predicate falls back first");
        check(ShieldCosmetics.layerTexture(true,candidates,null).isEmpty(),"layer texture requires evaluator");
        check(ShieldCosmetics.layerTexture(false,candidates,expression->1).isEmpty(),"layer texture requires model provider");
        check(ShieldCosmetics.layerTexture(true,candidates,expression->1).orElseThrow()==first,"layer picks first eligible texture");
        List<String> operations=new ArrayList<>();List<double[]> coordinates=new ArrayList<>();
        ShieldCosmetics.firstPersonHeldFrame(new ShieldCosmetics.Matrix(){
            public void scale(float x,float y,float z){operations.add("scale");coordinates.add(new double[]{x,y,z});}
            public void translate(double x,double y,double z){operations.add("translate");coordinates.add(new double[]{x,y,z});}
            public void euler(float x,float y,float z){operations.add("euler");coordinates.add(new double[]{x,y,z});}
        });
        check(operations.equals(List.of("scale","translate","euler")),"actual held cosmetic matrix sequence");
        eq(coordinates.get(0)[0],-1,"held frame mirrorX");eq(coordinates.get(0)[2],-1,"held frame mirrorZ");
        eq(coordinates.get(1)[0],(double)0.12F,"held frame X");eq(coordinates.get(1)[1],(double)1.52F,"held frame Y");eq(coordinates.get(1)[2],(double)-0.03F,"held frame Z");
        eq(coordinates.get(2)[0],(double)-1.67F,"held frame EulerX");eq(coordinates.get(2)[1],-180,"held frame EulerY");eq(coordinates.get(2)[2],-175,"held frame EulerZ");
        System.out.println("ShieldsTest PASS "+checks+" checks; MISMATCH retained, countdown/equip/sound/color/render predicates");
    }
}
