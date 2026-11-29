import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import javax.tools.*;

/** Fixture classes are compiled and inspected, never loaded or executed. */
public final class SyntheticApiCompilerTest {
    static int passed;
    static Path root;
    interface Checked { void run() throws Exception; }
    public static void main(String[] args) throws Exception {
        root=Paths.get(args[0]); Files.createDirectories(root);
        final Path deps=root.resolve("plain-dependencies"); Files.createDirectories(deps);
        Path i=source("fixture-src/dep/I.java","package dep; public interface I { Object api(); }");
        Path b=source("fixture-src/dep/Base.java","package dep; public abstract class Base implements I { public Object api() { return null; } public Object spare() { return null; } }");
        check(compile(Arrays.asList(i,b),deps,null,null,null,"fixture"),"fixture dependency compilation");
        final byte[] plain=Files.readAllBytes(deps.resolve("dep/Base.class"));
        final SyntheticApiCompiler.Parsed original=SyntheticApiCompiler.parse(plain);
        byte[] synthetic=plain.clone();
        flag(synthetic,original.methods.get("api#()Ljava/lang/Object;"),0x1000);
        flag(synthetic,original.methods.get("spare#()Ljava/lang/Object;"),0x1000);
        final byte[] syn=synthetic;
        final SyntheticApiCompiler.Request r=request("dep/Base","api","()Ljava/lang/Object;",syn);
        final SyntheticApiCompiler.Transform view=SyntheticApiCompiler.transform(syn,"dep/Base",Arrays.asList(r));
        check(view.methods.size()==1 && view.methods.get(0).flags==0x1001,"one exact synthetic method selected");
        int delta=0; for(int p=0;p<syn.length;p++) if(syn[p]!=view.bytes[p]) { delta++; check(p==view.methods.get(0).offset && (syn[p]^view.bytes[p])==0x10,"only synthetic high-byte delta"); }
        check(delta==1,"exactly one byte changed");
        check((SyntheticApiCompiler.parse(view.bytes).methods.get("spare#()Ljava/lang/Object;").flags&0x1000)!=0,"unrequested synthetic method unchanged");
        Files.write(root.resolve("fixture-view.json"),view.json().getBytes(StandardCharsets.UTF_8));
        reject("negative hash",new Checked(){public void run() throws Exception { SyntheticApiCompiler.transform(syn,"dep/Base",Arrays.asList(new SyntheticApiCompiler.Request("dep/Base","api","()Ljava/lang/Object;",repeat('0',64)))); }});
        reject("absent method",new Checked(){public void run() throws Exception { SyntheticApiCompiler.transform(syn,"dep/Base",Arrays.asList(request("dep/Base","missing","()Ljava/lang/Object;",syn))); }});
        reject("non-synthetic method",new Checked(){public void run() throws Exception { SyntheticApiCompiler.transform(plain,"dep/Base",Arrays.asList(request("dep/Base","api","()Ljava/lang/Object;",plain))); }});
        reject("wrong actual owner",new Checked(){public void run() throws Exception { SyntheticApiCompiler.transform(syn,"dep/Wrong",Arrays.asList(request("dep/Wrong","api","()Ljava/lang/Object;",syn))); }});
        reject("wrong request owner",new Checked(){public void run() throws Exception { SyntheticApiCompiler.transform(syn,"dep/Wrong",Arrays.asList(r)); }});
        reject("duplicate transform request",new Checked(){public void run() throws Exception { SyntheticApiCompiler.transform(syn,"dep/Base",Arrays.asList(r,r)); }});
        reject("not requested transform",new Checked(){public void run() throws Exception { SyntheticApiCompiler.transform(syn,"dep/Base",Collections.<SyntheticApiCompiler.Request>emptyList()); }});
        reject("malformed truncation",new Checked(){public void run() throws Exception { byte[] x=Arrays.copyOf(syn,syn.length-1); SyntheticApiCompiler.transform(x,"dep/Base",Arrays.asList(request("dep/Base","api","()Ljava/lang/Object;",x))); }});
        reject("malformed trailing bytes",new Checked(){public void run() throws Exception { SyntheticApiCompiler.parse(Arrays.copyOf(syn,syn.length+1)); }});
        reject("malformed magic",new Checked(){public void run() throws Exception { byte[] x=syn.clone();x[0]=0;SyntheticApiCompiler.parse(x); }});
        reject("malformed pool tag",new Checked(){public void run() throws Exception { byte[] x=syn.clone();x[10]=2;SyntheticApiCompiler.parse(x); }});
        reject("malformed this_class index",new Checked(){public void run() throws Exception { byte[] x=syn.clone();int p=classHeader(x);x[p+2]=(byte)255;x[p+3]=(byte)255;SyntheticApiCompiler.parse(x); }});
        reject("malformed Code length",new Checked(){public void run() throws Exception { byte[] x=syn.clone(); int p=original.methods.get("api#()Ljava/lang/Object;").offset+8+6+4; Arrays.fill(x,p,p+4,(byte)255);SyntheticApiCompiler.parse(x); }});
        reject("duplicate physical methods",new Checked(){public void run() throws Exception { byte[] x=syn.clone();int a=original.methods.get("api#()Ljava/lang/Object;").offset,c=original.methods.get("spare#()Ljava/lang/Object;").offset;System.arraycopy(x,a+2,x,c+2,4);SyntheticApiCompiler.parse(x); }});
        specReject("duplicate spec",record(r)+"\0"+record(r));
        specReject("escaping owner","../Base#api#()Ljava/lang/Object;#"+r.hash);
        specReject("backslash owner","dep\\Base#api#()Ljava/lang/Object;#"+r.hash);
        specReject("absolute owner","C:/Base#api#()Ljava/lang/Object;#"+r.hash);
        specReject("slash-form binary owner","dep/Base#api#()Ljava/lang/Object;#"+r.hash);
        specReject("descriptor separator guess","dep.Base#api#()#Ljava/lang/Object;#"+r.hash);
        specReject("descriptor dots","dep.Base#api#()Ljava.lang.Object;#"+r.hash);
        specReject("descriptor void parameter","dep.Base#api#(V)V#"+r.hash);
        specReject("descriptor trailing","dep.Base#api#()Vx#"+r.hash);
        specReject("descriptor escape","dep.Base#api#()L../Bad;#"+r.hash);
        specReject("empty record",record(r)+"\0");
        specReject("upper-case hash",record(r).substring(0,record(r).length()-64)+r.hash.toUpperCase(Locale.ROOT));
        specReject("conflicting owner hashes",record(r)+"\0dep.Base#spare#()Ljava/lang/Object;#"+repeat('0',64));
        final Path valid=root.resolve("valid-spec.nul");Files.write(valid,record(r).getBytes(StandardCharsets.UTF_8));
        check(SyntheticApiCompiler.readRequests(valid).size==1,"dotted binary owner and slash descriptor accepted");
        reject("processing guard",new Checked(){public void run(){ SyntheticApiCompiler.validateOptions(Arrays.asList("-implicit:none")); }});
        reject("processor injection",new Checked(){public void run(){ SyntheticApiCompiler.validateOptions(Arrays.asList("-proc:none","-implicit:none","-processor","Bad")); }});
        reject("unsupported option",new Checked(){public void run(){ SyntheticApiCompiler.validateOptions(Arrays.asList("-proc:none","-implicit:none","-Xplugin:Bad")); }});
        reject("duplicate hide",new Checked(){public void run(){ SyntheticApiCompiler.hidden("dep.Base,dep.Base"); }});
        reject("escaping hide",new Checked(){public void run(){ SyntheticApiCompiler.hidden("dep/../Base"); }});
        Path syntheticDeps=root.resolve("synthetic-dependencies"); copyDependencies(deps,syntheticDeps,syn);
        Path child=source("child-src/use/Child.java","package use; public final class Child extends dep.Base { }");
        check(!compile(Arrays.asList(child),root.resolve("baseline/classes"),syntheticDeps,null,null,"baseline"),"javac ignores concrete synthetic implementation");
        check(compile(Arrays.asList(child),root.resolve("control/classes"),deps,null,null,"control"),"plain concrete implementation control compiles");
        SyntheticApiCompiler.Requests requests=new SyntheticApiCompiler.Requests();requests.add(r);
        check(compile(Arrays.asList(child),root.resolve("view/classes"),syntheticDeps,requests,null,"view"),"compiler-only synthetic-bit view compiles");
        byte[] control=Files.readAllBytes(root.resolve("control/classes/use/Child.class"));
        byte[] actual=Files.readAllBytes(root.resolve("view/classes/use/Child.class"));
        check(Arrays.equals(control,actual),"generated Child byte-identical to control");
        SyntheticApiCompiler.Parsed childClass=SyntheticApiCompiler.parse(actual);
        check(childClass.methods.size()==1 && childClass.methods.containsKey("<init>#()V"),"no generated extra implementation member");
        check(Arrays.equals(Files.readAllBytes(syntheticDeps.resolve("dep/Base.class")),syn),"original fixture dependency not written back");
        byte[] bridge=syn.clone();flag(bridge,original.methods.get("api#()Ljava/lang/Object;"),0x0040);
        final byte[] bridgeBytes=bridge;
        reject("bridge limitation explicit",new Checked(){public void run() throws Exception {SyntheticApiCompiler.transform(bridgeBytes,"dep/Base",Arrays.asList(request("dep/Base","api","()Ljava/lang/Object;",bridgeBytes)));}});
        byte[] bridgeOnly=bridge.clone();bridgeOnly[original.methods.get("api#()Ljava/lang/Object;").offset]&=~0x10;
        Path bridgeDeps=root.resolve("bridge-only-dependencies");copyDependencies(deps,bridgeDeps,bridgeOnly);
        boolean bridgeVisible=compile(Arrays.asList(child),root.resolve("bridge-only/classes"),bridgeDeps,null,null,"bridge-only");
        Files.write(root.resolve("bridge-visibility.txt"),("cleared_SYNTHETIC_retained_BRIDGE_compiles="+bridgeVisible+"\nworker_rejects_bridge_requests_conservatively=true\n").getBytes(StandardCharsets.UTF_8));
        System.out.println("bridge_probe_compiles="+bridgeVisible);
        if(bridgeVisible) check(Arrays.equals(control,Files.readAllBytes(root.resolve("bridge-only/classes/use/Child.class"))),"bridge probe output identity if compiler accepts");
        managerTests(syntheticDeps,r,syn);
        System.out.println("self_tests_passed="+passed);
        System.out.println("fixture_generated_class_sha256="+SyntheticApiCompiler.sha(actual));
        System.out.println("fixture_generated_methods="+childClass.methods.keySet());
        System.out.println("target_classes_loaded_or_executed=false");
    }
    static void managerTests(Path deps,SyntheticApiCompiler.Request r,byte[] original) throws Exception {
        JavaCompiler compiler=ToolProvider.getSystemJavaCompiler();
        try(StandardJavaFileManager standard=compiler.getStandardFileManager(null,Locale.ROOT,StandardCharsets.UTF_8)) {
            standard.setLocation(StandardLocation.CLASS_PATH,Arrays.asList(deps.toFile()));
            SyntheticApiCompiler.Requests req=new SyntheticApiCompiler.Requests();req.add(r);
            SyntheticApiCompiler.ViewManager manager=new SyntheticApiCompiler.ViewManager(standard,SyntheticApiCompiler.hidden("dep.I"),req);
            manager.preflight();
            JavaFileObject f=manager.getJavaFileForInput(StandardLocation.CLASS_PATH,"dep.Base",JavaFileObject.Kind.CLASS);
            check(f instanceof SyntheticApiCompiler.View,"exact class lookup wrapped");
            check("dep.Base".equals(manager.inferBinaryName(StandardLocation.CLASS_PATH,f)),"wrapper binary name preserved");
            check(manager.getJavaFileForInput(StandardLocation.CLASS_PATH,"dep.I",JavaFileObject.Kind.CLASS)==null,"exact class hide");
            check(manager.getFileForInput(StandardLocation.CLASS_PATH,"dep","I.class")==null,"exact file hide");
            FileObject viaFile=manager.getFileForInput(StandardLocation.CLASS_PATH,"dep","Base.class");
            check(viaFile instanceof SyntheticApiCompiler.View,"exact file lookup wrapped");
            int count=0;for(JavaFileObject file:manager.list(StandardLocation.CLASS_PATH,"dep",EnumSet.of(JavaFileObject.Kind.CLASS),false)) {count++;check(file instanceof SyntheticApiCompiler.View,"package lookup wrapped and hidden");}
            check(count==1,"package lookup exact hide only");
            SyntheticApiCompiler.ViewManager empty=new SyntheticApiCompiler.ViewManager(standard,Collections.<String>emptySet(),new SyntheticApiCompiler.Requests());
            JavaFileObject unchanged=empty.getJavaFileForInput(StandardLocation.CLASS_PATH,"dep.Base",JavaFileObject.Kind.CLASS);
            try(InputStream in=unchanged.openInputStream()) {check(Arrays.equals(original,SyntheticApiCompiler.bounded(in,SyntheticApiCompiler.MAX_CLASS)),"not-requested bytes identical");}
            check(!(unchanged instanceof SyntheticApiCompiler.View)&&empty.cache.isEmpty(),"not-requested dependency not wrapped");
            SyntheticApiCompiler.Requests missing=new SyntheticApiCompiler.Requests();missing.add(request("dep/Missing","api","()V",original));
            final SyntheticApiCompiler.ViewManager absent=new SyntheticApiCompiler.ViewManager(standard,Collections.<String>emptySet(),missing);
            reject("missing requested owner preflight",new Checked(){public void run() throws Exception {absent.preflight();}});
        }
    }
    static boolean compile(List<Path> sources,Path out,Path deps,SyntheticApiCompiler.Requests requests,Set<String> hidden,String label) throws Exception {
        Files.createDirectories(out);Path empty=root.resolve("empty-sourcepath");Files.createDirectories(empty);
        JavaCompiler c=ToolProvider.getSystemJavaCompiler();StringWriter log=new StringWriter();
        try(StandardJavaFileManager standard=c.getStandardFileManager(null,Locale.ROOT,StandardCharsets.UTF_8)) {
            List<String> opts=new ArrayList<String>(Arrays.asList("-source","8","-target","8","-proc:none","-implicit:none","-encoding","UTF-8","-g:none","-sourcepath",empty.toString(),"-d",out.toString()));
            if(deps!=null) opts.addAll(Arrays.asList("-classpath",deps.toString()));
            List<File> files=new ArrayList<File>();for(Path p:sources)files.add(p.toFile());
            JavaFileManager manager=standard;
            if(requests!=null) manager=new SyntheticApiCompiler.ViewManager(standard,hidden==null?Collections.<String>emptySet():hidden,requests);
            JavaCompiler.CompilationTask task=c.getTask(log,manager,null,opts,null,standard.getJavaFileObjectsFromFiles(files));
            if(manager instanceof SyntheticApiCompiler.ViewManager)((SyntheticApiCompiler.ViewManager)manager).preflight();
            boolean ok=task.call();Files.write(root.resolve(label+"-compile.log"),log.toString().getBytes(StandardCharsets.UTF_8));return ok;
        }
    }
    static void copyDependencies(Path from,Path to,byte[] base) throws IOException {Files.createDirectories(to.resolve("dep"));Files.copy(from.resolve("dep/I.class"),to.resolve("dep/I.class"));Files.write(to.resolve("dep/Base.class"),base);}
    static Path source(String relative,String text) throws IOException {Path p=root.resolve(relative);Files.createDirectories(p.getParent());Files.write(p,text.getBytes(StandardCharsets.UTF_8));return p;}
    static void flag(byte[] b,SyntheticApiCompiler.Method m,int flag) {int f=m.flags|flag;int existing=((b[m.offset]&255)<<8)|(b[m.offset+1]&255);f|=existing;b[m.offset]=(byte)(f>>>8);b[m.offset+1]=(byte)f;}
    static SyntheticApiCompiler.Request request(String owner,String name,String desc,byte[] bytes) {return new SyntheticApiCompiler.Request(owner,name,desc,SyntheticApiCompiler.sha(bytes));}
    static String record(SyntheticApiCompiler.Request r) {return r.record();}
    static String repeat(char c,int count){char[] a=new char[count];Arrays.fill(a,c);return new String(a);}
    static void specReject(final String label,String spec) throws Exception {final Path p=root.resolve("negative-spec-"+passed+".nul");Files.write(p,spec.getBytes(StandardCharsets.UTF_8));reject(label,new Checked(){public void run() throws Exception {SyntheticApiCompiler.readRequests(p);}});}
    static void reject(String label,Checked action) throws Exception {try {action.run();} catch(IllegalArgumentException e) {System.out.println("PASS reject "+label+": "+e.getMessage());passed++;return;} catch(IOException e) {System.out.println("PASS reject "+label+": "+e.getMessage());passed++;return;}throw new AssertionError("did not reject "+label);}
    static void check(boolean b,String label){if(!b)throw new AssertionError(label);passed++;System.out.println("PASS "+label);}
    static int classHeader(byte[] bytes) throws IOException {SyntheticApiCompiler.Reader r=new SyntheticApiCompiler.Reader(bytes);r.skip(8);int count=r.u2();for(int n=1;n<count;n++){int tag=r.u1();switch(tag){case 1:r.skip(r.u2());break;case 3:case 4:case 9:case 10:case 11:case 12:case 17:case 18:r.skip(4);break;case 5:case 6:r.skip(8);n++;break;case 7:case 8:case 16:case 19:case 20:r.skip(2);break;case 15:r.skip(3);break;default:throw new IOException();}}return r.pos;}
}
