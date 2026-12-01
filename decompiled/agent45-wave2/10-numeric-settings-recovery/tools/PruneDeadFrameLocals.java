import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

/** Offline candidate-only local liveness. Does not load any candidate or consult an original. */
public final class PruneDeadFrameLocals implements Opcodes {
    static final int MAX_CLASS = 16 << 20, MAX_CLASSES = 4096, MAX_NODES = 200000;
    static final long MAX_BYTES = 256L << 20, MAX_STATE_VALUES = 2000000, MAX_WORK = 20000000, MAX_EDGES = 2000000;
    static long reportCharacters;
    static final String SECOND = "<wide-second>";
    static final class Rejected extends RuntimeException { Rejected(String s) { super(s); } }
    static void need(boolean b, String s) { if (!b) throw new Rejected(s); }
    static Map<String,Object> obj(Object... a) {
        Map<String,Object> m = new LinkedHashMap<>();
        for (int i = 0; i < a.length; i += 2) m.put((String)a[i], a[i+1]);
        return m;
    }
    static String sha(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static String sha(Path p) throws Exception {
        MessageDigest d = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(p)) { byte[] b = new byte[65536]; for (int n; (n = in.read(b)) != -1;) d.update(b,0,n); }
        return HexFormat.of().formatHex(d.digest());
    }
    static String slash(Path p) { return p.toString().replace('\\','/'); }
    static boolean safeEntry(String s) {
        if (!s.endsWith(".class") || s.startsWith("/") || s.contains("\\") || s.contains(":")) return false;
        for (String part : s.split("/", -1)) if (part.isEmpty() || part.equals(".") || part.equals("..")) return false;
        return s.chars().noneMatch(c -> c < 32);
    }
    static SortedMap<String,Path> inputs(Path root) throws Exception {
        need(Files.isDirectory(root), "input is not a directory");
        SortedMap<String,Path> m = new TreeMap<>(); long size = 0;
        try (var walk = Files.walk(root)) {
            for (Path p : (Iterable<Path>)walk::iterator) {
                need(!Files.isSymbolicLink(p), "symlink input rejected: " + p);
                if (Files.isDirectory(p, LinkOption.NOFOLLOW_LINKS)) continue;
                need(Files.isRegularFile(p, LinkOption.NOFOLLOW_LINKS), "nonregular input");
                String s = slash(root.relativize(p)); need(safeEntry(s), "unsafe/nonclass entry " + s);
                long n = Files.size(p); size += n;
                need(n <= MAX_CLASS && size <= MAX_BYTES && m.size() < MAX_CLASSES, "input bound exceeded"); m.put(s,p);
            }
        }
        need(!m.isEmpty(), "no classes selected"); return m;
    }
    static SortedMap<String,String> hashes(SortedMap<String,Path> files) throws Exception {
        SortedMap<String,String> m = new TreeMap<>(); for (var e : files.entrySet()) m.put(e.getKey(),sha(e.getValue())); return m;
    }
    static Path fresh(Path path) throws Exception {
        Path p = path.toAbsolutePath().normalize(); need(!Files.exists(p,LinkOption.NOFOLLOW_LINKS), "existing/stale destination " + p);
        Deque<Path> suffix = new ArrayDeque<>();
        while (!Files.exists(p,LinkOption.NOFOLLOW_LINKS)) { suffix.addFirst(p.getFileName()); p = p.getParent(); need(p != null,"no parent"); }
        p = p.toRealPath(); for (Path s : suffix) p = p.resolve(s); return p;
    }
    static void disjoint(Path a, Path b) { need(!a.startsWith(b) && !b.startsWith(a), "overlapping paths " + a + " / " + b); }
    static Map<String,String> options(String[] args) {
        Map<String,String> o = new LinkedHashMap<>();
        for (int i=0;i<args.length;i++) {
            String k=args[i]; need(Set.of("--input","--output","--report","--expect-input","--source","--encoding","--snapshot","--self-test").contains(k),"unknown option " + k);
            String v;
            if (k.equals("--snapshot") || k.equals("--self-test")) v="true";
            else { need(i+1<args.length,"missing value " + k); v=args[++i]; }
            need(o.put(k,v)==null,"duplicate option " + k);
        }
        return o;
    }
    public static void main(String[] args) {
        try {
            if (args.length == 0 || Arrays.equals(args,new String[]{"--help"})) {
                System.out.println("""
                    Candidate-only offline StackMap local pruning; ASM core/tree/analysis 9.8.
                    Run from workspace root. Every destination must be NEW below fabric-mod/build.
                      --snapshot --input CLASSES --report NEW.tsv
                      --input CLASSES --expect-input SNAPSHOT.tsv --source THIS.java
                        --encoding compact --output NEW_CLASSES --report NEW.json
                      --self-test --source THIS.java --output NEW_FIXTURES --report NEW.json
                    Only compact encoding is supported, uniformly for every frame in an output.
                    No original input, class loading, COMPUTE_FRAMES, COMPUTE_MAXS, or hierarchy lookup.
                    Exit 0: internal byte-preservation/proof checks passed; strict external gate required.
                    Exit 2: rejected (a diagnostic report is written when a validated report path exists).
                    """); return;
            }
            Map<String,String> o=options(args);
            if (o.containsKey("--snapshot")) snapshot(o);
            else if (o.containsKey("--self-test")) selfTest(o);
            else run(o);
        } catch (Exception e) { System.err.println("PruneDeadFrameLocals: " + e.getClass().getSimpleName() + ": " + e.getMessage()); System.exit(2); }
    }
    static Path destination(String s) throws Exception {
        need(s!=null,"missing destination"); Path p=fresh(Path.of(s));
        Path build=Path.of("fabric-mod/build").toRealPath(); need(p.startsWith(build) && !p.equals(build),"destination must be below fabric-mod/build"); return p;
    }
    static void writeNew(Path p,String s) throws Exception { Files.createDirectories(p.getParent()); Files.writeString(p,s,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW); }
    static void snapshot(Map<String,String> o) throws Exception {
        need(o.keySet().equals(Set.of("--snapshot","--input","--report")),"snapshot requires only input and report");
        Path input=Path.of(o.get("--input")).toRealPath(),report=destination(o.get("--report")); disjoint(input,report);
        StringBuilder b=new StringBuilder("# prune-dead-frame-locals-input-v1\n");
        for(var e:hashes(inputs(input)).entrySet()) b.append(e.getValue()).append('\t').append(e.getKey()).append('\n');
        writeNew(report,b.toString()); System.out.println("Input snapshot: " + report);
    }
    static SortedMap<String,String> manifest(Path p) throws Exception {
        need(Files.size(p)<=4*1024*1024,"oversized input manifest"); List<String> lines=Files.readAllLines(p,StandardCharsets.UTF_8);
        need(!lines.isEmpty() && lines.get(0).equals("# prune-dead-frame-locals-input-v1"),"missing/invalid input manifest metadata");
        SortedMap<String,String> m=new TreeMap<>();
        for(int i=1;i<lines.size();i++) {
            String[] a=lines.get(i).split("\t",-1); need(a.length==2 && a[0].matches("[0-9a-f]{64}") && safeEntry(a[1]),"invalid manifest row");
            need(m.put(a[1],a[0])==null,"duplicate manifest entry");
        }
        need(!m.isEmpty() && m.size()<=MAX_CLASSES,"empty/excessive manifest"); return m;
    }
    static void checkSnapshot(Map<String,String> expected,Map<String,String> actual) { need(expected.equals(actual),"stale input snapshot (names or hashes differ)"); }

