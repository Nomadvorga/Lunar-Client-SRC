import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Read-only evidence. Targets are byte arrays, never loaded. Strict failures stay failures. */
public final class EventEvidence {
    static Map<String,Object> obj(Object... a) { Map<String,Object> r=new LinkedHashMap<>(); for(int i=0;i<a.length;i+=2)r.put((String)a[i],a[i+1]); return r; }
    static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
    static ClassNode node(byte[] b){ClassNode n=new ClassNode(Opcodes.ASM9);new ClassReader(b).accept(n,0);return n;}
    static String key(MethodNode m){return m.name+m.desc;}
    static Map<String,MethodNode> methods(ClassNode n){Map<String,MethodNode> r=new TreeMap<>();for(MethodNode m:n.methods)r.put(key(m),m);return r;}
    static byte[] original(ZipFile z,String entry)throws Exception{ZipEntry e=z.getEntry(entry);if(e==null)throw new IOException("Missing original: "+entry);try(InputStream i=z.getInputStream(e)){return i.readAllBytes();}}
    static List<Path> classes(Path p)throws Exception{try(var s=Files.walk(p)){return s.filter(x->Files.isRegularFile(x)&&x.toString().endsWith(".class")).sorted().toList();}}
    static int pos(LabelNode l,Map<LabelNode,Integer> labels){return labels.get(l);}
    static Object value(Object v,Map<LabelNode,Integer> labels){
        if(v instanceof LabelNode l)return "label:"+pos(l,labels);
        if(v instanceof Handle h)return obj("tag",h.getTag(),"owner",h.getOwner(),"name",h.getName(),"descriptor",h.getDesc(),"interface",h.isInterface());
        if(v instanceof org.objectweb.asm.Type t)return "type:"+t.getDescriptor();
        if(v instanceof ConstantDynamic c){List<Object> args=new ArrayList<>();for(int i=0;i<c.getBootstrapMethodArgumentCount();i++)args.add(value(c.getBootstrapMethodArgument(i),labels));return obj("constantDynamic",c.getName(),"descriptor",c.getDescriptor(),"bootstrap",value(c.getBootstrapMethod(),labels),"arguments",args);}
        if(v instanceof List<?> a){List<Object> r=new ArrayList<>();for(Object x:a)r.add(value(x,labels));return r;}
        if(v==null||v instanceof Number||v instanceof String||v instanceof Boolean)return v;
        return v.getClass().getName()+":"+v;
    }
    static Map<String,Object> method(MethodNode m){
        Map<LabelNode,Integer> labels=new IdentityHashMap<>();int pc=0;
        for(AbstractInsnNode i:m.instructions){if(i instanceof LabelNode l)labels.put(l,pc);if(i.getOpcode()>=0)pc++;}
        List<Object> insns=new ArrayList<>(),frames=new ArrayList<>(),handlers=new ArrayList<>();pc=0;
        for(AbstractInsnNode i:m.instructions){
            if(i instanceof FrameNode f){frames.add(obj("atInstruction",pc,"encoding",f.type,"locals",value(f.local,labels),"stack",value(f.stack,labels)));continue;}
            if(i.getOpcode()<0)continue;
            List<Object> a=new ArrayList<>();a.add(i.getOpcode());
            if(i instanceof IntInsnNode x)a.add(x.operand);
            else if(i instanceof VarInsnNode x)a.add(x.var);
            else if(i instanceof TypeInsnNode x)a.add(x.desc);
            else if(i instanceof FieldInsnNode x)a.addAll(List.of(x.owner,x.name,x.desc));
            else if(i instanceof MethodInsnNode x)a.addAll(List.of(x.owner,x.name,x.desc,x.itf));
            else if(i instanceof InvokeDynamicInsnNode x){a.add(x.name);a.add(x.desc);a.add(value(x.bsm,labels));List<Object>b=new ArrayList<>();for(Object v:x.bsmArgs)b.add(value(v,labels));a.add(b);}
            else if(i instanceof JumpInsnNode x)a.add(pos(x.label,labels));
            else if(i instanceof LdcInsnNode x)a.add(value(x.cst,labels));
            else if(i instanceof IincInsnNode x)a.addAll(List.of(x.var,x.incr));
            else if(i instanceof TableSwitchInsnNode x){a.addAll(List.of(x.min,x.max,pos(x.dflt,labels)));List<Integer>b=new ArrayList<>();for(LabelNode l:x.labels)b.add(pos(l,labels));a.add(b);}
            else if(i instanceof LookupSwitchInsnNode x){a.add(pos(x.dflt,labels));a.add(x.keys);List<Integer>b=new ArrayList<>();for(LabelNode l:x.labels)b.add(pos(l,labels));a.add(b);}
            else if(i instanceof MultiANewArrayInsnNode x)a.addAll(List.of(x.desc,x.dims));
            insns.add(a);pc++;
        }
        for(TryCatchBlockNode h:m.tryCatchBlocks)handlers.add(obj("start",pos(h.start,labels),"end",pos(h.end,labels),"handler",pos(h.handler,labels),"type",h.type));
        return obj("name",m.name,"descriptor",m.desc,"access",m.access,"signature",m.signature,"exceptions",m.exceptions,"maxStack",m.maxStack,"maxLocals",m.maxLocals,"instructions",insns,"handlers",handlers,"frames",frames);
    }
    static Map<String,Object> snapshot(ClassNode n){
        List<Object> f=new ArrayList<>(),m=new ArrayList<>(),r=new ArrayList<>(),inner=new ArrayList<>();
        for(FieldNode x:n.fields)f.add(obj("name",x.name,"descriptor",x.desc,"access",x.access,"signature",x.signature,"value",x.value));
        for(MethodNode x:n.methods)m.add(method(x));
        if(n.recordComponents!=null)for(RecordComponentNode x:n.recordComponents)r.add(obj("name",x.name,"descriptor",x.descriptor,"signature",x.signature));
        for(InnerClassNode x:n.innerClasses)inner.add(obj("name",x.name,"outer",x.outerName,"inner",x.innerName,"access",x.access));
        return obj("name",n.name,"version",n.version,"access",n.access,"super",n.superName,"signature",n.signature,"interfaces",n.interfaces,"nestHost",n.nestHostClass,"nestMembers",n.nestMembers,"innerClasses",inner,"recordComponents",r,"fields",f,"methods",m);
    }
    @SuppressWarnings("unchecked") static Map<String,String> strict(byte[] b)throws Exception{
        Class<?> p=Class.forName("RecoveredClassVerifier$Parser");Constructor<?> c=p.getDeclaredConstructor(byte[].class);c.setAccessible(true);Method m=p.getDeclaredMethod("parse");m.setAccessible(true);Object s=m.invoke(c.newInstance((Object)b));Field f=s.getClass().getDeclaredField("facts");f.setAccessible(true);return (Map<String,String>)f.get(s);
    }
    static Object strictDiff(byte[] a,byte[] b){
        try{Map<String,String>x=strict(a),y=strict(b);Set<String>ks=new TreeSet<>(x.keySet());ks.addAll(y.keySet());List<Object>d=new ArrayList<>();int equal=0;for(String k:ks)if(Objects.equals(x.get(k),y.get(k)))equal++;else d.add(obj("fact",k,"original",x.get(k),"candidate",y.get(k)));return obj("parser","UNCHANGED_ORACLE","equalFacts",equal,"allDifferenceCount",d.size(),"allDifferences",d,"originalFacts",x,"candidateFacts",y);}
        catch(Exception e){Throwable t=e;while(t.getCause()!=null)t=t.getCause();return obj("parser","UNCHANGED_ORACLE","status","UNRESOLVED","diagnostic",t.toString(),"differences",null);}
    }
    static void evidence(Path jar,Path dir,Path out)throws Exception{
        List<Object> results=new ArrayList<>();
        try(ZipFile z=new ZipFile(jar.toFile())){for(Path p:classes(dir)){
            String entry=dir.relativize(p).toString().replace('\\','/');byte[]a=original(z,entry),b=Files.readAllBytes(p);ClassNode x=node(a),y=node(b);Map<String,MethodNode> xm=methods(x),ym=methods(y);Set<String>keys=new TreeSet<>(xm.keySet());keys.addAll(ym.keySet());List<Object> comparisons=new ArrayList<>();
            for(String k:keys){MethodNode u=xm.get(k),v=ym.get(k);if(u==null||v==null){comparisons.add(obj("method",k,"originalPresent",u!=null,"candidatePresent",v!=null));continue;}Map<String,Object>s=method(u),t=method(v);List<?>si=(List<?>)s.get("instructions"),ti=(List<?>)t.get("instructions");List<Object>diff=new ArrayList<>();for(int i=0;i<Math.max(si.size(),ti.size());i++){Object sv=i<si.size()?si.get(i):null,tv=i<ti.size()?ti.get(i):null;if(!Objects.equals(sv,tv))diff.add(obj("instructionIndex",i,"original",sv,"candidate",tv));}comparisons.add(obj("method",k,"originalPresent",true,"candidatePresent",true,"sameDeclaration",u.access==v.access&&Objects.equals(u.signature,v.signature)&&Objects.equals(u.exceptions,v.exceptions),"originalInstructionCount",si.size(),"candidateInstructionCount",ti.size(),"instructionDifferences",diff,"handlersEqual",Objects.equals(s.get("handlers"),t.get("handlers")),"framesEqual",Objects.equals(s.get("frames"),t.get("frames"))));}
            results.add(obj("entry",entry,"originalSha256",sha(a),"candidateSha256",sha(b),"originalSnapshot",snapshot(x),"candidateSnapshot",snapshot(y),"physicalMethodComparison",comparisons,"strictParserSupplement",strictDiff(a,b)));
        }}
        write(out,obj("role","READ_ONLY_SUPPLEMENT_NOT_STRICT_REPLACEMENT","allEmittedClasses",results.size(),"targetClassesLoadedOrExecuted",false,"instructionLabels","Opcode ordinals, no byte-offset or name alignment","results",results));
    }
    static List<Handle> handles(MethodNode m,String owner){List<Handle>r=new ArrayList<>();for(AbstractInsnNode i:m.instructions)if(i instanceof InvokeDynamicInsnNode d)for(Object a:d.bsmArgs)if(a instanceof Handle h&&h.getOwner().equals(owner))r.add(h);return r;}
    static void mapping(Path jar,Path dir,Path out,Path basis)throws Exception{
        StringBuilder tsv=new StringBuilder("synthetic-method-names-v1\n");List<Object> reasons=new ArrayList<>();Map<String,String>rules=new LinkedHashMap<>();
        try(ZipFile z=new ZipFile(jar.toFile())){for(Path p:classes(dir)){
            byte[]b=Files.readAllBytes(p);ClassNode y=node(b),x=node(original(z,y.name+".class"));tsv.append("class\t").append(y.name).append('\t').append(sha(b)).append('\n');Map<String,MethodNode>xm=methods(x),ym=methods(y);Deque<String[]>q=new ArrayDeque<>();Set<String>seen=new HashSet<>();for(String k:ym.keySet())if(xm.containsKey(k))q.add(new String[]{k,k});
            while(!q.isEmpty()){String[]pair=q.remove();if(!seen.add(pair[0]+"=>"+pair[1]))continue;MethodNode cm=ym.get(pair[0]),om=xm.get(pair[1]);List<Handle>ch=handles(cm,y.name),oh=handles(om,x.name);if(ch.size()!=oh.size())throw new IllegalArgumentException("Callsite handle count differs: "+Arrays.toString(pair));for(int i=0;i<ch.size();i++){Handle c=ch.get(i),o=oh.get(i);if(!c.getDesc().equals(o.getDesc()))throw new IllegalArgumentException("Helper descriptor mismatch");MethodNode cdecl=ym.get(c.getName()+c.getDesc()),odecl=xm.get(o.getName()+o.getDesc());if(cdecl==null||odecl==null||(cdecl.access&Opcodes.ACC_SYNTHETIC)==0||(odecl.access&Opcodes.ACC_SYNTHETIC)==0||cdecl.access!=odecl.access)throw new IllegalArgumentException("Not a matching existing synthetic declaration");if(!c.getName().equals(o.getName())){String rk=y.name+"\t"+c.getName()+"\t"+c.getDesc(),rv=o.getName();String prior=rules.putIfAbsent(rk,rv);if(prior!=null&&!prior.equals(rv))throw new IllegalArgumentException("Conflicting synthetic mapping");if(prior==null){tsv.append("method\t").append(y.name).append('\t').append(c.getName()).append('\t').append(o.getName()).append('\t').append(c.getDesc()).append('\t').append(String.format("%04x",cdecl.access)).append('\n');reasons.add(obj("owner",y.name,"candidateMethod",c.getName(),"originalMethod",o.getName(),"descriptor",c.getDesc(),"access",cdecl.access,"matchingEnclosingCandidate",pair[0],"matchingEnclosingOriginal",pair[1],"typedHandleOrdinal",i));}}q.add(new String[]{c.getName()+c.getDesc(),o.getName()+o.getDesc()});}}
        }}
        if(rules.isEmpty())throw new IllegalArgumentException("No nonidentity mappings");Files.writeString(out,tsv,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);write(basis,obj("basis","Existing synthetic declarations and ordered typed lambda handles in matching actual methods; recurse through proven helper pairs","mappingCount",rules.size(),"rules",reasons,"transformerReadsOriginal",false));
    }
    static void write(Path p,Object o)throws Exception{Files.writeString(p,json(o)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);}
    static String json(Object o){if(o==null)return "null";if(o instanceof Number||o instanceof Boolean)return o.toString();if(o instanceof String s){StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray())switch(c){case '\\'->b.append("\\\\");case '"'->b.append("\\\"");case '\n'->b.append("\\n");case '\r'->b.append("\\r");case '\t'->b.append("\\t");default->{if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c);}}return b.append('"').toString();}List<String>a=new ArrayList<>();if(o instanceof Map<?,?>m){for(var e:m.entrySet())a.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",a)+"}";}if(o instanceof Collection<?>c){for(Object v:c)a.add(json(v));return "["+String.join(",",a)+"]";}throw new IllegalArgumentException("Not JSON: "+o.getClass());}
    public static void main(String[] a)throws Exception{if(a.length==4&&a[0].equals("evidence"))evidence(Path.of(a[1]),Path.of(a[2]),Path.of(a[3]));else if(a.length==5&&a[0].equals("mapping"))mapping(Path.of(a[1]),Path.of(a[2]),Path.of(a[3]),Path.of(a[4]));else throw new IllegalArgumentException("evidence JAR CLASSES OUT | mapping JAR CLASSES TSV BASIS");}
}
