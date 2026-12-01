import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.regex.*;
import java.util.zip.*;

/** Bounded static input preparation. Never defines or executes target classes. */
public class PrepareHitbox {
    static final String OWNER = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
    static final String JAR_SHA = "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441";
    static Path root, out;
    record Info(Set<String> refs, List<String> parents) {}
    static String sha(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static String fileSha(Path p) throws Exception { MessageDigest d=MessageDigest.getInstance("SHA-256");try(InputStream in=Files.newInputStream(p)){byte[] b=new byte[65536];int n;while((n=in.read(b))!=-1)d.update(b,0,n);}return HexFormat.of().formatHex(d.digest()); }
    static boolean target(String n) { return n.equals(OWNER) || n.startsWith(OWNER+"$"); }
    static void write(String p, byte[] b) throws Exception {Path x=out.resolve(p);Files.createDirectories(x.getParent());if(Files.exists(x))throw new IOException("Refuse overwrite: "+x);Files.write(x,b);}
    static void text(String p,String s)throws Exception {write(p,s.getBytes(StandardCharsets.UTF_8));}
    static byte[] bytes(ZipFile z,String n)throws Exception {ZipEntry e=z.getEntry(n);if(e==null)throw new IOException("Missing: "+n);try(InputStream in=z.getInputStream(e)){byte[] b=in.readNBytes(8*1024*1024+1);if(b.length>8*1024*1024)throw new IOException("Class exceeds bound");return b;}}
    static Info parse(byte[] b)throws Exception {
        DataInputStream d=new DataInputStream(new ByteArrayInputStream(b));
        if(d.readInt()!=0xcafebabe)throw new IOException("Not a class");d.readUnsignedShort();d.readUnsignedShort();int n=d.readUnsignedShort();Object[] cp=new Object[n];
        for(int i=1;i<n;i++){int t=d.readUnsignedByte();switch(t){case 1->cp[i]=d.readUTF();case 7->cp[i]=Integer.valueOf(d.readUnsignedShort());case 8,16,19,20->d.skipNBytes(2);case 3,4,9,10,11,12,17,18->d.skipNBytes(4);case 5,6->{d.skipNBytes(8);i++;}case 15->d.skipNBytes(3);default->throw new IOException("CP tag "+t);}}
        Set<String> refs=new TreeSet<>();Pattern desc=Pattern.compile("L([^;<>]+)");
        for(Object o:cp){if(o instanceof Integer ix){String s=(String)cp[ix];if(s.startsWith("[")){Matcher m=desc.matcher(s);while(m.find())refs.add(m.group(1));}else refs.add(s);}else if(o instanceof String s && (s.startsWith("(")||s.startsWith("L")||s.startsWith("["))){Matcher m=desc.matcher(s);while(m.find())refs.add(m.group(1));}}
        d.readUnsignedShort();d.readUnsignedShort();List<String> parents=new ArrayList<>();int parent=d.readUnsignedShort();if(parent!=0)parents.add((String)cp[(Integer)cp[parent]]);int interfaces=d.readUnsignedShort();for(int i=0;i<interfaces;i++)parents.add((String)cp[(Integer)cp[d.readUnsignedShort()]]);
        return new Info(refs,parents);
    }
    public static void main(String[] a)throws Exception {
        if(a.length!=1)throw new IllegalArgumentException("one repository root required");root=Path.of(a[0]).toRealPath();out=root.resolve("decompiled/agent45-wave2/06-hitbox-recovery");
        Path jar=root.resolve("lunar-original.jar");if(!fileSha(jar).equals(JAR_SHA))throw new IOException("Original jar pin mismatch");
        StringBuilder inputs=new StringBuilder("path\tsha256\tbytes\n");
        List<String> pins=List.of("decompiled/agent45-wave2/README.md","fabric-mod/docs/deobfuscation/README.md","fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java","fabric-mod/tools/deobfuscation/CompilationNamespaceView.java","decompiled/roundtrip-candidates/render-math-v11/RESULT.md","decompiled/roundtrip-candidates/render-math-v11-retry/RESULT.md","decompiled/roundtrip-candidates/render-math-v9/RESULT.md","fabric-mod/docs/generated/native-module-traces.csv");
        inputs.append("lunar-original.jar\t").append(JAR_SHA).append('\t').append(Files.size(jar)).append('\n');
        for(String s:pins){Path p=root.resolve(s);inputs.append(s).append('\t').append(fileSha(p)).append('\t').append(Files.size(p)).append('\n');}
        for(String kind:List.of("raw","readable")){String s="decompiled/render-complete/"+kind+"/"+OWNER+".java";Path p=root.resolve(s);byte[] b=Files.readAllBytes(p);write("evidence/navigation-"+kind+".java.txt",b);inputs.append(s).append('\t').append(sha(b)).append('\t').append(b.length).append('\n');}
        StringBuilder closure=new StringBuilder("entry\tsha256\tbytes\n"),dep=new StringBuilder("entry\tsha256\tbytes\treason\n"),missing=new StringBuilder();
        Set<String> selected=new TreeSet<>(), direct=new TreeSet<>(), all=new TreeSet<>();Map<String,String> reasons=new TreeMap<>();
        try(ZipFile z=new ZipFile(jar.toFile())){
            Set<String> names=new HashSet<>();for(ZipEntry e:Collections.list(z.entries())){if(!names.add(e.getName()))throw new IOException("Duplicate jar member");if(e.getName().endsWith(".class") && target(e.getName().substring(0,e.getName().length()-6)))selected.add(e.getName());}
            if(selected.size()!=3)throw new IOException("Unexpected target closure size: "+selected.size());
            for(String e:selected){byte[] b=bytes(z,e);write("evidence/original-classes/"+e,b);closure.append(e).append('\t').append(sha(b)).append('\t').append(b.length).append('\n');for(String r:parse(b).refs())if(!target(r))direct.add(r);}
            ArrayDeque<String> q=new ArrayDeque<>(direct);for(String s:direct)reasons.put(s,"target-constant-pool-class-or-descriptor");
            while(!q.isEmpty()){
                String s=q.remove();if(target(s)||!all.add(s))continue;if(all.size()>400)throw new IOException("Dependency budget exceeded");
                if(s.startsWith("java/")||s.startsWith("javax/")||s.startsWith("jdk/"))continue;
                if(z.getEntry(s+".class")==null){missing.append(s).append('\t').append(reasons.get(s)).append('\n');continue;}
                byte[] b=bytes(z,s+".class");write("dependencies/classes/"+s+".class",b);dep.append(s).append(".class\t").append(sha(b)).append('\t').append(b.length).append('\t').append(reasons.get(s)).append('\n');
                for(String p:parse(b).parents())if(!target(p) && !all.contains(p)){q.add(p);reasons.putIfAbsent(p,"superclass-or-interface-of:"+s);}
            }
        }
        text("evidence/input-pins.tsv",inputs.toString());text("evidence/original-closure.tsv",closure.toString());text("evidence/compiler-suppliers.tsv",dep.toString());text("evidence/missing-direct-suppliers.tsv",missing.toString());
        text("evidence/preparation.txt","Original closure: "+selected.size()+" classes.\nDeclaration suppliers: "+(dep.toString().lines().count()-1)+" classes.\nOnly target CP/descriptor refs and recursive superclass/interface declarations selected.\nAll target owner/nested classes excluded from compiler classpath.\nDependency declaration signatures, annotation payloads and runtime Code closure are not recursively rebuilt.\nNo client class loading or execution.\n");
        System.out.println("prepared target="+selected.size()+" supplierClasses="+(dep.toString().lines().count()-1));
    }
}
