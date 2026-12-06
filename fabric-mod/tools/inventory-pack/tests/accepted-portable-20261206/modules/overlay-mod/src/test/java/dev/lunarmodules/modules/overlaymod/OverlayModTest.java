package dev.lunarmodules.modules.overlaymod;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.nio.file.*;

public final class OverlayModTest {
    private static int checks;
    private static void check(boolean value,String why){checks++;if(!value)throw new AssertionError(why);}
    private static void equal(Object expected,Object actual,String why){check(Objects.equals(expected,actual),why+": "+expected+" != "+actual);}
    private static final class Services implements OverlayMod.Services {
        final List<Set<String>> updates=new ArrayList<>();final List<String> warnings=new ArrayList<>();final List<Runnable> tasks=new ArrayList<>();int reloads,clears;
        public void updateTextures(Set<String> names){updates.add(names);}
        public void reloadChunks(){reloads++;}
        public void submit(Runnable task){tasks.add(task);}
        public boolean clearTurboEntityCacheRequired(){return true;}
        public void clearTurboEntityCache(){clears++;}
        public void warning(String message){warnings.add(message);}
    }
    private static TextureImage solid(String name,int width,int height,int color){int[] p=new int[width*height];Arrays.fill(p,color);return new TextureImage(name,name,width,height,p);}
    public static void main(String[] args)throws Exception{
        defaultsAndHooks();masksAndGeometry();images();lifecycle();registryAndMetadata();resourceResolver();evidence();
        System.out.println("OverlayModTest PASS "+checks+" source-derived assertions");
    }
    private static void defaultsAndHooks(){
        Services service=new Services();OverlayMod m=new OverlayMod(8,service,(n,p)->Optional.empty());
        check(!m.isEnabled(),"super(false)");check(m.registeredTextures().isEmpty(),"initial no textures");
        equal(OverlayMod.Glint.ALL,m.glint(),"glint all");equal(0.0f,m.settings.clearGlassTransparency.get(),"glass alpha");
        equal(1.0f,m.settings.fireHeight.get(),"fire height");equal(-2130706433,m.settings.xpOrbColor.get(),"xp color");equal(-1073807360,m.settings.barrierOutlineColor.get(),"barrier color");
        check(m.settings.oreOutlines.get()==false&&m.settings.smartOutlineColors.get()&&m.settings.shinyOreOutlines.get(),"ore flags");
        check(m.settings.selfOnly.get()&&m.groundArrows()&&m.stuckArrows()&&m.entityShadow(),"visibility defaults");
        try{m.settings.fireHeight.set(2.01f);throw new AssertionError("range");}catch(IllegalArgumentException expected){checks++;}
        m.settings.fireHeight.set(0.0f);equal(1.0f,m.fireHeight(),"disabled fallback");m.setEnabled(true);equal(0.0f,m.fireHeight(),"enabled fire");
        m.settings.glint.set(OverlayMod.Glint.INVENTORY_ONLY);check(!m.cancelGlint(true)&&m.cancelGlint(false),"GUI glint");m.settings.glint.set(OverlayMod.Glint.NONE);check(m.cancelGlint(true),"none");
        m.settings.disableDeathAnimation.set(true);check(!m.cancelDeathAnimation(true,0)&&m.cancelDeathAnimation(true,0.01f)&&!m.cancelDeathAnimation(false,10),"death living/time");
        m.settings.shieldHeight.set(0.5f);equal(new OverlayMod.Translation(0,-0.5f,0),m.shieldTranslation(true,true),"shield first person delta");equal(new OverlayMod.Translation(0,0,0),m.shieldTranslation(false,true),"shield third person");
        equal(1.25f,m.fishingLineWidth(960),"width multiply/divide order");m.settings.fishingLineThickness.set(3.0f);equal(7.5f,m.fishingLineWidth(1920),"width max");
        m.settings.hideHelmet.set(true);check(m.hideArmor(OverlayMod.Armor.HELMET,null),"null armor wearer");check(m.hideArmor(OverlayMod.Armor.HELMET,new OverlayMod.Wearer(true,true)),"self");check(!m.hideArmor(OverlayMod.Armor.HELMET,new OverlayMod.Wearer(false,true)),"nonplayer");check(!m.hideArmor(OverlayMod.Armor.HELMET,new OverlayMod.Wearer(true,false)),"other player");m.settings.selfOnly.set(false);check(m.hideArmor(OverlayMod.Armor.HELMET,new OverlayMod.Wearer(false,false)),"all wearer");
        m.settings.hideEndportals.set(OverlayMod.PortalPolicy.SKYBLOCK_ONLY);check(m.hideEndportals(true)&&!m.hideEndportals(false),"Skyblock exact provider");
        m.settings.headlessHorses.set(true);check(m.headlessHorses(0)&&!m.headlessHorses(1),"headless first person");
        m.settings.groundArrows.set(false);check(!m.groundArrows()&&service.clears==1,"turbo cache callback");
        check(!m.available(true)&&m.available(false),"availability raw flag");check(OverlayMod.migrationOption("diamondOreOutline")&&!OverlayMod.migrationOption("oreOutlines"),"migration singular suffix");
        m.close();check(m.registeredTextures().isEmpty()&&m.entityShadow()&&m.groundArrows(),"disable restores behavior");
        equal("glass",OverlayMod.normalize("minecraft:block/glass",0),"version zero normalization");equal("minecraft:blocks/glass",OverlayMod.normalize("block/glass",5),"old namespace");equal("lunar:barrier_outline",OverlayMod.normalize("lunar:barrier_outline",8),"custom namespace");
        m.settings.load(Map.of("hideEndportals","Always","glint","none","shieldHeight",1.25));equal(OverlayMod.PortalPolicy.ALWAYS,m.settings.hideEndportals.get(),"portal uses C_04032.id not translation key");equal("Always",m.settings.save().get("hideEndportals"),"portal persistence");equal(1.25f,m.settings.shieldHeight.get(),"numeric load");
        List<String> screens=new ArrayList<>();m.showMigration(new OverlayMod.MigrationUi(){public void showConfirmation(String key,java.util.function.Consumer<Boolean> answer){screens.add(key);answer.accept(true);}public void openOverlaySettings(){screens.add("open");}public void displayNoScreen(){screens.add("null");}public void restorePreviousScreen(){screens.add("restore");}});equal(List.of("overlayModMigration","open","null","restore"),screens,"migration screen order");
    }
    private static void masksAndGeometry(){
        int[] sourceCtm={240,208,80,112,193,98,133,67,11,14,5,3,224,192,64,96,148,56,28,42,7,13,12,10,160,128,0,32,132,65,129,66,1,2,9,6,176,144,16,48,24,34,20,40,4,8,15};
        for(int i=0;i<sourceCtm.length;i++)equal(sourceCtm[i],TextureOutlines.mask(TextureOutlines.Method.CTM,i),"CTM tile "+i);
        equal(0,TextureOutlines.mask(TextureOutlines.Method.CTM,99),"unknown tile");equal(240,TextureOutlines.mask(TextureOutlines.Method.OTHER,99),"other default");equal(15,TextureOutlines.mask(TextureOutlines.Method.CTM_COMPACT,4),"compact corners");
        for(int bit:new int[]{128,32,64,16,8,4,2,1}){
            TextureImage image=solid("edge",16,32,0);TextureOutlines.outline(image,1,0xff123456,bit,false);
            int count=0;for(int p:image.pixels())if(p!=0)count++;equal(bit>=16?32:2,count,"mask pixel count "+bit);
        }
        TextureImage image=solid("scaled",32,64,0);TextureOutlines.outline(image,2,7,240,false);
        equal(7,image.get(3,16),"scale floor width/16 * thickness");equal(0,image.get(4,16),"inner starts at4");equal(7,image.get(16,63),"second frame bottom");
        image=solid("suppress",16,16,0);TextureOutlines.outline(image,1,5,64|8,false);int count=0;for(int p:image.pixels())if(p!=0)count++;equal(16,count,"top suppresses top corner");
        equal(0,TextureOutlines.sourceOver(0,0),"zero alpha");equal(0xffff0000,TextureOutlines.sourceOver(0xff0000ff,0xffff0000),"opaque source");equal(0xff80007e,TextureOutlines.sourceOver(0xff0000ff,0x80ff0000),"straight alpha float truncate");
        TextureImage shine=solid("ore",16,16,0);TextureOutlines.outline(shine,1,0xffc86432,240,true);
        float r=new Random("ore".hashCode()).nextFloat(),total=0;total+=r*0.5f;total+=r*0.25f;total+=r*0.125f;total+=r*0.0625f;float factor=0.4f+total;
        int expected=0xff000000|Math.min(255,(int)(200*factor))<<16|Math.min(255,(int)(100*factor))<<8|Math.min(255,(int)(50*factor));equal(expected,shine.get(0,0),"seeded LUT noise at origin");
        TextureImage repeat=solid("ore",16,16,0);TextureOutlines.outline(repeat,1,0xffc86432,240,true);check(Arrays.equals(shine.pixels(),repeat.pixels()),"repeatable shine");
        float[] random=new float[137];Random generator=new Random("ore".hashCode());for(int i=0;i<random.length;i++)random[i]=generator.nextFloat();
        float atInteger=random[17]*0.5f;atInteger+=random[34]*0.25f;atInteger+=random[68]*0.125f;atInteger+=random[136]*0.0625f;
        equal(atInteger,new SeededShine("ore").noise(1,1),"integer octave offsets17,34,68,136");
        float atHalf=(random[0]+0.50000006f*(random[1]-random[0]))*0.5f;atHalf+=random[1]*0.25f;atHalf+=random[2]*0.125f;atHalf+=random[4]*0.0625f;
        equal(atHalf,new SeededShine("ore").noise(0.5f,0),"quarter-degree sine LUT interpolation at half");equal(atHalf,new SeededShine("ore").noise(-0.5f,0),"absolute input noise");
    }
    private static void images(){
        Services service=new Services();OverlayMod m=new OverlayMod(8,service,(n,p)->Optional.of(new OverlayMod.CtmTile(TextureOutlines.Method.CTM,25)));m.setEnabled(true);m.settings.clearGlass.set(true);
        TextureImage image=solid("glass",16,16,0x1a123456);image.set(8,8,0x19123456);m.process("minecraft:block/glass",image);equal(0x00123456,image.get(7,7),"alpha26 cleared");equal(0x19123456,image.get(8,8),"alpha25 retained");
        m.settings.clearGlassOutline.set(true);image=solid("glass",16,32,0xff516273);m.process("minecraft:block/glass",image);
        // brighten(81)=90, brighten(90)=100; 98 ->108 ->120; 115 ->127 ->141.
        equal(0xff64788d,image.get(0,0),"double-brightened glass border");equal(0x00516273,image.get(5,20),"animated frame transparency");
        TextureImage pane=solid("glass_pane_top",16,16,0xff516273);m.process("minecraft:block/glass_pane_top",pane);equal(0x00516273,pane.get(0,0),"pane disables outline");
        TextureImage blank=solid("glass",16,16,0);m.process("minecraft:block/glass",blank);equal(0xffeeeeee,blank.get(0,0),"blank glass color fallback");
        TextureImage ctm=new TextureImage("glass","optifine/ctm/test.png",16,16,new int[256]);m.process("minecraft:block/glass",ctm);equal(0xffeeeeee,ctm.get(0,7),"CTM left");equal(0,ctm.get(15,7),"CTM suppress right");
        TextureImage bad=solid("glass",16,17,3);m.process("minecraft:block/glass",bad);equal(3,bad.get(0,0),"bad glass unchanged with warning");check(!service.warnings.isEmpty(),"warning delivered");
        m.settings.oreOutlines.set(true);m.settings.shinyOreOutlines.set(false);image=solid("coal",16,16,0xff808080);m.process("minecraft:block/coal_ore",image);equal(0xff202020,image.get(0,0),"coal no colored pixels");
        image=solid("diamond",16,16,0xff808080);m.process("minecraft:block/diamond_ore",image);equal(0xff000000,image.get(0,0),"other ores no colored pixels");
        image=solid("diamond",16,16,0xff808080);image.set(8,8,0xffc86432);m.process("minecraft:block/diamond_ore",image);equal(0xfff67b3d,image.get(0,0),"ore sample: 100/0.9 ->111, 111/0.9 ->123");
        image=solid("nether",16,16,0xffc86464);m.process("minecraft:block/nether_gold_ore",image);equal(0xff000000,image.get(0,0),"nether red halved only for stone predicate");
        check(m.registeredTextures().contains("minecraft:block/ancient_debris_top"),"ancient top registered from side processor");
        check(m.registeredTextures().contains("minecraft:block/deepslate_coal_ore"),"deepslate registration uses unprefixed ore name");
        TextureImage small=solid("diamond",4,4,0xff123456);m.process("minecraft:block/diamond_ore",small);equal(0xff123456,small.get(0,0),"ore width4 rejected");
        small=solid("glass",4,4,0xff123456);m.process("minecraft:block/glass",small);equal(0x00123456,small.get(0,0),"glass width4 clears but skips outline");
        m.settings.barrierOutlines.set(true);TextureImage barrier=solid("barrier",16,16,0);m.process(OverlayMod.BARRIER_TEXTURE,barrier);equal(-1073807360,barrier.get(0,0),"barrier full-edge configured ARGB");equal(0,barrier.get(8,8),"barrier leaves center");
        m.settings.smartOutlineColors.set(false);image=solid("diamond",16,16,0);m.process("minecraft:block/diamond_ore",image);equal(-9898524,image.get(0,0),"fixed diamond color");
        m.settings.coloredString.set(true);image=solid("tripwire",2,1,0);image.set(0,0,0xffffffff);m.process("minecraft:block/tripwire",image);equal(-65536,image.get(0,0),"red string source over");equal(0,image.get(1,0),"nonbold transparent pixels skipped");m.settings.boldString.set(true);m.process("minecraft:block/tripwire",image);equal(-65536,image.get(1,0),"bold fills transparent pixels");
    }
    private static void lifecycle(){
        Services service=new Services();OverlayMod m=new OverlayMod(8,service,(n,p)->Optional.empty());m.settings.clearGlass.set(true);check(m.registeredTextures().isEmpty(),"disabled toggle defers");m.setEnabled(true);check(m.registeredTextures().contains("minecraft:block/tinted_glass"),"version8 tinted");
        m.settings.clearColoredGlass.set(true);check(m.registeredTextures().contains("minecraft:block/silver_stained_glass")&&m.registeredTextures().contains("minecraft:block/light_gray_stained_glass"),"retains silver plus light_gray");
        m.settings.clearGlassTransparency.set(0.5f);equal(10,m.pendingTicks(),"slider10");m.settings.clearGlassOutline.set(true);equal(10,m.pendingTicks(),"toggle cannot shorten");m.tick(false);equal(10,m.pendingTicks(),"no world pauses");
        int updates=service.updates.size();for(int i=0;i<9;i++)m.tick(true);equal(updates,service.updates.size(),"no premature upload");m.tick(true);check(service.updates.size()==updates+1,"coalesced update");
        CompletableFuture<Void> future=new CompletableFuture<>();m.resourceReload(future);equal(0,service.tasks.size(),"waits reload future");future.complete(null);equal(1,service.tasks.size(),"main-thread handoff");service.tasks.remove(0).run();equal(10,m.pendingTicks(),"reload schedules10");int reload=service.reloads;for(int i=0;i<10;i++)m.tick(true);equal(reload+1,service.reloads,"reload chunks after texture flush");
        m.setEnabled(false);check(m.registeredTextures().isEmpty(),"all handlers removed");
        OverlayMod old=new OverlayMod(5,new Services(),(n,p)->Optional.empty());old.settings.clearGlass.set(true);old.settings.clearColoredGlass.set(true);old.settings.oreOutlines.set(true);old.setEnabled(true);check(old.registeredTextures().contains("minecraft:blocks/glass_silver"),"old glass names");check(old.registeredTextures().stream().noneMatch(n->n.contains("copper")||n.contains("deepslate")||n.contains("powder")),"version gates");
        CompletableFuture<Void> failure=new CompletableFuture<>();m.setEnabled(true);m.resourceReload(failure);failure.completeExceptionally(new IllegalStateException("reload"));equal(0,service.tasks.size(),"failed resource reload has no handoff");
    }
    private static void registryAndMetadata(){
        TextureProcessorRegistry registry=new TextureProcessorRegistry(8);List<Integer> order=new ArrayList<>();int[] supplies={0};
        TextureProcessorRegistry.Processor first=image->order.add(1),second=image->order.add(2);
        registry.register("block/glass",first,true);registry.register("blocks/glass",second,true);registry.register("block/glass",first,true);
        equal(Set.of("minecraft:block/glass"),registry.bufferedNames(),"bootstrap linked set deduplicates");
        List<Set<String>> updates=new ArrayList<>();registry.install(updates::add);equal(List.of(Set.of("minecraft:block/glass")),updates,"install replays buffered names");check(registry.bufferedNames().isEmpty(),"bootstrap cleared");
        registry.process("minecraft:block/glass",()->{supplies[0]++;return solid("glass",16,16,0);});equal(List.of(2,1),order,"reverse processor order");equal(1,supplies[0],"load once");check(!registry.process("missing",()->{throw new AssertionError("must not load");}),"unregistered image supplier lazy");
        registry.updateProcessors(Set.of(second));equal(2,updates.size(),"selected handler update");registry.unregister(first,true);check(registry.contains("minecraft:block/glass"),"other handler retained");
        int[] reloads={0};registry.renderBoundary(false,true,true,()->reloads[0]++);equal(0,reloads[0],"nonSodium leaves flag");registry.renderBoundary(true,true,true,()->reloads[0]++);registry.renderBoundary(true,true,true,()->reloads[0]++);equal(1,reloads[0],"Sodium coalesced dirty flag");
        registry.close();check(!registry.contains("minecraft:block/glass"),"registry disable removes all");registry.renderBoundary(true,false,true,()->reloads[0]++);registry.renderBoundary(true,true,true,()->reloads[0]++);equal(1,reloads[0],"no client still consumes flag");
        ConnectedTextureMetadata metadata=new ConnectedTextureMetadata(8);
        var p=new ConnectedTextureMetadata.Property(new String[]{"textures/block/glass.png",null},new String[]{"glass"},new String[]{"optifine/ctm/a.png","optifine/ctm/a.png","optifine/ctm/<skip>","optifine/ctm/b.png",null,"other.png"},TextureOutlines.Method.CTM);
        var conflicting=new ConnectedTextureMetadata.Property(new String[]{"glass"},null,new String[]{"optifine/ctm/b.png"},TextureOutlines.Method.OVERLAY);
        metadata.enable(true,true,new ConnectedTextureMetadata.Property[][]{{p},null},new ConnectedTextureMetadata.Property[][]{{p,conflicting}});
        equal(new OverlayMod.CtmTile(TextureOutlines.Method.CTM,1),metadata.tile("minecraft:block/glass","minecraft:optifine/ctm/b").orElseThrow(),"tile filtering/dedup index and first property wins");
        check(metadata.tile("minecraft:block/glass","minecraft:other").isEmpty(),"nonCTM tiles filtered");metadata.update(false,new ConnectedTextureMetadata.Property[][]{{p}},null);check(metadata.tile("minecraft:block/glass","minecraft:optifine/ctm/a").isEmpty(),"config disables index");metadata.disable();
        ConnectedTextureMetadata legacy=new ConnectedTextureMetadata(0);legacy.enable(true,false,new ConnectedTextureMetadata.Property[][]{{new ConnectedTextureMetadata.Property(new String[]{"glass"},null,new String[]{"mcpatcher/ctm/a.png"},TextureOutlines.Method.VERTICAL)}},null);check(legacy.tile("glass","mcpatcher/ctm/a.png").isPresent(),"version zero retains identifiers and ignores config gate");
    }
    private static void resourceResolver(){
        List<String> reads=new ArrayList<>();ConnectedTextureMetadata metadata=new ConnectedTextureMetadata(8);
        metadata.enable(true,true,new ConnectedTextureMetadata.Property[][]{{new ConnectedTextureMetadata.Property(new String[]{"ore"},null,new String[]{"optifine/ctm/ore.png"},TextureOutlines.Method.CTM)}},null);
        TextureResourceResolver resolver=new TextureResourceResolver(8,id->{reads.add(id);if(id.contains("blockstates"))return List.of(Map.of("variants",Map.of("",List.of(Map.of("model","block/ore_model"),Map.of("model","block/missing")))));if(id.contains("missing"))throw new java.io.IOException("absent");return List.of(Map.of("textures",Map.of("particle","block/particle","all","blocks/ore","side",Map.of("sprite","block/side"),"alias","#all")));},metadata);
        Set<String> names=resolver.resolve("minecraft:block/ore","minecraft:block/ore");equal(Set.of("minecraft:block/ore","minecraft:block/side","minecraft:#all","minecraft:optifine/ctm/ore"),names,"models add texture values and CTM, skip particle, preserve unresolved alias");check(reads.contains("minecraft:models/block/ore_model.json"),"blockstate model traversal");
        equal("custom:models/block/one.json",TextureResourceResolver.resourceId("models/block","custom:path/one/two"),"source split uses second path segment");
        reads.clear();resolver.resolve("none","custom:block/ancient_debris_side");equal("minecraft:blockstates/ancient_debris.json",reads.get(0),"ancient debris rewrite drops namespace exactly");
        TextureResourceResolver old=new TextureResourceResolver(0,id->{throw new AssertionError("version zero cannot query models");},metadata);equal(Set.of("ore"),old.resolve("none","ore"),"version zero early return");
        List<String> updates=new ArrayList<>(),errors=new ArrayList<>();boolean changed=TextureResourceResolver.updateAll(List.of("bad","good","unchanged"),name->{updates.add(name);if(name.equals("bad"))throw new IllegalStateException("upload");return name.equals("good");},(error,name)->errors.add(name));check(changed&&updates.size()==3&&errors.equals(List.of("bad")),"per-name failure isolation and non-short-circuit OR");
    }
    private static void evidence()throws Exception{check(Files.readString(Path.of("evidence/bytecode/C_03189.javap.txt")).contains("bipush        25"),"local original bytecode alpha threshold");check(Files.readString(Path.of("evidence/sources.json")).contains("4c67ffd5ed6ddda72e27517ccfc7c222e6af1229a9dfb7fe5825ded1369abedf"),"inventory owner source hash");}
}
