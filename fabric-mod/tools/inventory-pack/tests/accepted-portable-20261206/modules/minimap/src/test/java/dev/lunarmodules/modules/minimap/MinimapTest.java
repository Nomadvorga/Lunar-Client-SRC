package dev.lunarmodules.modules.minimap;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import static dev.lunarmodules.modules.minimap.MapDrawing.*;

/** Source-derived numeric and command fixtures. All native services are recording doubles. */
public final class MinimapTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(double expected,double actual,String message){check(Math.abs(expected-actual)<1e-5,message+": "+actual+" != "+expected);}
    private record Block(int color,boolean fluid,boolean water,boolean excludedFromMinimap,boolean air) implements MapSampler.Block {
        public int mapColor(MapSampler.Chunk chunk,int x,int y,int z){return color;}
    }
    private static final Block AIR=new Block(0,false,false,false,true),STONE=new Block(0x996633,false,false,false,false),
            WATER=new Block(0x0000ff,true,true,false,false),LAVA=new Block(0xff6600,true,false,false,false);
    @FunctionalInterface private interface Blocks{MapSampler.Block at(int x,int y,int z);}
    private static final class World implements MapSampler.World {
        int min,max=8,dimension,height=2;boolean loaded=true,allLoaded;Blocks blocks=(x,y,z)->y<=2?STONE:AIR;
        final List<String> reads=new ArrayList<>();final Map<Long,Chunk> chunks=new HashMap<>();
        final Set<Long> additionallyLoaded=new HashSet<>();
        public int minBuildHeight(){return min;}public int maxBuildHeight(){return max;}public int dimension(){return dimension;}
        public Chunk chunk(int x,int z){reads.add(x+","+z);return chunks.computeIfAbsent(MapSampler.pack(x,z),k->new Chunk(this,x,z));}
    }
    private static final class Chunk implements MapSampler.Chunk {
        final World world;final int x,z;Chunk(World world,int x,int z){this.world=world;this.x=x;this.z=z;}
        public int x(){return x;}public int z(){return z;}public boolean loaded(){return world.loaded&&(world.allLoaded||x==0&&z==0||world.additionallyLoaded.contains(MapSampler.pack(x,z)));}public World world(){return world;}
        public int heightmapHeight(int x,int z){return world.height;}
        public MapSampler.Block block(int x,int y,int z){return world.blocks.at(x,y,z);}
    }
    private static final class Worker implements MapEngine.Worker {
        final Queue<Runnable> tasks=new ArrayDeque<>();public void submit(Runnable task){tasks.add(task);}
        void drain(){int n=0;while(!tasks.isEmpty()){if(++n>2000)throw new AssertionError("worker did not settle");tasks.remove().run();}}
    }
    /** Test double only; this does not stand in for Guava in production. */
    private static final class Cache implements MapEngine.TileCache {
        final Map<Long,MapSampler.Tile> data=new HashMap<>();long gets,puts,clears;
        public MapSampler.Tile getIfPresent(long key){gets++;return data.get(key);}public void put(long key,MapSampler.Tile tile){puts++;data.put(key,tile);}
        public void invalidateAll(){clears++;data.clear();}public long size(){return data.size();}
    }
    private record Upload(int x,int y,int width,int height,int[] data){}
    private static final class Textures implements MapEngine.Textures {
        final List<String> events=new ArrayList<>();final List<Upload> uploads=new ArrayList<>();int maximum=4096;
        public void release(String name){events.add("release:"+name);}public void allocate(String name,boolean blur,boolean mip,int w,int h,String format,boolean flag){events.add("allocate:"+w+","+h+","+blur+","+mip+","+format+","+flag);}
        public void delete(String name){events.add("delete:"+name);}public void bindMainRenderTarget(boolean flag){events.add("bind:"+flag);}
        public int maximumTextureSize(){return maximum;}public void upload(String name,int x,int y,int w,int h,int[] data){uploads.add(new Upload(x,y,w,h,data.clone()));events.add("upload:"+x+","+y);}
    }
    private static final class Targets implements MapMask.Targets {
        final List<String> events;Targets(List<String> events){this.events=events;}
        public void create(int w,int h,boolean depth){events.add("create:"+w+","+h+","+depth);}public void delete(){events.add("target-delete");}
        public void registerAlias(String name){events.add("alias:"+name);}public void aliasColorTexture(String name,boolean flag){events.add("color:"+flag);}
        public void override(boolean mask,boolean a,boolean b){events.add("override:"+mask+","+a+","+b);}
    }
    private record Text(String value,float x,float y,int color,boolean shadow){}
    private static final class Canvas implements MapDrawing.Canvas {
        final List<String> events;final List<Mesh> meshes=new ArrayList<>();final List<Text> texts=new ArrayList<>();final List<double[]> translations=new ArrayList<>();
        final List<float[]> rotations=new ArrayList<>(),scales=new ArrayList<>();final List<double[]> lines=new ArrayList<>();int depth;boolean buffered=true,failMesh;
        Canvas(){this(new ArrayList<>());}Canvas(List<String> events){this.events=events;}
        public void push(){depth++;events.add("push");}public void pop(){depth--;events.add("pop");}
        public void translate(double x,double y,double z){translations.add(new double[]{x,y,z});events.add("translate:"+x+","+y+","+z);}
        public void scale(float x,float y,float z){scales.add(new float[]{x,y,z});events.add("scale:"+x+","+y+","+z);}
        public void rotate(float a,float x,float y,float z){rotations.add(new float[]{a,x,y,z});events.add("rotate:"+a);}
        public void state(State s){events.add(s.name());}public void mesh(Mesh mesh){if(failMesh)throw new IllegalStateException("mesh fixture failure");meshes.add(mesh);events.add("mesh:"+mesh.pipeline());}
        public void lines(float w,int color,double[] endpoints){lines.add(endpoints.clone());events.add("lines:"+w+","+color);}
        public float textWidth(String text){return text.length()*4.25f;}public int fontHeight(){return 9;}public String unformatted(String text){return text.replaceAll("§.","");}
        public float text(String text,float x,float y,int color,boolean shadow){texts.add(new Text(text,x,y,color,shadow));return (float)Math.floor(x)+textWidth(text)+(shadow?1:0);}
        public float componentWidth(String text,Integer color){return textWidth(text);}public float component(String text,Integer color,float x,float y,int argb,boolean shadow,boolean flag){return text(text,x,y,argb,shadow);}
        public boolean buffered(){return buffered;}public void flushBatches(){events.add("flush");}public boolean circleEndBatchRequired(){return true;}public void endBatch(Pipeline pipeline){events.add("end:"+pipeline);}
    }
    private static final class Fixture {
        final World world=new World();final Worker worker=new Worker();final Textures textures=new Textures();final Cache cache=new Cache();
        final List<Throwable> failures=new ArrayList<>();final List<String> targetEvents=new ArrayList<>();boolean paused;long requestedMax,requestedExpiry;TimeUnit requestedUnit;
        final MapEngine engine=new MapEngine(textures,worker,()->world,()->paused,()->8,(max,expiry,unit)->{
            requestedMax=max;requestedExpiry=expiry;requestedUnit=unit;return cache;},failures::add);
        final MapMask mask=new MapMask(new Targets(targetEvents));
        final Minimap owner=new Minimap(engine,mask,(key,args)->key+Arrays.toString(args),failures::add);
        Minimap.Frame frame(){Minimap.Frame f=new Minimap.Frame();f.view=new MapEngine.ViewEntity(0,0,0,4,0,90);f.player=f.view;f.playerSkin="fixture:skin";f.mcVersion=33;return f;}
    }
    private static final MapMask.Resolution RESOLUTION=new MapMask.Resolution(800,600,400,300,1);
    private static void defaultsAndTransport(){
        Fixture f=new Fixture();Minimap m=f.owner;Minimap.Settings o=m.settings();
        check(!m.enabled()&&o.mapWidth==8&&o.mapHeight==8&&o.mapZoom==1&&o.mapShape==Minimap.Shape.SQUARE,"map defaults");
        check(o.rotateWithPlayer&&o.border&&o.compass&&o.showCoordinates&&o.showDistantWaypoints&&!o.showBiome&&!o.showClock,"boolean defaults");
        check(o.playerMarkerType==Minimap.PlayerMarker.TRIANGLE&&o.playerMarkerSize==5&&o.entityMarkerType==Minimap.EntityMarker.HEAD,"marker defaults");
        check(o.borderColor==-1627389952&&o.playerMarkerColor==-16776961&&o.compassColor==-1,"color defaults");
        check(m.hud().anchor==Anchor.TOP_RIGHT&&m.hud().x==0&&m.hud().y==0&&m.width()==0&&m.height()==0,"HUD initial geometry");
        check(f.requestedMax==8192&&f.requestedExpiry==5&&f.requestedUnit==TimeUnit.MINUTES,"exact external CacheBuilder wrapper policy");
        o.setMapWidth(0);o.setMapHeight(100);o.setMapZoom(9);o.setBorderThickness(-1);o.setPlayerMarkerSize(99);o.setEntityMarkerSize(0);o.setEntityMarkerOpacity(2);
        check(o.mapWidth==1&&o.mapHeight==16&&o.mapZoom==2&&o.borderThickness==1&&o.playerMarkerSize==10&&o.entityMarkerSize==1&&o.entityMarkerOpacity==1,"option bounds");
        Map<String,Object> saved=m.save();Fixture copy=new Fixture();copy.owner.load(saved);check(saved.equals(copy.owner.save()),"settings transport round trip");
        m.resetSettings();check(m.settings().mapWidth==8&&m.hud().anchor==Anchor.TOP_RIGHT,"reset restores constructor options");
        check(!m.fullViewKey(()->{throw new AssertionError("disabled key");}),"disabled full-view key");
        m.setEnabled(true);int[] calls={0};m.fullViewKey(()->calls[0]++);check(calls[0]==1,"enabled key callback");
        m.tickTime(0);check(m.worldTime().equals("worldTime[0, 06:00 AM]"),"clock day zero");m.tickTime(6000);check(m.worldTime().endsWith("12:00 PM]"),"clock noon");
        m.settings().militaryTime=true;m.tickTime(18000);check(m.worldTime().endsWith("00:00]"),"military clock");
        m.tickTime(24000+999);check(m.worldTime().equals("worldTime[1, 06:59]"),"day and minute integer operands");
        m.setEnabled(false);check(f.textures.events.get(f.textures.events.size()-1).equals("delete:"+MapEngine.TEXTURE),"disable deletes texture");
    }
    private static void samplerAndColors(){
        check(MapSampler.unpackX(MapSampler.pack(-123,456))==-123&&MapSampler.unpackZ(MapSampler.pack(-123,456))==456,"signed coordinate pack");
        check(MapSampler.region(-1,-33)==MapSampler.pack(-1,-2),"arithmetic region shifts");
        check(MapSampler.shade(0x996633,220,6)==0xff84582c&&MapSampler.shade(0x996633,220,5)==0xff2c5884,"220 shade and numeric channel gate");
        check(MapSampler.shade(0x996633,255,8)==0xff996633&&MapSampler.shade(0x996633,180,8)==0xff6c4824,"hill shade operands");
        check(MapSampler.mix(0x0000ff,0xffffff,.5f)==0xff7f7fff,"fluid blend truncation");
        World w=new World();w.height=4;w.blocks=(x,y,z)->y==4?AIR:y==3?WATER:STONE;Chunk chunk=w.chunk(0,0);
        MapSampler.Column column=MapSampler.sample(chunk,false,17,-1);check(column.floorHeight()==2&&column.fluidDepth()==1&&column.fluid()==WATER,"floor search masks coordinates and retains first fluid");
        w.height=0;w.blocks=(x,y,z)->AIR;check(MapSampler.sample(chunk,false,0,0).floorHeight()==-2,"post-decrement floor search reads below minimum");
        check(MapSampler.sample(null,false,0,0).floorHeight()==0,"null neighboring chunk");
        w.blocks=(x,y,z)->y==8||y==7?STONE:y==6||y==5?AIR:STONE;check(MapSampler.netherSurface(chunk,0,0)==4,"nether roof then air then floor");
        w.blocks=(x,y,z)->AIR;check(MapSampler.netherSurface(chunk,0,0)==0,"nether all air fallback");
        w.height=2;w.blocks=(x,y,z)->new Block(0xffffff,false,false,false,false);MapSampler.Tile tile=new MapSampler.Tile();
        tile.build(key->null,w,chunk,0,false,8);check(tile.built()&&tile.colors().length==256&&tile.colors()[0]==0xffdcdcdc,"tile size, row-zero no cached north shade");
        w.height=31;w.max=31;w.blocks=(x,y,z)->y>1?WATER:new Block(0xffffff,false,false,false,false);
        tile.build(key->null,w,chunk,0,false,8);check(tile.colors()[0]==0xff16169f,"depth30 brightness and blend");
        w.blocks=(x,y,z)->y>1?LAVA:STONE;tile.build(key->null,w,chunk,0,false,8);check(tile.colors()[0]==0xff993d00,"non-water fluid replaces floor");
        tile.invalidate();check(!tile.built(),"tile invalidation");tile.build(key->null,w,null,0,false,8);check(!tile.built(),"null chunk leaves tile unbuilt");
    }
    private static void codec() throws Exception {
        long region=MapSampler.pack(-2,3),key=MapSampler.pack(-63,98);int[] colors=new int[256];for(int i=0;i<256;i++)colors[i]=0xff000000|i;
        MapSampler.Tile tile=MapSampler.Tile.restored(colors);Map<Long,MapSampler.Tile> cache=Map.of(key,tile);List<Long> removals=new ArrayList<>();
        RegionStorageTest.Memory storage=new RegionStorageTest.Memory();String path=RegionCodec.dimensionPath(-1,region);
        RegionCodec.write(storage,-1,region,cache::get,removals::add);byte[] bytes=storage.files.get(path);
        check(removals.size()==1024&&removals.get(0)==MapSampler.pack(-64,96),"region x-major scan and original chunk-key removals");
        try(DataInputStream in=new DataInputStream(new ByteArrayInputStream(bytes))){check(in.readInt()==1&&in.readByte()==1&&in.readByte()==2,"big-endian count and local signed byte headers");check(in.readInt()==bytes.length-10,"compressed length field");}
        Map<Long,MapSampler.Tile> decoded=RegionCodec.read(storage,-1,region);check(decoded.get(key).built()&&Arrays.equals(colors,decoded.get(key).colors()),"zlib256 integer round trip across negative region");
        RegionCodec.write(storage,-1,region,k->null,k->{});check(Arrays.equals(new byte[4],storage.files.get(path)),"empty region contains zero count");
        storage.files.put(path,new byte[0]);check(RegionCodec.read(storage,-1,region).isEmpty(),"zero-length legacy file");
        byte[] bad=Arrays.copyOf(bytes,bytes.length+1);bad[3]=2;Map<Long,MapSampler.Tile> partial=new LinkedHashMap<>();
        storage.files.put(path,bad);try{RegionCodec.readInto(storage,-1,region,partial::put);throw new AssertionError("truncated second record accepted");}catch(IOException expected){check(partial.containsKey(key),"first decoded record survives later corruption");}
        storage.files.remove(path);storage.files.put(region+".dat",bytes);storage.reads.clear();
        check(RegionCodec.read(storage,-1,region).containsKey(key),"legacy region fallback");
        check(storage.reads.equals(List.of("-1/"+region+".dat",region+".dat")),"dimension path before legacy root");
    }
    private static void workerTextureAndEvents(){
        Fixture f=new Fixture();MapEngine e=f.engine;e.resize(4,4);check(e.stats().textureWidth()==48&&e.visibleChunks().size()==9,"radius4 texture and visible square");
        f.worker.drain();check(f.failures.isEmpty()&&e.get(0).built(),"worker computes only loaded terrain");e.flush();
        check(f.textures.uploads.stream().anyMatch(u->u.x()==16&&u.y()==16&&u.width()==16&&u.height()==16&&u.data().length==256),"16x16 texture upload at source origin");
        check(f.textures.events.indexOf("bind:false")<f.textures.events.indexOf("upload:16,16"),"full map binds main target before upload");
        e.interpolate(new MapEngine.ViewEntity(1,3,5,6,7,0),.25f);eq(2,e.offsetX(),"partial x interpolation");eq(4,e.offsetZ(),"partial z interpolation");
        f.paused=true;e.interpolate(new MapEngine.ViewEntity(1,3,5,6,7,0),.25f);eq(5,e.offsetX(),"pause uses current entity position");
        int uploads=f.textures.uploads.size();e.resize(8,8);e.flush();check(e.stats().radiusX()==4&&uploads==f.textures.uploads.size(),"pause blocks resize and upload");f.paused=false;
        e.changed(f.world.chunk(0,0));check(!e.get(0).built(),"chunk event invalidates synchronously");f.worker.drain();e.flush();check(e.get(0).built(),"single chunk rebuild");
        e.move(64,32,false);check(e.stats().centerX()==64&&e.stats().centerZ()==32,"movement aligns center");
        check(f.world.reads.contains("-4,-2"),"outgoing chunks use recovered relative chunk lookup");f.worker.drain();e.flush();check(e.stats().displayedX()==64,"empty full map advances displayed center");
        e.interpolate(new MapEngine.ViewEntity(64,32,64,3,32,0),1);check(e.project(104,32,(x,z)->eq(40,x,"project relative coordinate")),"projection includes extent boundary");
        check(!e.project(104.001,32,(x,z)->{throw new AssertionError("outside projected");}),"projection rejects outside boundary");
        long clears=f.cache.clears;e.reset();check(f.cache.clears==clears+1&&e.visibleChunks().isEmpty()&&e.stats().allocated(),"reset retains allocation and clears cache");
        f.worker.drain();e.clear();check(!e.stats().allocated()&&f.textures.events.contains("delete:"+MapEngine.TEXTURE),"clear deletes allocation");
        Fixture tooSmall=new Fixture();tooSmall.engine.resize(4,4);tooSmall.worker.drain();tooSmall.textures.maximum=15;
        try{tooSmall.engine.flush();throw new AssertionError("maximum texture gate absent");}catch(IllegalStateException expected){checks++;}
        Fixture failures=new Fixture();failures.world.blocks=(x,y,z)->{throw new IllegalArgumentException("world fixture failure");};failures.engine.resize(4,4);failures.worker.drain();check(!failures.failures.isEmpty(),"worker routes source compute failure to diagnostics");
        try{new MapEngine(f.textures,f.worker,()->f.world,()->false,()->8,null,t->{});throw new AssertionError("missing cache accepted");}catch(NullPointerException expected){checks++;}
        try{new MapMask(null);throw new AssertionError("missing framebuffer accepted");}catch(NullPointerException expected){checks++;}
    }
    private static void maskAndPrimitives(){
        List<String> events=new ArrayList<>();MapMask mask=new MapMask(new Targets(events));Canvas c=new Canvas(events);
        MapMask.Resolution res=new MapMask.Resolution(800,600,400,300,1.5f);mask.begin(c,res);mask.clipRectangle(c,10,20,30,40);mask.end(c);
        check(events.indexOf("flush")<events.indexOf("create:800,600,false")&&events.contains("override:true,false,true")&&events.contains("override:false,false,true"),"buffer flush and target override flags");
        check(c.meshes.get(0).pipeline()==Pipeline.F00738&&c.meshes.get(0).vertices().get(0).y()==60,"clip rectangle pipeline and vertices");
        mask.addOffset(3);mask.composite(c,10,20,30,40,2,res);Mesh quad=c.meshes.get(1);eq(.075,quad.vertices().get(0).u(),"composite u0");eq(.77,quad.vertices().get(0).v(),"composite flipped v0");eq(.3,quad.vertices().get(2).u(),"composite u1");eq(.37,quad.vertices().get(2).v(),"composite flipped v1");
        mask.begin(c,res);mask.end(c);check(events.stream().filter(s->s.startsWith("alias:")).count()==1,"mask texture alias registered once");
        mask.begin(c,new MapMask.Resolution(1600,1200,400,300,1));mask.end(c);mask.close();check(events.stream().filter(s->s.equals("target-delete")).count()==2,"resize and explicit shutdown target deletion");
        c=new Canvas();triangle(c,5,8,0xff010203);check(c.meshes.get(0).vertices().equals(List.of(v(-2.5,-4,0,0xff010203),v(0,4,0,0xff010203),v(2.5,-4,0,0xff010203))),"player triangle geometry");
        ring(c,0,0,64,63,-1,false);check(c.meshes.get(1).vertices().size()==384,"64-segment border ring");eq(63,c.meshes.get(1).vertices().get(0).x(),"inner ring first vertex");
        shapeCircle(c,32,-1);check(c.meshes.get(2).vertices().size()==192&&c.meshes.get(2).pipeline()==Pipeline.F00741,"numeric >=33 filled-circle primitive");
        skin(c,"fixture:skin",-4,-4,-1,true);check(c.meshes.get(3).vertices().size()==8&&c.meshes.get(3).vertices().get(4).u()==.625f,"skin face and overlay UVs");
        border(c,0,0,100,50,2,new int[]{0xff010203});check(c.meshes.get(4).vertices().size()==24&&c.meshes.get(4).vertices().get(0).x()==-4,"border expands by twice thickness");
        eq(Math.cos(4096/8192.0f*Math.PI),FastMath.cos(Math.PI/2),"float-division cosine table");
        check(c.depth==0,"primitive matrices balanced");
    }
    private static void persistenceAndOwnerEvents() throws Exception {
        Fixture f=new Fixture();RegionStorageTest.Memory storage=new RegionStorageTest.Memory();List<String> writes=storage.writes,reads=storage.reads;
        f.engine.openStorage(storage);f.world.additionallyLoaded.add(MapSampler.pack(1,0));f.engine.resize(4,4);f.worker.drain();
        check(f.engine.get(0).built()&&f.engine.get(MapSampler.pack(1,0)).built(),"two loaded chunks in one persisted region");
        long dimensionReads=reads.stream().filter(s->s.equals("0/0.dat")).count();check(dimensionReads==1,"region is loaded once before per-chunk computation");
        f.engine.unloaded(f.world.chunk(0,0));check(writes.equals(List.of("0/0.dat")),"first chunk alone registers region membership, unloading it saves early");
        check(RegionCodec.read(storage,0,0).size()==2,"save scans both cached chunks, including the unregistered member");
        f.engine.save(0);check(writes.size()==1,"removed region has no remaining save-all entry");
        f.engine.closeStorage(0);check(!f.engine.storageOpen(),"successful close clears adapter reference");
        Fixture ordered=new Fixture();ordered.world.allLoaded=true;RegionStorageTest.Memory orderedStorage=new RegionStorageTest.Memory();List<String> saves=orderedStorage.writes;
        ordered.engine.resize(4,4);ordered.engine.move(512,256,true);
        ordered.engine.openStorage(orderedStorage);orderedStorage.failOperation="setLength:0@0";
        ordered.worker.drain();
        try{ordered.engine.closeStorage(0);throw new AssertionError("save failure swallowed");}
        catch(RuntimeException expected){check(expected.getClass()==RuntimeException.class&&expected.getCause() instanceof IOException,"save-all wraps IOException in exact source exception type");}
        check(ordered.engine.storageOpen()&&saves.equals(List.of("0/0.dat")),"failed first region aborts close and retains storage");
        orderedStorage.failOperation=null;saves.clear();ordered.engine.closeStorage(0);
        check(saves.equals(List.of("0/0.dat","0/1.dat"))&&!ordered.engine.storageOpen(),"zero region precedes descending nonzero buckets; successful retry closes");
        Fixture unloadFailure=new Fixture();RegionStorageTest.Memory unloadStorage=new RegionStorageTest.Memory();unloadFailure.engine.openStorage(unloadStorage);
        unloadStorage.writeBudget=1;unloadFailure.engine.resize(4,4);unloadFailure.worker.drain();
        try{unloadFailure.engine.unloaded(unloadFailure.world.chunk(0,0));throw new AssertionError("unload save failure swallowed");}
        catch(RuntimeException expected){check(expected.getClass()==RuntimeException.class&&expected.getCause() instanceof IOException,"unload uses the same source RuntimeException wrapper");}
        unloadFailure.engine.save(0);check(unloadFailure.engine.storageOpen()&&unloadStorage.writes.size()==1&&unloadStorage.files.get("0/0.dat").length==5,"failed unload removes membership before write and leaves a partial coordinate byte");
        Fixture corrupt=new Fixture();RegionStorageTest.Memory corruptStorage=new RegionStorageTest.Memory();corruptStorage.files.put("0/0.dat",new byte[]{0,0,0,1});corrupt.engine.openStorage(corruptStorage);
        corrupt.engine.resize(4,4);corrupt.worker.drain();check(!corrupt.failures.isEmpty(),"corrupt region diagnostics are explicit");
        int before=corruptStorage.reads.size();corrupt.engine.changed(corrupt.world.chunk(0,0));corrupt.worker.drain();check(corruptStorage.reads.size()==before,"failed read leaves loaded-region marker set");
        Fixture events=new Fixture();events.owner.chunkLoaded(events.world.chunk(0,0));check(events.worker.tasks.isEmpty(),"disabled chunk event ignored");
        events.owner.setEnabled(true);events.worker.drain();events.owner.dimensionChanged(events.world);events.worker.drain();
        check(events.engine.visibleChunks().isEmpty(),"dimension event resets before updating owner dimension");
        events.engine.move(0,0,true);events.worker.drain();events.engine.flush();
        events.owner.chunkLoaded(events.world.chunk(0,0));check(events.engine.get(0).built(),"owner chunk queue defers invalidation");
        events.owner.renderTick();check(!events.engine.get(0).built(),"owner render tick drains chunks before native upload");events.worker.drain();
        events.owner.settings().showClock=true;events.owner.settings().showBiome=true;events.owner.tickTime(-1);Minimap.Frame frame=events.frame();frame.biome=new Minimap.Biome("Forest",0xff00aa00);
        Canvas canvas=new Canvas();events.owner.paint(canvas,2.5f,3.5f,frame,RESOLUTION);
        check(events.owner.height()==159&&canvas.texts.get(canvas.texts.size()-1).value().equals("Forest"),"footer reserves three lines and paints biome last");
        events.owner.settings().mapShape=Minimap.Shape.CIRCLE;frame.mcVersion=32;canvas=new Canvas();events.owner.paint(canvas,0,0,frame,RESOLUTION);
        check(canvas.meshes.stream().noneMatch(m->m.pipeline()==Pipeline.F00741)&&canvas.meshes.stream().anyMatch(m->m.pipeline()==Pipeline.F00738&&m.vertices().size()==384),"circle mask retained below >=33 background gate");
        frame.fullViewOpen=true;canvas=new Canvas();events.owner.render(canvas,800,600,false,frame,RESOLUTION);check(canvas.meshes.isEmpty(),"full-view suppresses HUD path");
        frame.fullViewOpen=false;frame.overlay05478=true;events.owner.render(canvas,800,600,false,frame,RESOLUTION);check(canvas.meshes.isEmpty(),"explicit overlay identity suppresses HUD");
    }
    private static void storageManagerFailures() throws Exception {
        Fixture denied=new Fixture();RegionStorageTest.Memory root=new RegionStorageTest.Memory();root.failMetadata="mkdirs:";
        try{denied.engine.openStorage(root);throw new AssertionError("root mkdirs failure swallowed");}
        catch(SecurityException expected){check(denied.engine.storageOpen()&&root.events.equals(List.of("mkdirs:")),"profile root is assigned before mkdirs throws");}
        for(String phase:List.of("open:0/0.dat:rw","setLength:0@0","seek:4@0","body")){
            Fixture f=new Fixture();RegionStorageTest.Memory store=new RegionStorageTest.Memory();f.engine.openStorage(store);f.engine.resize(2,2);f.worker.drain();
            check(store.events.get(0).equals("mkdirs:")&&f.engine.get(0).built(),"root mkdirs false result is ignored");
            store.files.put("0/0.dat",new byte[]{1,2,3});
            if(phase.equals("body"))store.writeBudget=1;else store.failOperation=phase;
            try{f.engine.save(0);throw new AssertionError("save failure swallowed");}
            catch(RuntimeException error){check(error.getClass()==RuntimeException.class&&error.getCause()==store.failure&&f.engine.storageOpen(),"manager wraps primitive failure and retains storage: "+phase);}
            int reads=store.reads.size();store.failOperation=null;store.writeBudget=-1;
            f.engine.changed(f.world.chunk(0,0));f.worker.drain();
            check((store.reads.size()>reads)==phase.equals("body"),"loaded marker survives failures before scan and is removed when its key is visited: "+phase);
            if(phase.equals("body"))check(f.failures.size()==1&&f.failures.get(0) instanceof java.io.EOFException&&store.files.get("0/0.dat").length==5,"subsequent computation observes torn file after partial save");
            else check(f.failures.isEmpty(),"pre-scan save failure does not cause a region reread");
        }
        Fixture readFailure=new Fixture();RegionStorageTest.Memory badOpen=new RegionStorageTest.Memory();badOpen.files.put("0/0.dat",new byte[]{0,0,0,0});
        badOpen.failOperation="open:0/0.dat:rw";readFailure.engine.openStorage(badOpen);readFailure.engine.resize(2,2);readFailure.worker.drain();
        check(readFailure.failures.equals(List.of(badOpen.failure))&&readFailure.engine.get(0)==null&&badOpen.handles.isEmpty(),"read-open failure follows loaded-marker insertion but precedes tile creation");
        int reads=badOpen.reads.size();badOpen.failOperation=null;readFailure.engine.changed(readFailure.world.chunk(0,0));readFailure.worker.drain();readFailure.engine.save(0);
        check(readFailure.engine.get(0).built()&&badOpen.reads.size()==reads&&badOpen.writes.isEmpty(),"failed read marker prevents retry and never registers membership");
        int[] restoredColors=new int[256];Arrays.fill(restoredColors,0x12345678);MapSampler.Tile restored=MapSampler.Tile.restored(restoredColors);
        RegionStorageTest.Memory encoded=new RegionStorageTest.Memory();RegionCodec.write(encoded,0,0,k->k==0||k==MapSampler.pack(1,0)?restored:null,k->{});
        byte[] encodedBytes=encoded.files.get("0/0.dat");int firstEnd;
        try(DataInputStream input=new DataInputStream(new ByteArrayInputStream(encodedBytes))){input.skipNBytes(6);firstEnd=10+input.readInt();}
        Fixture partial=new Fixture();RegionStorageTest.Memory partialStore=new RegionStorageTest.Memory();partialStore.files.put("0/0.dat",encodedBytes);partialStore.readBudget=firstEnd+1;partialStore.failClose=true;
        partial.engine.openStorage(partialStore);partial.engine.resize(2,2);partial.worker.drain();
        check(partial.engine.get(0).built()&&Arrays.equals(partial.engine.get(0).colors(),restoredColors)&&partial.engine.get(MapSampler.pack(1,0))==null,"manager retains first committed tile after partial second read");
        check(partial.failures.equals(List.of(partialStore.failure))&&partialStore.failure.getSuppressed()[0]==partialStore.closeFailure,"worker diagnostics retain primary read failure and suppressed close");
        partial.engine.save(0);check(partialStore.writes.isEmpty(),"failed incremental read never adds region membership");
        Fixture readClose=new Fixture();RegionStorageTest.Memory closeStore=new RegionStorageTest.Memory();closeStore.files.put("0/0.dat",encodedBytes);closeStore.failClose=true;
        readClose.engine.openStorage(closeStore);readClose.engine.resize(2,2);readClose.worker.drain();readClose.engine.save(0);
        check(readClose.failures.equals(List.of(closeStore.closeFailure))&&readClose.engine.get(MapSampler.pack(1,0)).built()&&closeStore.writes.isEmpty(),"read-close failure preserves all commits but prevents membership registration");
        Fixture saveClose=new Fixture();RegionStorageTest.Memory saveStore=new RegionStorageTest.Memory();saveClose.engine.openStorage(saveStore);saveClose.engine.resize(2,2);saveClose.worker.drain();saveStore.failClose=true;
        try{saveClose.engine.closeStorage(0);throw new AssertionError("save-close failure swallowed");}
        catch(RuntimeException error){check(error.getCause()==saveStore.closeFailure&&saveClose.engine.storageOpen(),"complete save followed by close failure retains root");}
        byte[] savedBytes=saveStore.files.get("0/0.dat").clone();saveStore.failClose=false;saveClose.engine.closeStorage(0);
        check(!saveClose.engine.storageOpen()&&saveStore.writes.size()==2&&Arrays.equals(savedBytes,saveStore.files.get("0/0.dat")),"save-close retry rewrites identical bytes then clears root");
        Fixture later=new Fixture();later.world.allLoaded=true;RegionStorageTest.Memory laterStore=new RegionStorageTest.Memory();later.engine.openStorage(laterStore);
        later.engine.resize(2,2);later.worker.drain();later.engine.move(512,0,true);later.worker.drain();
        String second=RegionCodec.dimensionPath(0,MapSampler.pack(1,0));laterStore.failPath=second;laterStore.failOperation="setLength:0@0";
        try{later.engine.closeStorage(0);throw new AssertionError("later-region failure swallowed");}
        catch(RuntimeException error){check(error.getCause()==laterStore.failure&&later.engine.storageOpen(),"later-region failure aborts close with retained root");}
        check(laterStore.writes.equals(List.of("0/0.dat",second))&&RegionCodec.read(laterStore,0,0).containsKey(0L)&&laterStore.files.get(second).length==0,"earlier region bytes remain complete when next region fails after open");
        laterStore.failOperation=null;later.engine.closeStorage(0);
        check(!later.engine.storageOpen()&&laterStore.writes.equals(List.of("0/0.dat",second,"0/0.dat",second)),"retry traverses retained membership and rewrites earlier region before next");
    }
    private static void hudMarkersAndFailure(){
        Fixture f=new Fixture();f.owner.setEnabled(true);Canvas c=new Canvas();Minimap.Frame frame=f.frame();
        HudPlacement p=f.owner.render(c,800,600,false,frame,RESOLUTION);eq(798,p.x(),"first anchor uses previous zero width");check(f.owner.width()==128&&f.owner.height()==139,"map plus footer dimensions");
        check(c.depth==0&&c.meshes.stream().anyMatch(m->m.pipeline()==Pipeline.F00771_MASK)&&c.meshes.stream().anyMatch(m->m.pipeline()==Pipeline.F00741),"HUD mask and >=33 background passes");
        c=new Canvas();p=f.owner.render(c,800,600,false,frame,RESOLUTION);eq(670,p.x(),"next anchor uses previous width");
        f.owner.settings().playerMarkerType=Minimap.PlayerMarker.CROSS;c=new Canvas();f.owner.player(c,90,false,5,frame);
        check(c.translations.size()==2&&c.translations.get(0)[0]==2.5&&c.translations.get(1)[0]==-2.5,"numeric >=8 cross adjustment");check(Arrays.equals(c.lines.get(0),new double[]{-5,0,0,5,0,0,0,-5,0,0,5,0}),"cross has two XY segments");
        frame.mcVersion=7;c=new Canvas();f.owner.player(c,90,false,5,frame);check(c.translations.isEmpty(),"cross below numeric version gate");
        f.owner.settings().rotateWithPlayer=false;check(f.owner.positionLocked(),"HUD position policy");
        f.owner.settings().entityMarkerType=Minimap.EntityMarker.HEAD;frame=f.frame();frame.waypointsEnabled=true;frame.markersEnabled=true;
        MapMarkers.Waypoint waypoint=new MapMarkers.Waypoint("base","B",0,4,0,true,true,-1,null,"server","world");
        MapMarkers.Marker marker=new MapMarkers.Marker(0,0,MapMarkers.Flag.NORMAL,1,false,false,1,1,-1,-1,-1,-1,List.of("owner","detail"));
        frame.waypoints=List.of(waypoint);frame.markers=List.of(marker);c=new Canvas();MapMarkers.Hit hit=MapMarkers.draw(f.owner,c,frame,0,new MapMarkers.Point(0,0));
        check(hit.kind()==MapMarkers.Kind.MARKER,"provider order makes last overlapping marker selected");check(c.texts.get(0).value().equals("B"),"waypoint first uppercase code unit");
        frame.waypoints=List.of();frame.markers=List.of();frame.entities=List.of(new MapMarkers.Entity(0,4,0,0,false,false,false,3,true,false,false,"pig",null,-1,123,(x,y,z)->Double.NaN));
        c=new Canvas();MapMarkers.draw(f.owner,c,frame,0,null);check(c.meshes.isEmpty(),"NaN native distance rejected by <= predicate");
        frame.entities=List.of(new MapMarkers.Entity(0,5,0,0,false,false,false,3,true,false,false,"pigzombie",null,1,2,(x,y,z)->0));frame.legacyEntityAliasPredicate=true;
        c=new Canvas();MapMarkers.draw(f.owner,c,frame,0,null);check(c.meshes.get(0).texture().equals("lunar:mobs/zombie_pigman.png"),"unknown legacy predicate supplied explicitly");
        check(c.meshes.get(0).vertices().get(0).color()==0xf2ffffff,"head alpha depends on vertical distance");
        c=new Canvas();c.failMesh=true;try{f.owner.paint(c,0,0,f.frame(),RESOLUTION);throw new AssertionError("mesh failure swallowed");}catch(IllegalStateException expected){check(c.depth==0&&f.targetEvents.get(f.targetEvents.size()-1).equals("override:false,false,true"),"render failure restores target and matrices");}
        Canvas glyph=new Canvas();HudColor effect=new HudColor(){public int at(float position){return (int)position;}public boolean animated(){return true;}};
        Minimap.colorText(glyph,"ab",1.75f,3,effect,-1,true);eq(5.25,glyph.texts.get(1).x(),"animated text uses font-returned endpoint minus shadow one");
    }
    private static final class Actions implements FullView.Actions {
        int edits,removes,persists,closes;FullView.Location moved,added;
        public void edit(MapMarkers.Waypoint w){edits++;}public void remove(MapMarkers.Waypoint w){removes++;}public void move(MapMarkers.Waypoint w,FullView.Location p){moved=p;}
        public void persistWaypoints(){persists++;}public void add(FullView.Location p){added=p;}public void closeScreen(){closes++;}
    }
    private static void pendingPan(){
        Fixture f=new Fixture();f.owner.setEnabled(true);f.worker.drain();while(f.engine.stats().queuedBatches()>0)f.engine.flush();
        FullView.GuiFonts fonts=new FullView.GuiFonts(){
            public float width(String font,String text){return text.length()*4;}public int height(String font){return 5;}
            public float draw(MapDrawing.Canvas c,String font,String text,float x,float y,int color,boolean centered){return x+width(font,text);}
        };
        FullView full=new FullView(f.owner,new Actions(),fonts,(key,args)->key,()->1000);full.initialize(640,480,8);
        Minimap.Frame frame=f.frame();full.renderMap(new Canvas(),320,240,frame,RESOLUTION,null,false);
        full.pointerDown(320,240,0,false);full.renderMap(new Canvas(),340,240,frame,RESOLUTION,null,false);
        check(full.pending()&&f.engine.stats().centerX()==-16&&f.engine.stats().displayedX()==0,"pan over eight scaled blocks schedules new chunk before display handoff");
        eq(20,full.panX(),"pending retains screen pan");full.renderMap(new Canvas(),360,240,frame,RESOLUTION,null,false);
        eq(20,full.panX(),"pointer motion pauses while worker handoff is pending");
        f.worker.drain();while(f.engine.stats().queuedBatches()>0)f.engine.flush();
        full.renderMap(new Canvas(),360,240,frame,RESOLUTION,null,false);
        check(!full.pending()&&f.engine.stats().displayedX()==-16,"upload publishes center and resolves pending pan");
        eq(20-16*full.zoom(),full.panX(),"pan rebases by ceil-derived chunk offset");full.pointerUp(360,240,false);
        full.close(frame.player);check(f.engine.stats().centerX()==0,"ordinary close requests player recentering");
    }
    private static void fullView(){
        Fixture f=new Fixture();f.owner.setEnabled(true);Actions actions=new Actions();FullView.GuiFonts fonts=new FullView.GuiFonts(){
            public float width(String font,String text){return text.length()*4;}public int height(String font){return 5;}
            public float draw(MapDrawing.Canvas c,String font,String text,float x,float y,int color,boolean centered){return c.text(text,centered?x-width(font,text)/2:x,y,color,false);}
        };
        long[] now={1000};FullView full=new FullView(f.owner,actions,fonts,(key,args)->key,()->now[0]);full.initialize(640,480,8);
        eq(1.8f,full.zoom(),"full-view initial fit zoom");check(full.controls().maximize().equals(new FullView.Rectangle(190,406,18,18)),"full-view button coordinates");
        check(FullView.chunkLocal(0)==-8&&FullView.chunkLocal(-1)==7&&FullView.chunkLocal(-16)==8,"signed chunk-local offset quirk");
        check(full.dragFloor(0,7,0)==3,"waypoint drag finds standing height");
        Minimap.Frame frame=f.frame();frame.waypointsEnabled=true;frame.waypoints=List.of(new MapMarkers.Waypoint("base","B",0,4,0,true,true,-1,null,"s","w"));
        float mx=320-8*full.zoom(),my=240-8*full.zoom();full.renderMap(new Canvas(),mx,my,frame,RESOLUTION,null,false);
        check(full.selected()!=null&&full.selected().kind()==MapMarkers.Kind.WAYPOINT,"full-view hover coordinate transform");
        full.pointerDown(mx,my,0,false);full.pointerUp(mx,my,false);check(new ArrayList<>(full.contextMenu().keySet()).equals(List.of("edit","remove")),"ordered waypoint actions");
        full.contextMenu().get("edit").run();full.contextMenu().get("remove").run();check(actions.edits==1&&actions.removes==1,"typed edit/remove payloads");
        Canvas menu=new Canvas();full.renderMap(menu,mx+5,my+5,frame,RESOLUTION,null,false);
        check(menu.texts.stream().anyMatch(t->t.value().equals("edit"))&&menu.texts.stream().anyMatch(t->t.value().equals("remove")),"native-free context menu renders its ordered labels");
        check(full.contextMenuDown(mx+4,my+5)&&actions.edits==2&&full.contextMenu().isEmpty(),"context row callback consumes pointer down");
        full.wheel(1,8);check(full.contextMenu().isEmpty(),"wheel closes context menu");
        mx=320-8*full.zoom();my=240-8*full.zoom();full.renderMap(new Canvas(),mx,my,frame,RESOLUTION,null,false);full.pointerDown(mx,my,1,false);
        full.renderMap(new Canvas(),mx+full.zoom(),my,frame,RESOLUTION,null,false);eq(1,actions.moved.x(),"right drag divides by zoom");full.pointerUp(mx,my,false);check(actions.persists==1,"right release persists both waypoint stores through adapter");
        check(full.key("KEY_ESCAPE")&&actions.closes==0,"source empty close override retained");full.back();check(actions.closes==1,"back directly closes native screen");
        full.addWaypoint(frame);check(actions.added!=null&&actions.added.y()==4,"uncached add waypoint retains player-height fallback plus one");
        f.engine.put(MapSampler.pack(0,0),MapSampler.Tile.restored(new int[256]));full.addWaypoint(frame);
        check(actions.added.y()==3,"cached add waypoint samples terrain plus one");
        full.toggle(8);check(full.fullscreen()&&f.engine.stats().radiusX()==44&&f.engine.stats().radiusZ()==34,"fullscreen radius ceil(view/16)+4");eq(1.1f,full.zoom(),"fullscreen minimum zoom");
        check(!full.pausesGame(),"full-view does not pause game");
        Canvas c=new Canvas();full.renderShell(c,0,0,frame,RESOLUTION,null,false);check(c.depth==0,"shell matrix restoration");
        check(c.meshes.stream().anyMatch(m->"minecraft:textures/gui/icons.png".equals(m.texture())&&m.vertices().get(0).x()==m.vertices().get(1).x()&&m.vertices().get(0).color()==256),"literal degenerate source fallback crosshair operands");
        c=new Canvas();full.renderControls(c,0,0,true,0);check(c.depth==0&&c.meshes.stream().filter(m->m.texture()!=null).count()==2,"both icon controls are real texture quads");
        check(c.texts.size()==2&&c.texts.get(0).value().equals("A D D W A Y P O I N T"),"button uppercase spacing and two-pass label");
        eq(1,c.texts.get(0).x()-c.texts.get(1).x(),"button shadow x offset");eq(1,c.texts.get(0).y()-c.texts.get(1).y(),"button shadow y offset");
        FullView.Rectangle max=full.controls().maximize();c=new Canvas();full.renderControls(c,max.x()+9,max.y()+9,true,0);
        check(c.meshes.get(0).vertices().get(0).color()==553648127,"hover starts at original unselected endpoint");
        now[0]+=125;c=new Canvas();full.renderControls(c,max.x()+9,max.y()+9,true,0);
        check(c.meshes.get(0).vertices().get(0).color()==1358954495,"125ms hover reaches selected endpoint");
        check(!full.controlDown(max.x(),max.y(),8,frame),"native widget edges use strict bounds");
        check(full.controlDown(max.x()+1,max.y()+1,8,frame)&&!full.fullscreen(),"maximize callback toggles full-view mode");
        full.initialize(641,481,8,2);check(full.controls().back().x()*2==Math.round(full.controls().back().x()*2),"widget origins round to supplied native grid");
    }
    public static void main(String[] args) throws Exception {
        Locale original=Locale.getDefault();try{Locale.setDefault(Locale.US);defaultsAndTransport();samplerAndColors();codec();checks+=RegionStorageTest.run();workerTextureAndEvents();maskAndPrimitives();persistenceAndOwnerEvents();storageManagerFailures();hudMarkersAndFailure();pendingPan();fullView();}
        finally{Locale.setDefault(original);}System.out.println("MinimapTest PASS checks="+checks);
    }
}