    // Class-file framing only. Unknown attributes are preserved byte for byte, never reserialized.
    static final class R {
        final byte[] b; final int end; int p;
        R(byte[] b) { this(b,0,b.length); } R(byte[] b,int p,int end) { this.b=b;this.p=p;this.end=end; }
        int u1() { need(p<end,"truncated class/attribute");return b[p++]&255; }
        int u2() { return u1()<<8|u1(); }
        long u4() { return (long)u2()<<16|u2(); }
        R slice(long n) { need(n>=0 && n<=end-p,"truncated/oversized attribute");R r=new R(b,p,p+(int)n);p+=(int)n;return r; }
        void done() { need(p==end,"trailing class/attribute data"); }
    }
    static final class V {
        final int tag,data; final String name;
        V(int t,int d,String n) {tag=t;data=d;name=n;}
        boolean wide() {return tag==3 || tag==4;}
        boolean uninit() {return tag==6 || tag==8;}
        public boolean equals(Object o) {return o instanceof V v && tag==v.tag && (tag==7?Objects.equals(name,v.name):data==v.data);}
        public int hashCode() {return Objects.hash(tag,tag==7?name:data);}
        public String toString() {return switch(tag) {case 0->"TOP";case 1->"INTEGER";case 2->"FLOAT";case 3->"DOUBLE";case 4->"LONG";case 5->"NULL";case 6->"UNINITIALIZED_THIS";case 7->"OBJECT:"+name;default->"UNINITIALIZED@"+data;};}
    }
    static final V TOPV=new V(0,0,null);
    static V simple(int t) {return t==0?TOPV:new V(t,0,null);}
    static final class RF { int pc; List<V> locals,stack; RF(int p,List<V> l,List<V> s) {pc=p;locals=List.copyOf(l);stack=List.copyOf(s);} }
    static final class RM {
        String key; int maxLocals,maxStack,codeStart,codeLength,codeLenPos,tableStart=-1,tableEnd,tableLenPos;
        List<V> initial; final List<RF> frames=new ArrayList<>();
    }
    static final class Raw {
        final byte[] b; final int[] tags; final Object[] cp;
        final Map<String,Integer> classes=new HashMap<>(); final Map<String,RM> methods=new LinkedHashMap<>(); String owner;long expandedFrameSlots;
        Raw(byte[] b) throws Exception {
            this.b=b; need(b.length<=MAX_CLASS,"class size bound");R r=new R(b);need(r.u4()==0xcafebabeL,"bad class magic");
            int minor=r.u2(),major=r.u2();need(major>=51 && major<=69 && minor==0,"unsupported legacy/preview class version");
            int count=r.u2();need(count>0,"empty CP");tags=new int[count];cp=new Object[count];
            for(int i=1;i<count;i++) {
                int t=tags[i]=r.u1();switch(t) {
                    case 1 -> {int n=r.u2();R bytes=r.slice(n);byte[] u=new byte[n+2];u[0]=(byte)(n>>>8);u[1]=(byte)n;System.arraycopy(b,bytes.p,u,2,n);cp[i]=new DataInputStream(new ByteArrayInputStream(u)).readUTF();}
                    case 3,4 -> r.slice(4);
                    case 5,6 -> {r.slice(8);need(++i<count,"wide CP overflow");}
                    case 7,8,16,19,20 -> cp[i]=r.u2();
                    case 9,10,11,12,17,18 -> r.slice(4);
                    case 15 -> r.slice(3);
                    default -> throw new Rejected("unknown CP tag " + t);
                }
            }
            for(int i=1;i<count;i++)if(tags[i]==7)classes.putIfAbsent(cls(i),i);
            r.u2();owner=cls(r.u2());int parent=r.u2();if(parent!=0)cls(parent);
            for(int n=r.u2();n>0;n--)cls(r.u2());
            for(int n=r.u2();n>0;n--) {r.u2();utf(r.u2());utf(r.u2());skipAttrs(r);}
            for(int n=r.u2();n>0;n--) {
                int access=r.u2();String name=utf(r.u2()),desc=utf(r.u2());RM m=new RM();m.key=name+desc;m.initial=initial(access,name,desc);
                need(!methods.containsKey(m.key),"duplicate method");methods.put(m.key,m);boolean code=false;
                for(int a=r.u2();a>0;a--) {
                    String attr=utf(r.u2());int lp=r.p;R s=r.slice(r.u4());
                    if(attr.equals("Code")) {
                        need(!code,"duplicate Code");code=true;m.codeLenPos=lp;m.maxStack=s.u2();m.maxLocals=s.u2();
                        long len=s.u4();need(len>0 && len<=65535,"invalid code length");m.codeStart=s.p;m.codeLength=(int)len;s.slice(len);
                        for(int h=s.u2();h>0;h--)s.slice(8);
                        boolean table=false;
                        for(int ca=s.u2();ca>0;ca--) {
                            String cn=utf(s.u2());int clp=s.p;R c=s.slice(s.u4());
                            if(cn.equals("StackMapTable")) {need(!table,"duplicate StackMapTable");table=true;m.tableLenPos=clp;m.tableStart=c.p;m.tableEnd=c.end;frames(c,m);c.done();}
                        }
                        s.done();need(slotCount(m.initial)<=m.maxLocals,"initial locals overflow");
                    }
                }
                need(code==((access&(ACC_ABSTRACT|ACC_NATIVE))==0),"Code/access mismatch");
            }
            skipAttrs(r);r.done();
        }
        String utf(int i) {need(i>0 && i<tags.length && tags[i]==1,"bad UTF CP reference");return (String)cp[i];}
        String cls(int i) {need(i>0 && i<tags.length && tags[i]==7,"bad class CP reference");return utf((int)cp[i]);}
        void skipAttrs(R r) {for(int n=r.u2();n>0;n--) {utf(r.u2());r.slice(r.u4());}}
        V object(String n) {return new V(7,classes.getOrDefault(n,0),n);}
        List<V> initial(int access,String name,String desc) {
            List<V> l=new ArrayList<>();if((access&ACC_STATIC)==0)l.add(name.equals("<init>")?simple(6):object(owner));
            for(Type t:Type.getArgumentTypes(desc))l.add(switch(t.getSort()) {
                case Type.LONG -> simple(4);case Type.DOUBLE -> simple(3);case Type.FLOAT -> simple(2);
                case Type.OBJECT -> object(t.getInternalName());case Type.ARRAY -> object(t.getDescriptor());default -> simple(1);
            });return l;
        }
        V v(R r) {int t=r.u1();need(t<=8,"bad verification type");if(t==7) {int i=r.u2();return new V(t,i,cls(i));}return t==8?new V(t,r.u2(),null):simple(t);}
        List<V> vs(R r,int n) {List<V> l=new ArrayList<>();for(int i=0;i<n;i++)l.add(v(r));return l;}
        void frames(R r,RM m) {
            int pc=-1;List<V> locals=new ArrayList<>(m.initial);
            for(int n=r.u2();n>0;n--) {
                int tag=r.u1(),delta;List<V> stack=new ArrayList<>();
                if(tag<=63)delta=tag;
                else if(tag<=127) {delta=tag-64;stack.add(v(r));}
                else if(tag==247) {delta=r.u2();stack.add(v(r));}
                else if(tag>=248 && tag<=250) {delta=r.u2();int chop=251-tag;need(locals.size()>=chop,"chop underflow");locals=new ArrayList<>(locals.subList(0,locals.size()-chop));}
                else if(tag==251)delta=r.u2();
                else if(tag>=252 && tag<=254) {delta=r.u2();locals=new ArrayList<>(locals);locals.addAll(vs(r,tag-251));}
                else {need(tag==255,"reserved frame tag");delta=r.u2();locals=vs(r,r.u2());stack=vs(r,r.u2());}
                pc+=delta+1;need(pc>=0 && pc<m.codeLength,"frame offset overflow");
                need(slotCount(locals)<=m.maxLocals && slotCount(stack)<=m.maxStack,"frame exceeds maxima");
                expandedFrameSlots+=slotCount(locals)+slotCount(stack)+1L;
                need(expandedFrameSlots<=MAX_STATE_VALUES,"expanded candidate frame-state bound");
                for(V x:locals)validUninit(x,m);for(V x:stack)validUninit(x,m);
                m.frames.add(new RF(pc,locals,stack));
            }
        }
        void validUninit(V v,RM m) {
            need(v.tag!=6 || m.key.startsWith("<init>("),"uninitializedThis outside constructor");
            if(v.tag==8)need(v.data<m.codeLength && (b[m.codeStart+v.data]&255)==NEW,"uninitialized token does not name NEW");
        }
    }
    static int slotCount(List<V> l) {int s=0;for(V v:l)s+=v.wide()?2:1;return s;}
    static List<String> view(List<V> l) {
        List<String> s=new ArrayList<>();for(V v:l) {String text=v.toString();reportCharacters+=6L*text.length()+32;need(reportCharacters<=(32L<<20),"expanded frame diagnostic bound");s.add(text);if(v.wide())s.add(SECOND);}return s;
    }
    static List<V> trim(List<V> l) {int n=l.size();while(n>0 && l.get(n-1).tag==0)n--;return new ArrayList<>(l.subList(0,n));}

