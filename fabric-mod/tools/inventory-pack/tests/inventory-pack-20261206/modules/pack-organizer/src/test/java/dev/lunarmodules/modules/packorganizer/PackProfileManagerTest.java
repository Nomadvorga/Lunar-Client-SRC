package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.atomic.*;

/** Real Pack root/profile/stage orchestration over inert reader/writer primitives. */
public final class PackProfileManagerTest {
    private static int checks;
    private static void eq(Object actual,Object expected){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(actual+" != "+expected);}
    private static Map<String,Object> map(Object... pairs){Map<String,Object> out=new LinkedHashMap<>();for(int i=0;i<pairs.length;i+=2)out.put((String)pairs[i],pairs[i+1]);return out;}
    private static final class Memory implements PackProfileManager.Primitives {
        final List<String> trace=new ArrayList<>();Object input;boolean exists,create=true,failWrite,failParse;int errors;String written;boolean writerClosed,readerClosed;
        public boolean exists(Path path){trace.add("exists");return exists;}
        public Reader reader(Path path){trace.add("reader");return new StringReader("inert") {public void close(){readerClosed=true;trace.add("reader-close");}};}
        public Object parse(Reader reader){trace.add("parse");if(failParse)throw new IllegalArgumentException("parser");return input;}
        public boolean createFile(Path path){trace.add("create");return create;}
        public Writer writer(Path path) throws IOException {trace.add("writer");if(failWrite)throw new IOException("write");return new StringWriter(){public void close(){writerClosed=true;written=toString();trace.add("writer-close");}};}
        public void diagnostic(Exception failure){trace.add("diagnostic:"+failure.getClass().getSimpleName());errors++;}
    }
    private static List<Object> stages(PackOrganizer pack){List<Object> stages=new ArrayList<>();pack.owner().traits().listen(OwnerTraits.STAGE,(why,before,after)->stages.add(after));return stages;}
    public static void main(String[] args){
        Memory io=new Memory();PackOrganizer pack=new PackOrganizer();List<Object> stages=stages(pack);PackProfileManager manager=new PackProfileManager(pack,io);
        eq(stages,List.of(OwnerLifecycle.Stage.INITIALIZED,OwnerLifecycle.Stage.OPTIONS_INITIALIZED));eq(manager.owners(),Set.of(pack));eq(pack.enabled(),false);
        stages.clear();eq(manager.loadFile(),false);eq(stages,List.of(OwnerLifecycle.Stage.LOADING_CONFIG,OwnerLifecycle.Stage.COMPLETE));eq(pack.enabled(),true);
        io.exists=true;io.input=map("version",26,PackOrganizer.ID,map("enabled",false,"options",map("showIncompatible",false)));stages.clear();eq(manager.loadFile(),true);eq(stages,List.of(OwnerLifecycle.Stage.LOADING_CONFIG,OwnerLifecycle.Stage.LOADED_CONFIG,OwnerLifecycle.Stage.COMPLETE));eq(pack.enabled(),false);eq(pack.showIncompatible(),false);eq(((Map<?,?>)((Map<?,?>)io.input).get(PackOrganizer.ID)).get("version"),26);eq(io.readerClosed,true);eq(io.written,null);
        io.input=map("pack_organizer",map("pack_organizer_enabled_bl",false,"options",map("showIncompatible_bl",false)),"foreign",7);stages.clear();eq(manager.loadFile(),true);eq(((Map<?,?>)io.input).containsKey("pack_organizer"),false);eq(((Map<?,?>)io.input).containsKey(PackOrganizer.ID),true);eq(pack.enabled(),false);eq(pack.showIncompatible(),false);eq(io.writerClosed,true);eq(io.written.contains("\"version\":26"),true);eq(io.written.contains("foreign"),false);eq(io.trace.indexOf("writer-close")<io.trace.lastIndexOf("reader-close"),true);
        io.input=map("version",26,PackOrganizer.ID,8);int errors=io.errors;stages.clear();eq(manager.loadFile(),true);eq(io.errors,errors+1);eq(stages,List.of(OwnerLifecycle.Stage.LOADING_CONFIG,OwnerLifecycle.Stage.LOADED_CONFIG,OwnerLifecycle.Stage.COMPLETE));
        io.input=map("version",26,PackOrganizer.ID,null);eq(manager.loadFile(),true);eq(pack.showIncompatible(),true);eq(pack.rawEnabled(),true);
        io.failParse=true;stages.clear();eq(manager.loadFile(),false);eq(stages,List.of(OwnerLifecycle.Stage.LOADING_CONFIG,OwnerLifecycle.Stage.COMPLETE));eq(io.readerClosed,true);io.failParse=false;
        for(Object parsed:Arrays.asList(null,3,List.of())){io.input=parsed;stages.clear();eq(manager.loadFile(),true);eq(stages,List.of(OwnerLifecycle.Stage.LOADING_CONFIG,OwnerLifecycle.Stage.COMPLETE));}
        io.input=map("version",26,"foreign",map("kept",true));manager.close();eq(io.written.contains("foreign"),true);eq(io.writerClosed,true);eq(io.readerClosed,true);
        io.failParse=true;errors=io.errors;manager.close();eq(io.errors,errors+1);eq(io.written.contains("\"version\":26"),true);io.failParse=false;
        io.failWrite=true;errors=io.errors;manager.close();eq(io.errors,errors+1);io.failWrite=false;
        Memory missing=new Memory();missing.create=false;PackProfileManager noCreate=new PackProfileManager(new PackOrganizer(),missing);noCreate.close();eq(missing.written,null);eq(missing.trace.contains("writer"),false);
        MetadataManagerTest.Memory metadataIo=new MetadataManagerTest.Memory();MetadataManager metadata=new MetadataManager("out",true,metadataIo);PackOrganizer generated=new PackOrganizer(new OwnerLifecycle.Runtime(){public MetadataManager metadataManager(){return metadata;}},new KeyClashes(()->false,()->{}));PackProfileManager generatedManager=new PackProfileManager(generated,new Memory());eq(metadata.generation().options(PackOrganizer.ID),List.of(generated.enabledSetting,generated.showIncompatibleSetting));eq(metadata.entries().containsKey(PackOrganizer.ID),true);eq(generatedManager.owners().size(),1);
        PackOrganizer unsupported=new PackOrganizer();unsupported.owner().traits().put(OwnerTraits.SUPPORT,new OwnerLifecycle.Support(false,null));Memory unsupportedIo=new Memory();PackProfileManager filtered=new PackProfileManager(unsupported,unsupportedIo);eq(filtered.owners().size(),0);eq(unsupported.owner().stage(),OwnerLifecycle.Stage.CONSTRUCTOR);filtered.loadFile();eq(unsupported.owner().stage(),OwnerLifecycle.Stage.CONSTRUCTOR);
        // Failure in a LOADED_CONFIG listener escapes owner loading, is caught by
        // file loading, then registration still completes, matching C_02811.
        PackOrganizer failing=new PackOrganizer();Memory failures=new Memory();failures.exists=true;failures.input=map("version",26);PackProfileManager caught=new PackProfileManager(failing,failures);failing.owner().traits().listen(OwnerTraits.STAGE,(why,before,after)->{if(after==OwnerLifecycle.Stage.LOADED_CONFIG)throw new IllegalStateException("stage");});eq(caught.loadFile(),false);eq(failing.owner().stage(),OwnerLifecycle.Stage.COMPLETE);eq(failures.errors,1);
        System.out.println("PackProfileManagerTest: "+checks+" checks");
    }
}
