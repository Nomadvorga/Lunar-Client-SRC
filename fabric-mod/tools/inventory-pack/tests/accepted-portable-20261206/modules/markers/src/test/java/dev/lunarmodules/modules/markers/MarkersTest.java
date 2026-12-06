package dev.lunarmodules.modules.markers;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import dev.lunarmodules.modules.markers.Markers.*;
import dev.lunarmodules.modules.markers.MarkerMappings.*;
import dev.lunarmodules.modules.markers.MarkerRenderer.*;
import static dev.lunarmodules.modules.markers.MarkerRenderer.DEFAULT_SKIN;

public final class MarkersTest {
    static int checks;
    static final UUID SELF=UUID.fromString("00000000-0000-0000-0000-000000000001"),OTHER=UUID.fromString("00000000-0000-0000-0000-000000000002");
    static void check(boolean condition,String message){checks++;if(!condition)throw new AssertionError(message);}
    static void eq(double actual,double expected,String message){check(Math.abs(actual-expected)<1e-5,message+": "+actual+" != "+expected);}
    static final class Data implements Tag {
        final Map<String,String> strings=new HashMap<>();final Map<String,Tag> nested=new HashMap<>();
        public boolean bridge$contains(String k,int type){return type==10&&nested.containsKey(k);}public Tag bridge$getCompoundTag(String k){return nested.get(k);}public String bridge$getString(String k){return strings.get(k);}
        public void bridge$putString(String k,String v){strings.put(k,v);}public void bridge$putCompound(String k,Tag v){nested.put(k,v);}
    }
    static final class Item implements MarkerMappings.Item {
        String id,banner;int damage;Tag tag;boolean empty,sign,skull;
        Item(String id){this.id=id;sign=id.endsWith("sign");skull=id.endsWith("head")||id.endsWith("skull");}
        public String bridge$getItemRegistryName(){return id;}public ItemDefinition bridge$getItem(){return new ItemDefinition(){public boolean bridge$isItemSign(){return sign;}public boolean bridge$isItemSkull(){return skull;}};}
        public boolean bridge$isEmpty(){return empty;}public int bridge$getItemDamage(){return damage;}public void bridge$setItemDamage(int value){damage=value;}
        public Optional<String> bridge$getBannerColor(){return Optional.ofNullable(banner);}public void bridge$setBannerColor(String value){banner=value;}
        public Tag bridge$getTagCompound(){return tag;}public void bridge$setTagCompound(Tag value){tag=value;}
    }
    static final class Registry implements MarkerMappings.Registry {
        final List<String> requests=new ArrayList<>();final Set<String> missing=new HashSet<>();int errors;
        public MarkerMappings.Item item(String name){requests.add(name);if(missing.contains(name))return null;return new Item(name);}
        public Tag tag(){return new Data();}public int entityId(String name){return name.equals("Zombie")?54:0;}public void mappingError(Throwable error,String context){errors++;}
    }
    static class Labels implements Markers.Labels {
        public String itemDisplayName(MarkerMappings.Item item){return item.bridge$getItemRegistryName();}public Text entityTranslation(String type){return new Literal(type);}
        public String translate(String key){return key;}public PlayerName playerName(UUID id){return new PlayerName(false,false,null);}public PacketName packetPlayerName(UUID id){return null;}public String legacyContent(String value){return value;}public String nativeContent(NativeText value){throw new UnsupportedOperationException("test has no native component");}
    }
    static final Labels LABELS=new Labels();
    static String plain(Text text){if(text instanceof Literal l)return l.value();if(text instanceof Legacy l)return l.value();if(text instanceof Joined j){StringBuilder s=new StringBuilder();for(Text child:j.children())s.append(plain(child));return s.toString();}if(text instanceof DefaultColor c)return plain(c.child());return "<native>";}
    static class Effects implements Markers.LabelEffects {
        final List<String> events=new ArrayList<>();final List<double[]> sounds=new ArrayList<>();final List<Broadcast> broadcasts=new ArrayList<>();int cooldownId=20;
        public Markers.Labels labels(){return LABELS;}public void sound(String id,double x,double y,double z,float volume,float pitch){events.add("sound:"+id);sounds.add(new double[]{x,y,z,volume,pitch});}
        public void removeChat(int id){events.add("remove:"+id);}public int cooldownChat(String key){events.add("cooldown:"+key);return cooldownId++;}
        public void chat(Text value){events.add("chat:"+plain(value));}public void notification(String title,String value){events.add("notification:"+title);events.add("content:"+value);}
        public boolean websocketPresent(){return true;}public void broadcast(Broadcast request){events.add("broadcast");broadcasts.add(request);}public void openMarkerMenu(){events.add("menu");}
    }
    static Session session(){return new Session(SELF,"self",new Vec3(0,0,0),0,0,0,30,0,true,true,false,null,List.of(new Peer(OTHER,"other",false,true,false,"a",null,null)),Set.of("other"),"a",null,null);}
    static final class Block implements MarkerRaycast.Block {
        String name="minecraft:stone";Vec3 hit=new Vec3(5,.5,.5);boolean air;
        public boolean air(){return air;}public boolean water(){return false;}public boolean foliage(){return false;}public boolean flower(){return false;}public String registryName(){return name;}
        public MarkerRaycast.Clip clip(MarkerRaycast.Cell cell,Vec3 start,Vec3 end){return new MarkerRaycast.Clip(true,hit);}public MarkerMappings.Item stack(MarkerRaycast.Cell cell){return new Item(name);}
    }
    static class World implements MarkerRaycast.World {
        public MarkerRaycast.NativeMath nativeMath(){return MATH;}
        final Block block=new Block();int at=5;boolean loaded=true;List<MarkerRaycast.Entity> entities=List.of();
        public int renderDistance(){return 2;}public float partialTick(){return .25f;}public Vec3 eyePosition(){return new Vec3(.5,.5,.5);}public Vec3 viewVector(){return new Vec3(1,0,0);}
        public boolean chunkLoaded(int x,int z){return loaded;}public List<? extends MarkerRaycast.Entity> entitiesInChunk(int x,int z){return entities;}
        public MarkerRaycast.Block block(MarkerRaycast.Cell p){return p.x()==at&&p.y()==0&&p.z()==0?block:null;}
    }
    /** Finite fixture inputs only; this is a test double, not a recovered native implementation. */
    static final MarkerRaycast.NativeMath MATH=new MarkerRaycast.NativeMath(){public int floor(double value){return (int)Math.floor(value);}public double fraction(double value){return value-Math.floor(value);}public boolean vectorsEqual(Vec3 a,Vec3 b){return a.equals(b);}};
    record TextDraw(Text text,float x,float y,int color,boolean shadow){}
    static final class Painter implements MarkerRenderer.Painter {
        int depth;final List<String> calls=new ArrayList<>();final List<double[]> translations=new ArrayList<>();final List<float[]> scales=new ArrayList<>();final List<TextDraw> texts=new ArrayList<>();final List<List<Vertex>> meshes=new ArrayList<>();final List<String> textures=new ArrayList<>();final List<float[]> skins=new ArrayList<>();boolean failText;
        public void push(){depth++;calls.add("push");}public void pop(){depth--;calls.add("pop");}
        public void translate(double x,double y,double z){translations.add(new double[]{x,y,z});calls.add("translate");}public void scale(float x,float y,float z){scales.add(new float[]{x,y,z});calls.add("scale");}public void rotate(float degree,float x,float y,float z){calls.add("rotate:"+degree);}
        public void state(State state){calls.add(state.name());}public float guiScale(){return 2;}public float width(Text text){return plain(text).length()*4.25f;}
        public float text(Text text,float x,float y,int c,boolean shadow){if(failText)throw new IllegalStateException("fixture");texts.add(new TextDraw(text,x,y,c,shadow));return x+width(text)+.25f;}
        public void mesh(Pipeline type,List<Vertex> vertices){meshes.add(vertices);calls.add(type.name());}
        public double textureZ(){return 7.25;}
        public void texturedQuad(String path,List<TextureVertex> vertices){textures.add(path);var first=vertices.get(0);skins.add(new float[]{first.u(),first.v(),(float)first.z()});}
        public boolean modernItemPath(){return true;}public void item(MarkerMappings.Item value,int x,int y){calls.add("item:"+value.bridge$getItemRegistryName());}
    }
    static final class Assets implements MarkerRenderer.Assets {
        boolean exists;List<SkinInfo> infos=null;boolean hat;
        public boolean exists(String path){return exists;}public List<SkinInfo> playerInfos(){return infos;}public boolean worldPlayerShowsHat(UUID id){return hat;}
    }
    static Marker marker(Type type,C_03265 key,Flag flag,Vec3 pos){return new Marker(SELF,"self",30,1000,pos,new Description(type,key,flag));}
    static C_03265 key(String value,String state){return new C_03265(value,state==null?C_03235.f_09415:C_03235.m_17030(state));}
    static Frame frame(int version,MatrixTransform model,MarkerRenderer.SolidBlock block){return new Frame(new Vec3(0,0,0),new Vec3(0,0,0),1.6f,8,version,320,180,2,new Projection(new Vec3(0,0,0),320,180,model,v->v),block);}
    public static void main(String[] args){
        mappingTests();codecTests();lifecycleTests();geometryTests();rayTests();edgeTests();
        System.out.println("MarkersTest PASS: "+checks+" source-derived assertions");
    }
    static void mappingTests(){
        Registry registry=new Registry();MarkerMappings modern=new MarkerMappings(30,registry);
        check(modern.item(key("minecraft:golden_rail",null),0).orElseThrow().bridge$getItemRegistryName().equals("minecraft:powered_rail"),"legacy static registry map");
        check(modern.item(key("minecraft:hardened_clay",null),0).orElseThrow().bridge$getItemRegistryName().equals("minecraft:terracota"),"source spelling quirk retained");
        check(modern.item(key("door","birch"),0).orElseThrow().bridge$getItemRegistryName().equals("minecraft:birch_door"),"dynamic wood door");
        check(modern.item(key("signs","cherry:hanging"),0).orElseThrow().bridge$getItemRegistryName().equals("minecraft:cherry_hanging_sign"),"hanging sign version15+");
        check(modern.item(key("nether_brick","item"),0).orElseThrow().bridge$getItemRegistryName().equals("minecraft:nether_brick"),"nether brick item branch");
        registry.missing.add("minecraft:cherry_door");check(modern.item(key("door","cherry"),0).orElseThrow().bridge$getItemRegistryName().equals("minecraft:oak_door"),"source fallback lookup");
        MarkerMappings legacy=new MarkerMappings(0,registry);Item black=new Item("minecraft:wool");black.damage=15;
        check(legacy.itemKey(black).orElseThrow().state().value().equals("black"),"inverted legacy dye metadata");
        check(legacy.item(key("wool","red"),30).orElseThrow().bridge$getItemDamage()==14,"red metadata 15-1");
        var log=legacy.item(key("log","dark_oak"),30).orElseThrow();check(log.bridge$getItemRegistryName().equals("minecraft:log2")&&log.bridge$getItemDamage()==1,"log2 index split");
        check(legacy.item(key("banners","red"),30).isEmpty(),"version0 banner unavailable source path");
        Item skull=new Item("minecraft:skull");skull.damage=-1;check(legacy.itemKey(skull).isEmpty()&&registry.errors==1,"dynamic mapping exception stops without guessed fallback");
        var egg=legacy.item(key("spawn_eggs","zombie"),30).orElseThrow();check(egg.bridge$getItemDamage()==54,"original numeric spawn-egg table");
        MarkerMappings v5=new MarkerMappings(5,registry);var tagged=v5.item(key("spawn_eggs","zombie"),30).orElseThrow();check(tagged.bridge$getTagCompound().bridge$getCompoundTag("EntityTag").bridge$getString("id").equals("minecraft:zombie"),"v5 spawn-egg NBT layout");
        check(modern.entity(key("boat","spruce"),0).orElseThrow().typeString().equals("minecraft:spruce_boat"),"entity boat version>23");
        check(v5.entity(key("horse","custom"),0).orElseThrow().typeString().equals("Horse"),"horse exact v5 name");
        check(modern.entity(key("Zombie",null),0).orElseThrow().typeString().equals("Zombie"),"non-namespaced incoming entity bypasses static rename in source");
        for(String color:List.of("white","orange","magenta","light_blue","yellow","lime","pink","gray","silver","cyan","purple","blue","brown","green","red","black")){
            var item=legacy.item(key("carpet",color),30).orElseThrow();check(legacy.itemKey(item).orElseThrow().state().value().equals(color),"all recovered dye indices "+color);
        }
    }
    static void codecTests(){
        Description d=new Description(Type.PLAYER,key(OTHER.toString(),"other:true"),Flag.DANGER);
        String json=MarkerJson.description(d);check(json.equals("{\"type\":\"PLAYER\",\"type_key\":{\"value\":\""+OTHER+"\"},\"flag\":\"DANGER\"}"),"authoritative serializer drops nonempty state");
        check(MarkerJson.parseDescription(json).typeKey().state()==C_03235.f_09415,"missing state singleton");
        Description parsed=MarkerJson.parseDescription("{\"type\":\"PLAYER\",\"type_key\":{\"value\":\""+OTHER+"\",\"state\":\"a:true\"},\"flag\":\"INFO\",\"ignored\":1}");
        Markers module=new Markers(30,new Registry(),()->1000,()->1000);Player player=module.player(marker(parsed.type(),parsed.typeKey(),parsed.flag(),new Vec3(0,0,0)));check(player.wearingHat()&&plain(player.name()).equals("a"),"external state decode supported");
        try{module.player(marker(Type.PLAYER,key(OTHER.toString(),"bad"),Flag.NORMAL,new Vec3(0,0,0)));throw new AssertionError("colon parser repaired");}catch(ArrayIndexOutOfBoundsException expected){check(true,"original malformed player-state failure");}
        Source source=new Source(new LinkedHashSet<>(List.of(Team.APOLLO,Team.NAME_COLOR)),30,-1,"a<&'");Source back=MarkerJson.parseSource(MarkerJson.source(source));check(back.equals(source),"source roundtrip and enum ordering");check(MarkerJson.source(source).contains("\\u003c"),"Gson HTML escaping");
        Marker m=marker(Type.BLOCK,key("minecraft:stone",null),Flag.NORMAL,new Vec3(16777217.25,1.125,-4.5));WireMarker wire=module.wire(m,source);check(wire.x()==(float)16777217.25&&wire.description().size()==1,"protobuf float cast and first-description policy");
    }
    static void lifecycleTests(){
        AtomicLong game=new AtomicLong(1000),wall=new AtomicLong(1000);Markers module=new Markers(30,new Registry(),game::get,wall::get);Effects e=new Effects();World world=new World();Session session=session();
        check(module.settings.enabled&&module.settings.visibleDuration==20&&module.settings.markerColor==-1095835140,"source defaults");check(module.activeTeams().isEmpty(),"lazy team set starts empty");
        module.setSharing(Team.APOLLO,true);check(module.receivers(session).equals(List.of(OTHER)),"Apollo sender detection");
        module.settings.chatNotify=true;module.settings.lunarNotify=true;
        for(int i=0;i<4;i++){world.at=5+i*3;world.block.hit=new Vec3(world.at,.5,.5);check(module.place(Flag.DANGER,session,world,e,k->k),"first four markers allowed");}
        check(e.events.indexOf("sound:entity.experience_orb.pickup")<e.events.indexOf("broadcast"),"sound/notifications before broadcast");check(e.broadcasts.size()==4&&module.cooldownTimes().size()==4,"successful timestamps after publication");eq(e.sounds.get(0)[3],.5,"self volume");eq(e.sounds.get(0)[4],.5,"danger pitch");eq(Math.sqrt(e.sounds.get(0)[0]*e.sounds.get(0)[0]+e.sounds.get(0)[1]*e.sounds.get(0)[1]+e.sounds.get(0)[2]*e.sounds.get(0)[2]),Math.PI,"directional ding radius pi");
        check(!module.place(Flag.NORMAL,session,world,e,k->k),"fifth cooldown");check(!module.place(Flag.NORMAL,session,world,e,k->k)&&e.events.contains("remove:20"),"cooldown replaces previous lunar message");
        game.set(5999);module.tick(e);check(module.cooldownTimes().size()==4,"cooldown strict 4999");game.set(6000);module.tick(e);check(module.cooldownTimes().isEmpty(),"cooldown inclusive5000");
        module.markerKeyPressed();game.set(6200);module.tick(e);check(module.heldSince()==6000,"hold exact200 no menu");game.set(6201);module.tick(e);check(module.heldSince()==-1&&e.events.contains("menu"),"hold >200 menu");
        module.clearKeyPressed();check(module.markers().isEmpty()&&module.cooldownTimes().isEmpty(),"clear markers list");
        world.at=5;world.block.hit=new Vec3(5,.5,.5);module.place(Flag.NORMAL,session,world,e,k->k);game.set(26200);module.tick(e);check(module.markers().size()==1,"duration19999");game.set(26201);module.tick(e);check(module.markers().isEmpty(),"duration20000 expires");
        Source remote=new Source(Set.of(Team.APOLLO),30,0,null);WireMarker packet=new WireMarker(MarkerJson.source(remote),List.of(MarkerJson.description(new Description(Type.ENTITY,key("minecraft:zombie",null),Flag.INFO))),1024,0,0);
        check(module.receive(OTHER,packet,session,e,k->k),"receive exact1024 distance");check(!module.receive(OTHER,new WireMarker(packet.source(),packet.description(),1024.25f,0,0),session,e,k->k),"receive float distance >1024 rejects");
        check(!module.accepts(new Source(Set.of(Team.APOLLO),30,1,null),OTHER,session),"dimension gate");module.setSharing(Team.APOLLO,false);module.setSharing(Team.LUNAR_FRIENDS,true);check(module.accepts(remote,OTHER,session),"receiver uses source teams, not local team intersection");
        module.setTeamMembers(false);check(!module.activeTeams().contains(Team.APOLLO)&&module.activeTeams().contains(Team.LUNAR_FRIENDS),"team parent only gates three children");
        module.onWorldChange();check(module.markers().isEmpty(),"world clears markers");check(!module.addingChat(),"chat recursion flag reset after successful delivery");
    }
    static void geometryTests(){
        AtomicLong wall=new AtomicLong(1000);Markers module=new Markers(30,new Registry(),()->1000,wall::get);module.settings.animateMarker=false;
        module.settings.showOwner=Visibility.NEVER;module.settings.showDescription=Visibility.NEVER;module.settings.showCoordinates=Visibility.ALWAYS;module.settings.background=true;
        Marker m=marker(Type.ENTITY,key("minecraft:zombie",null),Flag.NORMAL,new Vec3(-1.29,2.39,-.09));MarkerRenderer renderer=m.renderer(module);int[] reads={0};Frame frame=frame(30,v->new V4(0,0,0,1),(x,y,z)->{reads[0]++;check(x==-2&&y==2&&z==-1,"cached block floor/y+.5");return false;});
        renderer.update(frame);renderer.update(frame);check(reads[0]==1&&renderer.visible(),"solidity cached per marker");eq(renderer.screen().x(),160,"projection center x");
        Painter p=new Painter();renderer.render(p,frame,LABELS,new Assets());eq(p.translations.get(0)[0],160,"screen snapped by scaleFactor");eq(p.translations.get(0)[1],90,"screen snapped y");eq(p.scales.get(0)[0],.5,"inverse native guiScale");eq(p.scales.get(1)[0],1.05f-renderer.distance()/325f,"source scale order /factor*2");
        TextDraw coords=p.texts.stream().filter(t->plain(t.text).startsWith("(")).findFirst().orElseThrow();check(plain(coords.text).equals("(-1.2, 2.3, 0.0)"),"coordinates truncate toward zero");check((coords.color>>>24)==186,"unhovered label alpha186");eq(coords.x,-plain(coords.text).length()*4.25/2+.5,"native centered half-width plus .5");check(p.depth==0,"outer painter matrices restored");
        var background=p.meshes.get(1);eq(background.get(0).y(),-1,"label background top -1");eq(background.get(1).y(),8,"label background bottom8");
        m.age=1000;renderer.render(new Painter(),frame,LABELS,new Assets());check(!renderer.hovered(),"hover requires age>1000");m.age=1001;renderer.render(new Painter(),frame,LABELS,new Assets());check(renderer.hovered(),"center hover open square");
        Frame boundary=frame(30,v->new V4(.015625f,0,0,1),(x,y,z)->false);renderer.update(boundary);renderer.render(new Painter(),boundary,LABELS,new Assets());check(!renderer.hovered(),"strict hover boundary center+2.5");
        Frame negative=frame(30,v->new V4(-2,0,0,1),(x,y,z)->false);renderer.update(negative);check(renderer.visible()&&renderer.screen().x()<0,"negative screen coordinates not clamped");
        Frame behind=frame(30,v->new V4(0,0,0,0),(x,y,z)->false);renderer.update(behind);check(!renderer.visible(),"w<=0 projection rejected");
        Painter danger=new Painter();MarkerRenderer.geometry(module.settings,Flag.DANGER,danger,3,0);List<Vertex> triangle=danger.meshes.get(0);eq(triangle.get(0).x(),-4.5,"danger radius1.5");eq(triangle.get(2).y(),4.5-Math.sqrt(3)*4.5,"danger exact sqrt3 vertex");check(danger.depth==0,"geometry nested matrices");
        check(MarkerRenderer.alpha(0x40000000,.5f)==0x9f000000,"alpha float interpolation truncation");
        MarkerRenderer.Birth birth=new MarkerRenderer.Birth(wall::get);birth.tick();eq(birth.scale,0,"birth no scale first125ms");wall.set(1125);birth.tick();eq(birth.scale,0,"birth scale timer starts at125");wall.set(1250);birth.tick();eq(birth.scale,.5,"birth scale ease midpoint");wall.set(1500);birth.tick();check(!birth.main.running(),"birth ends500ms");
        module.settings.showCoordinates=Visibility.NEVER;module.settings.showOwner=Visibility.ALWAYS;module.settings.showDescription=Visibility.ALWAYS;module.settings.compactMode=true;
        Frame iconFrame=frame(30,v->new V4(0,0,0,1),(x,y,z)->false);
        Marker item=marker(Type.ITEM,key("minecraft:stone",null),Flag.INFO,new Vec3(0,0,1));var ir=item.renderer(module);ir.update(iconFrame);Painter ip=new Painter();ir.render(ip,iconFrame,LABELS,new Assets());check(ip.calls.contains("item:minecraft:stone")&&ip.calls.contains("MODERN_ITEM_01418"),"compact native item path with actual transforms");check(ip.textures.contains(DEFAULT_SKIN),"default native head path");
        module.settings.compactMode=false;module.settings.ownerDisplay=OwnerDisplay.NAME;module.settings.descriptionDisplay=DescriptionDisplay.TEXT;Painter expanded=new Painter();ir.render(expanded,iconFrame,LABELS,new Assets());check(expanded.texts.stream().anyMatch(t->plain(t.text).equals("self's Marker")),"expanded owner suffix");check(expanded.texts.stream().anyMatch(t->plain(t.text).equals("minecraft:stone")),"expanded resolved description");
        Marker unknown=marker(Type.ENTITY,null,Flag.NORMAL,new Vec3(0,0,1));Assets absent=new Assets();check(unknown.renderer(module).entityIcon(LABELS,absent).isEmpty(),"unknown entity no invented mob icon");
    }
    static void rayTests(){
        eq(MarkerRaycast.maximumDistance(8),208,"floor(renderDistance16sqrt3/16)*16");
        List<MarkerRaycast.Cell> visited=new ArrayList<>();MarkerRaycast.traverse(new Vec3(.5,.5,.5),new Vec3(2.5,2.5,2.5),1,p->{visited.add(p);return null;},MATH);check(visited.get(1).equals(new MarkerRaycast.Cell(0,0,1)),"DDA equal-time Z first");
        eq(MarkerRaycast.intersection(new Vec3(0,.5,.5),new Vec3(1,0,0),new MarkerRaycast.Box(2,0,0,3,1,1)),2,"source ray-box slab");
        var expanded=MarkerRaycast.expand(new MarkerRaycast.Box(1,1,1,1,1,1),.2f,true);eq(expanded.minX(),.5,"zero box repair .5");
        World world=new World();Registry registry=new Registry();MarkerMappings mappings=new MarkerMappings(30,registry);check(MarkerRaycast.select(world,30,mappings).orElseThrow().type()==Type.BLOCK,"actual block DDA selection");
        world.block.name="minecraft:snow";check(!MarkerRaycast.blockAllowed(world.block,30)&&MarkerRaycast.blockAllowed(world.block,5),"exact source snow version predicate");world.block.name="minecraft:snow_layer";check(!MarkerRaycast.blockAllowed(world.block,5)&&MarkerRaycast.blockAllowed(world.block,30),"old snow_layer predicate");
        world.block.name="minecraft:light";check(!MarkerRaycast.blockAllowed(world.block,30),"light excluded");
        try{MarkerRaycast.select(null,30,mappings);throw new AssertionError("missing native world accepted");}catch(NullPointerException expected){check(expected.getMessage().contains("native"),"world boundary explicit");}
    }
    static final class Candidate implements MarkerRaycast.Entity {
        boolean alive=true,collidable=true,invisible,player,npc,minecart,item,visibleName=true;
        Vec3 eye=new Vec3(3,.5,.5),base=new Vec3(2,0,0);
        public String bridge$getEntityString(){return "minecraft:zombie";}public boolean bridge$isBoat(){return false;}public Optional<String> bridge$getBoatType(){return Optional.empty();}public String bridge$getCustomName(){return null;}
        public boolean renderView(){return false;}public boolean alive(){return alive;}public boolean invisible(){return invisible;}public boolean invisibleToPlayer(){return false;}
        public boolean player(){return player;}public boolean npc(){return npc;}public boolean itemEntity(){return item;}public boolean collidable(){return collidable;}public boolean minecart(){return minecart;}
        public Vec3 eyePosition(){return eye;}public Vec3 position(){return base;}public MarkerRaycast.Box boundingBox(float tick){eq(tick,.25,"entity interpolation partialTick");return new MarkerRaycast.Box(2,0,0,4,1,1);}
        public MarkerMappings.Item pickResult(){return new Item("minecraft:minecart");}public MarkerMappings.Item itemStack(){return new Item("minecraft:stone");}public UUID uuid(){return OTHER;}
        public boolean canSeeName(){return visibleName;}public String displayNameLegacy(){return "\u00a7cother";}public boolean showHat(){return true;}
    }
    static void edgeTests(){
        Registry registry=new Registry();AtomicLong clock=new AtomicLong(1000);Markers module=new Markers(30,registry,clock::get,clock::get);Effects effects=new Effects();Session s=session();World world=new World();
        check(Markers.wheelFlags().size()==4&&Markers.wheelFlags().get(2).equals(Map.of("id","INFO","icon","markers/info.png","name","Info")),"wheel flag payload enum order/path/name");
        check(OwnerDisplay.HEAD.id().equals("head")&&Visibility.HOVER.id().equals("hover"),"persisted enum ids");
        check(module.settings.backgroundColorHidden()&&!module.settings.ownerSuffixHidden(),"settings UI predicates");module.settings.compactMode=true;check(module.settings.ownerSuffixHidden()&&module.settings.displayModesHidden(),"compact UI callbacks");
        MarkerWheel wheel=new MarkerWheel();Object key=new Object(),otherKey=new Object();int[] closes={0};MarkerWheel.Screen screen=()->closes[0]++;
        wheel.input(key,key,true,0,screen);check(closes[0]==1,"wheel release closes native screen");check(wheel.mark(Flag.INFO,false,key,module,s,world,effects,k->k,screen),"wheel matching release invokes actual placement");
        wheel.input(key,key,true,0,screen);wheel.input(otherKey,key,true,1,screen);check(!wheel.mark(Flag.NORMAL,false,key,module,s,world,effects,k->k,screen),"every wheel input clears previous release token");
        check(wheel.mark(Flag.INTEREST,true,otherKey,module,s,world,effects,k->k,screen),"forced wheel click places after close");check(!wheel.mark(null,true,key,module,s,world,effects,k->k,screen),"null wheel flag ignored");
        check(module.markers().size()==1,"near duplicate same owner pruned before publication");
        module.settings.lunarNotify=true;module.settings.ownerSuffix="\u00a7cnot-in-message";effects.events.clear();module.place(Flag.DANGER,s,world,effects,k->"\u00a7a"+k);
        check(effects.events.stream().filter(e->e.startsWith("content:")).noneMatch(e->e.contains("\u00a7")),"Lunar notification strips formatting after component flatten");
        Markers capped=new Markers(30,registry,clock::get,clock::get);capped.setSharing(Team.APOLLO,true);String source=MarkerJson.source(new Source(Set.of(Team.APOLLO),30,0,null));String description=MarkerJson.description(new Description(Type.BLOCK,key("minecraft:stone",null),Flag.NORMAL));
        for(int i=0;i<12;i++)check(capped.receive(OTHER,new WireMarker(source,List.of(description),i*3,0,0),s,effects,k->k),"cap fixture receive "+i);
        capped.markers().get(5).renderer(capped);capped.receive(OTHER,new WireMarker(source,List.of(description),36,0,0),s,effects,k->k);
        check(capped.markers().size()==12&&capped.markers().get(0).pos.x()==0&&capped.markers().stream().noneMatch(m->m.pos.x()==15),"cap prefers initialized invisible renderer before oldest");
        capped.receive(OTHER,new WireMarker(source,List.of(description),39,0,0),s,effects,k->k);eq(capped.markers().get(0).pos.x(),3,"cap falls back remove index0");
        int[] clockCalls={0};Markers sampled=new Markers(30,registry,()->1000+clockCalls[0]++,()->1000);sampled.tick(effects);check(clockCalls[0]==2,"tick separately samples manager game clock");
        Marker absent=marker(Type.PLAYER,key(OTHER.toString(),null),Flag.NORMAL,new Vec3(0,0,1));
        for(int i=0;i<2;i++)try{module.label(absent,LABELS);throw new AssertionError("Optional.of(null) failure hidden");}catch(NullPointerException expected){check(expected.getMessage().contains("Optional.of"),"missing player fallback source failure remains uncached");}
        Labels hidden=new Labels(){public PlayerName playerName(UUID id){return new PlayerName(true,false,new Literal("hidden"));}};
        check(plain(module.label(absent,hidden)).equals("unknownPlayer"),"hidden world player forbids stored/packet fallback");
        Labels emptyEntity=new Labels(){public Text entityTranslation(String id){return Markers.EMPTY;}};
        check(plain(module.label(marker(Type.ENTITY,key("minecraft:zombie",null),Flag.NORMAL,new Vec3(0,0,1)),emptyEntity)).equals("unknownEntity"),"native empty component identity uses unknown label");
        check(plain(module.label(marker(null,null,Flag.NORMAL,new Vec3(0,0,1)),LABELS)).equals("Unknown"),"unknown enum source fallback");
        module.settings.compactMode=false;module.settings.showOwner=Visibility.NEVER;module.settings.showDescription=Visibility.ALWAYS;module.settings.animateMarker=false;
        Marker mob=marker(Type.ENTITY,key("entityhorse",null),Flag.NORMAL,new Vec3(0,0,1));Assets assets=new Assets();assets.exists=true;
        Frame f=frame(30,v->new V4(0,0,0,1),(x,y,z)->false);mob.renderer(module).update(f);Painter mp=new Painter();mob.renderer(module).render(mp,f,LABELS,assets);
        check(mp.textures.equals(List.of("lunar:mobs/horse.png"))&&mp.skins.get(0)[2]==7.25f,"mob alias and captured global texture z");
        module.settings.showOwner=Visibility.ALWAYS;module.settings.showDescription=Visibility.NEVER;assets.infos=List.of(new SkinInfo(SELF,true,"runtime:skin",null));assets.hat=true;Painter head=new Painter();mob.renderer(module).render(head,f,LABELS,assets);
        check(head.textures.equals(List.of("runtime:skin","runtime:skin")),"native profile skin plus world hat overlay");eq(head.skins.get(1)[0],40f/64f,"hat UV x40/64");eq(head.skins.get(1)[2],0,"head has explicit z0 independent of global textureZ");
        float[] projectedY={0};Frame old=frame(5,v->{projectedY[0]=v.y();return new V4(0,0,0,1);},(x,y,z)->false);mob.renderer(module).update(old);eq(projectedY[0],1.6f,"version<=5 projection adds native render-view eye height");
        mob.renderer(module).update(frame(6,v->{projectedY[0]=v.y();return new V4(0,0,0,1);},(x,y,z)->false));eq(projectedY[0],0,"version6 projection omits eye height");
        AtomicLong wall=new AtomicLong(0);MarkerRenderer.Timer timer=new MarkerRenderer.Timer(250,true,wall::get);timer.start();check(!timer.started()&&timer.value()==0,"started-at-zero sentinel");wall.set(1000);timer.start();wall.set(1125);eq(timer.value(),.5,"quadratic ease at125/250");timer.reversed=true;wall.set(1250);eq(timer.value(),0,"reversed ended timer");wall.set(900);eq(timer.value(),.68,"backwards wall clock runs reversed quadratic at1.4 without clamping");timer.reversed=false;eq(timer.value(),.32,"backwards wall clock runs quadratic at-.4 without clamping");
        Candidate entity=new Candidate();world.entities=List.of(entity);var selection=MarkerRaycast.select(world,30,module.mappings).orElseThrow();check(selection.type()==Type.ENTITY,"entity nearest eye-position branch");
        entity.eye=new Vec3(10,.5,.5);check(MarkerRaycast.select(world,30,module.mappings).orElseThrow().type()==Type.BLOCK,"final choice compares entity eye rather than AABB hit distance");
        entity.eye=new Vec3(3,.5,.5);entity.minecart=true;selection=MarkerRaycast.select(world,30,module.mappings).orElseThrow();check(selection.type()==Type.ITEM&&selection.position().equals(entity.base),"minecart base position and pick item");entity.minecart=false;entity.player=true;entity.visibleName=false;
        check(MarkerRaycast.select(world,30,module.mappings).orElseThrow().key().state().isEmpty(),"player invisible name omits serialized state");entity.visibleName=true;check(MarkerRaycast.select(world,30,module.mappings).orElseThrow().key().state().value().equals("\u00a7cother:true"),"player visible name native serialized state");
        entity.npc=true;check(!MarkerRaycast.entityAllowed(entity),"NPC player predicate");entity.player=false;entity.npc=false;entity.collidable=false;entity.item=true;check(MarkerRaycast.entityAllowed(entity),"noncollidable dropped item admitted");entity.invisible=true;check(!MarkerRaycast.entityAllowed(entity),"invisible item rejected");
        try{MarkerRaycast.traverse(new Vec3(0,0,0),new Vec3(1,0,0),1,p->null,null);throw new AssertionError("native math missing");}catch(NullPointerException expected){check(expected.getMessage().contains("native math"),"native floor/frac missing service failure");}
    }
}