    static final class Live {
        final MethodNode method;final AbstractInsnNode[] nodes;final Map<AbstractInsnNode,Integer> index=new IdentityHashMap<>();
        final List<Set<Integer>> normal=new ArrayList<>(),exceptional=new ArrayList<>(),pred=new ArrayList<>();
        final BitSet[] in,use,def;final Frame<BasicValue>[] analyzed;
        final Map<Integer,List<int[]>> pairs=new HashMap<>();int edges,exceptionEdges;long work,constructionWork;
        Live(String owner,MethodNode m) throws Exception {
            method=m;nodes=m.instructions.toArray();int n=nodes.length;
            need(n>0 && n<=MAX_NODES && (long)n*Math.max(1,m.maxLocals+m.maxStack)<=MAX_STATE_VALUES,"method state bound");
            in=new BitSet[n];use=new BitSet[n];def=new BitSet[n];
            for(int i=0;i<n;i++) {index.put(nodes[i],i);normal.add(new LinkedHashSet<>());exceptional.add(new LinkedHashSet<>());pred.add(new LinkedHashSet<>());in[i]=new BitSet();use[i]=new BitSet();def[i]=new BitSet();}
            for(int i=0;i<n;i++) {
                AbstractInsnNode x=nodes[i];int op=x.getOpcode();need(op!=JSR && op!=RET,"unsupported jsr/ret");
                if(x instanceof JumpInsnNode j) {edge(normal,i,at(j.label));if(op!=GOTO)next(i);}
                else if(x instanceof TableSwitchInsnNode s) {need((long)s.max-s.min+1==s.labels.size(),"malformed tableswitch");edge(normal,i,at(s.dflt));for(LabelNode l:s.labels)edge(normal,i,at(l));}
                else if(x instanceof LookupSwitchInsnNode s) {need(s.keys.size()==s.labels.size(),"malformed lookupswitch");for(int k=1;k<s.keys.size();k++)need(s.keys.get(k)>s.keys.get(k-1),"unordered switch");edge(normal,i,at(s.dflt));for(LabelNode l:s.labels)edge(normal,i,at(l));}
                else if(op!=ATHROW && !(op>=IRETURN && op<=RETURN))next(i);
                if(x instanceof VarInsnNode v) {
                    int width=op==LLOAD || op==DLOAD || op==LSTORE || op==DSTORE?2:1;local(v.var,width);
                    need(op>=ILOAD && op<=ALOAD || op>=ISTORE && op<=ASTORE,"unknown local opcode");
                    (op<=ALOAD?use[i]:def[i]).set(v.var,v.var+width);
                } else if(x instanceof IincInsnNode v) {local(v.var,1);use[i].set(v.var);def[i].set(v.var);}
                if(x instanceof FrameNode f) {
                    need(f.type==F_NEW,"expanded frame expected");int slot=0;List<int[]> wide=new ArrayList<>();
                    for(Object t:f.local) {
                        int width=t.equals(LONG)||t.equals(DOUBLE)?2:1;local(slot,width);
                        if(t.equals(UNINITIALIZED_THIS)||t instanceof LabelNode)use[i].set(slot,slot+width);
                        if(width==2)wide.add(new int[]{slot,slot+1});slot+=width;
                    }
                    pairs.put(i,wide);
                }
            }
            for(TryCatchBlockNode t:m.tryCatchBlocks) {
                int from=at(t.start),to=at(t.end),handler=at(t.handler);need(from<to,"bad handler range");
                for(int i=from;i<to;i++) {need(++constructionWork<=MAX_WORK,"handler expansion bound");if(nodes[i].getOpcode()>=0)edge(exceptional,i,handler);}
            }
            // ASM's BasicVerifier checks instruction/stack categories without resolving or loading classes.
            // It deliberately does not prove full reference assignability or JVM constructor semantics.
            analyzed=new Analyzer<BasicValue>(new BasicVerifier()).analyze(owner,m);
            solve();
        }
        int at(AbstractInsnNode x) {Integer i=index.get(x);need(i!=null,"foreign/missing label");return i;}
        void local(int slot,int width) {need(slot>=0 && slot+width<=method.maxLocals,"local slot exceeds max_locals");}
        void next(int i) {if(i+1<nodes.length)edge(normal,i,i+1);else need(nodes[i].getOpcode()<0,"execution falls off method end");}
        void edge(List<Set<Integer>> graph,int from,int to) {
            if(graph.get(from).add(to)) {pred.get(to).add(from);need(++edges<=MAX_EDGES,"edge bound");if(graph==exceptional)exceptionEdges++;}
        }
        void solve() {
            ArrayDeque<Integer> queue=new ArrayDeque<>();BitSet queued=new BitSet();
            for(int i=nodes.length-1;i>=0;i--) {queue.add(i);queued.set(i);}
            while(!queue.isEmpty()) {
                int i=queue.removeFirst();queued.clear(i);work+=1L+normal.get(i).size()+exceptional.get(i).size()+pred.get(i).size();need(work<=MAX_WORK,"liveness work bound");
                BitSet b=new BitSet();for(int j:normal.get(i))b.or(in[j]);b.andNot(def[i]);
                // A store does not kill a value on the exceptional edge: handlers see pre-instruction locals.
                for(int j:exceptional.get(i))b.or(in[j]);b.or(use[i]);
                for(int[] p:pairs.getOrDefault(i,List.of()))if(b.get(p[0])||b.get(p[1]))b.set(p[0],p[1]+1);
                if(!b.equals(in[i])) {in[i]=b;for(int p:pred.get(i))if(!queued.get(p)) {queued.set(p);queue.addLast(p);}}
            }
            // Independent equation check at the fixpoint; no frame is edited before this succeeds.
            for(int i=0;i<nodes.length;i++) {
                BitSet b=new BitSet();for(int j:normal.get(i))b.or(in[j]);b.andNot(def[i]);for(int j:exceptional.get(i))b.or(in[j]);b.or(use[i]);
                for(int[] p:pairs.getOrDefault(i,List.of()))if(b.get(p[0])||b.get(p[1]))b.set(p[0],p[1]+1);
                need(b.equals(in[i]),"liveness fixpoint audit failed");
            }
        }
    }
    static List<FrameNode> frameNodes(MethodNode m) {List<FrameNode> l=new ArrayList<>();for(AbstractInsnNode n:m.instructions)if(n instanceof FrameNode f)l.add(f);return l;}
    static boolean category(V declared,BasicValue actual) {
        if(actual==null)return false;
        return switch(declared.tag) {
            case 0 -> actual.equals(BasicValue.UNINITIALIZED_VALUE);
            case 1 -> actual.equals(BasicValue.INT_VALUE);
            case 2 -> actual.equals(BasicValue.FLOAT_VALUE);
            case 3 -> actual.equals(BasicValue.DOUBLE_VALUE);
            case 4 -> actual.equals(BasicValue.LONG_VALUE);
            default -> actual.isReference();
        };
    }
    static void declaredCategories(RF declared,FrameNode node,Live live) {
        Frame<BasicValue> actual=live.analyzed[live.at(node)];
        if(actual==null)return; // Structurally retained unreachable blocks have no inferred entry state.
        need(actual.getStackSize()==declared.stack.size(),"candidate declared stack height disagrees with instruction flow");
        for(int i=0;i<declared.stack.size();i++)need(category(declared.stack.get(i),actual.getStack(i)),"candidate declared stack category disagrees with instruction flow");
        int slot=0;
        for(V v:declared.locals) {
            // TOP may intentionally forget a value. Every asserted non-TOP category must be supported.
            if(v.tag!=0)need(category(v,actual.getLocal(slot)),"candidate declared local category disagrees with instruction flow");
            slot+=v.wide()?2:1;
        }
    }
    static void matchFrame(List<V> raw,List<Object> asm,Live live,RM m) {
        need(raw.size()==asm.size(),"raw/ASM frame entry count differs");
        for(int i=0;i<raw.size();i++) {
            V v=raw.get(i);Object a=asm.get(i);
            if(v.tag==7)need(a.equals(v.name),"raw/ASM frame reference differs");
            else if(v.tag==8) {need(a instanceof LabelNode,"raw/ASM uninit differs");int j=live.at((LabelNode)a);while(j<live.nodes.length && live.nodes[j].getOpcode()<0)j++;need(j<live.nodes.length && live.nodes[j].getOpcode()==NEW,"uninit label is not NEW boundary");}
            else need(a.equals(v.tag),"raw/ASM primitive frame differs");
        }
    }
    static void frameMetadata(MethodNode m,Live l) {
        Set<Integer> targets=new HashSet<>();
        for(AbstractInsnNode n:l.nodes) {
            if(n instanceof JumpInsnNode j)targets.add(l.at(j.label));
            else if(n instanceof TableSwitchInsnNode s) {targets.add(l.at(s.dflt));for(LabelNode x:s.labels)targets.add(l.at(x));}
            else if(n instanceof LookupSwitchInsnNode s) {targets.add(l.at(s.dflt));for(LabelNode x:s.labels)targets.add(l.at(x));}
        }
        for(TryCatchBlockNode t:m.tryCatchBlocks)targets.add(l.at(t.handler));
        int first=0;while(first<l.nodes.length && l.nodes[first].getOpcode()<0)first++;
        for(int target:targets) {
            int i=target;boolean frame=false;
            while(i<l.nodes.length && l.nodes[i].getOpcode()<0) {if(l.nodes[i] instanceof FrameNode)frame=true;i++;}
            need(i<l.nodes.length,"branch/handler to code end");need(frame || i==first,"missing required candidate StackMap metadata at branch/handler");
        }
    }
    static byte[] encode(List<RF> frames,List<V> initial) throws Exception {
        ByteArrayOutputStream bytes=new ByteArrayOutputStream();DataOutputStream d=new DataOutputStream(bytes);d.writeShort(frames.size());
        int previousPc=-1;List<V> previous=initial;
        for(RF f:frames) {
            List<V> locals=f.locals,stack=f.stack;int delta=f.pc-previousPc-1;need(delta>=0 && delta<=65535,"bad frame delta");
            int common=0;while(common<previous.size() && common<locals.size() && previous.get(common).equals(locals.get(common)))common++;
            if(locals.equals(previous) && stack.isEmpty()) {if(delta<=63)d.writeByte(delta);else {d.writeByte(251);d.writeShort(delta);}}
            else if(locals.equals(previous) && stack.size()==1) {if(delta<=63)d.writeByte(64+delta);else {d.writeByte(247);d.writeShort(delta);}writeV(d,stack.get(0));}
            else if(stack.isEmpty() && common==locals.size() && previous.size()-locals.size()<=3) {d.writeByte(251-(previous.size()-locals.size()));d.writeShort(delta);}
            else if(stack.isEmpty() && common==previous.size() && locals.size()-previous.size()<=3) {d.writeByte(251+locals.size()-previous.size());d.writeShort(delta);for(int i=previous.size();i<locals.size();i++)writeV(d,locals.get(i));}
            else {d.writeByte(255);d.writeShort(delta);d.writeShort(locals.size());for(V v:locals)writeV(d,v);d.writeShort(stack.size());for(V v:stack)writeV(d,v);}
            previous=locals;previousPc=f.pc;
        }
        return bytes.toByteArray();
    }
    static void writeV(DataOutputStream d,V v) throws Exception {d.writeByte(v.tag);if(v.tag==7 || v.tag==8) {need(v.tag!=7 || v.data>0,"required candidate CONSTANT_Class metadata absent for full/append frame: " + v.name);d.writeShort(v.data);}}
    record Patch(int start,int end,byte[] bytes) { }
    static byte[] u4(long n) throws Exception {need(n>=0 && n<=Integer.MAX_VALUE,"attribute length overflow");ByteArrayOutputStream b=new ByteArrayOutputStream();new DataOutputStream(b).writeInt((int)n);return b.toByteArray();}
    static long getU4(byte[] b,int p) {return ((long)(b[p]&255)<<24)|((long)(b[p+1]&255)<<16)|((b[p+2]&255)<<8)|(b[p+3]&255);}
    static byte[] patches(byte[] b,List<Patch> p) throws Exception {
        p.sort(Comparator.comparingInt(Patch::start));ByteArrayOutputStream out=new ByteArrayOutputStream();int pos=0;
        for(Patch x:p) {need(x.start>=pos && x.end>=x.start && x.end<=b.length,"overlapping/out-of-range patch");out.write(b,pos,x.start-pos);out.write(x.bytes);pos=x.end;}
        out.write(b,pos,b.length-pos);return out.toByteArray();
    }
    static byte[] withoutTables(byte[] b,Raw raw) throws Exception {
        List<Patch> p=new ArrayList<>();for(RM m:raw.methods.values())if(m.tableStart>=0) {
            int len=m.tableEnd-m.tableStart;p.add(new Patch(m.tableLenPos,m.tableStart,new byte[4]));p.add(new Patch(m.tableStart,m.tableEnd,new byte[0]));
            p.add(new Patch(m.codeLenPos,m.codeLenPos+4,u4(getU4(b,m.codeLenPos)-len)));
        }return patches(b,p);
    }
    record Result(byte[] bytes,Map<String,Object> report) { }
    static Result transform(byte[] bytes,String entry) throws Exception {
        Raw raw=new Raw(bytes);need(entry.equals(raw.owner+".class"),"entry/class name mismatch");
        ClassNode c=new ClassNode(ASM9);new ClassReader(bytes).accept(c,ClassReader.EXPAND_FRAMES);
        List<Patch> patches=new ArrayList<>();List<Object> methods=new ArrayList<>();int changed=0,pruned=0;
        for(MethodNode m:c.methods) {
            RM rm=raw.methods.get(m.name+m.desc);need(rm!=null,"ASM/raw method mismatch");
            if((m.access&(ACC_ABSTRACT|ACC_NATIVE))!=0)continue;
            Live live=new Live(c.name,m);frameMetadata(m,live);List<FrameNode> fs=frameNodes(m);need(fs.size()==rm.frames.size(),"ASM/raw frame count differs");
            List<RF> after=new ArrayList<>();List<Object> changes=new ArrayList<>();
            for(int f=0;f<fs.size();f++) {
                RF before=rm.frames.get(f);FrameNode node=fs.get(f);matchFrame(before.locals,node.local,live,rm);matchFrame(before.stack,node.stack,live,rm);declaredCategories(before,node,live);
                BitSet alive=live.in[live.at(node)];List<V> locals=new ArrayList<>();List<Integer> removed=new ArrayList<>();int slot=0;
                BitSet available=new BitSet();int offset=0;
                for(V v:before.locals) {int width=v.wide()?2:1;if(v.tag!=0)available.set(offset,offset+width);offset+=width;}
                BitSet absent=(BitSet)alive.clone();absent.andNot(available);need(absent.isEmpty(),"candidate frame has live TOP/missing local metadata: "+rm.key+" pc="+before.pc+" slots="+absent);
                for(V v:before.locals) {
                    int width=v.wide()?2:1;boolean dead=alive.nextSetBit(slot)<0 || alive.nextSetBit(slot)>=slot+width;
                    if(v.tag!=0 && !v.uninit() && dead) {for(int j=0;j<width;j++)locals.add(TOPV);removed.add(slot);pruned+=width;}
                    else locals.add(v);slot+=width;
                }
                locals=trim(locals);RF next=new RF(before.pc,locals,before.stack);after.add(next);
                need(before.stack.equals(next.stack),"operand stack changed");
                // Retained wide values and all uninitialized tokens are explicit liveness seeds.
                if(!before.locals.equals(locals)) {
                    changed++;changes.add(obj("frame",f,"pc",before.pc,"before_local_slots",view(before.locals),"after_local_slots",view(locals),"live_slots",alive.stream().boxed().toList(),"pruned_start_slots",removed,"stack_slots_unchanged",view(before.stack)));
                }
            }
            if(rm.tableStart>=0) {
                byte[] encoded=encode(after,rm.initial);int oldLength=rm.tableEnd-rm.tableStart;
                patches.add(new Patch(rm.tableStart,rm.tableEnd,encoded));patches.add(new Patch(rm.tableLenPos,rm.tableLenPos+4,u4(encoded.length)));
                patches.add(new Patch(rm.codeLenPos,rm.codeLenPos+4,u4(getU4(bytes,rm.codeLenPos)+encoded.length-oldLength)));
            }
            methods.add(obj("method",rm.key,"nodes",live.nodes.length,"edges",live.edges,"exception_edges",live.exceptionEdges,"fixpoint_work",live.work,"frames",fs.size(),"changes",changes));
        }
        byte[] out=patches(bytes,patches);Raw parsed=new Raw(out);
        byte[] beforeGuard=withoutTables(bytes,raw),afterGuard=withoutTables(out,parsed);
        need(Arrays.equals(beforeGuard,afterGuard),"non-StackMapTable bytes changed");
        // Parse output through ASM again, then rerun the complete liveness proof to check idempotence externally.
        ClassNode verify=new ClassNode(ASM9);new ClassReader(out).accept(verify,ClassReader.EXPAND_FRAMES);
        for(MethodNode m:verify.methods)if((m.access&(ACC_ABSTRACT|ACC_NATIVE))==0) {
            Live l=new Live(verify.name,m);frameMetadata(m,l);List<FrameNode> nodes=frameNodes(m);List<RF> frames=parsed.methods.get(m.name+m.desc).frames;
            for(int f=0;f<nodes.size();f++)declaredCategories(frames.get(f),nodes.get(f),l);
        }
        return new Result(out,obj("entry",entry,"input_sha256",sha(bytes),"output_sha256",sha(out),"only_stackmap_attribute_bytes_and_lengths_changed",true,"non_stackmap_bytes_sha256",sha(beforeGuard),"changed_frames",changed,"pruned_slots",pruned,"methods",methods));
    }
    static Map<String,Object> base(Path source) throws Exception {
        Map<String,Object> deps=new LinkedHashMap<>();
        for(Class<?> c:List.of(ClassReader.class,ClassNode.class,Analyzer.class)) {
            Path p=Path.of(c.getProtectionDomain().getCodeSource().getLocation().toURI()).toRealPath();need(Files.isRegularFile(p),"ASM must come from concrete JARs");deps.put(p.toString(),sha(p));
        }
        return obj("schema","candidate-frame-liveness-v1","source",source.toString(),"source_sha256",sha(source),"java_version",System.getProperty("java.version"),"java_home",System.getProperty("java.home"),"asm_dependencies_sha256",deps,"policy","uniform-compact-v1","constructor_policy","pin UNINITIALIZED_THIS and NEW tokens in every frame, propagate these as liveness uses","exception_policy","every protected executable instruction; pre-instruction locals; no store kill on exceptional edge","original_code_or_frames_consulted",false,"target_class_loading_or_execution",false,"compute_frames_or_maxs",false,"full_jvm_verification",false,"plain_javac_match",false,"source_identity_proven",false,"runtime_equivalence_proven",false,"external_unchanged_strict_oracle_required",true);
    }
    static void run(Map<String,String> o) throws Exception {
        need(o.keySet().equals(Set.of("--input","--output","--report","--expect-input","--source","--encoding")),"required: input output report expect-input source encoding");
        need(o.get("--encoding").equals("compact"),"only the predetermined compact policy is supported");
        Path input=Path.of(o.get("--input")).toRealPath(),manifest=Path.of(o.get("--expect-input")).toRealPath(),source=Path.of(o.get("--source")).toRealPath();
        Path output=destination(o.get("--output")),report=destination(o.get("--report"));
        for(Path p:List.of(input,manifest,source)) {disjoint(output,p);disjoint(report,p);}disjoint(output,report);
        Map<String,Object> r=base(source);List<Object> results=new ArrayList<>();r.put("classes",results);Path staging=null;Exception failed=null;
        Map<String,String> protectedBefore=new TreeMap<>();protectedBefore.put(source.toString(),sha(source));protectedBefore.put(manifest.toString(),sha(manifest));
        @SuppressWarnings("unchecked") Map<String,String> deps=(Map<String,String>)r.get("asm_dependencies_sha256");protectedBefore.putAll(deps);
        r.put("input",input.toString());r.put("output",output.toString());r.put("protected_before",protectedBefore);
        try {
            SortedMap<String,Path> files=inputs(input);SortedMap<String,String> hashes=hashes(files);r.put("input_sha256_before",hashes);
            checkSnapshot(manifest(manifest),hashes);Files.createDirectories(output.getParent());staging=Files.createTempDirectory(output.getParent(),"prune-private-");
            for(var e:files.entrySet()) {
                byte[] bytes=Files.readAllBytes(e.getValue());need(sha(bytes).equals(hashes.get(e.getKey())),"input changed during read");
                Result t=transform(bytes,e.getKey());Result twice=transform(t.bytes,e.getKey());need(Arrays.equals(t.bytes,twice.bytes),"pruning is not idempotent");
                t.report.put("idempotent",true);results.add(t.report);Path target=staging.resolve(e.getKey());Files.createDirectories(target.getParent());Files.write(target,t.bytes,StandardOpenOption.CREATE_NEW);
            }
            SortedMap<String,String> after=hashes(inputs(input));r.put("input_sha256_after",after);checkSnapshot(hashes,after);
            Map<String,String> protectedAfter=new TreeMap<>();for(String p:protectedBefore.keySet())protectedAfter.put(p,sha(Path.of(p)));r.put("protected_after",protectedAfter);need(protectedBefore.equals(protectedAfter),"protected input changed");
            need(!Files.exists(output,LinkOption.NOFOLLOW_LINKS),"output appeared during analysis");Files.move(staging,output);staging=null;
            r.put("protected_inputs_unchanged",true);r.put("status","PRUNED_PENDING_EXTERNAL_STRICT_GATE");
        } catch(Exception e) {failed=e;r.put("status","REJECTED");r.put("error",e.getClass().getSimpleName()+": "+e.getMessage());if(staging!=null)r.put("rejected_private_staging",staging.toString());}
        writeNew(report,json(r)+"\n");System.out.println(r.get("status")+"; classes="+results.size()+"; report="+report);if(failed!=null)throw failed;
    }
    static String json(Object x) {
        if(x==null)return "null";
        if(x instanceof String s) {StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray()) {if(c=='"'||c=='\\')b.append('\\').append(c);else if(c<32 || c>=127)b.append(String.format(Locale.ROOT,"\\u%04x",(int)c));else b.append(c);}return b.append('"').toString();}
        if(x instanceof Number || x instanceof Boolean)return x.toString();
        if(x instanceof Map<?,?> m) {List<String> s=new ArrayList<>();for(var e:m.entrySet())s.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",s)+"}";}
        if(x instanceof Collection<?> c) {List<String> s=new ArrayList<>();for(Object v:c)s.add(json(v));return "["+String.join(",",s)+"]";}
        throw new Rejected("unsupported JSON value");
    }

    interface Test {void run() throws Exception;}
    static void reject(List<Object> tests,String name,Test t) throws Exception {
        try {t.run();}catch(Exception e) {tests.add(obj("test",name,"passed",true,"expected_rejection",e.getClass().getSimpleName()+": "+e.getMessage()));return;}
        throw new Rejected("negative test unexpectedly accepted: "+name);
    }
    static void equal(List<Object> tests,String name,Object wanted,Object actual) {need(Objects.equals(wanted,actual),"test "+name+": expected "+wanted+" got "+actual);tests.add(obj("test",name,"passed",true,"result",String.valueOf(actual)));}
    static MethodVisitor method(ClassWriter w,String name,String desc) {MethodVisitor m=w.visitMethod(ACC_PUBLIC|ACC_STATIC,name,desc,null,null);m.visitCode();return m;}
    static void frame(MethodVisitor m,Object... locals) {m.visitFrame(F_FULL,locals.length,locals,0,new Object[0]);}
    static void end(MethodVisitor m,int stack,int locals) {m.visitMaxs(stack,locals);m.visitEnd();}
    static byte[] fixture() {
        ClassWriter w=new ClassWriter(0);w.visit(V17,ACC_PUBLIC|ACC_SUPER,"fixture/Liveness",null,"java/lang/Object",null);
        MethodVisitor m=method(w,"normal","(II)I");Label a=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,INTEGER,INTEGER);m.visitVarInsn(ILOAD,0);m.visitInsn(IRETURN);end(m,1,2);
        m=method(w,"redefine","(II)I");a=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,INTEGER,INTEGER);m.visitInsn(ICONST_2);m.visitVarInsn(ISTORE,1);m.visitVarInsn(ILOAD,1);m.visitInsn(IRETURN);end(m,1,2);
        m=method(w,"branch","(ZII)I");a=new Label();Label b=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,INTEGER,INTEGER,INTEGER);m.visitVarInsn(ILOAD,0);m.visitJumpInsn(IFEQ,b);m.visitVarInsn(ILOAD,1);m.visitInsn(IRETURN);m.visitLabel(b);frame(m,INTEGER,INTEGER,INTEGER);m.visitVarInsn(ILOAD,2);m.visitInsn(IRETURN);end(m,1,3);
        m=method(w,"loop","(II)I");a=new Label();b=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,INTEGER,INTEGER);m.visitIincInsn(0,-1);m.visitVarInsn(ILOAD,0);m.visitJumpInsn(IFEQ,b);m.visitJumpInsn(GOTO,a);m.visitLabel(b);frame(m,INTEGER,INTEGER);m.visitVarInsn(ILOAD,0);m.visitInsn(IRETURN);end(m,1,2);
        for(boolean table:new boolean[]{true,false}) {
            m=method(w,table?"table":"lookup","(II)I");a=new Label();b=new Label();Label c=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,INTEGER,INTEGER);m.visitVarInsn(ILOAD,0);
            if(table)m.visitTableSwitchInsn(0,0,b,c);else m.visitLookupSwitchInsn(b,new int[]{7},new Label[]{c});
            m.visitLabel(b);frame(m,INTEGER,INTEGER);m.visitInsn(ICONST_0);m.visitInsn(IRETURN);m.visitLabel(c);frame(m,INTEGER,INTEGER);m.visitVarInsn(ILOAD,1);m.visitInsn(IRETURN);end(m,1,2);
        }
        m=method(w,"exception","(ILjava/lang/RuntimeException;)I");a=new Label();b=new Label();Label c=new Label(),d=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,INTEGER,"java/lang/RuntimeException");m.visitTryCatchBlock(a,b,c,"java/lang/RuntimeException");m.visitVarInsn(ALOAD,1);m.visitInsn(ATHROW);m.visitLabel(b);frame(m,INTEGER,"java/lang/RuntimeException");m.visitJumpInsn(GOTO,d);m.visitLabel(c);m.visitFrame(F_FULL,2,new Object[]{INTEGER,"java/lang/RuntimeException"},1,new Object[]{"java/lang/RuntimeException"});m.visitInsn(POP);m.visitVarInsn(ILOAD,0);m.visitInsn(IRETURN);m.visitLabel(d);frame(m,INTEGER,"java/lang/RuntimeException");m.visitInsn(ICONST_0);m.visitInsn(IRETURN);end(m,1,2);
        for(boolean useWide:new boolean[]{true,false}) {
            m=method(w,useWide?"wideLive":"wideDead","(JD)J");a=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,LONG,DOUBLE);if(useWide)m.visitVarInsn(LLOAD,0);else m.visitInsn(LCONST_0);m.visitInsn(LRETURN);end(m,2,4);
        }
        m=method(w,"wideGap","(JDI)D");a=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,LONG,DOUBLE,INTEGER);m.visitVarInsn(DLOAD,2);m.visitInsn(DRETURN);end(m,2,5);
        m=method(w,"wideOverlap","(JI)I");a=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,LONG,INTEGER);m.visitInsn(ICONST_1);m.visitVarInsn(ISTORE,1);m.visitVarInsn(ILOAD,1);m.visitInsn(IRETURN);end(m,1,3);
        m=method(w,"uninit","()Ljava/lang/Object;");a=new Label();b=new Label();m.visitLabel(a);m.visitTypeInsn(NEW,"java/lang/Object");m.visitInsn(DUP);m.visitVarInsn(ASTORE,0);m.visitJumpInsn(GOTO,b);m.visitLabel(b);m.visitFrame(F_FULL,1,new Object[]{a},1,new Object[]{a});m.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);m.visitInsn(ACONST_NULL);m.visitInsn(ARETURN);end(m,2,1);
        m=w.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);m.visitCode();a=new Label();b=new Label();m.visitJumpInsn(GOTO,a);m.visitLabel(a);frame(m,UNINITIALIZED_THIS);m.visitVarInsn(ALOAD,0);m.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);m.visitJumpInsn(GOTO,b);m.visitLabel(b);frame(m,"fixture/Liveness");m.visitInsn(RETURN);end(m,1,1);
        // Local 0 has no future ALOAD here: the receiver lives solely on the stack.
        // Dropping its local UNINITIALIZED_THIS would risk losing flagThisUninit.
        m=w.visitMethod(ACC_PUBLIC,"<init>","(I)V",null,null);m.visitCode();a=new Label();m.visitVarInsn(ALOAD,0);m.visitJumpInsn(GOTO,a);m.visitLabel(a);m.visitFrame(F_FULL,2,new Object[]{UNINITIALIZED_THIS,INTEGER},1,new Object[]{UNINITIALIZED_THIS});m.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);m.visitInsn(RETURN);end(m,1,2);
        w.visitEnd();return w.toByteArray();
    }
    static List<String> locals(Raw r,String key,int frame) {return view(r.methods.get(key).frames.get(frame).locals);}
    static void selfTest(Map<String,String> o) throws Exception {
        need(o.keySet().equals(Set.of("--self-test","--source","--output","--report")),"self-test requires source output report");
        Path output=destination(o.get("--output")),report=destination(o.get("--report")),source=Path.of(o.get("--source")).toRealPath();disjoint(output,report);disjoint(output,source);disjoint(report,source);
        Files.createDirectories(output);List<Object> tests=new ArrayList<>();byte[] raw=fixture();Result result=transform(raw,"fixture/Liveness.class");Raw before=new Raw(raw),after=new Raw(result.bytes);
        equal(tests,"normal preserves live slot and trims dead tail",List.of("INTEGER"),locals(after,"normal(II)I",0));
        equal(tests,"store kills only normal old value",List.of(),locals(after,"redefine(II)I",0));
        equal(tests,"branch union retains both alternatives",List.of("INTEGER","INTEGER","INTEGER"),locals(after,"branch(ZII)I",0));
        equal(tests,"loop backedge and IINC read",List.of("INTEGER"),locals(after,"loop(II)I",0));
        equal(tests,"tableswitch union",List.of("INTEGER","INTEGER"),locals(after,"table(II)I",0));
        equal(tests,"lookupswitch union",List.of("INTEGER","INTEGER"),locals(after,"lookup(II)I",0));
        equal(tests,"exception-only read remains live",List.of("INTEGER","OBJECT:java/lang/RuntimeException"),locals(after,"exception(ILjava/lang/RuntimeException;)I",0));
        equal(tests,"category2 live pair indivisible",List.of("LONG",SECOND),locals(after,"wideLive(JD)J",0));
        equal(tests,"category2 dead pairs removed",List.of(),locals(after,"wideDead(JD)J",0));
        equal(tests,"dead wide pair becomes two TOP slots before live double",List.of("TOP","TOP","DOUBLE",SECOND),locals(after,"wideGap(JDI)D",0));
        equal(tests,"category1 redefinition of wide second half",List.of(),locals(after,"wideOverlap(JI)I",0));
        equal(tests,"NEW token pinned while present on operand stack",locals(before,"uninit()Ljava/lang/Object;",0),locals(after,"uninit()Ljava/lang/Object;",0));
        equal(tests,"constructor flag token pinned",List.of("UNINITIALIZED_THIS"),locals(after,"<init>()V",0));
        equal(tests,"initialized dead constructor receiver may be omitted",List.of(),locals(after,"<init>()V",1));
        equal(tests,"flagThisUninit control: receiver local retained with stack-only future use",List.of("UNINITIALIZED_THIS"),locals(after,"<init>(I)V",0));
        equal(tests,"raw bytes outside StackMapTable preserved",true,Arrays.equals(withoutTables(raw,before),withoutTables(result.bytes,after)));
        equal(tests,"idempotence",true,Arrays.equals(result.bytes,transform(result.bytes,"fixture/Liveness.class").bytes));
        ClassNode cn=new ClassNode(ASM9);new ClassReader(raw).accept(cn,ClassReader.EXPAND_FRAMES);
        MethodNode exceptional=new MethodNode(ASM9,ACC_STATIC,"exceptionStore","(I)I",null,null);LabelNode s=new LabelNode(),e=new LabelNode(),h=new LabelNode();exceptional.instructions.add(s);exceptional.instructions.add(new InsnNode(ICONST_0));exceptional.instructions.add(new VarInsnNode(ISTORE,0));exceptional.instructions.add(e);exceptional.instructions.add(new VarInsnNode(ILOAD,0));exceptional.instructions.add(new InsnNode(IRETURN));exceptional.instructions.add(h);exceptional.instructions.add(new InsnNode(POP));exceptional.instructions.add(new VarInsnNode(ILOAD,0));exceptional.instructions.add(new InsnNode(IRETURN));exceptional.tryCatchBlocks.add(new TryCatchBlockNode(s,e,h,"java/lang/Throwable"));exceptional.maxStack=1;exceptional.maxLocals=1;
        Live live=new Live("fixture/Liveness",exceptional);equal(tests,"exceptional store edge uses pre-store local",true,live.in[2].get(0));
        MethodNode negative=new MethodNode(ASM9,ACC_STATIC,"legacy","()V",null,null);LabelNode label=new LabelNode();negative.instructions.add(new JumpInsnNode(JSR,label));negative.instructions.add(label);negative.instructions.add(new InsnNode(RETURN));negative.maxStack=1;negative.maxLocals=0;
        reject(tests,"jsr fails closed",()->new Live("fixture/Liveness",negative));
        MethodNode ret=new MethodNode(ASM9,ACC_STATIC,"ret","()V",null,null);ret.instructions.add(new VarInsnNode(RET,0));ret.maxStack=0;ret.maxLocals=1;
        reject(tests,"ret fails closed",()->new Live("fixture/Liveness",ret));
        MethodNode underflow=new MethodNode(ASM9,ACC_STATIC,"badStack","()V",null,null);underflow.instructions.add(new InsnNode(POP));underflow.instructions.add(new InsnNode(RETURN));underflow.maxStack=1;underflow.maxLocals=0;
        reject(tests,"malformed operand stack rejected without class loading",()->new Live("fixture/Liveness",underflow));
        MethodNode badSlot=new MethodNode(ASM9,ACC_STATIC,"badLocal","()I",null,null);badSlot.instructions.add(new VarInsnNode(ILOAD,1));badSlot.instructions.add(new InsnNode(IRETURN));badSlot.maxStack=1;badSlot.maxLocals=1;
        reject(tests,"out-of-bounds local rejected",()->new Live("fixture/Liveness",badSlot));
        MethodNode huge=new MethodNode(ASM9,ACC_STATIC,"huge","()V",null,null);huge.maxStack=65535;huge.maxLocals=65535;for(int i=0;i<32;i++)huge.instructions.add(new InsnNode(NOP));huge.instructions.add(new InsnNode(RETURN));
        reject(tests,"bounded analysis rejects excessive state",()->new Live("fixture/Liveness",huge));
        ClassWriter expanded=new ClassWriter(0);expanded.visit(V17,ACC_PUBLIC,"fixture/Expanded",null,"java/lang/Object",null);MethodVisitor em=method(expanded,"expanded","()V");Object[] tops=new Object[65535];Arrays.fill(tops,TOP);
        for(int i=0;i<33;i++) {em.visitLabel(new Label());em.visitFrame(F_FULL,tops.length,tops,0,new Object[0]);em.visitInsn(NOP);}em.visitInsn(RETURN);end(em,0,65535);expanded.visitEnd();byte[] expandedBytes=expanded.toByteArray();
        reject(tests,"compressed frame amplification is bounded before ASM expansion",()->new Raw(expandedBytes));
        MethodNode missing=new MethodNode(ASM9,ACC_STATIC,"missing","()V",null,null);label=new LabelNode();missing.instructions.add(new JumpInsnNode(GOTO,label));missing.instructions.add(label);missing.instructions.add(new InsnNode(RETURN));missing.maxLocals=0;missing.maxStack=0;
        // The implicit initial frame is legal at PC 0 only; place an executable prefix first.
        missing.instructions.insert(new InsnNode(NOP));Live ml=new Live("fixture/Liveness",missing);reject(tests,"missing branch frame metadata",()->frameMetadata(missing,ml));
        MethodNode normal=cn.methods.stream().filter(x->x.name.equals("normal")).findFirst().orElseThrow();frameNodes(normal).get(0).local.set(0,TOP);ClassWriter badWriter=new ClassWriter(0);cn.accept(badWriter);byte[] liveTop=badWriter.toByteArray();
        reject(tests,"dataflow control: live local cannot be TOP",()->transform(liveTop,"fixture/Liveness.class"));
        ClassNode wrongStack=new ClassNode(ASM9);new ClassReader(raw).accept(wrongStack,ClassReader.EXPAND_FRAMES);MethodNode ws=wrongStack.methods.stream().filter(x->x.name.equals("normal")).findFirst().orElseThrow();frameNodes(ws).get(0).stack.add(INTEGER);ClassWriter sw=new ClassWriter(0);wrongStack.accept(sw);byte[] badStackFrame=sw.toByteArray();
        reject(tests,"dataflow control: declared frame stack height must agree",()->transform(badStackFrame,"fixture/Liveness.class"));
        ClassNode wrongCategory=new ClassNode(ASM9);new ClassReader(raw).accept(wrongCategory,ClassReader.EXPAND_FRAMES);MethodNode wc=wrongCategory.methods.stream().filter(x->x.name.equals("normal")).findFirst().orElseThrow();frameNodes(wc).get(0).local.set(0,FLOAT);ClassWriter cw=new ClassWriter(0);wrongCategory.accept(cw);byte[] badCategoryFrame=cw.toByteArray();
        reject(tests,"dataflow control: asserted local categories must agree",()->transform(badCategoryFrame,"fixture/Liveness.class"));
        reject(tests,"missing CONSTANT_Class metadata fails serialization closed",()->encode(List.of(new RF(0,List.of(new V(7,0,"fixture/Missing")),List.of(simple(1)))),List.of()));
        reject(tests,"malformed class truncated",()->new Raw(Arrays.copyOf(raw,raw.length-1)));
        reject(tests,"invalid magic",()->new Raw(new byte[32]));
        reject(tests,"entry identity mismatch",()->transform(raw,"fixture/Other.class"));
        reject(tests,"path traversal",()->need(safeEntry("../escape.class"),"unsafe entry"));
        reject(tests,"existing destination",()->fresh(output));
        reject(tests,"path overlap",()->disjoint(output,output.resolve("child")));
        reject(tests,"stale snapshot hash",()->checkSnapshot(Map.of("fixture/Liveness.class","0".repeat(64)),Map.of("fixture/Liveness.class",sha(raw))));
        reject(tests,"stale snapshot member set",()->checkSnapshot(Map.of("fixture/Missing.class",sha(raw)),Map.of("fixture/Liveness.class",sha(raw))));
        reject(tests,"unknown original option forbidden",()->options(new String[]{"--original","forbidden.jar"}));
        reject(tests,"duplicate CLI option",()->options(new String[]{"--input","a","--input","b"}));
        Path ri=output.resolve("raw/fixture/Liveness.class"),ro=output.resolve("pruned/fixture/Liveness.class");Files.createDirectories(ri.getParent());Files.createDirectories(ro.getParent());Files.write(ri,raw,StandardOpenOption.CREATE_NEW);Files.write(ro,result.bytes,StandardOpenOption.CREATE_NEW);
        Map<String,Object> r=base(source);r.put("status","SELF_TEST_PASSED");r.put("passed",tests.size());r.put("tests",tests);r.put("fixture",result.report);writeNew(report,json(r)+"\n");System.out.println("SELF_TEST_PASSED; tests="+tests.size()+"; report="+report);
    }
}
