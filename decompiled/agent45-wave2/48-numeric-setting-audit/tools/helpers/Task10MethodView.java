import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** Exact candidate/dependency method identity view. No original reader or class loading. */
public final class Task10MethodView {
    record Key(String owner,String name,String desc) {}
    record Rule(Key key,String to,int before,int after) {}
    static String hash(byte[] b) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));
    }
    static void check(boolean b,String m) { if(!b) throw new IllegalArgumentException(m); }
    static byte[] canonical(byte[] b) {
        ClassWriter w=new ClassWriter(0); new ClassReader(b).accept(w,0); return w.toByteArray();
    }
    static byte[] transform(byte[] b,Map<Key,Rule> rules,Map<Key,Integer> seen) {
        ClassReader r=new ClassReader(b); String owner=r.getClassName();
        if(rules.keySet().stream().noneMatch(k->k.owner.equals(owner))) return b;
        Set<String> identities=new HashSet<>();
        ClassWriter w=new ClassWriter(0);
        Remapper mapper=new Remapper() {
            @Override public String mapMethodName(String o,String n,String d) {
                Rule x=rules.get(new Key(o,n,d)); return x==null?n:x.to;
            }
        };
        ClassRemapper remap=new ClassRemapper(w,mapper) {
            @Override public MethodVisitor visitMethod(int access,String name,String desc,String signature,String[] exceptions) {
                Rule x=rules.get(new Key(owner,name,desc));
                if(x!=null) {
                    check(access==x.before,"flags disagree: "+x.key);
                    seen.merge(x.key,1,Integer::sum); access=x.after;
                }
                check(identities.add((x==null?name:x.to)+desc),"destination collision");
                return super.visitMethod(access,name,desc,signature,exceptions);
            }
        };
        r.accept(remap,0); return w.toByteArray();
    }
    public static void main(String[] args) throws Exception {
        check(args.length==5,"jar|dir INPUT MAPPING NEW_OUTPUT NEW_AUDIT");
        boolean jar=args[0].equals("jar"); check(jar||args[0].equals("dir"),"bad mode");
        Path input=Path.of(args[1]).toRealPath(), spec=Path.of(args[2]).toRealPath(), output=Path.of(args[3]).toAbsolutePath(), audit=Path.of(args[4]).toAbsolutePath();
        check(!Files.exists(output)&&!Files.exists(audit),"output exists");
        check(!output.startsWith(input)&&!input.startsWith(output),"overlapping paths");
        TreeMap<String,String> pins=new TreeMap<>(); Map<Key,Rule> rules=new LinkedHashMap<>();
        for(String line:Files.readAllLines(spec,StandardCharsets.UTF_8)) {
            if(line.isBlank()||line.startsWith("#")) continue;
            String[] f=line.split("\t",-1);
            if(f[0].equals("class")) {
                check(f.length==3&&f[1].endsWith(".class")&&f[2].matches("[0-9a-f]{64}"),"bad pin");
                check(pins.put(f[1],f[2])==null,"duplicate pin");
            } else {
                check(f.length==7&&f[0].equals("method"),"bad rule");
                Type.getMethodType(f[4]);
                int before=Integer.parseInt(f[5],16),after=Integer.parseInt(f[6],16);
                check(before==after||((before^after)==Opcodes.ACC_BRIDGE&&(before&Opcodes.ACC_SYNTHETIC)!=0),"only exact bridge flag changes allowed");
                Key k=new Key(f[1],f[2],f[4]);
                check(rules.put(k,new Rule(k,f[3],before,after))==null,"duplicate rule");
            }
        }
        check(!rules.isEmpty()&&rules.size()<=10,"rule count");
        TreeMap<String,byte[]> before=new TreeMap<>();
        if(jar) {
            try(ZipFile z=new ZipFile(input.toFile())) {
                for(var it=z.entries();it.hasMoreElements();) {
                    ZipEntry e=it.nextElement(); check(e.getName().endsWith(".class")&&!e.isDirectory(),"class-only input");
                    check(before.put(e.getName(),z.getInputStream(e).readAllBytes())==null,"duplicate entry");
                }
            }
        } else {
            try(var stream=Files.walk(input)) {
                for(Path p:stream.filter(Files::isRegularFile).toList()) {
                    check(p.toString().endsWith(".class")&&!Files.isSymbolicLink(p),"class-only input");
                    before.put(input.relativize(p).toString().replace('\\','/'),Files.readAllBytes(p));
                }
            }
        }
        check(before.size()<=600&&pins.keySet().equals(before.keySet()),"pins cover every input");
        for(var e:before.entrySet()) {
            check(hash(e.getValue()).equals(pins.get(e.getKey())),"pin mismatch");
            check((new ClassReader(e.getValue()).getClassName()+".class").equals(e.getKey()),"owner mismatch");
            check(!e.getKey().contains("..")&&!e.getKey().startsWith("/"),"unsafe owner");
        }
        Map<Key,Rule> inverse=new LinkedHashMap<>();
        for(Rule x:rules.values()) {
            Key k=new Key(x.key.owner,x.to,x.key.desc);
            check(inverse.put(k,new Rule(k,x.key.name,x.after,x.before))==null,"nonbijective rules");
        }
        Map<Key,Integer> seen=new LinkedHashMap<>(),backSeen=new LinkedHashMap<>();
        TreeMap<String,byte[]> after=new TreeMap<>(); StringBuilder log=new StringBuilder("entry\tinput_sha256\toutput_sha256\tcanonical_inverse_equal\n");
        for(var e:before.entrySet()) {
            byte[] out=transform(e.getValue(),rules,seen),back=transform(out,inverse,backSeen);
            check(Arrays.equals(canonical(e.getValue()),canonical(back)),"inverse equality failed: "+e.getKey());
            after.put(e.getKey(),out);
            log.append(e.getKey()).append('\t').append(hash(e.getValue())).append('\t').append(hash(out)).append("\ttrue\n");
        }
        check(seen.keySet().equals(rules.keySet())&&seen.values().stream().allMatch(n->n==1),"rules exactly once");
        check(backSeen.keySet().equals(inverse.keySet())&&backSeen.values().stream().allMatch(n->n==1),"inverse rules exactly once");
        Files.createDirectories(output.getParent()); Files.createDirectories(audit.getParent());
        if(jar) {
            try(ZipOutputStream z=new ZipOutputStream(Files.newOutputStream(output,StandardOpenOption.CREATE_NEW))) {
                for(var e:after.entrySet()) {z.putNextEntry(new ZipEntry(e.getKey()));z.write(e.getValue());z.closeEntry();}
            }
        } else {
            Files.createDirectory(output);
            for(var e:after.entrySet()) {Path p=output.resolve(e.getKey());Files.createDirectories(p.getParent());Files.write(p,e.getValue(),StandardOpenOption.CREATE_NEW);}
        }
        Files.writeString(audit,log,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println("classes="+after.size()+" explicitRules="+rules.size()+" inverse=PASS computeFrames=false originalRead=false targetLoad=false");
    }
}
