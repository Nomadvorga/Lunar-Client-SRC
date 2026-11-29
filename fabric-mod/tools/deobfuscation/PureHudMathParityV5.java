import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.ZipFile;

/**
 * New, finite, DATA-ONLY HUD method evidence. Reuses only the unchanged v4
 * classfile parser, value encoding, SHA and JSON helpers; never its evaluator,
 * main, fixtures or real-method schedule. No target class is defined or loaded.
 * Exact-class tokens are not Java objects, subclasses, or interface instances.
 */
public final class PureHudMathParityV5 {
    static final String H = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/";
    static final String S = H + "OOOIOHCCCRHHIIRHHIORRIOIRORICO";
    static final String C = H + "HRIIORRRCCIIHRRIOHOHHIHROCIOHI";
    static final String EQ = "equals(Ljava/lang/Object;)Z", CAN = "canEqual(Ljava/lang/Object;)Z";
    static final String ROOT = "decompiled/roundtrip-candidates/hud-math-v5";
    static final String BUILD = "fabric-mod/build/hud-math-v5-measurement";
    static final String SOURCE = "fabric-mod/tools/deobfuscation/PureHudMathParityV5.java";
    static final String PARSER = "fabric-mod/tools/deobfuscation/PureHudMathParity.java";
    static final int MAX_STEPS = 256, MAX_DEPTH = 4, MAX_CODE = 512, MAX_STACK = 8, MAX_LOCALS = 4;
    static final long SEED = 0x4855444d41544835L;
    static final String[] FIELDS = {"CRCIHCHCCCHOOOOOIOCHIHOHCCOOCO", "height", "ROOIHORICHHCHCHHIRCRHCCCCCCCOC", "minWidth", "width", "maxWidth"};
    static final String[] GETTERS = {"IRIIRCHIRCRHHOHOIRROCIOHIRHOCR", "getHeight", "HOICRHCCRIHCIRCRRHRRHCRHIOIOIC", "COOHOHORCCRRCRHIHCIIRIRCOIORII", "getWidth", "getMaxWidth"};
    static final Map<String, PureHudMathParity.Val> LITERALS = literals();
    static Map<String, PureHudMathParity.Val> literals() {
        Map<String, PureHudMathParity.Val> m = new LinkedHashMap<>();
        m.put("IROCICCHIROCIHROICHOHIHIIRIHOC()Z", iv(1));
        m.put("CRROORHOCCCIHHRRRRIRIRRCRORORI()F", fv(0x3f000000));
        m.put("HOOOORIHOOCROHICRCIHOIHRHHOHOH()F", fv(0x3fc00000));
        m.put("RICRRCRCOHHIROCOICRCIOOCCCORCI()Z", iv(0));
        m.put("OHCOCROIRIIHCHIIRRRIHHHRCCHCRI()Z", iv(1));
        m.put("ROCOHHCROOHRIRCHICOHIHCRCIHHCO()Z", iv(1));
        m.put("HIRHCOIIOORROHHOOIHOOROHOCCHOC()Z", iv(0));
        m.put("HIOCRRICHHIRIIIOICHCIIIIOORCIO()Z", iv(0));
        return Collections.unmodifiableMap(m);
    }
    static PureHudMathParity.Val iv(int i) { return PureHudMathParity.Val.i(i); }
    static PureHudMathParity.Val fv(int b) { return PureHudMathParity.Val.fbits(b); }
    static PureHudMathParity.Val rv(int token) { return new PureHudMathParity.Val('R', token); }
    static void need(boolean ok, String message) { PureHudMathParity.need(ok, message); }
    static Map<String,Object> map(Object... kv) { return PureHudMathParity.map(kv); }
    static String json(Object o) { return PureHudMathParity.json(o); }
    static void write(Path p, Object o) throws IOException { PureHudMathParity.write(p, o); }
    static String sha(byte[] b) throws Exception { return PureHudMathParity.sha(b); }
    static String hash(Path p) throws Exception { return PureHudMathParity.hashFile(p); }
    static byte[] bytes(int... values) { return PureHudMathParity.bytes(values); }
    static int u(byte[] b, int i) { return PureHudMathParity.u(b, i); }
    static int u2(byte[] b, int i) { return PureHudMathParity.u2(b, i); }
    static final class Limit extends RuntimeException { Limit(String s) { super(s); } }
    static final class TargetException extends RuntimeException {
        final String targetType;
        TargetException(String type) { super(type); targetType=type; }
    }

