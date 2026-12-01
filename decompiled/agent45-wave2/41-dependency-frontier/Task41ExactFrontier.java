import java.io.*;
import java.lang.module.ModuleFinder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Static exact-entry adapter; never puts the original JAR on the Java classpath. */
public final class Task41ExactFrontier {
    static final Path ROOT=Path.of("").toAbsolutePath().normalize();
    static final Path OWN=ROOT.resolve("decompiled/agent45-wave2/41-dependency-frontier");
    static final Map<String,Map<String,Object>> inventory=new TreeMap<>();
    static final Map<String,List<String>> platformCache=new TreeMap<>();
    static final List<String> modules=ModuleFinder.ofSystem().findAll().stream().map(m->m.descriptor().name()).sorted().toList();
    static final FileSystem jrt=FileSystems.getFileSystem(java.net.URI.create("jrt:/"));
    static Map<String,Object> obj(Object... kv){return RecoveryDependencyFrontier.obj(kv);}
    static List<String> platform(String owner){return platformCache.computeIfAbsent(owner,k->modules.stream().filter(m->Files.isRegularFile(jrt.getPath("/modules/"+m+"/"+k+".class"))).map(m->"jrt:/modules/"+m+"/"+k+".class").toList());}
    static void require(boolean b,String s)throws IOException{if(!b)throw new IOException(s);}
    public static void main(String[] args)throws Exception{
        require(args.length==0,"No arguments permitted; fixed owned scope");
        RecoveryDependencyFrontier.workspace=ROOT;
        Map<String,Object> spec=RecoveryDependencyFrontier.readJson(OWN.resolve("measurement-spec.json"));
        Path jar=ROOT.resolve((String)spec.get("original_jar"));
        require(BytecodeIndex.sha(jar).equals(spec.get("original_jar_sha256")),"original JAR pin mismatch");
        for(Object x:RecoveryDependencyFrontier.list(spec.get("originals"))){var c=RecoveryDependencyFrontier.map(x);require(inventory.put((String)c.get("owner"),c)==null,"duplicate indexed owner");}
        List<ZipFile> depZips=new ArrayList<>();List<String> depPaths=new ArrayList<>();
        for(Object x:RecoveryDependencyFrontier.list(spec.get("dependencies"))){var d=RecoveryDependencyFrontier.map(x);Path p=ROOT.resolve((String)d.get("path"));require(BytecodeIndex.sha(p).equals(d.get("sha256")),"dependency changed");depZips.add(new ZipFile(p.toFile()));depPaths.add((String)d.get("path"));}
        List<Object> results=new ArrayList<>();int reads=0;Set<String> readOwners=new TreeSet<>();
        try(ZipFile original=new ZipFile(jar.toFile())){
            for(Object x:RecoveryDependencyFrontier.list(spec.get("candidates"))){
                var c=RecoveryDependencyFrontier.map(x);String owner=(String)c.get("owner");
                Set<String> ownEntries=new TreeSet<>();for(Object y:RecoveryDependencyFrontier.list(c.get("closure")))ownEntries.add((String)RecoveryDependencyFrontier.map(y).get("entry"));
                List<Object> parsed=new ArrayList<>();Map<String,List<Object>> refs=new TreeMap<>();
                for(String entry:ownEntries){
                    require(++reads<=((Number)spec.get("maximum_classfile_reads")).intValue(),"read budget exceeded");
                    ZipEntry ze=original.getEntry(entry);require(ze!=null,"indexed exact entry missing: "+entry);require(ze.getSize()<=8*1024*1024,"oversized class");
                    byte[] b;try(InputStream in=original.getInputStream(ze)){b=in.readNBytes(8*1024*1024+1);}
                    String name=entry.substring(0,entry.length()-6),hash=BytecodeIndex.sha(b);var indexed=inventory.get(name);
                    require(indexed!=null&&hash.equals(indexed.get("sha256")),"class/index SHA mismatch: "+entry);
                    var e=new RecoveryDependencyFrontier.Extractor(b,name);readOwners.add(name);
                    parsed.add(obj("entry",entry,"sha256",hash,"bytes",b.length,"opaque_attributes",new ArrayList<>(e.opaque),"declared_fields",e.data.rows.get("fields.csv"),"declared_methods",e.data.rows.get("methods.csv")));
                    for(var r:e.refs){
                        refs.computeIfAbsent(r.target(),k->new ArrayList<>()).add(obj("from",name,"to",r.target(),"kind",r.kind(),"site",r.site(),"proves_runtime_use",false));
                    }
                }
                List<Object> dependencies=new ArrayList<>();
                for(var row:refs.entrySet()){
                    String target=row.getKey(),entry=target+".class";List<String> origins=new ArrayList<>();
                    if(inventory.containsKey(target))origins.add("ORIGINAL:lunar-original.jar!/"+entry);
                    for(int i=0;i<depZips.size();i++)if(depZips.get(i).getEntry(entry)!=null)origins.add("SUPPLIED:"+depPaths.get(i)+"!/"+entry);
                    origins.addAll(platform(target));
                    String resolution=origins.isEmpty()?"MISSING":origins.size()>1?"AMBIGUOUS":inventory.containsKey(target)?"ORIGINAL":origins.get(0).startsWith("jrt:")?"PLATFORM":"SUPPLIED";
                    Map<String,Object> indexed=inventory.get(target);
                    dependencies.add(obj("owner",target,"internal_to_source_owner",ownEntries.contains(entry),"resolution",resolution,"exact_origins",origins,"original_index_sha256",indexed==null?null:indexed.get("sha256"),"occurrences",row.getValue().size(),"evidence",row.getValue()));
                }
                results.add(obj("owner",owner,"classfiles",parsed,"dependencies",dependencies));
            }
        }finally{for(ZipFile z:depZips)z.close();}
        var result=obj("schema","task41-exact-static-dependencies-v1","original_jar",spec.get("original_jar"),"original_jar_sha256",spec.get("original_jar_sha256"),"measurement_spec_sha256",BytecodeIndex.sha(OWN.resolve("measurement-spec.json")),"java_version",System.getProperty("java.version"),"platform_image",obj("path",Path.of(System.getProperty("java.home"),"lib","modules").toString().replace('\\','/'),"sha256",BytecodeIndex.sha(Path.of(System.getProperty("java.home"),"lib","modules"))),"original_classfile_reads",reads,"unique_original_classes_parsed",readOwners.size(),"maximum_classfile_reads",spec.get("maximum_classfile_reads"),"jar_entry_enumeration",false,"target_execution",false,"full_closure_proven",false,"results",results);
        Path out=OWN.resolve("exact-dependencies.json");Files.writeString(out,RecoveryDependencyFrontier.json(result)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println(RecoveryDependencyFrontier.json(obj("candidates",results.size(),"classfile_reads",reads,"output",ROOT.relativize(out).toString().replace('\\','/'),"target_execution",false)));
    }
}
