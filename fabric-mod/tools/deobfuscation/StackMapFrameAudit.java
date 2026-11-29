import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.*;
import java.util.stream.Stream;
import javax.tools.ToolProvider;

/** Offline, deliberately non-verifying StackMapTable diagnostic. JDK 17+, no dependencies. */
public final class StackMapFrameAudit {
    static final int MAX_CLASS = 16 * 1024 * 1024, MAX_ENTRIES = 100_000;
    static final long MAX_INPUT = 512L * 1024 * 1024;
    static final int MAX_STATE_SLOTS = 1_000_000, MAX_INSTRUCTIONS = 1_000_000;
    static final String SECOND = "<category2-second>";
    static final class Issue extends RuntimeException {
        final boolean unsupported;
        Issue(String message) { this(message, false); }
        Issue(String message, boolean unsupported) { super(message); this.unsupported = unsupported; }
    }
    static void need(boolean ok, String message) { if (!ok) throw new Issue(message); }
    static void unsupported(String message) { throw new Issue(message, true); }
    static Map<String,Object> obj(Object... pairs) {
        Map<String,Object> result = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) result.put((String)pairs[i], pairs[i+1]);
        return result;
    }
    static final class R {
        final byte[] bytes; final int end; int p;
        R(byte[] bytes) { this(bytes, 0, bytes.length); }
        R(byte[] bytes, int p, int end) { this.bytes=bytes; this.p=p; this.end=end; }
        void available(int n) { need(n >= 0 && n <= end-p, "truncated classfile/attribute"); }
        int u1() { available(1); return bytes[p++] & 255; }
        int u2() { return (u1()<<8) | u1(); }
        long u4() { return ((long)u2()<<16) | u2(); }
        int s4() { return (int)u4(); }
        R slice(long n) { need(n >= 0 && n <= end-p, "truncated or oversized attribute"); R r=new R(bytes,p,p+(int)n); p+=(int)n; return r; }
        void skip(int n) { available(n); p+=n; }
        void done() { need(p==end, "trailing classfile/attribute bytes"); }
    }
    static final class CP {
        final int[] tags; final Object[] values; final List<int[]> bootstraps = new ArrayList<>();
        final Map<Integer,Object> memo = new HashMap<>(); final Set<Integer> active = new HashSet<>();
        CP(R r) throws IOException {
            int count=r.u2(); need(count>0,"empty constant pool"); tags=new int[count]; values=new Object[count];
            for (int i=1; i<count; i++) {
                int t=tags[i]=r.u1();
                switch(t) {
                    case 1 -> {
                        int length=r.u2(); r.available(length);
                        byte[] encoded=new byte[length+2]; encoded[0]=(byte)(length>>>8); encoded[1]=(byte)length;
                        System.arraycopy(r.bytes,r.p,encoded,2,length); r.skip(length);
                        try { values[i]=new DataInputStream(new ByteArrayInputStream(encoded)).readUTF(); }
                        catch(UTFDataFormatException e) { throw new Issue("invalid modified UTF-8 constant"); }
                    }
                    case 3,4 -> values[i]=r.u4();
                    case 5,6 -> { values[i]=List.of(r.u4(),r.u4()); need(i+1<count,"wide constant at end of pool"); i++; }
                    case 7,8,16,19,20 -> values[i]=new int[]{r.u2()};
                    case 9,10,11,12,17,18 -> values[i]=new int[]{r.u2(),r.u2()};
                    case 15 -> values[i]=new int[]{r.u1(),r.u2()};
                    default -> unsupported("unknown constant-pool tag "+t);
                }
            }
        }
        int tag(int i) { need(i>0 && i<tags.length && tags[i]!=0,"invalid constant-pool index "+i); return tags[i]; }
        void expect(int i,int... allowed) { int t=tag(i); for(int a:allowed) if(t==a)return; throw new Issue("constant-pool kind mismatch at "+i); }
        int[] pair(int i) { tag(i); need(values[i] instanceof int[],"constant-pool reference expected"); return (int[])values[i]; }
        String utf(int i) { expect(i,1); return (String)values[i]; }
        String cls(int i) { expect(i,7); String n=utf(pair(i)[0]); className(n,true); return n; }
        String desc(int i) { expect(i,9,10,11,17,18); int nt=pair(i)[1]; expect(nt,12); return utf(pair(nt)[1]); }
        void validate() {
            for(int i=1;i<tags.length;i++) {
                int t=tags[i]; if(t==0)continue;
                switch(t) {
                    case 7 -> cls(i);
                    case 8 -> utf(pair(i)[0]);
                    case 16 -> descriptor(utf(pair(i)[0]),true);
                    case 19,20 -> unsupported("module/package constant");
                    case 9,10,11 -> { cls(pair(i)[0]); expect(pair(i)[1],12); descriptor(desc(i),t!=9); }
                    case 12 -> { utf(pair(i)[0]); utf(pair(i)[1]); }
                    case 17,18 -> {
                        expect(pair(i)[1],12); descriptor(desc(i),t==18);
                        need(pair(i)[0]<bootstraps.size(),"invalid bootstrap index");
                    }
                    case 15 -> {
                        int[] v=pair(i); need(v[0]>=1 && v[0]<=9,"invalid method-handle kind");
                        if(v[0]<=4)expect(v[1],9); else if(v[0]==9)expect(v[1],11);
                        else if(v[0]==6 || v[0]==7)expect(v[1],10,11); else expect(v[1],10);
                    }
                }
            }
        }
        Object symbol(int i,int depth) {
            need(depth<32,"constant-pool resolution depth bound");
            if(memo.containsKey(i))return memo.get(i);
            int t=tag(i); need(active.add(i),"cyclic constant/bootstrap reference"); Object result;
            try {
                if(t==1 || t>=3 && t<=6)result=List.of(t,values[i]);
                else {
                    int[] p=pair(i);
                    if(t==17 || t==18) {
                        need(p[0]<bootstraps.size(),"invalid bootstrap index"); List<Object> b=new ArrayList<>();
                        for(int ref:bootstraps.get(p[0]))b.add(symbol(ref,depth+1));
                        result=List.of(t,b,symbol(p[1],depth+1));
                    } else if(t==15)result=List.of(t,p[0],symbol(p[1],depth+1));
                    else { List<Object> a=new ArrayList<>(); a.add(t); for(int ref:p)a.add(symbol(ref,depth+1)); result=a; }
                }
                memo.put(i,result); return result;
            } finally { active.remove(i); }
        }
    }
    static void className(String s, boolean array) {
        if(array && s.startsWith("[")) { descriptor(s,false); return; }
        need(!s.isEmpty() && !s.startsWith("/") && !s.endsWith("/") && !s.contains("//"),"invalid class name");
        for(char c:s.toCharArray())need(".;[".indexOf(c)<0 && c!=0,"invalid class name");
    }
    static String type(String s,int[] p,boolean allowVoid) {
        need(p[0]<s.length(),"truncated descriptor"); int start=p[0]; char c=s.charAt(p[0]++);
        if("BCISZ".indexOf(c)>=0)return "INTEGER";
        if(c=='J')return "LONG"; if(c=='D')return "DOUBLE"; if(c=='F')return "FLOAT";
        if(c=='V' && allowVoid)return "VOID";
        if(c=='L') {
            int end=s.indexOf(';',p[0]); need(end>p[0],"invalid object descriptor");
            String n=s.substring(p[0],end); className(n,false); p[0]=end+1; return "OBJECT:"+n;
        }
        if(c=='[') {
            int dimensions=1; while(p[0]<s.length() && s.charAt(p[0])=='[') { p[0]++; dimensions++; }
            need(dimensions<=255,"too many array dimensions"); type(s,p,false); return "OBJECT:"+s.substring(start,p[0]);
        }
        throw new Issue("invalid descriptor type");
    }
    static List<String> descriptor(String s,boolean method) {
        int[] p={0}; List<String> args=new ArrayList<>();
        if(method) {
            need(!s.isEmpty() && s.charAt(p[0]++)=='(',"invalid method descriptor");
            while(p[0]<s.length() && s.charAt(p[0])!=')')args.add(type(s,p,false));
            need(p[0]<s.length() && s.charAt(p[0]++)==')',"invalid method descriptor"); type(s,p,true);
            need(slots(args).size()<=255,"too many parameter slots");
        } else type(s,p,false);
        need(p[0]==s.length(),"trailing descriptor text"); return args;
    }
    static List<String> slots(List<String> entries) {
        List<String> result=new ArrayList<>();
        for(String t:entries) { result.add(t); if(t.equals("LONG") || t.equals("DOUBLE"))result.add(SECOND); }
        return result;
    }
    record Ref(int index) {} record Target(int pc) {} record Ins(int opcode,List<Object> operands) {}
    record Frame(int pc,int index,int tag,List<String> locals,List<String> stack) {
        Map<String,Object> view() { return obj("pc",pc,"instruction_index",index,"encoding_tag",tag,"locals_slots",locals,"stack_slots",stack); }
    }
    static final class Method {
        final String name,desc; final int flags;
        String status="PARSED",error=""; boolean code,table;
        int maxLocals,maxStack,codeLength,codeStart,codeLengthPos,codeAttributeLengthPos;
        int tableStart=-1,tableEnd=-1,tableLengthPos=-1,tableHeader=-1,codeAttributeCountPos=-1;
        byte[] tableBytes=new byte[0]; List<String> initial;
        final List<Ins> instructions=new ArrayList<>(); final Map<Integer,Integer> boundaries=new HashMap<>();
        final List<Frame> frames=new ArrayList<>(); final List<List<Object>> handlers=new ArrayList<>();
        final List<Object> encodedFrames=new ArrayList<>();
        Method(String n,String d,int f,String owner) {
            name=n;desc=d;flags=f; initial=new ArrayList<>();
            need(!n.isEmpty(),"empty method name");
            if(!n.equals("<init>") && !n.equals("<clinit>"))for(char c:n.toCharArray())need(".;[/<>".indexOf(c)<0,"invalid method name");
            if(n.equals("<init>"))need((f&8)==0 && d.endsWith(")V"),"invalid constructor declaration");
            if(n.equals("<clinit>"))need((f&8)!=0 && d.equals("()V"),"invalid class initializer declaration");
            if((f&8)==0)initial.add(n.equals("<init>")?"UNINITIALIZED_THIS":"OBJECT:"+owner);
            initial.addAll(descriptor(d,true));
            need(slots(initial).size()<=255,"method parameter slots including receiver exceed 255");
        }
        String key() { return name+desc; }
        int index(int pc,boolean end) {
            need(pc>=0 && (pc<codeLength || end && pc==codeLength) && boundaries.containsKey(pc),"offset is not an instruction boundary: "+pc);
            return boundaries.get(pc);
        }
        List<Object> canonical(CP cp) {
            List<Object> out=new ArrayList<>();
            for(Ins ins:instructions) {
                List<Object> ops=new ArrayList<>();
                for(Object o:ins.operands)ops.add(o instanceof Ref r?cp.symbol(r.index,0):o instanceof Target t?List.of("target",index(t.pc,false)):o);
                out.add(List.of(ins.opcode,ops));
            }
            return out;
        }
        Map<String,Object> meta() {
            List<Object> expanded=new ArrayList<>();for(Frame f:frames)expanded.add(List.of(f.index,f.locals,f.stack));
            return obj("parse_status",status,"error",error,"has_code",code,"stack_map_table_present",table,
                "explicit_frames",frames.size(),"instruction_count",instructions.size(),"max_locals",maxLocals,"max_stack",maxStack,"initial_locals_slots",slots(initial),
                "raw_table_sha256",table?sha(tableBytes):null,"resolved_frame_encoding_sha256",sha(json(encodedFrames).getBytes(StandardCharsets.UTF_8)),
                "expanded_explicit_frames_sha256",sha(json(expanded).getBytes(StandardCharsets.UTF_8)));
        }
    }
    static final class Parsed {
        String name,status="PARSED",error="",sha256; int major,minor,stateSlots,instructionCount;
        CP cp; final SortedMap<String,Method> methods=new TreeMap<>();
        Parsed(byte[] bytes) { sha256=sha(bytes); parse(bytes); }
        void parse(byte[] bytes) {
            try {
                need(bytes.length<=MAX_CLASS,"class exceeds 16 MiB bound"); R r=new R(bytes);
                need(r.u4()==0xcafebabeL,"invalid classfile magic"); minor=r.u2();major=r.u2();
                if(major<45 || major>69 || !(minor==0 || major==45 && minor<=3))unsupported("unsupported version/preview "+major+"."+minor);
                cp=new CP(r); int flags=r.u2(); if((flags&0x8000)!=0)unsupported("module class");
                name=cp.cls(r.u2()); className(name,false); int parent=r.u2(); if(parent!=0)cp.cls(parent);
                for(int n=r.u2();n>0;n--)cp.cls(r.u2());
                Set<String> fields=new HashSet<>();
                for(int n=r.u2();n>0;n--) { r.u2(); String f=cp.utf(r.u2()),d=cp.utf(r.u2()); descriptor(d,false); need(fields.add(f+":"+d),"duplicate field"); skipAttributes(r,"field"); }
                for(int n=r.u2();n>0;n--) {
                    int access=r.u2(); String mn=cp.utf(r.u2()),md=cp.utf(r.u2());
                    Method m=new Method(mn,md,access,name); need(methods.put(m.key(),m)==null,"duplicate method"); boolean seen=false;
                    for(int a=r.u2();a>0;a--) {
                        String an=cp.utf(r.u2()); int lp=r.p; R attr=r.slice(r.u4());
                        if(an.equals("Code")) {
                            need(!seen,"duplicate Code attribute"); seen=true;m.code=true;m.codeAttributeLengthPos=lp;
                            try { code(attr,m); attr.done(); }
                            catch(Issue e) { m.status=e.unsupported?"UNSUPPORTED":"INVALID";m.error=e.getMessage(); }
                        } else need(!an.equals("StackMapTable"),"misplaced StackMapTable");
                    }
                    need(seen==((access&(0x100|0x400))==0),"Code presence conflicts with abstract/native flags");
                }
                boolean bootstrap=false;
                for(int a=r.u2();a>0;a--) {
                    String an=cp.utf(r.u2()); R attr=r.slice(r.u4());
                    need(!an.equals("StackMapTable") && !an.equals("Code"),"misplaced code attribute");
                    if(an.equals("BootstrapMethods")) {
                        need(!bootstrap,"duplicate BootstrapMethods"); bootstrap=true;
                        for(int n=attr.u2();n>0;n--) {
                            int ref=attr.u2();cp.expect(ref,15);int[] b=new int[attr.u2()+1];b[0]=ref;
                            for(int i=1;i<b.length;i++) { b[i]=attr.u2();cp.expect(b[i],3,4,5,6,7,8,15,16,17); }
                            cp.bootstraps.add(b);
                        }
                        attr.done();
                    }
                }
                r.done();cp.validate();
            } catch(Issue e) { status=e.unsupported?"UNSUPPORTED":"INVALID";error=e.getMessage(); }
            catch(IOException e) { status="INVALID";error=e.toString(); }
        }
        void skipAttributes(R r,String where) {
            for(int n=r.u2();n>0;n--) { String an=cp.utf(r.u2());r.slice(r.u4());need(!an.equals("Code") && !an.equals("StackMapTable"),"misplaced code attribute in "+where); }
        }
        void code(R r,Method m) {
            m.maxStack=r.u2();m.maxLocals=r.u2();need(slots(m.initial).size()<=m.maxLocals,"initial locals exceed max_locals");
            m.codeLengthPos=r.p;long length=r.u4();need(length>0 && length<=65535,"invalid Code length");
            R c=r.slice(length);m.codeStart=c.p;m.codeLength=(int)length;
            while(c.p<c.end) {
                need(++instructionCount<=MAX_INSTRUCTIONS,"instruction budget exceeded");
                int pc=c.p-m.codeStart,op=c.u1();need(op<=201,"reserved opcode "+op);
                if(op==168 || op==169 || op==201)unsupported("legacy jsr/ret subroutine");
                m.boundaries.put(pc,m.instructions.size());List<Object> operands=new ArrayList<>();
                switch(op) {
                    case 16 -> operands.add((int)(byte)c.u1());
                    case 17 -> operands.add((int)(short)c.u2());
                    case 18,19,20 -> {
                        int ref=op==18?c.u1():c.u2();cp.expect(ref,3,4,5,6,7,8,15,16,17);int tag=cp.tag(ref);
                        boolean wide=tag==5 || tag==6 || tag==17 && (cp.desc(ref).equals("J") || cp.desc(ref).equals("D"));
                        need(wide==(op==20),"ldc category mismatch");operands.add(new Ref(ref));
                    }
                    case 21,22,23,24,25,54,55,56,57,58 -> { int slot=c.u1();local(m,slot,width(op));operands.add(slot); }
                    case 132 -> { int slot=c.u1();local(m,slot,1);operands.add(slot);operands.add((int)(byte)c.u1()); }
                    case 153,154,155,156,157,158,159,160,161,162,163,164,165,166,167,198,199 -> operands.add(new Target(pc+(short)c.u2()));
                    case 200 -> operands.add(new Target(pc+c.s4()));
                    case 170,171 -> {
                        while(((c.p-m.codeStart)&3)!=0)need(c.u1()==0,"nonzero switch padding");operands.add(new Target(pc+c.s4()));
                        if(op==170) {
                            int low=c.s4(),high=c.s4();long count=(long)high-low+1;
                            need(count>0 && count<=(c.end-c.p)/4,"invalid tableswitch count");operands.add(low);operands.add(high);
                            for(int i=0;i<count;i++)operands.add(new Target(pc+c.s4()));
                        } else {
                            int count=c.s4(),previous=0;need(count>=0 && count<=(c.end-c.p)/8,"invalid lookupswitch count");
                            for(int i=0;i<count;i++) { int k=c.s4();need(i==0 || k>previous,"unordered switch keys");previous=k;operands.add(k);operands.add(new Target(pc+c.s4())); }
                        }
                    }
                    case 178,179,180,181 -> { int ref=c.u2();cp.expect(ref,9);operands.add(new Ref(ref)); }
                    case 182,183,184,185 -> {
                        int ref=c.u2();if(op==185)cp.expect(ref,11);else if((op==183 || op==184) && major>=52)cp.expect(ref,10,11);else cp.expect(ref,10);
                        descriptor(cp.desc(ref),true);operands.add(new Ref(ref));
                        if(op==185) { int count=c.u1();need(c.u1()==0 && count==slots(descriptor(cp.desc(ref),true)).size()+1,"invalid invokeinterface operands");operands.add(count); }
                    }
                    case 186 -> { int ref=c.u2();cp.expect(ref,18);need(c.u2()==0,"invalid invokedynamic reserved operands");operands.add(new Ref(ref)); }
                    case 187,189,192,193,197 -> {
                        int ref=c.u2();String cn=cp.cls(ref);need(op!=187 || !cn.startsWith("["),"new targets array");operands.add(new Ref(ref));
                        if(op==197) { int d=c.u1(),available=0;while(available<cn.length() && cn.charAt(available)=='[')available++;need(d>0 && d<=available,"invalid multianewarray dimensions");operands.add(d); }
                    }
                    case 188 -> { int t=c.u1();need(t>=4 && t<=11,"invalid newarray type");operands.add(t); }
                    case 196 -> {
                        int modified=c.u1();if(modified==169)unsupported("wide legacy ret");
                        need(modified>=21 && modified<=25 || modified>=54 && modified<=58 || modified==132,"invalid wide opcode");
                        int slot=c.u2();local(m,slot,width(modified));operands.add(modified);operands.add(slot);if(modified==132)operands.add((int)(short)c.u2());
                    }
                    default -> {
                        if(op>=26 && op<=45)local(m,(op-26)%4,((op-26)/4==1 || (op-26)/4==3)?2:1);
                        if(op>=59 && op<=78)local(m,(op-59)%4,((op-59)/4==1 || (op-59)/4==3)?2:1);
                    }
                }
                m.instructions.add(new Ins(op==19?18:op,operands));
            }
            m.boundaries.put(m.codeLength,m.instructions.size());
            for(Ins ins:m.instructions)for(Object o:ins.operands)if(o instanceof Target t)m.index(t.pc,false);
            for(int n=r.u2();n>0;n--) {
                int from=r.u2(),to=r.u2(),handler=r.u2(),type=r.u2();need(from<to,"empty/reversed exception handler");
                String catchType=type==0?"":cp.cls(type);if(type!=0)className(catchType,false);
                m.handlers.add(List.of(m.index(from,false),m.index(to,true),m.index(handler,false),catchType));
            }
            m.codeAttributeCountPos=r.p;
            for(int n=r.u2();n>0;n--) {
                int header=r.p;String an=cp.utf(r.u2());int lp=r.p;R attr=r.slice(r.u4());need(!an.equals("Code"),"nested Code attribute");
                if(an.equals("StackMapTable")) {
                    need(!m.table,"duplicate StackMapTable");if(major<50)unsupported("StackMapTable before version 50");
                    m.table=true;m.tableHeader=header;m.tableLengthPos=lp;m.tableStart=attr.p;m.tableEnd=attr.end;
                    m.tableBytes=Arrays.copyOfRange(attr.bytes,attr.p,attr.end);frames(attr,m);attr.done();
                }
            }
        }
        void frames(R r,Method m) {
            List<String> locals=new ArrayList<>(m.initial);int previous=-1;
            for(int n=r.u2();n>0;n--) {
                int tag=r.u1(),delta;List<String> stack=new ArrayList<>(),encodedLocals=new ArrayList<>();
                if(tag<=63)delta=tag;
                else if(tag<=127) { delta=tag-64;stack.add(vtype(r,m)); }
                else if(tag==247) { delta=r.u2();stack.add(vtype(r,m)); }
                else if(tag>=248 && tag<=250) { delta=r.u2();int chop=251-tag;need(chop<=locals.size(),"chop frame removes nonexistent locals");locals=new ArrayList<>(locals.subList(0,locals.size()-chop)); }
                else if(tag==251)delta=r.u2();
                else if(tag>=252 && tag<=254) { delta=r.u2();locals=new ArrayList<>(locals);for(int i=0;i<tag-251;i++) { String t=vtype(r,m);locals.add(t);encodedLocals.add(t); } }
                else if(tag==255) { delta=r.u2();locals=new ArrayList<>();for(int i=r.u2();i>0;i--)locals.add(vtype(r,m));encodedLocals.addAll(locals);for(int i=r.u2();i>0;i--)stack.add(vtype(r,m)); }
                else throw new Issue("reserved stack map frame tag "+tag);
                long offset=(long)previous+delta+1;need(offset<m.codeLength,"frame offset outside Code");previous=(int)offset;
                int index=m.index(previous,false);List<String> localSlots=slots(locals),stackSlots=slots(stack);
                need(localSlots.size()<=m.maxLocals,"frame locals exceed max_locals");need(stackSlots.size()<=m.maxStack,"frame stack exceeds max_stack");
                stateSlots+=localSlots.size()+stackSlots.size()+1;need(stateSlots<=MAX_STATE_SLOTS,"expanded frame state budget exceeded");
                m.frames.add(new Frame(previous,index,tag,List.copyOf(localSlots),List.copyOf(stackSlots)));
                // Preserve compression form, but resolve pool references and PCs. Raw bytes are separately hashed.
                int form=tag<=63?0:tag<=127?64:tag;
                m.encodedFrames.add(List.of(form,index,List.copyOf(encodedLocals),List.copyOf(stack)));
            }
        }
        String vtype(R r,Method m) {
            int tag=r.u1();return switch(tag) {
                case 0 -> "TOP";case 1 -> "INTEGER";case 2 -> "FLOAT";case 3 -> "DOUBLE";case 4 -> "LONG";case 5 -> "NULL";
                case 6 -> { need(m.name.equals("<init>"),"uninitializedThis outside constructor");yield "UNINITIALIZED_THIS"; }
                case 7 -> "OBJECT:"+cp.cls(r.u2());
                case 8 -> { int pc=r.u2(),index=m.index(pc,false);need(m.instructions.get(index).opcode==187,"uninitialized offset does not name new");yield "UNINITIALIZED@"+index; }
                default -> throw new Issue("invalid verification_type_info tag "+tag);
            };
        }
    }
    static int width(int op) { return op==22 || op==24 || op==55 || op==57?2:1; }
    static void local(Method m,int slot,int width) { need(slot+width<=m.maxLocals,"local index exceeds max_locals"); }
    static Map<Integer,Frame> byIndex(Method m) { Map<Integer,Frame> out=new TreeMap<>();for(Frame f:m.frames)need(out.put(f.index,f)==null,"duplicate frame instruction index");return out; }
    static boolean trailingTopOnly(List<String> a,List<String> b) {
        int n=Math.min(a.size(),b.size());if(!a.subList(0,n).equals(b.subList(0,n)))return false;
        List<String> longer=a.size()>b.size()?a:b;return a.size()!=b.size() && longer.subList(n,longer.size()).stream().allMatch("TOP"::equals);
    }
    static Map<String,Object> compareMethod(Method a,Method b,CP acp,CP bcp) {
        Method m=a==null?b:a;Map<String,Object> out=obj("name",m.name,"descriptor",m.desc,"original",a==null?null:a.meta(),"recompiled",b==null?null:b.meta());
        if(a==null || b==null) { out.put("status",a==null?"MISSING_ORIGINAL_METHOD":"MISSING_RECOMPILED_METHOD");return out; }
        if(!a.status.equals("PARSED") || !b.status.equals("PARSED")) { out.put("status","UNAVAILABLE");return out; }
        if(a.code!=b.code) { out.put("status","CODE_PRESENCE_DIFFERENT");return out; }
        if(!a.code) { out.put("status","NO_CODE");return out; }
        boolean instructionsEqual;
        try { instructionsEqual=a.canonical(acp).equals(b.canonical(bcp)); }
        catch(Issue e) { out.put("status","UNAVAILABLE");out.put("comparison_error",e.getMessage());return out; }
        out.put("canonical_instructions_equal",instructionsEqual);out.put("exception_tables_equal",a.handlers.equals(b.handlers));
        if(!instructionsEqual) { out.put("status","INSTRUCTION_STREAM_DIFFERENT");return out; }
        boolean initialEqual=slots(a.initial).equals(slots(b.initial));
        boolean limitsEqual=a.maxLocals==b.maxLocals && a.maxStack==b.maxStack;
        out.put("initial_locals_equal",initialEqual);out.put("code_limits_equal",limitsEqual);
        boolean encodingEqual=a.table==b.table && Arrays.equals(a.tableBytes,b.tableBytes);
        boolean resolvedEncodingEqual=a.table==b.table && a.encodedFrames.equals(b.encodedFrames);
        out.put("raw_table_encoding_equal",encodingEqual);
        out.put("resolved_table_encoding_equal",resolvedEncodingEqual);
        List<Object> differences=new ArrayList<>();Map<Integer,Frame> af=byIndex(a),bf=byIndex(b);Set<Integer> indices=new TreeSet<>(af.keySet());indices.addAll(bf.keySet());
        int equal=0,localDiff=0,stackDiff=0,missing=0,topDiff=0;
        for(int i:indices) {
            Frame x=af.get(i),y=bf.get(i);String kind;
            if(x==null || y==null) { kind=x==null?"MISSING_ORIGINAL_FRAME":"MISSING_RECOMPILED_FRAME";missing++; }
            else {
                boolean le=x.locals.equals(y.locals),se=x.stack.equals(y.stack);
                if(le && se) { equal++;continue; }
                if(!le)localDiff++;if(!se)stackDiff++;
                if(!le && se && trailingTopOnly(x.locals,y.locals)) { kind="TRAILING_TOP_EXTENT_DIFFERENT";topDiff++; }
                else kind=!le && !se?"LOCALS_AND_STACK_DIFFERENT":!le?"LOCALS_DIFFERENT":"STACK_DIFFERENT";
            }
            differences.add(obj("instruction_index",i,"kind",kind,"original",x==null?null:x.view(),"recompiled",y==null?null:y.view()));
        }
        boolean expandedEqual=initialEqual && differences.isEmpty();out.put("expanded_frames_equal",expandedEqual);
        out.put("frame_counts",obj("equal_pairs",equal,"locals_different_pairs",localDiff,"stack_different_pairs",stackDiff,"missing_positions",missing,"trailing_top_extent_pairs",topDiff));
        out.put("frame_differences",differences);
        out.put("status",!initialEqual?"INITIAL_LOCALS_DIFFERENT":!differences.isEmpty()?"EXPANDED_FRAMES_DIFFERENT":!limitsEqual?"CODE_LIMITS_DIFFERENT":!a.handlers.equals(b.handlers)?"EXCEPTION_TABLE_DIFFERENT":encodingEqual?"EXPANDED_EQUAL_SAME_ENCODING":a.table!=b.table?"EXPANDED_EQUAL_TABLE_PRESENCE_DIFFERENT":resolvedEncodingEqual?"EXPANDED_EQUAL_REINDEXED_ENCODING":"EXPANDED_EQUAL_COMPRESSION_DIFFERENT");
        return out;
    }
    static Map<String,Object> compareClass(String entry,byte[] original,byte[] recompiled) {
        Parsed a=original==null?null:new Parsed(original),b=new Parsed(recompiled);
        Map<String,Object> out=obj("entry",entry,"original_sha256",a==null?null:a.sha256,"recompiled_sha256",b.sha256,
                "original_parse_status",a==null?"MISSING":a.status,"recompiled_parse_status",b.status,
                "original_error",a==null?"original entry absent":a.error,"recompiled_error",b.error);
        if(a==null || !a.status.equals("PARSED") || !b.status.equals("PARSED")) { out.put("status","UNAVAILABLE");return out; }
        if(!entry.equals(a.name+".class") || !entry.equals(b.name+".class")) { out.put("status","CLASS_NAME_MISMATCH");return out; }
        Set<String> keys=new TreeSet<>(a.methods.keySet());keys.addAll(b.methods.keySet());List<Object> methods=new ArrayList<>();
        for(String key:keys)methods.add(compareMethod(a.methods.get(key),b.methods.get(key),a.cp,b.cp));
        out.put("status","AUDITED");out.put("original_version",List.of(a.major,a.minor));out.put("recompiled_version",List.of(b.major,b.minor));out.put("methods",methods);return out;
    }
    static byte[] bounded(InputStream in) throws IOException { try(in) { byte[] bytes=in.readNBytes(MAX_CLASS+1);need(bytes.length<=MAX_CLASS,"class exceeds 16 MiB bound");return bytes; } }
    static String sha(byte[] bytes) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
        catch(Exception e) { throw new IllegalStateException(e); }
    }
    static String fileSha(Path path) throws Exception {
        MessageDigest md=MessageDigest.getInstance("SHA-256");try(InputStream in=Files.newInputStream(path)) { byte[] b=new byte[65536];for(int n;(n=in.read(b))!=-1;)md.update(b,0,n); }return HexFormat.of().formatHex(md.digest());
    }
    static Map<String,Object> base() { return obj("schema","stack-map-frame-audit-v1","diagnostic_only",true,"strict_match_proven",false,"whole_client_parity",false,"runtime_tested",false,"jvm_type_verification_performed",false); }
    static Map<String,Object> audit(Path jar,Path classes) throws Exception {
        need(Files.isRegularFile(jar),"original JAR missing");need(Files.isDirectory(classes),"recompiled classes directory missing");
        List<Path> paths,allPaths;
        try(Stream<Path> walk=Files.walk(classes,128)) { allPaths=walk.limit(MAX_ENTRIES+1L).toList(); }
        need(allPaths.size()<=MAX_ENTRIES,"candidate directory entry bound exceeded");
        for(Path p:allPaths)need(!(Files.isDirectory(p,LinkOption.NOFOLLOW_LINKS) && classes.relativize(p).getNameCount()>=128),"candidate directory depth bound exceeded");
        paths=allPaths.stream().filter(p->p.toString().endsWith(".class")).sorted().toList();
        need(!paths.isEmpty() && paths.size()<=MAX_ENTRIES,"empty/oversized recompiled class scope");
        Map<String,Object> report=base();report.put("original_jar",jar.toAbsolutePath().normalize().toString());report.put("original_jar_sha256",fileSha(jar));report.put("recompiled_directory",classes.toAbsolutePath().normalize().toString());
        List<Object> results=new ArrayList<>();long inputBytes=0;int originalClasses=0;
        try(JarFile zip=new JarFile(jar.toFile(),false)) {
            Set<String> seen=new HashSet<>();Enumeration<JarEntry> entries=zip.entries();int entryCount=0;
            while(entries.hasMoreElements()) { JarEntry e=entries.nextElement();need(++entryCount<=MAX_ENTRIES,"JAR entry bound exceeded");need(seen.add(e.getName()),"duplicate JAR entry "+e.getName());if(!e.isDirectory() && e.getName().endsWith(".class"))originalClasses++; }
            for(Path p:paths) {
                need(!Files.isSymbolicLink(p) && Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS),"non-regular candidate class");
                String entry=classes.relativize(p).toString().replace('\\','/');
                byte[] candidate=bounded(Files.newInputStream(p));JarEntry e=zip.getJarEntry(entry);byte[] original=e==null?null:bounded(zip.getInputStream(e));
                inputBytes+=candidate.length+(original==null?0:original.length);need(inputBytes<=MAX_INPUT,"512 MiB selected-input bound exceeded");
                results.add(compareClass(entry,original,candidate));
            }
        }
        report.put("original_class_entries",originalClasses);report.put("candidate_class_entries",paths.size());report.put("selected_input_bytes",inputBytes);report.put("classes",results);
        Map<String,Integer> statuses=new TreeMap<>();int methods=0,incomplete=0,equalPairs=0,localPairs=0,stackPairs=0,missing=0;
        for(Object row:results) {
            Map<?,?> c=(Map<?,?>)row;if(!c.get("status").equals("AUDITED")) { incomplete++;continue; }
            for(Object mr:(List<?>)c.get("methods")) {
                Map<?,?> m=(Map<?,?>)mr;methods++;String s=(String)m.get("status");statuses.merge(s,1,Integer::sum);
                if(s.equals("UNAVAILABLE") || s.startsWith("MISSING_") || s.equals("INSTRUCTION_STREAM_DIFFERENT"))incomplete++;
                if(m.get("frame_counts") instanceof Map<?,?> f) { equalPairs+=(int)f.get("equal_pairs");localPairs+=(int)f.get("locals_different_pairs");stackPairs+=(int)f.get("stack_different_pairs");missing+=(int)f.get("missing_positions"); }
            }
        }
        report.put("summary",obj("methods",methods,"method_status_counts",statuses,"unavailable_or_unaligned_units",incomplete,"equal_explicit_frame_pairs",equalPairs,"locals_different_frame_pairs",localPairs,"stack_different_frame_pairs",stackPairs,"missing_frame_positions",missing));
        report.put("limits",List.of("No target class loading, execution, dataflow, assignability, liveness or JVM type verification.",
                "Exact lexical method names/descriptors; synthetic lambda names are not remapped.",
                "Only equal canonical instruction streams are aligned. ldc_w is normalized to ldc; branch/new offsets become instruction indices; debug attributes create no instructions.",
                "Explicit frame positions and exact local-slot extents are retained; missing frames are not inferred; trailing TOP differences are reported, not discarded.",
                "Implicit method-entry locals are reported separately. LONG/DOUBLE use a marked second slot; chop/append operate on verification entries, not slots.",
                "Unrelated attribute payloads are opaque and not validated. This is not a complete classfile validator or strict structural comparison.",
                "Supported classfile versions 45.0-69.0 (45.1-45.3 allowed); preview/module and legacy jsr/ret are unsupported.",
                "Raw encoding includes pool indices/byte PCs; resolved encoding preserves compression form but uses symbolic types/instruction positions. Equal resolved encoding with different bytes is reindexing, not a compression finding.",
                "Bounds: 16 MiB/class, 100000 JAR/directory entries, directory depth 128, 512 MiB selected bytes, 1000000 instructions and expanded slots/class, CP resolution depth 32."));
        return report;
    }
    static String json(Object o) {
        StringBuilder b=new StringBuilder();json(b,o,0);return b.toString();
    }
    static void json(StringBuilder b,Object o,int depth) {
        need(depth<64,"JSON depth bound exceeded");need(b.length()<64*1024*1024,"JSON output bound exceeded");
        if(o==null) { b.append("null");return; }
        if(o instanceof String s) {
            b.append('"');for(char c:s.toCharArray())switch(c) { case '"' -> b.append("\\\"");case '\\' -> b.append("\\\\");case '\n' -> b.append("\\n");case '\r' -> b.append("\\r");case '\t' -> b.append("\\t");default -> { if(c<32 || Character.isSurrogate(c))b.append(String.format(Locale.ROOT,"\\u%04x",(int)c));else b.append(c); } }b.append('"');
        } else if(o instanceof Map<?,?> m) {
            b.append('{');boolean first=true;for(var e:m.entrySet()) { if(!first)b.append(',');first=false;json(b,e.getKey().toString(),depth+1);b.append(':');json(b,e.getValue(),depth+1); }b.append('}');
        } else if(o instanceof Iterable<?> it) {
            b.append('[');boolean first=true;for(Object x:it) { if(!first)b.append(',');first=false;json(b,x,depth+1); }b.append(']');
        } else if(o instanceof Number || o instanceof Boolean)b.append(o);else throw new IllegalStateException("unsupported JSON value");
    }
    static void write(Path output,Map<String,Object> report) throws IOException {
        String text=json(report)+System.lineSeparator();need(text.length()<=64*1024*1024,"JSON output bound exceeded");
        Files.writeString(output,text,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW,StandardOpenOption.WRITE);
    }
    public static void main(String[] args) {
        try {
            Map<String,String> options=new HashMap<>();boolean self=false;
            for(int i=0;i<args.length;i++) {
                if(args[i].equals("--self-test")) { need(!self,"duplicate --self-test");self=true; }
                else { String key=args[i];need(Set.of("--original","--recompiled","--output").contains(key) && i+1<args.length,"usage: --original JAR --recompiled CLASSES --output NEW.json | --self-test [--output NEW.json]");need(options.put(key,args[++i])==null,"duplicate option "+key); }
            }
            if(options.containsKey("--output"))need(!Files.exists(Path.of(options.get("--output"))),"output already exists (refusing overwrite)");
            Map<String,Object> report;
            if(self) { need(!options.containsKey("--original") && !options.containsKey("--recompiled"),"--self-test cannot select target classes");report=selfTest(); }
            else { need(options.size()==3,"--original, --recompiled and --output required");report=audit(Path.of(options.get("--original")),Path.of(options.get("--recompiled"))); }
            if(options.containsKey("--output"))write(Path.of(options.get("--output")),report);
            System.out.println(json(report.get("summary")));
            if(!self && (int)((Map<?,?>)report.get("summary")).get("unavailable_or_unaligned_units")>0)System.exit(2);
        } catch(Exception e) { System.err.println("StackMapFrameAudit: "+e.getClass().getSimpleName()+": "+e.getMessage());System.exit(2); }
    }

    // Self-tests compile actual fixtures, then change only disposable fixture copies. No target loading.
    static final List<String> TESTS=new ArrayList<>();
    static void test(String label,boolean passed) { need(passed,"self-test failed: "+label);TESTS.add(label); }
    static Parsed parsed(byte[] bytes) { Parsed p=new Parsed(bytes);need(p.status.equals("PARSED"),"fixture parse failed: "+p.error);for(Method m:p.methods.values())need(m.status.equals("PARSED"),"fixture method failed: "+m.error);return p; }
    static Method method(Parsed p,String name) { return p.methods.values().stream().filter(m->m.name.equals(name)).findFirst().orElseThrow(); }
    static void u2(byte[] b,int p,int n) { b[p]=(byte)(n>>>8);b[p+1]=(byte)n; }
    static void u4(byte[] b,int p,int n) { u2(b,p,n>>>16);u2(b,p+2,n); }
    static int read4(byte[] b,int p) { return (int)new R(b,p,p+4).u4(); }
    static byte[] replaceTable(byte[] bytes,Method m,byte[] replacement) {
        need(m.table,"fixture requires StackMapTable");int diff=replacement.length-(m.tableEnd-m.tableStart);
        byte[] out=new byte[bytes.length+diff];System.arraycopy(bytes,0,out,0,m.tableStart);System.arraycopy(replacement,0,out,m.tableStart,replacement.length);System.arraycopy(bytes,m.tableEnd,out,m.tableStart+replacement.length,bytes.length-m.tableEnd);
        u4(out,m.tableLengthPos,replacement.length);u4(out,m.codeAttributeLengthPos,read4(bytes,m.codeAttributeLengthPos)+diff);return out;
    }
    static byte[] table(int... bytes) { byte[] result=new byte[bytes.length];for(int i=0;i<bytes.length;i++)result[i]=(byte)bytes[i];return result; }
    static void vt(DataOutputStream out,String t,Parsed p,Method m,int shift) throws IOException {
        int tag=switch(t) { case "TOP" -> 0;case "INTEGER" -> 1;case "FLOAT" -> 2;case "DOUBLE" -> 3;case "LONG" -> 4;case "NULL" -> 5;case "UNINITIALIZED_THIS" -> 6;default -> t.startsWith("OBJECT:")?7:8; };
        out.writeByte(tag);
        if(tag==7) { int ref=0;for(int i=1;i<p.cp.tags.length;i++)if(p.cp.tags[i]==7 && p.cp.cls(i).equals(t.substring(7))) { ref=i;break; }need(ref!=0,"fixture missing class constant "+t);out.writeShort(ref); }
        if(tag==8) { int index=Integer.parseInt(t.substring("UNINITIALIZED@".length()));int pc=m.boundaries.entrySet().stream().filter(e->e.getValue()==index).mapToInt(Map.Entry::getKey).findFirst().orElseThrow();out.writeShort(pc+shift); }
    }
    static List<String> entries(List<String> slots) { List<String> out=new ArrayList<>();for(String t:slots)if(!t.equals(SECOND))out.add(t);return out; }
    static byte[] fullTable(Parsed p,Method m) throws IOException {
        return fullTable(p,m,0);
    }
    static byte[] fullTable(Parsed p,Method m,int shift) throws IOException {
        ByteArrayOutputStream b=new ByteArrayOutputStream();DataOutputStream out=new DataOutputStream(b);out.writeShort(m.frames.size());int previous=-1;
        for(Frame f:m.frames) { out.writeByte(255);out.writeShort(f.pc+shift-previous-1);previous=f.pc+shift;List<String> l=entries(f.locals),s=entries(f.stack);out.writeShort(l.size());for(String t:l)vt(out,t,p,m,shift);out.writeShort(s.size());for(String t:s)vt(out,t,p,m,shift); }
        return b.toByteArray();
    }
    static byte[] widenLeadingLdc(byte[] bytes,Parsed p,Method m) throws IOException {
        // The fixture's leading ldc precedes every branch and new: their relative displacements stay fixed.
        need(m.instructions.get(0).opcode==18 && (bytes[m.codeStart]&255)==18,"fixture requires leading ldc");
        byte[] out=new byte[bytes.length+1];System.arraycopy(bytes,0,out,0,m.codeStart);
        out[m.codeStart]=19;out[m.codeStart+1]=0;out[m.codeStart+2]=bytes[m.codeStart+1];
        System.arraycopy(bytes,m.codeStart+2,out,m.codeStart+3,bytes.length-m.codeStart-2);
        u4(out,m.codeLengthPos,m.codeLength+1);u4(out,m.codeAttributeLengthPos,read4(bytes,m.codeAttributeLengthPos)+1);
        Method shifted=new Method(m.name,m.desc,m.flags,p.name);shifted.table=true;shifted.tableStart=m.tableStart+1;shifted.tableEnd=m.tableEnd+1;shifted.tableLengthPos=m.tableLengthPos+1;shifted.codeAttributeLengthPos=m.codeAttributeLengthPos;
        return replaceTable(out,shifted,fullTable(p,m,1));
    }
    static byte[] reindexClassType(byte[] bytes,Parsed p,Method m) throws IOException {
        R r=new R(bytes,m.tableStart,m.tableEnd);need(r.u2()==1,"fixture requires one object-stack frame");
        int tag=r.u1();need(tag>=64 && tag<=127 && r.u1()==7,"fixture requires compact object-stack frame");int refPosition=r.p,ref=r.u2();
        R poolReader=new R(bytes);poolReader.skip(8);new CP(poolReader);int poolEnd=poolReader.p;
        byte[] out=new byte[bytes.length+3];System.arraycopy(bytes,0,out,0,poolEnd);out[poolEnd]=7;u2(out,poolEnd+1,p.cp.pair(ref)[0]);
        System.arraycopy(bytes,poolEnd,out,poolEnd+3,bytes.length-poolEnd);u2(out,8,p.cp.tags.length+1);u2(out,refPosition+3,p.cp.tags.length);return out;
    }
    static Map<String,Object> cmp(byte[] a,byte[] b,String name) { Parsed x=parsed(a),y=parsed(b);return compareMethod(method(x,name),method(y,name),x.cp,y.cp); }
    static boolean rejects(byte[] bytes,String text) {
        Parsed p=new Parsed(bytes);if(!p.status.equals("PARSED"))return p.error.contains(text);
        return p.methods.values().stream().anyMatch(m->!m.status.equals("PARSED") && m.error.contains(text));
    }
    static Map<String,Object> selfTest() throws Exception {
        TESTS.clear();Path work=Files.createTempDirectory("stackmap-frame-audit-");Path src=work.resolve("src/fixture/Sample.java"),classes=work.resolve("classes");Files.createDirectories(src.getParent());Files.createDirectories(classes);
        String source="""
                package fixture;
                public class Sample {
                    static long sink;
                    public Sample() { this(1); }
                    public Sample(int i) { super(); if(i==0) System.nanoTime(); }
                    static int branch(boolean b) { if(b) return 1; return 2; }
                    static long wide(long x, double y, boolean b) { if(b) return x; return (long)y; }
                    static void scoped(boolean b) { if(b) { long x=System.nanoTime(); double d=x; if(x==0) sink=1; sink=x+(long)d; } if(b) System.nanoTime(); }
                    static Object object(boolean b, Object[] a) { Object x=a; if(b) x=new Object(); return x; }
                    static Object uninit(boolean b) { sink="constant".length(); return new StringBuilder(b ? 1 : 2); }
                    static int choose(int x) { return switch(x) { case 1 -> 3; case 4 -> 6; default -> 8; }; }
                    static Object caught(Object x) { try { return x.toString(); } catch(RuntimeException e) { return null; } }
                    static Object lexical() { return (Runnable) () -> System.nanoTime(); }
                }
                """;
        Files.writeString(src,source,StandardCharsets.UTF_8);var compiler=ToolProvider.getSystemJavaCompiler();need(compiler!=null,"self-test requires JDK compiler");
        ByteArrayOutputStream log=new ByteArrayOutputStream();int exit=compiler.run(null,log,log,"--release","17","-proc:none","-implicit:none","-g:none","-encoding","UTF-8","-classpath",classes.toString(),"-sourcepath",src.getParent().toString(),"-d",classes.toString(),src.toString());
        Files.writeString(work.resolve("compiler.log"),log.toString(StandardCharsets.UTF_8));need(exit==0,"fixture compilation failed: "+log);
        Path file=classes.resolve("fixture/Sample.class");byte[] original=Files.readAllBytes(file);Parsed p=parsed(original);Method branch=method(p,"branch"),wide=method(p,"wide"),uninit=method(p,"uninit");
        test("actual javac17-release fixture parses without loading",p.major==61 && p.methods.size()>=10);
        test("identity frame comparison",cmp(original,original,"branch").get("status").equals("EXPANDED_EQUAL_SAME_ENCODING"));
        byte[] full=replaceTable(original,branch,fullTable(p,branch));
        test("compiled compact versus full-frame encoding equivalence",cmp(original,full,"branch").get("status").equals("EXPANDED_EQUAL_COMPRESSION_DIFFERENT"));
        Files.write(work.resolve("compact-to-full.class"),full);
        int pc=branch.frames.get(0).pc;
        byte[] changed=replaceTable(original,branch,table(0,1,255,pc>>>8,pc,0,1,2,0,0));
        test("effective INTEGER versus FLOAT locals differ",cmp(original,changed,"branch").get("status").equals("EXPANDED_FRAMES_DIFFERENT"));
        test("missing explicit frame is not inferred",cmp(original,replaceTable(original,branch,table(0,0)),"branch").get("status").equals("EXPANDED_FRAMES_DIFFERENT"));
        test("initial long double slots",slots(wide.initial).equals(List.of("LONG",SECOND,"DOUBLE",SECOND,"INTEGER")));
        test("wide initial locals retained by same frame",wide.frames.stream().allMatch(f->f.locals.equals(slots(wide.initial))));
        test("long-double full frame conversion",cmp(original,replaceTable(original,wide,fullTable(p,wide)),"wide").get("expanded_frames_equal").equals(true));
        Method scoped=method(p,"scoped");test("compiled append/chop category2 frame decoding",scoped.frames.stream().anyMatch(f->f.locals.contains("LONG")) && scoped.frames.stream().anyMatch(f->f.tag>=248 && f.tag<=250));
        test("compiled append/chop versus full equivalent",cmp(original,replaceTable(original,scoped,fullTable(p,scoped)),"scoped").get("expanded_frames_equal").equals(true));
        test("object and array verification types",method(p,"object").frames.stream().anyMatch(f->f.locals.stream().anyMatch(t->t.equals("OBJECT:[Ljava/lang/Object;"))));
        test("constructor implicit uninitializedThis",p.methods.values().stream().filter(m->m.name.equals("<init>")).allMatch(m->m.initial.get(0).equals("UNINITIALIZED_THIS")));
        test("compiled new has uninitialized stack references",uninit.frames.stream().anyMatch(f->f.stack.stream().anyMatch(t->t.startsWith("UNINITIALIZED@"))));
        test("uninitialized references survive full encoding",cmp(original,replaceTable(original,uninit,fullTable(p,uninit)),"uninit").get("expanded_frames_equal").equals(true));
        byte[] shifted=widenLeadingLdc(original,p,uninit);Map<String,Object> shiftedComparison=cmp(original,shifted,"uninit");
        test("ldc widening shifts PCs but preserves instruction positions",shiftedComparison.get("canonical_instructions_equal").equals(true) && method(parsed(shifted),"uninit").frames.get(0).pc==uninit.frames.get(0).pc+1);
        test("uninitialized new identity normalized after PC shift",shiftedComparison.get("expanded_frames_equal").equals(true));
        Files.write(work.resolve("ldc-widened.class"),shifted);
        Method caught=method(p,"caught");test("exception stack object retained",caught.frames.stream().anyMatch(f->f.stack.equals(List.of("OBJECT:java/lang/RuntimeException"))));
        int caughtPc=caught.frames.get(0).pc;
        byte[] stackDifference=replaceTable(original,caught,table(0,1,247,caughtPc>>>8,caughtPc,5));
        Map<?,?> stackCounts=(Map<?,?>)cmp(original,stackDifference,"caught").get("frame_counts");
        test("stack object versus NULL difference retained",stackCounts.get("stack_different_pairs").equals(1) && stackCounts.get("locals_different_pairs").equals(0));
        Method wideStack=method(p,"wide");int widePc=wideStack.frames.get(0).pc;
        byte[] doubleStack=replaceTable(original,wideStack,table(0,1,247,widePc>>>8,widePc,3));
        test("DOUBLE stack expands to two slots",method(parsed(doubleStack),"wide").frames.get(0).stack.equals(List.of("DOUBLE",SECOND)));
        test("switch boundaries canonicalized",cmp(original,original,"choose").get("canonical_instructions_equal").equals(true));
        byte[] bad=replaceTable(original,branch,table(0,1,128));test("reserved frame rejected",rejects(bad,"reserved stack map"));
        test("frame outside code rejected",rejects(replaceTable(original,branch,table(0,1,251,255,255)),"outside Code"));
        test("frame in instruction operand rejected",rejects(replaceTable(original,branch,table(0,1,251,0,2)),"instruction boundary"));
        test("chop past initial locals rejected",rejects(replaceTable(original,branch,table(0,1,248,0,pc)),"nonexistent locals"));
        test("oversized locals rejected",rejects(replaceTable(original,branch,table(0,1,255,0,pc,0,2,1,1,0,0)),"max_locals"));
        test("oversized stack category2 rejected",rejects(replaceTable(original,branch,table(0,1,255,0,pc,0,1,1,0,1,4)),"max_stack"));
        test("invalid vtype rejected",rejects(replaceTable(original,branch,table(0,1,255,0,pc,0,1,9,0,0)),"verification_type_info"));
        test("invalid object constant rejected",rejects(replaceTable(original,branch,table(0,1,255,0,pc,0,1,7,0,0,0,0)),"constant-pool"));
        test("uninitialized must name new",rejects(replaceTable(original,branch,table(0,1,255,0,pc,0,1,8,0,0,0,0)),"does not name new"));
        test("uninitializedThis outside constructor rejected",rejects(replaceTable(original,branch,table(0,1,255,0,pc,0,1,6,0,0)),"outside constructor"));
        test("truncated frame payload rejected",rejects(replaceTable(original,branch,table(0,1,255)),"truncated"));
        test("trailing frame bytes rejected",rejects(replaceTable(original,branch,table(0,0,0)),"trailing"));
        byte[] noTable=new byte[original.length-(branch.tableEnd-branch.tableHeader)];
        System.arraycopy(original,0,noTable,0,branch.tableHeader);System.arraycopy(original,branch.tableEnd,noTable,branch.tableHeader,original.length-branch.tableEnd);
        u4(noTable,branch.codeAttributeLengthPos,read4(original,branch.codeAttributeLengthPos)-(branch.tableEnd-branch.tableHeader));u2(noTable,branch.codeAttributeCountPos,0);
        test("absent StackMapTable reported with missing frame",!method(parsed(noTable),"branch").table && cmp(original,noTable,"branch").get("status").equals("EXPANDED_FRAMES_DIFFERENT"));
        boolean allTruncated=true;for(int n=0;n<original.length;n++)if(new Parsed(Arrays.copyOf(original,n)).status.equals("PARSED")) { allTruncated=false;break; }
        test("every classfile prefix truncation rejected",allTruncated);
        byte[] reserved=original.clone();reserved[branch.codeStart]=(byte)202;test("reserved opcode rejected",rejects(reserved,"reserved opcode"));
        byte[] legacy=original.clone();legacy[branch.codeStart]=(byte)168;test("legacy subroutine unsupported",rejects(legacy,"legacy jsr/ret"));
        byte[] preview=original.clone();u2(preview,4,65535);test("preview version unsupported",new Parsed(preview).status.equals("UNSUPPORTED"));
        Frame f=branch.frames.get(0);byte[] trailingTop=replaceTable(original,branch,table(0,1,255,0,f.pc,0,0,0,0));
        test("dead parameter is meaningful local difference",cmp(original,trailingTop,"branch").get("status").equals("EXPANDED_FRAMES_DIFFERENT"));
        test("trailing TOP classification preserves non-TOP",trailingTopOnly(List.of("INTEGER"),List.of("INTEGER","TOP")) && !trailingTopOnly(List.of(),List.of("INTEGER")));
        Method fakeA=new Method("f","(Z)V",8,"Fixture"),fakeB=new Method("f","(Z)V",8,"Fixture");fakeA.code=fakeB.code=true;fakeA.maxLocals=fakeB.maxLocals=2;
        fakeA.frames.add(new Frame(0,0,255,List.of("INTEGER"),List.of()));fakeB.frames.add(new Frame(0,0,255,List.of("INTEGER","TOP"),List.of()));
        Map<String,Object> topComparison=compareMethod(fakeA,fakeB,p.cp,p.cp);
        test("trailing explicit TOP remains reported difference",topComparison.get("expanded_frames_equal").equals(false) && ((Map<?,?>)topComparison.get("frame_counts")).get("trailing_top_extent_pairs").equals(1));
        byte[] instructionDiff=original.clone();int returnOne=branch.codeStart+4;need(instructionDiff[returnOne]==4,"fixture iconst_1 layout");instructionDiff[returnOne]=5;
        test("unequal instructions refuse alignment",cmp(original,instructionDiff,"branch").get("status").equals("INSTRUCTION_STREAM_DIFFERENT"));
        Method lambda=p.methods.values().stream().filter(m->m.name.startsWith("lambda$")).findFirst().orElseThrow();
        test("lexical missing synthetic method not remapped",compareMethod(lambda,null,p.cp,p.cp).get("status").equals("MISSING_RECOMPILED_METHOD"));
        test("missing original class unavailable",compareClass("fixture/Sample.class",null,original).get("status").equals("UNAVAILABLE"));
        test("malformed method never compared as equal",((List<?>)compareClass("fixture/Sample.class",original,bad).get("methods")).stream().map(Map.class::cast).anyMatch(m->m.get("status").equals("UNAVAILABLE")));
        Path jar=work.resolve("fixture.jar");try(JarOutputStream out=new JarOutputStream(Files.newOutputStream(jar,StandardOpenOption.CREATE_NEW))) { out.putNextEntry(new JarEntry("fixture/Sample.class"));out.write(original);out.closeEntry(); }
        Map<String,Object> fixtureReport=audit(jar,classes);test("actual JAR-directory CLI pipeline",((Map<?,?>)fixtureReport.get("summary")).get("unavailable_or_unaligned_units").equals(0));
        Path debugClasses=work.resolve("debug-classes");Files.createDirectories(debugClasses);log.reset();
        int debugExit=compiler.run(null,log,log,"--release","17","-proc:none","-implicit:none","-g","-encoding","UTF-8","-classpath",classes.toString(),"-sourcepath",src.getParent().toString(),"-d",debugClasses.toString(),src.toString());
        need(debugExit==0,"debug fixture compilation failed");byte[] debug=Files.readAllBytes(debugClasses.resolve("fixture/Sample.class"));
        Map<String,Object> debugComparison=compareClass("fixture/Sample.class",original,debug);
        test("compiled debug attributes add no canonical instructions",((List<?>)debugComparison.get("methods")).stream().map(Map.class::cast).allMatch(m->Boolean.TRUE.equals(m.get("canonical_instructions_equal"))));
        test("debug CP reorder preserves resolved types and bootstrap symbols",((List<?>)debugComparison.get("methods")).stream().map(Map.class::cast).allMatch(m->Boolean.TRUE.equals(m.get("expanded_frames_equal"))));
        byte[] reindexed=reindexClassType(original,p,caught);
        test("pool reindexing distinguished from frame compression",cmp(original,reindexed,"caught").get("status").equals("EXPANDED_EQUAL_REINDEXED_ENCODING"));
        Files.write(work.resolve("reindexed.class"),reindexed);
        Path once=work.resolve("create-new.json");write(once,base());boolean refused=false;try { write(once,base()); }catch(FileAlreadyExistsException e) { refused=true; }test("report CREATE_NEW refuses overwrite",refused);
        Map<String,Object> report=base();report.put("work_directory",work.toString());report.put("java_version",System.getProperty("java.version"));report.put("fixture_class_sha256",sha(original));report.put("fixture_source_sha256",sha(source.getBytes(StandardCharsets.UTF_8)));report.put("tests",TESTS);report.put("summary",obj("passed",TESTS.size(),"failed",0,"classfile_prefix_truncations_tested",original.length));return report;
    }
}
