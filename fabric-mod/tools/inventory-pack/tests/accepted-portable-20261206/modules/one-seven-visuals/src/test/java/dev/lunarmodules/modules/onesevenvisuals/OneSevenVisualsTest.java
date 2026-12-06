package dev.lunarmodules.modules.onesevenvisuals;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;
import java.util.Set;
import static dev.lunarmodules.modules.onesevenvisuals.Item.Trait.*;

public final class OneSevenVisualsTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(double actual,double expected,String message){check(Double.doubleToLongBits(actual)==Double.doubleToLongBits(expected),message+": "+actual+" != "+expected);}
    private record Op(String name,double[] values) {}
    private static final class Matrix implements GlintAnimation.Backend {
        final List<Op> ops=new ArrayList<>(); int depth,draws,clockCalls; boolean failDraw;
        long[] times={1500,2436};
        void add(String name,double...values){ops.add(new Op(name,values));}
        public void push(){depth++;add("push");}public void pop(){depth--;add("pop");}
        public void translate(double x,double y,double z){add("translate",x,y,z);}public void scale(float x,float y,float z){add("scale",x,y,z);}
        public void rotate(float a,float x,float y,float z){add("rotate",a,x,y,z);}public void euler(float x,float y,float z){add("euler",x,y,z);}
        public void quaternion(float x,float y,float z,float w){add("quaternion",x,y,z,w);}
        public long systemTimeMillis(){return times[clockCalls++];}
        public void cancelVanilla(){add("cancel");}
        public void depthMask(boolean value){add("mask",value?1:0);}public void depthFunction(GlintAnimation.Depth value){add("depth:"+value);}
        public void sourceM01241(){add("state:m01241");}public void sourceM01240(){add("state:m01240");}public void sourceM01245(){add("state:m01245");}
        public void blend(GlintAnimation.Factor a,GlintAnimation.Factor b){add("blend:"+a+":"+b);}
        public void separateBlend(GlintAnimation.Factor a,GlintAnimation.Factor b,GlintAnimation.Factor c,GlintAnimation.Factor d){add("separate:"+a+":"+b+":"+c+":"+d);}
        public void bindTexture(String id){add("texture:"+id);}public void matrixMode(GlintAnimation.MatrixMode mode){add("matrix:"+mode);}
        public void renderModel(int color){draws++;add("model",color);if(failDraw)throw new IllegalStateException("fixture draw failure");}
        Op find(String name,int occurrence){return ops.stream().filter(op->op.name().equals(name)).skip(occurrence).findFirst().orElseThrow();}
        void clear(){ops.clear();clockCalls=draws=0;}
    }
    private static Item item(Item.Action action,Item.Trait...traits){return new Item(Set.copyOf(Arrays.asList(traits)),action,32,false,false,false,false);}
    private static ModernItems.Context context(Item held,boolean using){return new ModernItems.Context(true,held,false,true,null,null,using);}
    private static ModernItems.RenderInput render(Item item,ModernItems.View view,ModernItems.Phase phase){return new ModernItems.RenderInput(item,view,phase,false,false,null);}
    private static final class LegacyRenderer implements LegacyItems.NativeRenderer {
        final Matrix matrix;final LegacyItems module;int cancels,vanilla,legacy,events,cosmetics;boolean throwDraw;
        LegacyItems.Cosmetic cosmetic=LegacyItems.Cosmetic.ABSENT;
        LegacyRenderer(Matrix matrix,LegacyItems module){this.matrix=matrix;this.module=module;}
        public void cancelVanilla(){cancels++;matrix.add("cancel");}public void renderVanilla(){vanilla++;matrix.add("vanilla");}
        public void renderLegacy(){legacy++;check(module.renderingLegacy(),"legacy render flag live inside callback");matrix.add("legacy");if(throwDraw)throw new IllegalStateException("fixture failure");}
        public void afterTransformsEvent(Item item,RenderMatrix m){events++;matrix.add("event");}public LegacyItems.Cosmetic cosmetic(){return cosmetic;}
        public void renderCosmetic(){cosmetics++;matrix.add("cosmetic");}
    }
    private static void evidence() throws Exception {
        check(Files.readString(Path.of("evidence/inventory.json")).contains("\"unitStatus\": \"VERIFIED\""),"source status");
        String helper=Files.readString(Path.of("evidence/com_moonsworth_lunar_client_p_62_p_09_p_26_p_10_C_03150.java"));
        check(helper.contains("power")||helper.contains("var6 = var6 * var6 * var6"),"source power27 fixture");
        for(String line:Files.readAllLines(Path.of("evidence/manifest.sha256"))){String[] p=line.split("\t",2);check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of("evidence",p[1])))).equals(p[0]),"local evidence hash "+p[1]);}
    }
    private static void defaultsAndHooks(){
        OneSevenVisuals old=new OneSevenVisuals(1,true),modern=new OneSevenVisuals(6,true);
        check(old.enabled()&&old.alwaysSwing()&&old.useItemWhileDigging(),"parent defaults true");
        check(old.children().equals(List.of("ONE_SEVEN_ANIMATIONS_LEGACY","ONE_SEVEN_ITEMS_LEGACY")),"legacy child order");
        check(modern.children().equals(List.of("ONE_SEVEN_ANIMATIONS_MODERN","ONE_SEVEN_ITEMS_MODERN")),"modern child order");
        check(new OneSevenVisuals(0,true).children().isEmpty(),"version0 no children");
        check(old.childEnabled(false,true)&&old.childEnabled(false,false),"legacy child defaults true");check(!modern.childEnabled(true,true)&&!modern.childEnabled(true,false),"modern child defaults false");
        for(String key:OneSevenVisuals.ITEM_KEYS)check(old.legacyItemsOptions.get(key)&&modern.modernItemsOptions.get(key),"item flag true "+key);
        for(String key:OneSevenVisuals.ANIMATION_KEYS)check(old.legacyAnimationsOptions.get(key)&&modern.modernAnimationsOptions.get(key),"animation flag true "+key);
        check(!new OneSevenVisuals(1,false).alwaysSwing(),"source support gate");old.enabled(false);check(!old.alwaysSwing()&&!old.useItemWhileDigging()&&!old.healthAnimation(false),"parent gates hooks and children");old.enabled(true);
        old.legacyItemsOptions.set("firstPersonFood",false);var saved=old.save();old.resetConfiguration();check(old.legacyItemsOptions.get("firstPersonFood"),"reset default");old.load(saved);check(!old.legacyItemsOptions.get("firstPersonFood"),"save/load preserves options");
        check(!old.glintListenerRegistered(true)&&new OneSevenVisuals(5,true).glintListenerRegistered(true)&&!modern.glintListenerRegistered(true),"glint listener exact5");
        check(ModernItems.TRANSFORM_EVENT_PRIORITY==Integer.MAX_VALUE,"original max event priority");
    }
    private static void transformsAndLegacy(){
        Matrix m=new Matrix();OldItemTransforms.legacyItem(m);
        check(m.ops.stream().map(Op::name).toList().equals(List.of("translate","translate","scale","rotate","rotate","translate","scale")),"legacy transform sequence");
        eq(m.ops.get(0).values()[0],(double)0.588F,"legacy X");eq(m.ops.get(0).values()[2],(double)-0.795F,"legacy Z float widening");eq(m.ops.get(5).values()[0],-0.9375,"exact legacy origin");eq(m.ops.get(6).values()[2],-1,"legacy mirror");
        m.clear();OldItemTransforms.equip(m,0.25F,0.5F);eq(m.ops.get(0).values()[1],(double)(-0.52F-(1.0F-0.25F)*0.6F),"equip Y operation order");eq(m.ops.get(0).values()[2],(double)-0.71999997F,"source nonrounded Z");
        eq(m.ops.get(2).values()[0],(double)(-(float)Math.sin(0.5F*0.5F*(float)Math.PI)*20.0F),"swing-square rotation");
        m.clear();OldItemTransforms.eat(m,32,40,0,true);check(m.ops.size()==1,"customizer suppresses only eating pose");eq(m.ops.get(0).values()[1],0,"strict progress >0.2 boundary");
        m.clear();OldItemTransforms.eat(m,0,32,1,false);eq(m.ops.get(1).values()[0],(double)0.6F,"eating power27 endpoint");eq(m.ops.get(2).values()[0],90,"eating yaw endpoint");
        m.clear();OldItemTransforms.bow(m,-100,32,0);eq(m.find("scale",0).values()[2],(double)1.2F,"bow clamp at1");check(m.ops.get(m.ops.size()-1).name().equals("rotate"),"bow final Z335");eq(m.ops.get(m.ops.size()-1).values()[0],335,"bow restored local orientation");
        OneSevenVisuals v=new OneSevenVisuals(1,true);LegacyItems legacy=v.legacyItems;
        legacy.tick(new LegacyItems.SwingInput(true,true,6,0.2F,0.1F,true,true,true,true,true));
        check(legacy.blockHitFlag()&&legacy.state().restartAllowed(),"legacy attack/use hitting flag and early swing copy");eq(legacy.swingProgress(8,0.5F),(double)(0.1F+(0.2F-0.1F)*0.5F),"legacy interpolation");
        legacy.tick(new LegacyItems.SwingInput(true,true,6,0.75F,0.6F,true,true,true,true,false));check(legacy.state().ticks()==0&&!legacy.state().restartAllowed(),"second half block resets -1 then increments");
        legacy.tick(new LegacyItems.SwingInput(true,true,6,0,0,true,true,true,true,false));check(legacy.state().ticks()==1,"active synthetic swing advances");
        var frozen=legacy.state();v.enabled(false);legacy.tick(new LegacyItems.SwingInput(true,true,6,1,0,false,false,false,false,false));check(legacy.state().equals(frozen),"disabled keeps legacy state");v.enabled(true);
        v.legacyItemsOptions.set("blockHitAnimation",false);eq(legacy.swingProgress(0.625F,0.1F),0.625,"option disabled preserves native swing");v.legacyItemsOptions.set("blockHitAnimation",true);
        m.clear();LegacyRenderer renderer=new LegacyRenderer(m,legacy);Item flat=item(Item.Action.NONE);
        check(legacy.renderFirstPerson(new LegacyItems.FirstPerson(flat,0.5F,0.5F,0,0,false,false,false),m,renderer),"legacy ordinary item rendered");check(renderer.legacy==1&&renderer.events==1&&m.depth==0&&!legacy.renderingLegacy(),"legacy render and matrix/flag restoration");check(m.ops.get(0).name().equals("cancel")&&m.ops.get(1).name().equals("push"),"cancel before matrix push");
        renderer.throwDraw=true;boolean failed=false;try{legacy.renderFirstPerson(new LegacyItems.FirstPerson(flat,0,0,0,0,false,false,false),m,renderer);}catch(IllegalStateException e){failed=true;}check(failed&&m.depth==0&&!legacy.renderingLegacy(),"failure resets scoped flag and matrix");renderer.throwDraw=false;
        for(LegacyItems.Cosmetic cosmetic:LegacyItems.Cosmetic.values()){
            m.clear();renderer=new LegacyRenderer(m,legacy);renderer.cosmetic=cosmetic;legacy.renderFirstPerson(new LegacyItems.FirstPerson(flat,0,0,0,0,false,false,false),m,renderer);
            check(m.depth==0,"cosmetic branch balanced "+cosmetic);check(renderer.cosmetics==(cosmetic==LegacyItems.Cosmetic.PRESENT_WITH_PLAYER_RENDERER?1:0),"only native available cosmetic model rendered "+cosmetic);
            if(cosmetic==LegacyItems.Cosmetic.PRESENT_WITH_PLAYER_RENDERER){
                int scaleIndex=0;while(!m.ops.get(scaleIndex).name().equals("scale")||m.ops.get(scaleIndex).values()[0]!=2.5)scaleIndex++;
                Op rotation=m.ops.get(scaleIndex+1);check(rotation.name().equals("rotate"),"cosmetic source helper dispatch");
                eq(rotation.values()[0],(double)(float)Math.toDegrees(-45.0F),"m01268 converts angle");
                eq(rotation.values()[2],(double)(float)Math.toDegrees(1.0F),"m01268 converts axis too");
            }
        }
        v.legacyItemsOptions.set("itemTransforms",false);m.clear();renderer=new LegacyRenderer(m,legacy);legacy.renderFirstPerson(new LegacyItems.FirstPerson(flat,0,0,0,0,false,false,false),m,renderer);check(renderer.vanilla==1&&renderer.events==0,"transforms disabled uses vanilla callback after recovered equip/swing");v.legacyItemsOptions.set("itemTransforms",true);
        m.clear();renderer=new LegacyRenderer(m,legacy);check(!legacy.renderFirstPerson(new LegacyItems.FirstPerson(flat,0,0,0,0,true,false,false),m,renderer)&&m.ops.isEmpty(),"3D noncarpet untouched");
        legacy.renderFirstPerson(new LegacyItems.FirstPerson(flat,0,0,0,0,true,true,false),m,renderer);check(renderer.vanilla==1&&renderer.legacy==0,"native carpet identity branch");eq(m.find("translate",m.ops.stream().filter(o->o.name().equals("translate")).toList().size()-1).values()[1],(double)-0.6F,"carpet final translation");
        v.legacyItemsOptions.set("firstPersonFood",false);check(!legacy.accepts(Item.Action.EAT)&&legacy.accepts(Item.Action.NONE)&&!legacy.accepts(Item.Action.OTHER),"use action policy");
        m.clear();legacy.thirdPerson(new LegacyItems.ThirdPerson(false,true,true,flat),m);check(m.ops.size()==9,"legacy block plus ordinary transforms");eq(m.ops.get(0).values()[0],(double)-0.05F,"third-person blocking offset");eq(m.ops.get(5).values()[1],(double)-0.695F,"sneaking ordinary Y");
        m.clear();legacy.thirdPerson(new LegacyItems.ThirdPerson(true,true,false,flat),m);check(m.ops.isEmpty(),"C00767 explicitly excluded");
        for(Item.Action action:List.of(Item.Action.DRINK,Item.Action.BLOCK,Item.Action.BOW)){
            m.clear();renderer=new LegacyRenderer(m,legacy);check(legacy.renderFirstPerson(new LegacyItems.FirstPerson(item(action),0.25F,0.5F,0.2F,5,false,false,false),m,renderer)&&m.depth==0,"using action render "+action);
        }
    }
    private static void modern(){
        OneSevenVisuals v=new OneSevenVisuals(6,true);v.modernItemsOptions.enabled(true);ModernItems items=v.modernItems;Matrix m=new Matrix();Item rod=item(Item.Action.NONE,ROD),sword=item(Item.Action.BLOCK,SWORD);
        check(items.blockHit(context(sword,false),sword,false),"modern blockhit with held identity");check(!items.blockHit(context(sword,false),item(Item.Action.BLOCK,SWORD),false),"equal item value is not native identity");
        check(!items.blockHit(new ModernItems.Context(true,sword,false,true,item(Item.Action.NONE,SHIELD),null,false),sword,false),"offhand shield suppresses fake block");
        check(!items.blockHit(new ModernItems.Context(true,sword,true,true,null,null,false),sword,false),"swapped hand suppresses");
        check(!items.blockHit(new ModernItems.Context(false,sword,false,true,null,null,false),sword,false),"no player");
        check(!items.blockHit(new ModernItems.Context(true,sword,false,false,null,null,false),sword,false),"use key required");
        check(!items.blockHit(new ModernItems.Context(true,sword,false,true,null,rod,false),sword,false),"different nonempty use item suppresses");
        check(items.attackInput(context(sword,false),true,true)==1,"attack rising edge swings");check(items.attackInput(context(sword,false),true,true)==0,"held sword no continuous block swing");items.attackInput(context(sword,false),false,false);
        check(items.attackInput(context(rod,false),true,true)==1&&items.attackInput(context(rod,false),true,true)==1,"non-sword continuous block swing");
        items.render(context(rod,false),render(rod,ModernItems.View.FIRST_PERSON_RIGHT,ModernItems.Phase.AFTER_TRANSFORMS),m);
        eq(m.ops.get(0).values()[0],(double)0.01F,"modern rod first offset");eq(m.ops.get(1).values()[0],(double)(1.6F+-1.13F),"per-event modern first X correction");eq(m.ops.get(4).values()[0],(double)0.9F,"rod first scale");
        m.clear();items.render(context(rod,false),render(rod,ModernItems.View.THIRD_PERSON_RIGHT,ModernItems.Phase.AFTER_TRANSFORMS),m);eq(m.ops.get(0).values()[0],-0.0,"third X negation retains signedzero");eq(m.ops.get(0).values()[1],(double)-0.11F,"third Y is negative sourceZ");eq(m.ops.get(0).values()[2],0,"third Z is sourceY");
        for(int version:new int[]{5,6})for(ModernItems.Phase phase:ModernItems.Phase.values()){
            OneSevenVisuals vv=new OneSevenVisuals(version,true);vv.modernItemsOptions.enabled(true);m.clear();vv.modernItems.render(context(rod,false),render(rod,ModernItems.View.FIRST_PERSON_RIGHT,phase),m);
            boolean before=phase==ModernItems.Phase.BEFORE_TRANSFORMS;check(m.ops.stream().filter(o->o.name().equals("translate")).count()==(before||version>5?1:0),"translation event phase "+version+phase);check(m.ops.stream().filter(o->o.name().equals("rotate")).count()==(before?0:3),"rotation event phase "+version+phase);
        }
        m.clear();items.render(context(rod,false),render(rod,ModernItems.View.OTHER,ModernItems.Phase.AFTER_TRANSFORMS),m);check(m.ops.isEmpty(),"left/nonhand display contexts not changed");
        v.modernItemsOptions.set("firstPersonFishingRod",false);check(!items.accepts(rod)&&!items.hookM16158(rod)&&!items.hookM16159(rod),"all rod hooks use toggle");v.modernItemsOptions.set("firstPersonFishingRod",true);
        Item[] categories={rod,item(Item.Action.NONE,CARPET),item(Item.Action.NONE,SWORD),item(Item.Action.NONE,BOW),item(Item.Action.NONE,DOOR),item(Item.Action.NONE,TRAPDOOR),item(Item.Action.NONE,FENCE),item(Item.Action.NONE,BED),item(Item.Action.NONE,BLAZE_ROD),new Item(Set.of(),Item.Action.NONE,0,false,true,false,false),item(Item.Action.NONE)};
        ModernItems.Kind[] kinds=ModernItems.Kind.values();for(int i=0;i<categories.length;i++){check(ModernItems.kind(categories[i])==kinds[i],"classification priority "+kinds[i]);check(ModernItems.transforms(categories[i]).third()!=null,"third table entry "+kinds[i]);}
        check(ModernItems.transforms(categories[2]).first().equals(ModernItems.entry(ModernItems.Kind.OTHER_ITEM).first()),"tool first falls back to whole other-item transform");check(ModernItems.transforms(categories[9]).first()==null,"cube first explicitly absent");
        check(ModernItems.entry(ModernItems.Kind.BLAZE_ROD).third().scale()==0.7F,"blaze rod scale");eq(ModernItems.entry(ModernItems.Kind.ANVIL_FENCE).third().rotation().z(),(double)-86.41F,"anvil-fence table Z");
        OneSevenVisuals five=new OneSevenVisuals(5,true);five.modernItemsOptions.enabled(true);m.clear();check(five.modernItems.cosmeticSwordTransform(context(sword,false),false,true,false,m),"version5 cosmetic sword consumer");check(m.ops.stream().map(Op::name).toList().equals(List.of("translate","quaternion","scale")),"cosmetic alternate quaternion path");eq(m.ops.get(0).values()[0],(double)-0.15F,"cosmetic translation");eq(m.ops.get(2).values()[0],(double)0.95F,"cosmetic scale");
        m.clear();check(!items.cosmeticSwordTransform(context(sword,false),false,true,false,m)&&m.ops.isEmpty(),"alternate path exact5 only");
        // C_00719 half-angle formula, independently evaluated with rounding after every float operation.
        double[] quaternion={-0.5987412333488464,0.5537977814674377,0.2613580524921417,0.5162450075149536};
        for(boolean left:new boolean[]{false,true}){m.clear();five.modernItems.cosmeticSwordTransform(context(sword,false),false,true,left,m);eq(m.ops.get(0).values()[0],(double)(left?0.15F:-0.15F),"mirrored cosmetic translation");for(int i=0;i<4;i++)eq(m.ops.get(1).values()[i],left&&(i==1||i==2)?-quaternion[i]:quaternion[i],"source quaternion fixture "+left+i);}
    }
    private static void sneak(){
        SneakAnimation legacy=new SneakAnimation(1);
        var standing=new SneakAnimation.EyeInput(1.62F,0.08F,false,false,true,0.5F);
        for(int i=0;i<6;i++)legacy.eyeHeight(standing,true,true);eq(legacy.state().baseline(),0,"baseline still zero before source >=5 check");legacy.eyeHeight(standing,true,true);eq(legacy.state().baseline(),(double)1.62F,"baseline captures on following event");
        legacy.tick(1);eq(legacy.state().height(),(double)(1.62F*0.6F),"legacy 0.6 release easing");var eye=legacy.eyeHeight(standing,true,true);eq(eye.height(),(double)((1.62F*0.6F)*0.5F),"legacy timer interpolation");
        SneakAnimation modern=new SneakAnimation(6);for(int i=0;i<7;i++)modern.eyeHeight(standing,true,true);
        modern.speedChanged(2);modern.tick(2);eq(modern.state().height(),(double)1.62F,"overshoot clamps to target");
        modern.eyeHeight(new SneakAnimation.EyeInput(1.62F,0.08F,true,true,true,0),true,true);modern.tick(1);eq(modern.state().height(),(double)(1.62F-0.09F),"modern key uses 0.09 and clamp");
        eye=modern.eyeHeight(new SneakAnimation.EyeInput(1.5F,0.08F,true,true,false,0),true,true);check(!eye.changed()&&eye.height()==1.5F,"blocked standing pose leaves native eye unchanged");
        var state=modern.state();eye=modern.eyeHeight(standing,false,true);check(!eye.changed()&&modern.state().equals(state),"disabled sneak option preserves all helper state");
        modern.speedChanged(0);modern.eyeHeight(standing,true,true);float before=modern.state().height();modern.tick(0);float expected=before+(1.62F-before)*0.5F*(0.1F*0.1F);eq(modern.state().height(),(double)expected,"minimum speed factors 0.1 each");
    }
    /** Literal operand fixture transcribed from C_03152, independent of the port table. */
    private static void tableFixture() throws Exception {
        var expected=new java.util.HashMap<String,String[]>();
        for(String line:Files.readAllLines(Path.of("src/test/fixtures/modern-transforms.tsv")).subList(1,15)){
            String[] row=line.split("\t");expected.put(row[0]+":"+row[1],row);
            var pair=ModernItems.entry(ModernItems.Kind.valueOf(row[0]));var transform=row[1].equals("FIRST")?pair.first():pair.third();
            check(transform!=null,"fixture transform exists "+row[0]+row[1]);
            float[] position={transform.translation().x(),transform.translation().y(),transform.translation().z()};
            for(int i=0;i<3;i++)eq(position[i],(double)Float.parseFloat(row[2+i]),"full source table position "+row[0]+row[1]+i);
            check((transform.rotation()==null)==row[5].equals("-"),"source rotation presence "+row[0]+row[1]);
            if(transform.rotation()!=null){float[] rotation={transform.rotation().x(),transform.rotation().y(),transform.rotation().z()};for(int i=0;i<3;i++)eq(rotation[i],(double)Float.parseFloat(row[5+i]),"full table rotation "+row[0]+row[1]+i);}
            check((transform.scale()==null)==row[8].equals("-"),"source scale presence "+row[0]+row[1]);
            if(transform.scale()!=null)eq(transform.scale(),(double)Float.parseFloat(row[8]),"full table scale "+row[0]+row[1]);
        }
        Item[] items={item(Item.Action.NONE,ROD),item(Item.Action.NONE,CARPET),item(Item.Action.NONE,SWORD),item(Item.Action.NONE,BOW),item(Item.Action.NONE,DOOR),item(Item.Action.NONE,TRAPDOOR),item(Item.Action.NONE,FENCE),item(Item.Action.NONE,BED),item(Item.Action.NONE,BLAZE_ROD),new Item(Set.of(),Item.Action.NONE,0,false,true,false,false),item(Item.Action.NONE)};
        for(var kind:ModernItems.Kind.values()){
            check((ModernItems.entry(kind).first()!=null)==expected.containsKey(kind+":FIRST"),"absent source half "+kind);
            Item held=items[kind.ordinal()];var c=new ModernItems.Context(true,held,false,false,null,null,false);
            for(int version:new int[]{5,6})for(var view:List.of(ModernItems.View.FIRST_PERSON_RIGHT,ModernItems.View.THIRD_PERSON_RIGHT))for(var phase:ModernItems.Phase.values()){
                boolean first=view==ModernItems.View.FIRST_PERSON_RIGHT;String key=kind+(first?":FIRST":":THIRD");
                String[] row=expected.get(key);if(row==null&&!held.cubeBlock())row=expected.get("OTHER_ITEM:FIRST");
                var module=new OneSevenVisuals(version,true);module.modernItemsOptions.enabled(true);Matrix matrix=new Matrix();
                module.modernItems.render(c,render(held,view,phase),matrix);
                boolean translate=row!=null&&(phase==ModernItems.Phase.BEFORE_TRANSFORMS||version>5),axes=row!=null&&phase==ModernItems.Phase.AFTER_TRANSFORMS;
                check(matrix.ops.size()==(translate?1:0)+(axes?4:0),"all table event command counts "+version+key+phase);
                if(translate){float x=Float.parseFloat(row[2]),y=Float.parseFloat(row[3]),z=Float.parseFloat(row[4]);if(version>5&&!first){x=-x;float oldY=y;y=-z;z=oldY;}Op op=matrix.ops.get(0);for(int i=0;i<3;i++)eq(op.values()[i],(double)new float[]{x,y,z}[i],"all table mapped translation "+version+key+phase+i);}
                if(axes){int start=translate?1:0;for(int i=0;i<3;i++){float angle=row[5+i].equals("-")?0:Float.parseFloat(row[5+i]);if(i==0&&version>5&&first)angle+=-1.13F;Op op=matrix.ops.get(start+i);check(op.name().equals("rotate"),"axis call retained "+key+i);eq(op.values()[0],(double)angle,"all table mapped rotation "+version+key+i);for(int axis=0;axis<3;axis++)eq(op.values()[axis+1],axis==i?1:0,"axis operand "+key+i+axis);}float scale=row[8].equals("-")?1:Float.parseFloat(row[8]);for(double coordinate:matrix.ops.get(start+3).values())eq(coordinate,(double)scale,"identity/default table scale "+key);}
            }
        }
    }
    private static void glint(){
        for(boolean present:new boolean[]{false,true})for(boolean shaders:new boolean[]{false,true})for(boolean shadow:new boolean[]{false,true})for(boolean custom:new boolean[]{false,true})for(boolean use:new boolean[]{false,true})
            check(GlintAnimation.sourceGlintAllowed(present,shaders,shadow,custom,use)==(!present||(!shaders||!shadow)&&(!custom||use)),"external glint predicate truth table");
        Matrix m=new Matrix();var gui=new GlintAnimation.Input(false,false,GlintAnimation.Overlay.OTHER,GlintAnimation.Mode.GUI,false,false,false,0,0,true,true);
        check(GlintAnimation.render(gui,true,m),"GUI glint cancels");check(m.draws==2&&m.depth==0&&m.clockCalls==2,"two timed model passes balanced");
        check(m.ops.get(0).name().equals("cancel")&&m.ops.get(1).name().equals("mask"),"glint cancellation precedes native state/draw");
        eq(m.find("scale",0).values()[0],8,"GUI texture scale8");eq(m.find("translate",0).values()[0],(double)((float)1500/3000.0F/8.0F),"first time modulo3000");eq(m.find("translate",1).values()[0],(double)((float)2436/4873.0F/8.0F),"second time modulo4873");eq(m.find("model",0).values()[0],-7309112,"GUI tint");
        List<String> tail=m.ops.subList(m.ops.size()-6,m.ops.size()).stream().map(Op::name).toList();check(tail.equals(List.of("matrix:MODELVIEW","blend:SRC_ALPHA:ONE_MINUS_SRC_ALPHA","state:m01240","depth:LEQUAL","mask","separate:SRC_ALPHA:ONE_MINUS_SRC_ALPHA:ONE:ZERO")),"exact source restoration sequence");
        m.clear();var world=new GlintAnimation.Input(false,false,GlintAnimation.Overlay.OTHER,GlintAnimation.Mode.OTHER,false,false,false,0,0,true,true);GlintAnimation.render(world,true,m);eq(m.find("scale",0).values()[0],4,"world scale4");eq(m.find("rotate",1).values()[0],10,"world second rotation10");check(m.find("translate",1).values()[0]<0,"world second offset negative");eq(m.find("model",0).values()[0],-11062661,"world tint");
        for(var overlay:List.of(GlintAnimation.Overlay.NONE,GlintAnimation.Overlay.INVENTORY_ONLY)){m.clear();check(!GlintAnimation.render(new GlintAnimation.Input(false,false,overlay,GlintAnimation.Mode.OTHER,false,false,false,0,0,true,true),true,m)&&m.ops.isEmpty(),"overlay gate "+overlay);}
        check(GlintAnimation.render(new GlintAnimation.Input(true,false,GlintAnimation.Overlay.OTHER,GlintAnimation.Mode.GUI,false,false,false,0,0,true,true),true,null),"already cancelled remains cancelled");
        check(!GlintAnimation.render(new GlintAnimation.Input(false,true,GlintAnimation.Overlay.OTHER,GlintAnimation.Mode.GUI,false,false,false,0,0,true,true),true,null),"colorizer priority");
        check(!GlintAnimation.render(gui,false,null),"glint option disabled");check(!GlintAnimation.render(new GlintAnimation.Input(false,false,GlintAnimation.Overlay.OTHER,GlintAnimation.Mode.GUI,false,false,false,0,0,false,true),true,null),"shader native policy false");
        check(GlintAnimation.render(new GlintAnimation.Input(false,false,GlintAnimation.Overlay.OTHER,GlintAnimation.Mode.EQUIPPED_ARMOR,true,true,true,1,0,true,true),true,null),"hurt armor cancels without generated draw");
        check(!GlintAnimation.render(new GlintAnimation.Input(false,false,GlintAnimation.Overlay.OTHER,GlintAnimation.Mode.EQUIPPED_ARMOR,true,true,true,0,0,true,true),true,null),"healthy armor untouched");
        boolean failed=false;try{GlintAnimation.render(gui,true,null);}catch(NullPointerException expected){failed=true;}check(failed,"missing render service rejects real glint draw");
        m.clear();m.failDraw=true;failed=false;try{GlintAnimation.render(gui,true,m);}catch(IllegalStateException expected){failed=true;}check(failed&&m.depth==0&&m.ops.get(m.ops.size()-1).name().startsWith("separate:SRC_ALPHA"),"draw failure restores stack and source final state");
    }
    public static void main(String[] args) throws Exception {
        evidence();defaultsAndHooks();transformsAndLegacy();modern();tableFixture();sneak();glint();
        System.out.println("OneSevenVisualsTest PASS "+checks+" checks; source-derived options/swing/sneak/transforms/two-pass glint/state restoration");
    }
}
