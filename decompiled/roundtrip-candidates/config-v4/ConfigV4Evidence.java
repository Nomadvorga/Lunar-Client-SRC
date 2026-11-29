/* Read-only metadata/canonical facts. Never defines target classes or writes bytecode. */
import java.lang.reflect.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

public final class ConfigV4Evidence {
    static String sha(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static Map<String,Object> m(Object... args) {
        Map<String,Object> result = new LinkedHashMap<>();
        for(int i=0;i<args.length;i+=2) result.put((String)args[i],args[i+1]);
        return result;
    }
    static ClassNode node(byte[] b) { ClassNode n=new ClassNode();new ClassReader(b).accept(n,0);return n; }
    static String key(MethodNode method) {return method.name+method.desc;}
    static List<MethodNode> synthetic(ClassNode n) {return n.methods.stream().filter(x->(x.access&Opcodes.ACC_SYNTHETIC)!=0).toList();}
    static Map<String,InvokeDynamicInsnNode> sites(ClassNode n) {
        Map<String,InvokeDynamicInsnNode> result=new TreeMap<>();
        for(MethodNode method:n.methods) {
            if((method.access&Opcodes.ACC_SYNTHETIC)!=0)continue;
            int ordinal=0;
            for(AbstractInsnNode insn:method.instructions) if(insn instanceof InvokeDynamicInsnNode indy)
                result.put(key(method)+"#indy"+(ordinal++),indy);
        }
        return result;
    }
    static MethodNode declared(ClassNode owner,Handle handle) {
        if(!handle.getOwner().equals(owner.name)) return null;
        return owner.methods.stream().filter(x->x.name.equals(handle.getName())&&x.desc.equals(handle.getDesc())).findFirst().orElse(null);
    }
    static Handle impl(InvokeDynamicInsnNode indy) {
        if(indy==null || !indy.bsm.getOwner().equals("java/lang/invoke/LambdaMetafactory") || indy.bsmArgs.length<2)return null;
        return indy.bsmArgs[1] instanceof Handle h?h:null;
    }
    @SuppressWarnings("unchecked")
    static SortedMap<String,String> facts(byte[] bytes)throws Exception {
        Class<?> parser=Class.forName("RecoveredClassVerifier$Parser");
        Constructor<?> constructor=parser.getDeclaredConstructor(byte[].class);constructor.setAccessible(true);
        Method parse=parser.getDeclaredMethod("parse");parse.setAccessible(true);
        Object snapshot=parse.invoke(constructor.newInstance((Object)bytes));
        Method f=snapshot.getClass().getDeclaredMethod("facts");f.setAccessible(true);
        return (SortedMap<String,String>)f.invoke(snapshot);
    }
    static Object canonical(byte[] a,byte[] b) {
        try {
            var left=facts(a);var right=facts(b);var keys=new TreeSet<>(left.keySet());keys.addAll(right.keySet());
            List<Object> diff=new ArrayList<>();
            for(String k:keys)if(!Objects.equals(left.get(k),right.get(k)))
                diff.add(m("fact",k,"original",left.get(k),"candidate",right.get(k)));
            return m("parsed",true,"originalFactCount",left.size(),"candidateFactCount",right.size(),
                "differenceCount",diff.size(),"differences",diff,"originalFacts",left,"candidateFacts",right);
        }catch(Exception ex) {
            Throwable t=ex;while(t.getCause()!=null)t=t.getCause();
            return m("parsed",false,"error",t.toString());
        }
    }
    static Object metadata(ClassNode n) {
        List<Object> methods=new ArrayList<>();
        for(MethodNode x:n.methods) methods.add(m("name",x.name,"descriptor",x.desc,"access",x.access,
            "visibleTypeAnnotations",x.visibleTypeAnnotations==null?0:x.visibleTypeAnnotations.size(),
            "invisibleTypeAnnotations",x.invisibleTypeAnnotations==null?0:x.invisibleTypeAnnotations.size(),
            "invisibleAnnotations",x.invisibleAnnotations==null?List.of():x.invisibleAnnotations.stream().map(a->a.desc).toList(),
            "instructionCount",x.instructions==null?0:x.instructions.size()));
        return m("owner",n.name,"access",n.access,"methods",methods);
    }
    static Object handle(Handle h) {return m("owner",h.getOwner(),"name",h.getName(),"descriptor",h.getDesc(),"tag",h.getTag());}
    static String json(Object value)throws Exception {
        Method method=Class.forName("RecoveredClassVerifier").getDeclaredMethod("json",Object.class);method.setAccessible(true);
        return (String)method.invoke(null,value);
    }
    public static void main(String[] args)throws Exception {
        if(args.length<4)throw new IllegalArgumentException("facts|map original.jar candidate-dir output.json [mapping.tsv]");
        boolean mapping=args[0].equals("map");
        Path root=Path.of(args[2]);List<Path> files;
        try(var walk=Files.walk(root)) {files=walk.filter(p->p.toString().endsWith(".class")).sorted().toList();}
        List<Object> classes=new ArrayList<>(),correspondence=new ArrayList<>();
        List<String> tsv=new ArrayList<>(List.of("synthetic-method-names-v1"));
        Map<String,String> rules=new TreeMap<>();Set<String> blocked=new TreeSet<>();
        try(ZipFile zip=new ZipFile(args[1])) {
            for(Path p:files) {
                String entry=root.relativize(p).toString().replace('\\','/');byte[] candidate=Files.readAllBytes(p),original;
                try(var in=zip.getInputStream(Objects.requireNonNull(zip.getEntry(entry)))) {original=in.readAllBytes();}
                ClassNode a=node(original),b=node(candidate);
                tsv.add("class\t"+b.name+"\t"+sha(candidate));
                classes.add(m("entry",entry,"originalSha256",sha(original),"candidateSha256",sha(candidate),
                    "canonical",canonical(original,candidate),"originalMetadata",metadata(a),"candidateMetadata",metadata(b)));
                if(!mapping)continue;
                var sa=sites(a);var sb=sites(b);
                for(var site:sb.entrySet()) {
                    Handle from=impl(site.getValue()),to=impl(sa.get(site.getKey()));
                    if(from==null||to==null)continue;
                    MethodNode fm=declared(b,from),tm=declared(a,to);
                    if(fm==null||tm==null||(fm.access&Opcodes.ACC_SYNTHETIC)==0||(tm.access&Opcodes.ACC_SYNTHETIC)==0)continue;
                    boolean allowed=fm.desc.equals(tm.desc)&&fm.access==tm.access;
                    correspondence.add(m("owner",b.name,"anchor",site.getKey(),"candidate",handle(from),"original",handle(to),
                        "candidateAccess",fm.access,"originalAccess",tm.access,"exactDescriptorAndAccess",allowed,
                        "decision",allowed?"NAME_ONLY_RULE":"BLOCKED_DESCRIPTOR_OR_ACCESS"));
                    if(allowed&&!fm.name.equals(tm.name)) {
                        String rule="method\t"+b.name+"\t"+fm.name+"\t"+tm.name+"\t"+fm.desc+"\t"+String.format("%04x",fm.access);
                        String ruleKey=b.name+"."+key(fm);
                        if(!blocked.contains(ruleKey)) {
                            String prior=rules.putIfAbsent(ruleKey,rule);
                            if(prior!=null&&!prior.equals(rule)) {rules.remove(ruleKey);blocked.add(ruleKey);}
                        }
                    }
                }
            }
        }
        if(mapping) {tsv.addAll(rules.values());Files.writeString(Path.of(args[4]),String.join("\n",tsv)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);}
        Files.writeString(Path.of(args[3]),json(m("schema","config-v4-read-only-evidence-v1","targetClassesLoadedOrExecuted",false,
            "strictPolicyChanged",false,"allEmittedClassCount",files.size(),"mappingRuleCount",rules.size(),
            "ambiguousCandidateHelpersBlocked",List.copyOf(blocked),"correspondence",correspondence,"classes",classes))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println("Read-only all-emitted evidence: classes="+files.size()+" nameRules="+rules.size());
    }
}
