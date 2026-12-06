package dev.lunarmodules.modules.minimap;

import java.io.EOFException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Faults occur inside individual primitives; no whole-file write callback can pass these fixtures. */
final class RegionStorageTest {
    private static int checks,writeFailurePositions,readFailurePositions;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    @FunctionalInterface private interface IoAction { void run() throws IOException; }
    private static IOException fails(IoAction action) throws IOException {
        try{action.run();throw new AssertionError("expected storage failure");}catch(IOException expected){return expected;}
    }
    static final class Memory implements RegionCodec.Storage {
        final Map<String,byte[]> files=new HashMap<>();
        final List<String> events=new ArrayList<>(),reads=new ArrayList<>(),writes=new ArrayList<>();
        final List<Cursor> handles=new ArrayList<>();
        final IOException failure=new IOException("injected primitive failure"),closeFailure=new IOException("injected close failure");
        String failOperation,failAfterOperation,failMetadata,failPath,operationPath;
        int writeBudget=-1,readBudget=-1;
        byte gapFill=0x5a; // A deterministic hole model, not a claim about OS-defined gap contents.
        boolean failClose,mkdirsResult,removeBeforeOpen;
        List<Boolean> existence;
        public boolean exists(String path){
            events.add("exists:"+path);reads.add(path);
            if(("exists:"+path).equals(failMetadata))throw new SecurityException("injected exists failure");
            return existence==null?files.containsKey(path):existence.remove(0);
        }
        public boolean mkdirs(String path){
            events.add("mkdirs:"+path);
            if(("mkdirs:"+path).equals(failMetadata))throw new SecurityException("injected mkdirs failure");
            return mkdirsResult;
        }
        private void operation(String name) throws IOException {events.add(name);if(name.equals(failOperation)&&(failPath==null||failPath.equals(operationPath)))throw failure;}
        public RegionCodec.Handle open(String path,String mode) throws IOException {
            operationPath=path;
            operation("open:"+path+":"+mode);
            if(!mode.equals("rw"))throw new AssertionError("source opens both paths in rw mode");
            if(removeBeforeOpen)files.remove(path);
            files.putIfAbsent(path,new byte[0]);Cursor cursor=new Cursor(path);handles.add(cursor);return cursor;
        }
        final class Cursor implements RegionCodec.Handle {
            final String path;int position,closes;boolean closed;
            Cursor(String path){this.path=path;}
            private void op(String name) throws IOException {if(closed)throw new IOException("closed handle");operationPath=path;operation(name+"@"+position);}
            private void after(String name,int start) throws IOException {if((name+"@"+start).equals(failAfterOperation))throw failure;}
            public long length() throws IOException {op("length");return files.get(path).length;}
            public void setLength(long length) throws IOException {
                writes.add(path);op("setLength:"+length);
                byte[] old=files.get(path),next=Arrays.copyOf(old,Math.toIntExact(length));
                if(next.length>old.length)Arrays.fill(next,old.length,next.length,gapFill);
                int start=position;files.put(path,next);position=Math.min(position,next.length);after("setLength:"+length,start);
            }
            public void seek(long next) throws IOException {op("seek:"+next);int start=position;position=Math.toIntExact(next);after("seek:"+next,start);}
            private int nextByte() throws IOException {
                if(readBudget==0)throw failure;
                byte[] bytes=files.get(path);if(position>=bytes.length)throw new EOFException();
                if(readBudget>0)readBudget--;return bytes[position++]&255;
            }
            private void putByte(int value) throws IOException {
                if(writeBudget==0)throw failure;
                byte[] bytes=files.get(path);
                if(position>=bytes.length){int old=bytes.length;bytes=Arrays.copyOf(bytes,position+1);Arrays.fill(bytes,old,bytes.length,gapFill);files.put(path,bytes);}
                bytes[position++]=(byte)value;if(writeBudget>0)writeBudget--;
            }
            public byte readByte() throws IOException {op("readByte");return (byte)nextByte();}
            public int readInt() throws IOException {op("readInt");return nextByte()<<24|nextByte()<<16|nextByte()<<8|nextByte();}
            public void readFully(byte[] bytes) throws IOException {op("readFully:"+bytes.length);int start=position;for(int i=0;i<bytes.length;i++)bytes[i]=(byte)nextByte();after("readFully:"+bytes.length,start);}
            public void writeByte(int value) throws IOException {op("writeByte:"+value);putByte(value);}
            public void writeInt(int value) throws IOException {op("writeInt:"+value);int start=position;for(int shift=24;shift>=0;shift-=8)putByte(value>>>shift);after("writeInt:"+value,start);}
            public void write(byte[] bytes) throws IOException {op("write:"+bytes.length);int start=position;for(byte value:bytes)putByte(value);after("write:"+bytes.length,start);}
            public void close() throws IOException {events.add("close@"+position);closes++;closed=true;if(failClose)throw closeFailure;}
        }
    }
    private static MapSampler.Tile tile(int seed){int[] colors=new int[256];for(int i=0;i<colors.length;i++)colors[i]=seed+i;return MapSampler.Tile.restored(colors);}
    private static int intAt(byte[] bytes,int offset){return (bytes[offset]&255)<<24|(bytes[offset+1]&255)<<16|(bytes[offset+2]&255)<<8|bytes[offset+3]&255;}
    private static Memory saved(Map<Long,MapSampler.Tile> tiles) throws IOException {
        Memory store=new Memory();RegionCodec.write(store,0,0,tiles::get,k->{});return store;
    }
    private static void writeOrderAndFailures() throws IOException {
        Map<Long,MapSampler.Tile> tiles=Map.of(0L,tile(0x01020304),MapSampler.pack(1,0),tile(0x55555555));
        Memory full=new Memory();List<Long> removed=new ArrayList<>();
        RegionCodec.write(full,0,0,k->{full.events.add("get:"+k);return tiles.get(k);},k->{removed.add(k);full.events.add("remove:"+k);});
        byte[] bytes=full.files.get("0/0.dat");int firstEnd=10+intAt(bytes,6),bodyLength=bytes.length-4;
        check(full.events.subList(0,6).equals(List.of("mkdirs:0","open:0/0.dat:rw","setLength:0@0","seek:4@0","remove:0","get:0")),"truncate and seek precede loaded-set removal and cache get");
        check(full.events.indexOf("writeByte:0@4")<full.events.indexOf("remove:1"),"first record reaches file before scanning the next key");
        check(removed.size()==1024&&removed.get(32)==MapSampler.pack(1,0),"x-major byte loop retains all 1024 removal callbacks");
        check(full.events.subList(full.events.size()-3,full.events.size()).equals(List.of("seek:0@"+bytes.length,"writeInt:2@0","close@4")),"late count write and final pointer match bytecode");
        check(intAt(bytes,0)==2&&bytes[4]==0&&bytes[5]==0&&bytes[firstEnd]==1&&bytes[firstEnd+1]==0,"record headers and count bytes reflect ordered writes");
        // Fail at every transferred byte, including each payload and each byte of the final count.
        writeFailurePositions=bodyLength+4;
        for(int budget=0;budget<writeFailurePositions;budget++){
            Memory store=new Memory();store.files.put("0/0.dat",new byte[bytes.length+100]);store.writeBudget=budget;
            List<Long> touched=new ArrayList<>();IOException error=fails(()->RegionCodec.write(store,0,0,tiles::get,touched::add));
            check(error==store.failure,"write failure identity at budget "+budget);
            int length=budget==0?0:budget<bodyLength?4+budget:bytes.length;
            byte[] expected=Arrays.copyOf(bytes,length);
            if(length>0){Arrays.fill(expected,0,4,store.gapFill);if(budget>bodyLength)System.arraycopy(bytes,0,expected,0,budget-bodyLength);}
            check(Arrays.equals(expected,store.files.get("0/0.dat")),"partial bytes survive without rollback at budget "+budget);
            int expectedTouched=budget<firstEnd-4?1:budget<bodyLength?33:1024;
            check(touched.size()==expectedTouched,"scan stops at the failing primitive at budget "+budget);
            check(store.handles.get(0).closes==1&&store.handles.get(0).closed,"failing write closes once at budget "+budget);
        }
        for(String op:List.of("open:0/0.dat:rw","setLength:0@0","seek:4@0","seek:0@"+bytes.length)){
            Memory store=new Memory();byte[] previous={9,8,7};store.files.put("0/0.dat",previous);store.failOperation=op;List<Long> touched=new ArrayList<>();
            check(fails(()->RegionCodec.write(store,0,0,tiles::get,touched::add))==store.failure,"primitive failure propagates: "+op);
            boolean beforeScan=!op.startsWith("seek:0@");
            check(touched.size()==(beforeScan?0:1024),"primitive failure scan boundary: "+op);
            if(op.startsWith("open:"))check(store.handles.isEmpty()&&store.files.get("0/0.dat")==previous,"failed open owns no handle and does not truncate");
            else check(store.handles.get(0).closes==1,"acquired file closes on "+op);
            if(op.equals("setLength:0@0"))check(store.files.get("0/0.dat")==previous,"failed truncate retains previous file");
            if(op.equals("seek:4@0"))check(store.files.get("0/0.dat").length==0,"failed initial seek leaves truncation visible");
        }
        Memory suppressed=new Memory();suppressed.writeBudget=3;suppressed.failClose=true;
        IOException primary=fails(()->RegionCodec.write(suppressed,0,0,tiles::get,k->{}));
        check(primary==suppressed.failure&&Arrays.equals(primary.getSuppressed(),new Throwable[]{suppressed.closeFailure}),"write failure is primary and close failure is suppressed");
        Memory closeOnly=new Memory();closeOnly.failClose=true;
        check(fails(()->RegionCodec.write(closeOnly,0,0,tiles::get,k->{}))==closeOnly.closeFailure&&Arrays.equals(bytes,closeOnly.files.get("0/0.dat")),"close-only failure leaves complete header and body");
        for(String op:List.of("setLength:0@0","seek:4@0","write:"+(firstEnd-10)+"@10","seek:0@"+bytes.length,"writeInt:2@0")){
            Memory store=new Memory();store.files.put("0/0.dat",new byte[]{9,8,7});store.failAfterOperation=op;List<Long> touched=new ArrayList<>();
            check(fails(()->RegionCodec.write(store,0,0,tiles::get,touched::add))==store.failure,"post-mutation failure: "+op);
            check(store.handles.get(0).closes==1,"post-mutation failure closes once: "+op);
            if(op.startsWith("write:"))check(touched.size()==1&&store.files.get("0/0.dat").length==firstEnd&&store.files.get("0/0.dat")[0]==store.gapFill,"fully transferred first payload still aborts before next key when write throws");
            else if(op.startsWith("writeInt:"))check(Arrays.equals(bytes,store.files.get("0/0.dat")),"full final-count transfer can throw while complete bytes remain");
            else if(op.startsWith("seek:0@"))check(touched.size()==1024&&store.handles.get(0).position==0,"failed final seek can move cursor but never writes count");
            else check(touched.isEmpty()&&store.files.get("0/0.dat").length==0,"failed truncate/initial seek preserves already-applied truncation");
        }
        for(boolean onGet:new boolean[]{false,true}){
            Memory callback=new Memory();callback.failClose=true;RuntimeException failure=new IllegalStateException("callback");
            try{RegionCodec.write(callback,0,0,k->{if(onGet)throw failure;return null;},k->{if(!onGet)throw failure;});throw new AssertionError("callback failure swallowed");}
            catch(RuntimeException error){check(error==failure&&error.getSuppressed()[0]==callback.closeFailure&&callback.files.get("0/0.dat").length==0,"callback failure follows truncation and retains suppressed close");}
        }
        Memory denied=new Memory();denied.failMetadata="mkdirs:0";
        try{RegionCodec.write(denied,0,0,tiles::get,k->{});throw new AssertionError("mkdirs failure swallowed");}
        catch(SecurityException expected){check(denied.handles.isEmpty()&&denied.files.isEmpty(),"mkdirs exception occurs before opening");}
        Memory empty=saved(Map.of());check(Arrays.equals(empty.files.get("0/0.dat"),new byte[4])&&empty.events.equals(List.of("mkdirs:0","open:0/0.dat:rw","setLength:0@0","seek:4@0","seek:0@4","writeInt:0@0","close@4")),"empty save seeks without extending and writes only the final count");
    }
    private static void readOrderAndFailures() throws IOException {
        Map<Long,MapSampler.Tile> tiles=Map.of(0L,tile(17),MapSampler.pack(1,0),tile(29));
        byte[] bytes=saved(tiles).files.get("0/0.dat");int firstEnd=10+intAt(bytes,6);
        Memory full=new Memory();full.files.put("0/0.dat",bytes);List<Long> accepted=new ArrayList<>();
        RegionCodec.readInto(full,0,0,(key,tile)->{accepted.add(key);full.events.add("put:"+key);check(tile.built()&&Arrays.equals(tile.colors(),tiles.get(key).colors()),"restore built tile and exact colors before commit");});
        check(full.events.subList(0,6).equals(List.of("exists:0/0.dat","exists:0/0.dat","open:0/0.dat:rw","length@0","seek:0@0","readInt@0")),"double exists check and rw open precede reads");
        check(full.events.indexOf("put:0")<full.events.indexOf("readByte@"+firstEnd),"record commit precedes next record read");
        check(accepted.equals(List.of(0L,MapSampler.pack(1,0)))&&full.writes.isEmpty(),"read order and absence of writes");
        readFailurePositions=bytes.length;
        for(int budget=0;budget<readFailurePositions;budget++){
            Memory store=new Memory();store.files.put("0/0.dat",bytes);store.readBudget=budget;List<Long> commits=new ArrayList<>();
            check(fails(()->RegionCodec.readInto(store,0,0,(key,tile)->commits.add(key)))==store.failure,"read failure identity at byte "+budget);
            check(commits.equals(budget>=firstEnd?List.of(0L):List.of()),"only complete records commit at read byte "+budget);
            check(store.handles.get(0).position==budget&&store.handles.get(0).closes==1&&store.files.get("0/0.dat")==bytes,"read failure retains cursor, file and cleanup at byte "+budget);
        }
        for(String op:List.of("open:0/0.dat:rw","length@0","seek:0@0")){
            Memory store=new Memory();store.files.put("0/0.dat",bytes);store.failOperation=op;
            check(fails(()->RegionCodec.read(store,0,0))==store.failure,"read primitive exception: "+op);
            check(op.startsWith("open:")?store.handles.isEmpty():store.handles.get(0).closes==1,"read primitive cleanup: "+op);
        }
        Memory legacy=new Memory();legacy.files.put("0.dat",bytes);RegionCodec.read(legacy,3,0);
        check(legacy.events.subList(0,3).equals(List.of("exists:3/0.dat","exists:0.dat","open:0.dat:rw")),"legacy fallback is based on existence only");
        Memory transferred=new Memory();transferred.files.put("0/0.dat",bytes);transferred.failAfterOperation="readFully:"+(firstEnd-10)+"@10";List<Long> premature=new ArrayList<>();
        check(fails(()->RegionCodec.readInto(transferred,0,0,(key,tile)->premature.add(key)))==transferred.failure&&premature.isEmpty()&&transferred.handles.get(0).position==firstEnd,"fully transferred bytes do not commit when readFully throws");
        Memory absent=new Memory();RegionCodec.read(absent,0,0);
        check(absent.events.equals(List.of("exists:0/0.dat","exists:0.dat")),"absent files never open or mkdir");
        Memory denied=new Memory();denied.failMetadata="exists:0/0.dat";
        try{RegionCodec.read(denied,0,0);throw new AssertionError("exists failure swallowed");}
        catch(SecurityException expected){check(denied.events.equals(List.of("exists:0/0.dat")),"exists exception propagates without fallback or acquiring a file");}
        Memory noFallback=new Memory();noFallback.files.put("0/0.dat",bytes);noFallback.files.put("0.dat",bytes);noFallback.failOperation="open:0/0.dat:rw";
        fails(()->RegionCodec.read(noFallback,0,0));check(!noFallback.reads.contains("0.dat"),"existing unopenable dimension file never falls back");
        Memory empty=new Memory();empty.files.put("0/0.dat",new byte[0]);empty.files.put("0.dat",bytes);RegionCodec.read(empty,0,0);
        check(empty.events.equals(List.of("exists:0/0.dat","exists:0/0.dat","open:0/0.dat:rw","length@0","close@0")),"existing empty dimension file closes without seek or fallback");
        empty.failClose=true;check(fails(()->RegionCodec.read(empty,0,0))==empty.closeFailure&&empty.handles.get(1).closes==1,"empty early-return close failure is not closed a second time");
        Memory race=new Memory();race.existence=new ArrayList<>(List.of(true,false));RegionCodec.read(race,0,0);
        check(race.events.equals(List.of("exists:0/0.dat","exists:0/0.dat")),"disappearance on second existence check does not trigger legacy fallback");
        race=new Memory();race.files.put("0/0.dat",bytes);race.removeBeforeOpen=true;RegionCodec.read(race,0,0);
        check(race.files.get("0/0.dat").length==0&&race.handles.get(0).closes==1,"rw open recreates a file removed after exists checks");
        for(byte[] malformed:List.of(new byte[]{0,0},new byte[]{0,0,0,1,0,0,-1,-1,-1,-1},Arrays.copyOf(bytes,firstEnd+2))){
            Memory store=new Memory();store.files.put("0/0.dat",malformed);store.failClose=true;List<Long> commits=new ArrayList<>();
            try{RegionCodec.readInto(store,0,0,(key,tile)->commits.add(key));throw new AssertionError("malformed file accepted");}
            catch(IOException|NegativeArraySizeException error){check(error.getSuppressed()[0]==store.closeFailure&&store.handles.get(0).closes==1,"malformed record retains primary error and suppresses close");}
            check(commits.size()==(malformed.length>firstEnd?1:0),"malformed record preserves earlier commits");
        }
        Memory negative=new Memory();negative.files.put("0/0.dat",new byte[]{-1,-1,-1,-1});check(RegionCodec.read(negative,0,0).isEmpty(),"negative count retains source no-record loop");
        Memory trailing=new Memory();trailing.files.put("0/0.dat",Arrays.copyOf(bytes,bytes.length+20));
        check(RegionCodec.read(trailing,0,0).size()==2&&trailing.handles.get(0).position==bytes.length,"bytes after declared records are left unread");
        Memory signed=new Memory();byte[] one=Arrays.copyOf(bytes,firstEnd);one[3]=1;one[4]=-1;one[5]=-128;signed.files.put("0/0.dat",one);
        check(RegionCodec.read(signed,0,0).containsKey(MapSampler.pack(-1,-128)),"read coordinates remain signed without bounds normalization");
        Memory badZip=new Memory();byte[] bad=bytes.clone();Arrays.fill(bad,firstEnd+6,bad.length,(byte)0);badZip.files.put("0/0.dat",bad);List<Long> commits=new ArrayList<>();
        fails(()->RegionCodec.readInto(badZip,0,0,(key,tile)->commits.add(key)));check(commits.equals(List.of(0L))&&badZip.handles.get(0).closes==1,"inflate failure preserves first record and closes file");
        Memory closeOnly=new Memory();closeOnly.files.put("0/0.dat",bytes);closeOnly.failClose=true;commits.clear();
        check(fails(()->RegionCodec.readInto(closeOnly,0,0,(key,tile)->commits.add(key)))==closeOnly.closeFailure&&commits.size()==2,"final close failure occurs after both commits");
        Memory callback=new Memory();callback.files.put("0/0.dat",bytes);callback.failClose=true;RuntimeException failure=new IllegalArgumentException("cache put");
        try{RegionCodec.readInto(callback,0,0,(key,tile)->{throw failure;});throw new AssertionError("put failure swallowed");}
        catch(RuntimeException error){check(error==failure&&error.getSuppressed()[0]==callback.closeFailure&&callback.handles.get(0).position==firstEnd,"cache exception precedes next read and retains close suppression");}
    }
    private static void jdkAdapter() throws Exception {
        // Shared builds identify this run explicitly; standalone/extracted builds retain the owned fallback.
        Path classes=Path.of(RegionStorageTest.class.getProtectionDomain().getCodeSource().getLocation().toURI()).toAbsolutePath().normalize();
        if(!Files.isDirectory(classes)||classes.getParent()==null)throw new AssertionError("storage fixture needs an existing test output directory");
        Path scratchRoot=classes.getParent();String configured=System.getProperty("lunarmodules.testScratchRoot");
        if(configured!=null){
            Path explicitRoot=Path.of(configured);
            if(!explicitRoot.isAbsolute()||!explicitRoot.normalize().equals(scratchRoot))throw new AssertionError("storage fixture scratch root must equal this test output's parent");
        }else if(!classes.toString().replace('\\','/').contains("/minimap/build/"))throw new AssertionError("storage fixture needs the owned minimap build root");
        Path root=Files.createTempDirectory(scratchRoot,"region-storage-");
        RegionCodec.FileStorage store=RegionCodec.FileStorage.forProfile(root.toFile());store.mkdirs("");
        MapSampler.Tile tile=tile(23);RegionCodec.write(store,-1,0,k->k==0?tile:null,k->{});
        check(Arrays.equals(RegionCodec.read(store,-1,0).get(0L).colors(),tile.colors()),"JDK RandomAccessFile adapter round trip");
        try(RegionCodec.Handle file=store.open("-1/0.dat","rw")){
            long previous=file.length();file.seek(previous);file.writeInt(0x01020304);file.setLength(2);file.seek(0);
            try{file.readInt();throw new AssertionError("short RAF read succeeded");}catch(EOFException expected){check(file.length()==2,"JDK EOF retains truncated bytes");}
        }
        Files.delete(root.resolve("minimap/-1/0.dat"));Files.delete(root.resolve("minimap/-1"));Files.delete(root.resolve("minimap"));Files.delete(root);
    }
    static int run() throws Exception {
        checks=0;writeOrderAndFailures();readOrderAndFailures();jdkAdapter();
        System.out.println("RegionStorageTest PASS checks="+checks+" writeFailurePositions="+writeFailurePositions+" readFailurePositions="+readFailurePositions+" jdkScratchAdapter=PASS");
        return checks;
    }
}