    record Instruction(int pc, int opcode, int operand, int length) {}
    record Prepared(PureHudMathParity.Method method, List<Instruction> instructions, Map<Integer,Instruction> byPc) {}
    static final class Plan {
        final PureHudMathParity.Model model;
        final Map<String,Prepared> methods = new LinkedHashMap<>();
        Plan(PureHudMathParity.Model m) { model = m; }
    }
    static Set<String> entries(String owner) {
        if (owner.equals(S)) return new LinkedHashSet<>(List.of(EQ, CAN));
        if (owner.equals(C)) return new LinkedHashSet<>(LITERALS.keySet());
        throw new PureHudMathParity.Refused("owner outside exact v5 allowlist");
    }
    static Set<String> closure(String owner) {
        Set<String> keys = entries(owner);
        if (owner.equals(S)) for (String g : GETTERS) keys.add(g + "()I");
        return keys;
    }
    static int getter(String key) {
        for (int i = 0; i < GETTERS.length; i++) if (key.equals(GETTERS[i] + "()I")) return i;
        return -1;
    }
    static Set<Integer> opcodes(String owner, String key) {
        need(closure(owner).contains(key), "method outside exact v5 allowlist");
        if (owner.equals(C)) return key.endsWith("Z") ? Set.of(0x03, 0x04, 0xac) : Set.of(0x12, 0x13, 0xae);
        if (key.equals(CAN)) return Set.of(0x2b, 0xc1, 0xac);
        if (getter(key) >= 0) return Set.of(0x2a, 0xb4, 0xac);
        return Set.of(0x03, 0x04, 0x2a, 0x2b, 0x2c, 0x4d, 0x99, 0x9a, 0x9f, 0xa0, 0xa5, 0xa6, 0xac, 0xb6, 0xc0, 0xc1);
    }
    static boolean branch(int op) { return Set.of(0x99,0x9a,0x9f,0xa0,0xa5,0xa6).contains(op); }
    static boolean terminal(int op) { return op == 0xac || op == 0xae; }
    static List<Instruction> decode(String owner, String key, byte[] code) {
        need(code != null && code.length > 0 && code.length <= MAX_CODE, "Code byte budget");
        Set<Integer> allowed = opcodes(owner,key); List<Instruction> out = new ArrayList<>();
        for (int pc = 0; pc < code.length;) {
            int op = u(code,pc), n = 1, a = 0;
            need(allowed.contains(op), "opcode outside method instruction allowlist at " + pc + ": " + Integer.toHexString(op));
            if (op == 0x12) { n=2; a=u(code,pc+1); }
            else if (branch(op) || Set.of(0x13,0xb4,0xb6,0xc0,0xc1).contains(op)) {
                n=3; a=u2(code,pc+1); if (branch(op)) a=(short)a;
            }
            out.add(new Instruction(pc,op,a,n)); pc+=n;
        }
        return out;
    }
    static final class Types {
        final char[] locals; final List<Character> stack;
        Types(int n) { locals=new char[n]; Arrays.fill(locals,'?'); stack=new ArrayList<>(); }
        Types(Types t) { locals=t.locals.clone(); stack=new ArrayList<>(t.stack); }
        void pop(char c) { need(!stack.isEmpty() && stack.remove(stack.size()-1)==c, "preflight stack type/underflow"); }
        void load(int slot) { need(slot<locals.length && locals[slot]=='R', "uninitialized/wrong local"); stack.add('R'); }
        boolean same(Types t) { return Arrays.equals(locals,t.locals) && stack.equals(t.stack); }
    }
    static Prepared preflight(PureHudMathParity.Model m, String key) {
        need(closure(m.owner()).contains(key), "method outside exact v5 allowlist");
        PureHudMathParity.Method method=m.methods().get(key);
        need(method!=null && method.access()==(key.equals(CAN)?4:1), "selected method access/missing");
        need(method.handlers()==0, "exception handlers unsupported");
        need(method.stack()>=0 && method.stack()<=MAX_STACK && method.locals()>=1 && method.locals()<=MAX_LOCALS,
            "declared stack/local budget");
        List<Instruction> ins=decode(m.owner(),key,method.code()); Map<Integer,Instruction> byPc=new LinkedHashMap<>();
        for(Instruction i:ins) byPc.put(i.pc(),i);
        // Full linear scan precedes flow analysis, including unreachable operands.
        for(Instruction i:ins) {
            int op=i.opcode();
            if(branch(op)) need(byPc.containsKey(i.pc()+i.operand()), "branch target is not instruction boundary");
            if(op==0xc0 || op==0xc1) need(m.pool().owner(i.operand()).equals(S), "type-test owner outside exact size");
            if(op==0xb4) {
                PureHudMathParity.Ref r=m.pool().ref(i.operand()); int g=getter(key);
                need(g>=0 && r.tag()==9 && r.owner().equals(S) && r.name().equals(FIELDS[g]) && r.desc().equals("I"),
                    "getter field owner/name/type outside exact mapping");
            }
            if(op==0xb6) {
                PureHudMathParity.Ref r=m.pool().ref(i.operand());
                need(key.equals(EQ) && r.tag()==10 && r.owner().equals(S) && (r.key().equals(CAN)||getter(r.key())>=0),
                    "invoke outside exact canEqual/getter closure");
            }
            if(op==0x12 || op==0x13) need(m.pool().literal(i.operand(),false).type()=='F', "only float literal permitted");
        }
        if(getter(key)>=0) need(ins.size()==3 && ins.get(0).opcode()==0x2a && ins.get(1).opcode()==0xb4 && ins.get(2).opcode()==0xac,
            "getter grammar must be aload_0/getfield/ireturn");
        if(key.equals(CAN)) need(ins.size()==3 && ins.get(0).opcode()==0x2b && ins.get(1).opcode()==0xc1 && ins.get(2).opcode()==0xac,
            "canEqual grammar must be aload_1/instanceof/ireturn");
        if(m.owner().equals(C)) need(ins.size()==2 && terminal(ins.get(1).opcode()) && !terminal(ins.get(0).opcode()),
            "contract default must be literal/return");
        Types initial=new Types(method.locals()); initial.locals[0]='R';
        if(key.equals(EQ)||key.equals(CAN)) { need(method.locals()>=2,"argument local budget"); initial.locals[1]='R'; }
        Map<Integer,Types> seen=new HashMap<>(); ArrayDeque<Integer> queue=new ArrayDeque<>(); seen.put(0,initial); queue.add(0);
        int visits=0;
        while(!queue.isEmpty()) {
            need(++visits<=MAX_CODE,"preflight state budget"); int pc=queue.remove(); Types t=new Types(seen.get(pc));
            Instruction i=byPc.get(pc); need(i!=null,"flow leaves Code"); int op=i.opcode();
            switch(op) {
                case 0x2a,0x2b,0x2c -> t.load(op-0x2a);
                case 0x4d -> { t.pop('R'); need(t.locals.length>=3,"store local budget"); t.locals[2]='R'; }
                case 0x03,0x04 -> t.stack.add('I');
                case 0x12,0x13 -> t.stack.add('F');
                case 0xc0 -> { t.pop('R'); t.stack.add('R'); }
                case 0xc1 -> { t.pop('R'); t.stack.add('I'); }
                case 0xb4 -> { t.pop('R'); t.stack.add('I'); }
                case 0xb6 -> { if(m.pool().ref(i.operand()).key().equals(CAN)) t.pop('R'); t.pop('R'); t.stack.add('I'); }
                case 0x99,0x9a -> t.pop('I');
                case 0x9f,0xa0 -> { t.pop('I'); t.pop('I'); }
                case 0xa5,0xa6 -> { t.pop('R'); t.pop('R'); }
                case 0xac,0xae -> {
                    char expected=key.endsWith("F")?'F':'I'; need((op==0xae?'F':'I')==expected,"return descriptor mismatch");
                    t.pop(expected); need(t.stack.isEmpty(),"return stack residue");
                }
                default -> throw new PureHudMathParity.Refused("unimplemented preflight instruction");
            }
            need(t.stack.size()<=method.stack() && t.stack.size()<=MAX_STACK,"operand stack budget");
            if(terminal(op)) continue;
            int[] next=branch(op)?new int[]{pc+i.operand(),pc+i.length()}:new int[]{pc+i.length()};
            for(int n:next) {
                need(byPc.containsKey(n),"flow leaves Code"); Types old=seen.get(n);
                if(old==null) { seen.put(n,new Types(t)); queue.add(n); }
                else need(old.same(t),"nonidentical type-state merge refused");
            }
        }
        need(seen.size()==ins.size(),"unreachable instructions refused");
        return new Prepared(method,List.copyOf(ins),Collections.unmodifiableMap(byPc));
    }
    static Plan prepare(PureHudMathParity.Model m) {
        entries(m.owner()); need(m.parent().equals("java/lang/Object"),"class parent outside exact model");
        need(!m.methods().containsKey("<clinit>()V"),"class initialization unsupported");
        if(m.owner().equals(S)) {
            need(m.access()==0x21 && m.interfaces()==0 && m.fields().size()==6,"exact size header/inventory");
            for(String f:FIELDS) {
                PureHudMathParity.Field field=m.fields().get(f);
                need(field!=null && field.access()==2 && field.desc().equals("I"),"exact size field inventory");
            }
        } else need(m.access()==0x601 && m.interfaces()==3 && m.fields().isEmpty(),"exact contract header/inventory");
        Plan p=new Plan(m); for(String key:closure(m.owner())) p.methods.put(key,preflight(m,key)); return p;
    }
    static final class World {
        final int[] left,right;
        World(int[] a,int[] b) { need(a.length==6 && b.length==6,"exact world fields"); left=a.clone();right=b.clone(); }
        Map<String,Object> encoded() { return map("left_exact_size",ints(left),"right_exact_size",ints(right),"null_token",0,"foreign_token",3); }
        int get(int token,int field) { return (token==1?left:right)[field]; }
    }
    static List<String> ints(int[] values) { List<String> out=new ArrayList<>(); for(int v:values)out.add(iv(v).encoded()); return out; }
    static final class Budget {
        int steps,calls,maxDepth; final Set<String> pcs=new TreeSet<>(),edges=new TreeSet<>();
        void step() { if(steps==MAX_STEPS)throw new Limit("steps"); steps++; }
    }
    static PureHudMathParity.Val pop(List<PureHudMathParity.Val> stack,char type) {
        need(!stack.isEmpty(),"runtime stack underflow"); PureHudMathParity.Val v=stack.remove(stack.size()-1);
        need(v.type()==type,"runtime stack type"); return v;
    }
    static boolean size(int token) { return token==1 || token==2; }
    static int ref(PureHudMathParity.Val v) { need(v.type()=='R' && v.bits()>=0 && v.bits()<=3,"unknown reference token"); return (int)v.bits(); }
    static PureHudMathParity.Val eval(Plan p,String key,World w,int receiver,int argument,Budget budget,int depth) {
        if(depth>MAX_DEPTH)throw new Limit("call-depth"); budget.calls++;budget.maxDepth=Math.max(depth,budget.maxDepth);
        need(size(receiver),"entry receiver must be exact size/isolated contract token"); need(argument>=0&&argument<=3,"unknown argument token");
        Prepared pm=p.methods.get(key); need(pm!=null,"unprepared method");
        PureHudMathParity.Val[] locals=new PureHudMathParity.Val[pm.method().locals()]; locals[0]=rv(receiver);
        if(key.equals(EQ)||key.equals(CAN))locals[1]=rv(argument);
        List<PureHudMathParity.Val> stack=new ArrayList<>();int pc=0;
        for(;;) {
            budget.step(); Instruction i=pm.byPc().get(pc);need(i!=null,"unprepared PC");int op=i.opcode(),next=pc+i.length();
            budget.pcs.add(key+"@"+pc);
            switch(op) {
                case 0x2a,0x2b,0x2c -> { PureHudMathParity.Val v=locals[op-0x2a];need(v!=null,"runtime uninitialized local");stack.add(v); }
                case 0x4d -> locals[2]=pop(stack,'R');
                case 0x03,0x04 -> stack.add(iv(op-0x03));
                case 0x12,0x13 -> stack.add(p.model.pool().literal(i.operand(),false));
                case 0xc1 -> stack.add(iv(size(ref(pop(stack,'R')))?1:0));
                case 0xc0 -> { PureHudMathParity.Val v=pop(stack,'R');int token=ref(v);
                    if(token!=0&&!size(token))throw new TargetException("java/lang/ClassCastException");stack.add(v); }
                case 0xb4 -> { int token=ref(pop(stack,'R'));if(token==0)throw new TargetException("java/lang/NullPointerException");need(size(token),"foreign field receiver");
                    stack.add(iv(w.get(token,getter(key)))); }
                case 0xb6 -> {
                    String callee=p.model.pool().ref(i.operand()).key();int arg=callee.equals(CAN)?ref(pop(stack,'R')):0;
                    int token=ref(pop(stack,'R'));if(token==0)throw new TargetException("java/lang/NullPointerException");need(size(token),"foreign invoke receiver");
                    stack.add(eval(p,callee,w,token,arg,budget,depth+1));
                }
                case 0x99,0x9a,0x9f,0xa0,0xa5,0xa6 -> {
                    boolean yes;
                    if(op==0xa5||op==0xa6) { int b=ref(pop(stack,'R')),a=ref(pop(stack,'R'));yes=op==0xa5?a==b:a!=b; }
                    else { int b=op>=0x9f?pop(stack,'I').i():0,a=pop(stack,'I').i();yes=(op==0x99||op==0x9f)?a==b:a!=b; }
                    if(yes)next=pc+i.operand();budget.edges.add(key+"@"+pc+"->"+next);
                }
                case 0xac -> { PureHudMathParity.Val v=pop(stack,'I');if(key.endsWith("Z"))need(v.i()==0||v.i()==1,"nonboolean return");return v; }
                case 0xae -> { return pop(stack,'F'); }
                default -> throw new PureHudMathParity.Refused("unimplemented runtime instruction");
            }
            need(stack.size()<=MAX_STACK,"runtime stack budget");pc=next;
        }
    }
    record Outcome(String returned,String exception,Map<String,Object> state,int steps,int calls,int depth,Set<String> pcs,Set<String> edges) {
        Map<String,Object> encoded() { return map("return",returned,"exception",exception,"state",state,"steps",steps,"calls",calls,"max_depth",depth,"visited",pcs,"branch_edges",edges); }
    }
    static Outcome run(Plan p,String key,World w,int receiver,int argument) {
        Budget b=new Budget();String value=null,exception=null;
        try { value=eval(p,key,w,receiver,argument,b,1).encoded(); }
        catch(TargetException e) { exception=e.targetType; }
        // Refused, Limit and other internal failures are NOT comparable target exceptions.
        return new Outcome(value,exception,w.encoded(),b.steps,b.calls,b.maxDepth,b.pcs,b.edges);
    }
    static boolean same(Outcome a,Outcome b) {
        return Objects.equals(a.returned(),b.returned())&&Objects.equals(a.exception(),b.exception())&&a.state().equals(b.state());
    }
    static final class Comparisons implements AutoCloseable {
        final BufferedWriter writer;int total,failures,maxSteps,maxCalls,maxDepth;final Map<String,Integer> counts=new TreeMap<>();
        final Map<String,Set<String>> pcs=new TreeMap<>(),edges=new TreeMap<>();
        Comparisons(Path path)throws IOException { writer=Files.newBufferedWriter(path,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW); }
        void check(String id,Plan a,Plan b,String key,World w,int receiver,int argument,PureHudMathParity.Val expected)throws IOException {
            Map<String,Object> before=w.encoded();Outcome x=run(a,key,w,receiver,argument),y=run(b,key,w,receiver,argument);
            boolean parity=same(x,y),control=x.exception()==null&&expected.encoded().equals(x.returned())&&before.equals(x.state())&&before.equals(y.state());
            total++;if(!parity||!control)failures++;counts.merge(a.model.owner()+"."+key,1,Integer::sum);
            maxSteps=Math.max(maxSteps,Math.max(x.steps(),y.steps()));maxCalls=Math.max(maxCalls,Math.max(x.calls(),y.calls()));maxDepth=Math.max(maxDepth,Math.max(x.depth(),y.depth()));
            for(String side:List.of("original","candidate")) { Outcome o=side.equals("original")?x:y;String k=side+":"+a.model.owner();
                pcs.computeIfAbsent(k,z->new TreeSet<>()).addAll(o.pcs());edges.computeIfAbsent(k,z->new TreeSet<>()).addAll(o.edges()); }
            writer.write(json(map("case",id,"owner",a.model.owner(),"method",key,"receiver_token",receiver,"argument_token",argument,
                "initial_state",before,"original",x.encoded(),"candidate",y.encoded(),"expected_return",expected.encoded(),"parity",parity,"control",control)));writer.write('\n');
        }
        public void close()throws IOException { writer.close(); }
    }
    static int equalityCases(Comparisons c,Plan a,Plan b)throws IOException {
        int[] edge={0,1,-1,2,-2,Integer.MIN_VALUE,Integer.MIN_VALUE+1,Integer.MAX_VALUE,Integer.MAX_VALUE-1,0x55555555,0xaaaaaaaa,16777217,-16777217,59};
        List<int[]> tuples=new ArrayList<>();for(int n:edge){int[] t=new int[6];Arrays.fill(t,n);tuples.add(t);}
        for(int j=0;j<6;j++)for(int n:edge){int[] t={-31,0,47,Integer.MIN_VALUE,59,16777217};t[j]=n;tuples.add(t);}
        Random r=new Random(SEED);for(int i=0;i<192;i++){int[] t=new int[6];for(int j=0;j<6;j++)t[j]=r.nextInt();tuples.add(t);}
        int caseNo=0;
        for(int[] t:tuples) {
            String id="tuple-"+caseNo++;World w=new World(t,t);
            c.check(id+"/self",a,b,EQ,w,1,1,iv(1));c.check(id+"/null",a,b,EQ,w,1,0,iv(0));
            c.check(id+"/foreign",a,b,EQ,w,1,3,iv(0));c.check(id+"/distinct-equal",a,b,EQ,w,1,2,iv(1));
            for(int token=0;token<4;token++)c.check(id+"/canEqual-"+token,a,b,CAN,w,1,token,iv(size(token)?1:0));
            for(int j=0;j<6;j++) {
                int[] changed=t.clone();changed[j]^=0x80000001;World different=new World(t,changed);
                c.check(id+"/field-"+j,a,b,EQ,different,1,2,iv(0));
                c.check(id+"/field-"+j+"-reverse",a,b,EQ,different,2,1,iv(0));
            }
            int[] complement=t.clone();for(int j=0;j<6;j++)complement[j]=~complement[j];
            c.check(id+"/all-fields-different",a,b,EQ,new World(t,complement),1,2,iv(0));
        }
        return tuples.size();
    }
    static List<Object> planReport(Plan p) throws Exception {
        List<Object> out=new ArrayList<>();for(var e:p.methods.entrySet()) {
            Prepared pm=e.getValue();List<Object> decoded=new ArrayList<>();
            for(Instruction i:pm.instructions()) {
                Map<String,Object> row=map("pc",i.pc(),"opcode",String.format(Locale.ROOT,"%02x",i.opcode()),"operand",i.operand());
                if(i.opcode()==0xb4||i.opcode()==0xb6)row.put("member",p.model.pool().ref(i.operand()).toString());
                if(i.opcode()==0xc0||i.opcode()==0xc1)row.put("type_owner",p.model.pool().owner(i.operand()));
                if(i.opcode()==0x12||i.opcode()==0x13)row.put("literal_raw",p.model.pool().literal(i.operand(),false).encoded());decoded.add(row);
            }
            out.add(map("method",e.getKey(),"new_entry",entries(p.model.owner()).contains(e.getKey()),"preflight","PASS",
                "code_sha256",sha(pm.method().code()),"code_hex",HexFormat.of().formatHex(pm.method().code()),
                "max_stack",pm.method().stack(),"max_locals",pm.method().locals(),"instructions",decoded));
        }return out;
    }
    static PureHudMathParity.Model replace(PureHudMathParity.Model m,String key,byte[] code,int stack,int locals,int handlers) {
        Map<String,PureHudMathParity.Method> methods=new LinkedHashMap<>(m.methods());PureHudMathParity.Method old=methods.get(key);
        methods.put(key,new PureHudMathParity.Method(old.name(),old.desc(),old.access(),stack,locals,code,handlers));
        return new PureHudMathParity.Model(m.owner(),m.parent(),m.access(),m.interfaces(),m.pool(),m.fields(),methods);
    }
    static PureHudMathParity.Model repool(PureHudMathParity.Model m,PureHudMathParity.Pool pool) {
        return new PureHudMathParity.Model(m.owner(),m.parent(),m.access(),m.interfaces(),pool,m.fields(),m.methods());
    }
    static PureHudMathParity.Pool copyPool(PureHudMathParity.Pool p) {
        PureHudMathParity.Pool q=new PureHudMathParity.Pool(p.tags.length);System.arraycopy(p.tags,0,q.tags,0,p.tags.length);System.arraycopy(p.vals,0,q.vals,0,p.vals.length);return q;
    }
    static int refIndex(PureHudMathParity.Model m,int tag,String owner,String name,String desc) { return PureHudMathParity.refIndex(m,tag,owner,name,desc); }
    static List<Object> fixtures(PureHudMathParity.Model sm,PureHudMathParity.Model cm)throws Exception {
        List<Object> out=new ArrayList<>();int si=refIndex(sm,9,S,FIELDS[0],"I"),gi=refIndex(sm,10,S,GETTERS[0],"()I");
        int type=((int[])sm.pool().vals[si])[0],object=-1;
        for(int i=1;i<sm.pool().tags.length;i++)if(sm.pool().tags[i]==7&&sm.pool().owner(i).equals("java/lang/Object"))object=i;
        need(object>0,"Object constant for negative control");
        for(int opcode:new int[]{0xb8,0xb9,0xba,0xbb,0xb5,0xb3,0xc2,0xc3,0xbf,0x60,0x6c,0x00})
            out.add(rejected("forbidden-op-"+Integer.toHexString(opcode),replace(sm,EQ,bytes(opcode,0,1,0x03,0xac),2,3,0),"opcode outside"));
        out.add(rejected("unreachable-external-call",replace(sm,EQ,bytes(0x04,0xac,0xb8,0,1),2,3,0),"opcode outside"));
        out.add(rejected("external-call-after-valid-getter",replace(sm,EQ,bytes(0x2a,0xb6,gi>>8,gi,0xb8,0,1,0xac),2,3,0),"opcode outside"));
        out.add(rejected("unreachable-allowed-instructions",replace(sm,EQ,bytes(0x04,0xac,0x03,0xac),1,3,0),"unreachable"));
        out.add(rejected("branch-into-operand",replace(sm,EQ,bytes(0x2a,0x2b,0xa6,0,1,0x04,0xac),2,3,0),"instruction boundary"));
        out.add(rejected("truncated-instruction",replace(sm,EQ,bytes(0xb6,0),2,3,0),"truncated instruction"));
        out.add(rejected("wrong-stack-type",replace(sm,EQ,bytes(0x2a,0xac),1,3,0),"stack type/underflow"));
        out.add(rejected("uninitialized-local",replace(sm,EQ,bytes(0x2c,0x2a,0xa6,0,5,0x04,0xac,0x03,0xac),2,3,0),"uninitialized"));
        out.add(rejected("exception-table",replace(sm,EQ,bytes(0x04,0xac),1,3,1),"handlers"));
        out.add(rejected("stack-budget",replace(sm,EQ,sm.methods().get(EQ).code(),MAX_STACK+1,3,0),"stack/local budget"));
        out.add(rejected("local-budget",replace(sm,EQ,sm.methods().get(EQ).code(),2,MAX_LOCALS+1,0),"stack/local budget"));
        out.add(rejected("code-budget",replace(sm,EQ,new byte[MAX_CODE+1],2,3,0),"Code byte budget"));
        out.add(rejected("foreign-type-test",replace(sm,CAN,bytes(0x2b,0xc1,object>>8,object,0xac),1,2,0),"type-test owner"));
        out.add(rejected("foreign-checkcast",replace(sm,EQ,bytes(0x2b,0xc0,object>>8,object,0x4d,0x04,0xac),1,3,0),"type-test owner"));
        // A real Methodref with wrong name/descriptor is refused before any evaluation.
        int objectInit=refIndex(sm,10,"java/lang/Object","<init>","()V");
        out.add(rejected("foreign-methodref",replace(sm,EQ,bytes(0x2a,0xb6,objectInit>>8,objectInit,0xac),2,3,0),"invoke outside"));
        int otherField=refIndex(sm,9,S,FIELDS[1],"I");
        out.add(rejected("getter-wrong-same-owner-field",replace(sm,GETTERS[0]+"()I",bytes(0x2a,0xb4,otherField>>8,otherField,0xac),1,1,0),"exact mapping"));
        PureHudMathParity.Pool changed=copyPool(sm.pool());int[] fieldRef=((int[])changed.vals[si]).clone();fieldRef[0]=object;changed.vals[si]=fieldRef;
        out.add(rejected("getter-foreign-owner",repool(sm,changed),"exact mapping"));
        changed=copyPool(sm.pool());int[] methodRef=((int[])changed.vals[gi]).clone();methodRef[0]=object;changed.vals[gi]=methodRef;
        out.add(rejected("foreign-owner-existing-getter-signature",repool(sm,changed),"invoke outside"));
        out.add(rejected("owner-not-selected",new PureHudMathParity.Model("not/Allowed",sm.parent(),sm.access(),0,sm.pool(),sm.fields(),sm.methods()),"owner outside"));
        Map<String,PureHudMathParity.Method> missing=new LinkedHashMap<>(sm.methods());missing.remove(CAN);
        out.add(rejected("missing-call-closure",new PureHudMathParity.Model(S,sm.parent(),sm.access(),0,sm.pool(),sm.fields(),missing),"access/missing"));
        Map<String,PureHudMathParity.Method> badAccess=new LinkedHashMap<>(sm.methods());PureHudMathParity.Method eq=sm.methods().get(EQ);
        badAccess.put(EQ,new PureHudMathParity.Method(eq.name(),eq.desc(),9,eq.stack(),eq.locals(),eq.code(),0));
        out.add(rejected("static-selected-method",new PureHudMathParity.Model(S,sm.parent(),sm.access(),0,sm.pool(),sm.fields(),badAccess),"access/missing"));
        World w=new World(new int[6],new int[6]);
        Plan loop=prepare(replace(sm,EQ,bytes(0x2a,0x2b,0xa6,0xff,0xfe,0x04,0xac),2,3,0));Budget budget=new Budget();String why=null;
        try{eval(loop,EQ,w,1,0,budget,1);}catch(Limit e){why=e.getMessage();}
        need("steps".equals(why)&&budget.steps==MAX_STEPS,"step limit must abort");
        out.add(map("id","accepted-typed-backedge-stops-at-budget","passed",true,"completed_steps",budget.steps,"limit",why,
            "code_hex","2a2ba6fffe04ac","counted_as_target_exception",false));
        why=null;try{eval(prepare(sm),EQ,w,1,1,new Budget(),MAX_DEPTH+1);}catch(Limit e){why=e.getMessage();}
        need("call-depth".equals(why),"call depth guard");out.add(map("id","call-depth-guard","passed",true,"limit",why));
        byte[] mutated=eq.code().clone();need(mutated[mutated.length-2]==4,"expected equality true suffix");mutated[mutated.length-2]=3;
        Plan baseline=prepare(sm),mutant=prepare(replace(sm,EQ,mutated,eq.stack(),eq.locals(),0));
        Outcome a=run(baseline,EQ,w,1,2),b=run(mutant,EQ,w,1,2);need(!same(a,b),"changed-equality detector");
        out.add(map("id","valid-equality-body-mutation-detected","passed",true,"baseline",a.encoded(),"mutant",b.encoded(),"mutant_code_hex",HexFormat.of().formatHex(mutated)));
        String scale="CRROORHOCCCIHHRRRRIRIRRCRORORI()F";PureHudMathParity.Method lm=cm.methods().get(scale);
        int literal=decode(C,scale,lm.code()).get(0).operand();Plan cp=prepare(cm);
        int[][] rawPairs={{0,0x80000000},{0x7fc12345,0x7fc54321},{0x7fc12345,0xffc12345}};
        for(int j=0;j<rawPairs.length;j++) {
            PureHudMathParity.Pool ap=copyPool(cm.pool()),bp=copyPool(cm.pool());ap.vals[literal]=rawPairs[j][0];bp.vals[literal]=rawPairs[j][1];
            a=run(prepare(repool(cm,ap)),scale,w,1,0);b=run(prepare(repool(cm,bp)),scale,w,1,0);need(!same(a,b),"raw float detector");
            out.add(map("id","raw-float-pair-"+j,"passed",true,"left",a.encoded(),"right",b.encoded(),"synthetic_only",true));
        }
        // Synthetic literal paths exercise transport, not arithmetic or real-method NaN inputs.
        changed=copyPool(cm.pool());changed.vals[literal]=0x80000000;
        a=run(cp,scale,w,1,0);b=run(prepare(repool(cm,changed)),scale,w,1,0);need(!same(a,b),"changed scale detector");
        out.add(map("id","valid-scale-literal-mutation-detected","passed",true,"baseline",a.encoded(),"mutant",b.encoded()));
        return out;
    }
    static Map<String,Object> rejected(String id,PureHudMathParity.Model model,String expected)throws Exception {
        String actual=null;try{prepare(model);}catch(PureHudMathParity.Refused e){actual=e.getMessage();}
        need(actual!=null&&actual.contains(expected),"negative control "+id+" actual="+actual+" expected="+expected);
        Map<String,Object> code=new TreeMap<>();for(String k:closure(model.owner().equals("not/Allowed")?S:model.owner())){
            PureHudMathParity.Method m=model.methods().get(k);if(m!=null)code.put(k,HexFormat.of().formatHex(m.code()));}
        return map("id",id,"passed",true,"expected_rejection",expected,"actual_rejection",actual,"evaluated_instructions",0,"method_code",code);
    }
    static byte[] entry(ZipFile zip,String name,String expected)throws Exception {
        var e=zip.getEntry(name);need(e!=null,"missing pinned archive entry: "+name);byte[] b;
        try(InputStream in=zip.getInputStream(e)){b=PureHudMathParity.bounded(in);}need(sha(b).equals(expected),"input entry SHA differs: "+name);return b;
    }
    static List<Object> coverage(Plan p,Comparisons c,String side) {
        List<Object> rows=new ArrayList<>();Set<String> seen=c.pcs.getOrDefault(side+":"+p.model.owner(),Set.of()),edges=c.edges.getOrDefault(side+":"+p.model.owner(),Set.of());
        for(var e:p.methods.entrySet()) {List<String> missed=new ArrayList<>(),missedEdges=new ArrayList<>();
            for(Instruction i:e.getValue().instructions()) {String at=e.getKey()+"@"+i.pc();if(!seen.contains(at))missed.add(at);
                if(branch(i.opcode()))for(int next:new int[]{i.pc()+i.operand(),i.pc()+i.length()})if(!edges.contains(at+"->"+next))missedEdges.add(at+"->"+next);}
            rows.add(map("method",e.getKey(),"unvisited_instructions",missed,"unvisited_branch_edges",missedEdges));}
        return rows;
    }
    public static void main(String[] args)throws Exception {
        need(args.length==4&&args[0].equals("--root")&&args[2].equals("--output"),"usage --root ROOT --output FRESH_OWNED_BUILD_CHILD");
        Path root=Path.of(args[1]).toRealPath(),output=Path.of(args[3]).toAbsolutePath().normalize(),base=root.resolve(BUILD).normalize();
        need(output.startsWith(base)&&!output.equals(base)&&!Files.exists(output),"fresh owned build child required");
        for(Path p=output;p!=null&&!p.equals(root);p=p.getParent())need(!Files.isSymbolicLink(p),"symbolic link output refused");
        need(hash(root.resolve("lunar-original.jar")).equals("6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"),"original archive SHA");
        need(hash(root.resolve(PARSER)).equals("895f093fb3ed2ef55fda382154caa05f944b712eae627d00220329ee63efd574"),"unchanged v4 parser/helper SHA");
        byte[] so,sr,co,cr;
        try(ZipFile z=new ZipFile(root.resolve(ROOT+"/inputs/target-inputs.zip").toFile())) {
            so=entry(z,"original/"+S+".class","6196ff22e89a6d8e6317c19da2cf04aa2bc071fcda17a9c95dc65a047f942bf3");
            sr=entry(z,"candidate/"+S+".class","181d1e879fa344f667966c286e9285e5c401e395c17eab7e1da56453b15df853");
            co=entry(z,"original/"+C+".class","04da9b3b920f1535e13bb46b1ada20ff5dd469a90e0109142019da7859f6bd6c");
            cr=entry(z,"candidate/"+C+".class","6e380d9c2d1e15b880bc424e829834ff0cc94f3e7731d0c71425a2001e899bf6");
        }
        PureHudMathParity.Model sm=PureHudMathParity.parse(so),sc=PureHudMathParity.parse(sr),cm=PureHudMathParity.parse(co),cc=PureHudMathParity.parse(cr);
        need(sm.owner().equals(S)&&sc.owner().equals(S)&&cm.owner().equals(C)&&cc.owner().equals(C),"exact pinned owners");
        Plan a=prepare(sm),b=prepare(sc),d=prepare(cm),e=prepare(cc);
        // ALL 32 selected bodies (including old getter closure) preflight before any real evaluation.
        Files.createDirectories(output);
        write(output.resolve("preflight.json"),map("all_selected_bodies_preflighted_before_evaluation",true,"original_size",planReport(a),"candidate_size",planReport(b),"original_contract",planReport(d),"candidate_contract",planReport(e)));
        List<Object> controls=fixtures(sm,cm);write(output.resolve("negative-controls.json"),map("status","PASS","count",controls.size(),"controls",controls));
        Comparisons comparisons=new Comparisons(output.resolve("comparisons.jsonl"));int tuples;
        try(comparisons) {
            tuples=equalityCases(comparisons,a,b);
            World empty=new World(new int[6],new int[6]);for(var literal:LITERALS.entrySet())comparisons.check("contract-default/"+literal.getKey(),d,e,literal.getKey(),empty,1,0,literal.getValue());
        }
        write(output.resolve("coverage.json"),map("original_size",coverage(a,comparisons,"original"),"candidate_size",coverage(b,comparisons,"candidate"),
            "original_contract",coverage(d,comparisons,"original"),"candidate_contract",coverage(e,comparisons,"candidate")));
        Map<String,Object> report=map("schema","pure-hud-math-v5","status",comparisons.failures==0?"PASS":"FAIL","partial_puremethod_parity",comparisons.failures==0,
            "new_entry_methods",10,"new_class_not_in_v4",C,"entry_owners",List.of(S,C),"old_getter_dependencies",6,"preflight_bodies_both_sides",32,
            "finite_size_tuples",tuples,"comparisons",comparisons.total,"failures",comparisons.failures,"negative_controls",controls.size(),
            "method_comparison_counts",comparisons.counts,"max_observed_steps",comparisons.maxSteps,"max_observed_calls",comparisons.maxCalls,"max_observed_depth",comparisons.maxDepth,
            "budgets",map("classfile_bytes",65536,"constant_pool_slots",512,"code_bytes",MAX_CODE,"local_slots",MAX_LOCALS,"stack_words",MAX_STACK,"steps",MAX_STEPS,"call_depth",MAX_DEPTH,"receiver_objects",2,"fields_per_object",6,"writes",0),
            "seed_hex",Long.toHexString(SEED),"helper_source_sha256",hash(root.resolve(SOURCE)),"unchanged_parser_source_sha256",hash(root.resolve(PARSER)),
            "input_provenance_sha256",hash(root.resolve(ROOT+"/inputs/provenance.json")),"target_classes_loaded_or_executed",false,"target_compilations",0,
            "strict_oracle_invocations",0,"new_ordinary_matches",0,"new_adapted_matches",0,"JVM_verified",false,"exhaustive",false,"runtime_equivalence",false,"whole_client_parity",false,
            "scope","New equals/canEqual for two exact isolated size tokens/null/foreign; eight literal-return HUD contract defaults. Six old getters are call closure only. No v4 entry schedule replay.",
            "limits",List.of("No subclasses or overridden virtual/interface dispatch; contract defaults are interpreted directly, never through an implementation.",
                "canEqual(false) for an exact-size argument cannot occur in this closed domain; the corresponding equals branch is unvisited and reported.",
                "No allocation, constructor, writes, static state, external calls, native, reflection, target class loading or dependency resolution.",
                "No numeric arithmetic opcodes admitted; full-width signed int equality does not overflow. Float literal returns use raw bits. NaN payload/sign and signed-zero controls are synthetic transport only.",
                "Target exceptions in actual finite cases are all null; NPE/CCE handling is outside the real observed paths.",
                "Parser reads classfiles as data; class attributes/StackMapTable are not structurally validated and existing strict failures remain unchanged.",
                "No authentic saved candidate bytecode exists for the prior resolution helper; it is excluded rather than synthesized."),
            "host",map("java_version",System.getProperty("java.version"),"vm",System.getProperty("java.vm.name"),"arch",System.getProperty("os.arch")),
            "evidence_sha256",map("comparisons.jsonl",hash(output.resolve("comparisons.jsonl")),"preflight.json",hash(output.resolve("preflight.json")),
                "negative-controls.json",hash(output.resolve("negative-controls.json")),"coverage.json",hash(output.resolve("coverage.json"))));
        write(output.resolve("report.json"),report);System.out.println(json(map("status",report.get("status"),"comparisons",comparisons.total,"failures",comparisons.failures,"negative_controls",controls.size(),"report_sha256",hash(output.resolve("report.json")))));
        if(comparisons.failures!=0)throw new AssertionError("finite parity/control failure");
    }
}
