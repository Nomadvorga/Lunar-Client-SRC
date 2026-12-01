import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.zip.*;

/** Independent, bounded, JDK-only supplemental facts. Never loads audited classes. */
public final class RecordStructureAudit {
    static final int MAX_BYTES = 8 * 1024 * 1024, MAX_CLASSES = 32, MAX_DEPTH = 64;
    static final String OBJECT_METHODS_DESC = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;";
    static final Set<String> ILLEGAL_COMPONENT = Set.of("Code", "ConstantValue", "Exceptions", "Synthetic", "Deprecated", "SourceFile", "SourceDebugExtension", "InnerClasses", "EnclosingMethod", "BootstrapMethods", "MethodParameters", "AnnotationDefault", "RuntimeVisibleParameterAnnotations", "RuntimeInvisibleParameterAnnotations", "StackMapTable", "LineNumberTable", "LocalVariableTable", "LocalVariableTypeTable", "NestHost", "NestMembers", "Record", "PermittedSubclasses", "Module", "ModulePackages", "ModuleMainClass");
    // Task-39 isolated prototype: singleton rules belong to standard component
    // attributes. Repeated unknown attributes remain opaque, retained and unproven.
    static final Set<String> STANDARD_COMPONENT = Set.of("Signature", "RuntimeVisibleAnnotations", "RuntimeInvisibleAnnotations", "RuntimeVisibleTypeAnnotations", "RuntimeInvisibleTypeAnnotations");
    static final class Bad extends RuntimeException { Bad(String s) { super(s); } }
    static void require(boolean b, String s) { if (!b) throw new Bad(s); }
    static Map<String,Object> obj(Object... xs) {
        Map<String,Object> m = new LinkedHashMap<>();
        for (int i = 0; i < xs.length; i += 2) m.put((String) xs[i], xs[i+1]);
        return m;
    }
    static String sha(byte[] b) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
        catch (Exception e) { throw new IllegalStateException(e); }
    }
    static String hex(byte[] b) { return HexFormat.of().formatHex(b); }
    static final class R {
        final byte[] b; final int end; int p;
        R(byte[] b) { this(b, 0, b.length); }
        R(byte[] b, int p, int end) { this.b=b; this.p=p; this.end=end; }
        void need(int n) { require(n >= 0 && n <= end-p, "truncated at " + p + " need " + n); }
        int u1() { need(1); return b[p++] & 255; }
        int u2() { return (u1()<<8)|u1(); }
        long u4() { return ((long)u2()<<16)|u2(); }
        int len() { long n=u4(); require(n<=MAX_BYTES,"length bound exceeded"); return (int)n; }
        byte[] bytes(int n) { need(n); byte[] x=Arrays.copyOfRange(b,p,p+n); p+=n; return x; }
        R slice(int n) { need(n); R x=new R(b,p,p+n); p+=n; return x; }
        void done() { require(p==end,"trailing bytes at " + p + " of " + end); }
    }
    static final class C {
        final int tag; final Object a; final int b;
        C(int tag,Object a,int b) { this.tag=tag;this.a=a;this.b=b; }
    }
    static final class A {
        final String name; final int header, start, end; Object value;
        A(String n,int h,int s,int e,Object v) { name=n;header=h;start=s;end=e;value=v; }
        Map<String,Object> fact() { return obj("name",name,"value",value); }
    }
    static final class M {
        String name,desc; int access; List<A> attrs; List<I> ins=List.of();
        List<Object> handlers=List.of(); int maxStack,maxLocals; boolean hasCode;
        String id() { return name+desc; }
    }
    static final class I {
        final int off,op; final List<Integer> args; final int cp;
        I(int off,int op,List<Integer> args,int cp) { this.off=off;this.op=op;this.args=args;this.cp=cp; }
    }
    static final class B { int handle; int[] args; }
    static final class Component {
        String name,desc; List<A> attrs; int countOffset,end;
    }
    static final class CF {
        byte[] bytes; C[] cp; int cpEnd,access,major,minor; String name,sup;
        List<String> interfaces=new ArrayList<>(); List<M> fields=new ArrayList<>(), methods=new ArrayList<>();
        List<A> attrs; List<Component> components; List<B> bootstraps=new ArrayList<>();
        List<String> unsupported=new ArrayList<>(); A recordAttr;
        int tokens;
        CF(byte[] bytes) {
            require(bytes.length<=MAX_BYTES,"class size bound exceeded"); this.bytes=bytes;
            R r=new R(bytes); require(r.u4()==0xcafebabeL,"bad class magic"); minor=r.u2();major=r.u2();
            require(major>=45 && major<=65,"unsupported class version " + major);
            int count=r.u2(); require(count>1,"empty constant pool"); cp=new C[count];
            for(int i=1;i<count;i++) {
                int t=r.u1(); Object a; int v=0;
                switch(t) {
                    case 1 -> {
                        int n=r.u2(); byte[] raw=r.bytes(n); byte[] framed=new byte[n+2]; framed[0]=(byte)(n>>>8);framed[1]=(byte)n;System.arraycopy(raw,0,framed,2,n);
                        try { a=new DataInputStream(new ByteArrayInputStream(framed)).readUTF(); }
                        catch(IOException e) { throw new Bad("bad modified UTF-8"); }
                    }
                    case 3,4 -> a=String.format("%08x",r.u4());
                    case 5,6 -> { a=String.format("%08x%08x",r.u4(),r.u4()); require(i+1<count,"wide CP terminal slot"); }
                    case 7,8,16,19,20 -> a=r.u2();
                    case 9,10,11,12,17,18 -> { a=r.u2();v=r.u2(); }
                    case 15 -> { a=r.u1();v=r.u2(); }
                    default -> throw new Bad("unknown constant pool tag " + t);
                }
                cp[i]=new C(t,a,v); if(t==5||t==6)i++;
            }
            cpEnd=r.p; access=r.u2(); name=cls(r.u2()); int si=r.u2();sup=si==0?null:cls(si);
            for(int n=r.u2();n>0;n--)interfaces.add(cls(r.u2()));
            members(r,fields,false);members(r,methods,true); attrs=attributes(r,"class",null);r.done();
            // Resolve every CP reference, including unused entries, under the same bounds.
            for(int i=1;i<cp.length;i++)if(cp[i]!=null)constant(i,0,new HashSet<>());
            validateMembers();
        }
        C at(int i,int... tags) {
            require(i>0&&i<cp.length&&cp[i]!=null,"invalid CP index " + i);
            C c=cp[i];for(int t:tags)if(c.tag==t)return c;
            throw new Bad("CP tag mismatch at " + i + ": " + c.tag + " expected " + Arrays.toString(tags));
        }
        String utf(int i) { return (String)at(i,1).a; }
        String cls(int i) { return utf((Integer)at(i,7).a); }
        void tick(int depth) { require(depth<=MAX_DEPTH,"nesting bound exceeded");require(++tokens<=MAX_BYTES,"fact count bound exceeded"); }
        Object constant(int i,int depth,Set<Integer> seen) {
            tick(depth);require(seen.add(i),"cyclic constant/bootstrap reference"); C c=at(i,1,3,4,5,6,7,8,9,10,11,12,15,16,17,18,19,20); Object value;
            switch(c.tag) {
                case 1,3,4,5,6 -> value=c.a;
                case 7 -> value=cls(i);
                case 8,16,19,20 -> value=utf((Integer)c.a);
                case 9,10,11 -> {
                    String owner=cls((Integer)c.a);C nt=at(c.b,12);String n=utf((Integer)nt.a),d=utf(nt.b);
                    if(c.tag==9)fieldDesc(d);else methodDesc(d);
                    value=obj("owner",owner,"name",n,"descriptor",d);
                }
                case 12 -> value=obj("name",utf((Integer)c.a),"descriptor",utf(c.b));
                case 15 -> {
                    int k=(Integer)c.a;require(k>=1&&k<=9,"illegal method handle kind");
                    if(k<=4)at(c.b,9);else if(k==9)at(c.b,11);else if(k==5||k==8)at(c.b,10);else at(c.b,10,11);
                    value=obj("reference_kind",k,"reference",constant(c.b,depth+1,seen));
                }
                case 17,18 -> {
                    C nt=at(c.b,12);if(c.tag==18)methodDesc(utf(nt.b));else fieldDesc(utf(nt.b));
                    int bi=(Integer)c.a;require(bi<bootstraps.size(),"bootstrap index out of range");
                    value=obj("name",utf((Integer)nt.a),"descriptor",utf(nt.b),"bootstrap",bootstrap(bi,depth+1,seen));
                }
                default -> throw new Bad("unhandled constant");
            }
            seen.remove(i);return obj("tag",c.tag,"value",value);
        }
        Object constant(int i) { return constant(i,0,new HashSet<>()); }
        Object bootstrap(int index,int depth,Set<Integer> seen) {
            tick(depth);B b=bootstraps.get(index);at(b.handle,15);List<Object> args=new ArrayList<>();
            for(int a:b.args){at(a,3,4,5,6,7,8,15,16,17);args.add(constant(a,depth+1,seen));}
            return obj("handle",constant(b.handle,depth+1,seen),"arguments",args);
        }
        void members(R r,List<M> into,boolean method) {
            Set<String> ids=new HashSet<>();
            for(int n=r.u2();n>0;n--) {
                M m=new M();m.access=r.u2();m.name=utf(r.u2());m.desc=utf(r.u2());
                require(ids.add(m.id()),"duplicate member " + m.id());
                if(method)methodDesc(m.desc);else fieldDesc(m.desc);
                m.attrs=attributes(r,method?"method":"field",m);into.add(m);
            }
        }
        List<A> attributes(R r,String where,M member) {
            List<A> out=new ArrayList<>();Set<String> unique=new HashSet<>();
            for(int n=r.u2();n>0;n--) {
                int header=r.p;String nm=utf(r.u2());int len=r.len();R v=r.slice(len);
                boolean component=where.equals("component");
                require((component && !STANDARD_COMPONENT.contains(nm) && !ILLEGAL_COMPONENT.contains(nm)) || unique.add(nm),"duplicate attribute " + where + "/" + nm);
                A a=new A(nm,header,v.p,v.end,null);out.add(a);
                if(component && ILLEGAL_COMPONENT.contains(nm))throw new Bad("illegal component attribute " + nm + " raw=" + hex(Arrays.copyOfRange(bytes,v.p,v.end)));
                switch(nm) {
                    case "Signature" -> { String s=utf(v.u2());if(component)new Sig(s).parse();a.value=s; }
                    case "RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations" -> a.value=annotations(v,0);
                    case "RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations" -> a.value=typeAnnotations(v,where);
                    case "RuntimeVisibleParameterAnnotations","RuntimeInvisibleParameterAnnotations" -> {
                        List<Object> ps=new ArrayList<>();for(int k=v.u1();k>0;k--)ps.add(annotations(v,0));a.value=ps;
                    }
                    case "AnnotationDefault" -> a.value=element(v,0);
                    case "Record" -> {
                        require(where.equals("class"),"Record attribute outside class");require(major>=60,"Record requires non-preview version >=60 in this audit");
                        require(components==null,"duplicate Record");recordAttr=a;components=new ArrayList<>();Set<String> names=new HashSet<>();
                        for(int k=v.u2();k>0;k--){Component c=new Component();c.name=utf(v.u2());c.desc=utf(v.u2());fieldDesc(c.desc);require(unqualified(c.name),"illegal component name");require(names.add(c.name),"duplicate component name");c.countOffset=v.p;c.attrs=attributes(v,"component",null);c.end=v.p;components.add(c);}
                        a.value="see ordered record_components";
                    }
                    case "BootstrapMethods" -> {
                        require(where.equals("class"),"BootstrapMethods outside class");
                        for(int k=v.u2();k>0;k--){B b=new B();b.handle=v.u2();b.args=new int[v.u2()];for(int j=0;j<b.args.length;j++)b.args[j]=v.u2();bootstraps.add(b);}a.value="see resolved bootstraps";
                    }
                    case "Code" -> {
                        require(where.equals("method"),"Code outside method");member.hasCode=true;member.maxStack=v.u2();member.maxLocals=v.u2();
                        int size=v.len();require(size>0&&size<=65535,"illegal Code length");byte[] code=v.bytes(size);member.ins=decode(code);
                        List<Object> hs=new ArrayList<>();Set<Integer> boundaries=new HashSet<>();for(I in:member.ins)boundaries.add(in.off);boundaries.add(size);
                        for(int k=v.u2();k>0;k--){int s=v.u2(),e=v.u2(),h=v.u2(),t=v.u2();require(s<e&&boundaries.contains(s)&&boundaries.contains(e)&&h<size&&boundaries.contains(h),"bad exception handler");hs.add(Arrays.asList(s,e,h,t==0?null:cls(t)));}member.handlers=hs;
                        List<A> nested=attributes(v,"code",null);a.value=obj("nested_attributes",attributeFacts(nested));
                    }
                    case "ConstantValue" -> a.value=constant(v.u2());
                    case "Exceptions","NestMembers","PermittedSubclasses" -> {List<Object>x=new ArrayList<>();for(int k=v.u2();k>0;k--)x.add(cls(v.u2()));a.value=x;}
                    case "NestHost" -> a.value=cls(v.u2());
                    case "SourceFile" -> a.value=utf(v.u2());
                    case "InnerClasses" -> {
                        List<Object>x=new ArrayList<>();for(int k=v.u2();k>0;k--){int in=v.u2(),outer=v.u2(),simple=v.u2(),flags=v.u2();x.add(Arrays.asList(in==0?null:cls(in),outer==0?null:cls(outer),simple==0?null:utf(simple),flags));}a.value=x;
                    }
                    case "EnclosingMethod" -> {String owner=cls(v.u2());int nt=v.u2();a.value=obj("owner",owner,"method",nt==0?null:constant(nt));}
                    case "MethodParameters" -> {List<Object>x=new ArrayList<>();for(int k=v.u1();k>0;k--){int id=v.u2();x.add(Arrays.asList(id==0?null:utf(id),v.u2()));}a.value=x;}
                    case "Synthetic","Deprecated" -> a.value=true;
                    case "LineNumberTable","LocalVariableTable","LocalVariableTypeTable","StackMapTable","SourceDebugExtension" -> {
                        // Out of this supplemental audit's scope; original hashes still bind bytes.
                        a.value=obj("excluded_from_supplemental_comparison",true);v.p=v.end;
                    }
                    default -> {
                        byte[] raw=v.bytes(v.end-v.p);a.value=obj("raw_hex",hex(raw),"sha256",sha(raw),"cp_sensitive",true);
                        unsupported.add(where+"/"+nm+": raw unknown attribute; semantic equivalence unproven");
                    }
                }
                v.done();
            }
            return out;
        }
        List<Object> annotations(R r,int depth) {
            tick(depth);List<Object>a=new ArrayList<>();for(int n=r.u2();n>0;n--)a.add(annotation(r,depth+1));return a;
        }
        Object annotation(R r,int depth) {
            tick(depth);String type=utf(r.u2());require(type.startsWith("L"),"annotation type must be object descriptor");fieldDesc(type);
            List<Object> es=new ArrayList<>();Set<String> keys=new HashSet<>();
            for(int n=r.u2();n>0;n--){String key=utf(r.u2());require(keys.add(key),"duplicate annotation element");es.add(obj("name",key,"value",element(r,depth+1)));}
            // Element order is preserved conservatively, never sorted away.
            return obj("type",type,"elements",es);
        }
        Object element(R r,int depth) {
            tick(depth);char t=(char)r.u1();Object value;
            switch(t){
                case 'B','C','I','S','Z' -> {int i=r.u2();at(i,3);value=constant(i);}
                case 'D' -> {int i=r.u2();at(i,6);value=constant(i);}
                case 'F' -> {int i=r.u2();at(i,4);value=constant(i);}
                case 'J' -> {int i=r.u2();at(i,5);value=constant(i);}
                case 's' -> value=utf(r.u2());
                case 'e' -> {String type=utf(r.u2());fieldDesc(type);value=obj("type",type,"name",utf(r.u2()));}
                case 'c' -> {String type=utf(r.u2());if(!type.equals("V"))fieldDesc(type);value=type;}
                case '@' -> value=annotation(r,depth+1);
                case '[' -> {List<Object>x=new ArrayList<>();for(int n=r.u2();n>0;n--)x.add(element(r,depth+1));value=x;}
                default -> throw new Bad("bad annotation element tag " + (int)t);
            }
            return obj("tag",String.valueOf(t),"value",value);
        }
        Object typeAnnotations(R r,String where) {
            List<Object> out=new ArrayList<>();
            for(int n=r.u2();n>0;n--){
                int t=r.u1();if(where.equals("component"))require(t==0x13,"illegal record component type annotation target " + t);
                List<Integer> target=new ArrayList<>();
                switch(t){
                    case 0x00,0x01,0x16 -> target.add(r.u1());
                    case 0x10,0x17,0x42,0x43,0x44,0x45,0x46 -> target.add(r.u2());
                    case 0x11,0x12 -> {target.add(r.u1());target.add(r.u1());}
                    case 0x13,0x14,0x15 -> {}
                    case 0x40,0x41 -> {int k=r.u2();target.add(k);while(k-->0){target.add(r.u2());target.add(r.u2());target.add(r.u2());}}
                    case 0x47,0x48,0x49,0x4a,0x4b -> {target.add(r.u2());target.add(r.u1());}
                    default -> throw new Bad("illegal type annotation target " + t);
                }
                List<Object> path=new ArrayList<>();for(int k=r.u1();k>0;k--){int kind=r.u1(),arg=r.u1();require(kind<=3&&(kind==3||arg==0),"invalid type path");path.add(List.of(kind,arg));}
                out.add(obj("target_type",t,"target",target,"path",path,"annotation",annotation(r,0)));
            }
            return out;
        }
        void validateMembers() {
            for(M m:methods){
                require(m.hasCode==((m.access&(0x0100|0x0400))==0),"Code/access mismatch " + m.id());
                for(I i:m.ins)if(i.cp!=0){
                    switch(i.op){
                        case 178,179,180,181 -> at(i.cp,9);
                        case 182 -> at(i.cp,10);
                        case 183,184 -> at(i.cp,10,11);
                        case 185 -> at(i.cp,11);
                        case 186 -> at(i.cp,18);
                        case 187,189,192,193,197 -> at(i.cp,7);
                        case 18,19 -> at(i.cp,3,4,7,8,15,16,17);
                        case 20 -> at(i.cp,5,6,17);
                        default -> throw new Bad("unhandled instruction CP operand");
                    }
                }
            }
        }
        List<Object> instructionFacts(M m) {
            List<Object> list=new ArrayList<>();for(I i:m.ins)list.add(obj("offset",i.off,"opcode",i.op,"operands",i.args,"constant",i.cp==0?null:constant(i.cp)));return list;
        }
        List<Object> memberFacts(List<M> members) {
            List<M> ordered=new ArrayList<>(members);ordered.sort(Comparator.comparing(M::id));List<Object> result=new ArrayList<>();
            for(M m:ordered){Map<String,Object> x=obj("name",m.name,"descriptor",m.desc,"access",m.access,"attributes",attributeFacts(m.attrs));if(m.hasCode)x.put("code",obj("max_stack",m.maxStack,"max_locals",m.maxLocals,"instructions",instructionFacts(m),"exception_handlers",m.handlers));result.add(x);}return result;
        }
        Map<String,Object> facts() {
            List<Object> cs=new ArrayList<>();if(components!=null)for(Component c:components)cs.add(obj("name",c.name,"descriptor",c.desc,"attributes",attributeFacts(c.attrs)));
            List<Object> bs=new ArrayList<>();for(int i=0;i<bootstraps.size();i++)bs.add(bootstrap(i,0,new HashSet<>()));
            return obj("minor",minor,"major",major,"access",access,"name",name,"superclass",sup,"interfaces",interfaces,
                "record_attribute_present",components!=null,"record_components",components==null?null:cs,
                "class_attributes",attributeFacts(attrs),"fields",memberFacts(fields),"methods",memberFacts(methods),"bootstraps",bs);
        }
        List<Object> gettersFor(M field) {
            List<Object> result=new ArrayList<>();
            for(M m:methods){
                if((m.access&8)!=0||!m.desc.equals("()"+field.desc)||m.ins.size()!=3||!m.handlers.isEmpty())continue;
                I a=m.ins.get(0),b=m.ins.get(1),c=m.ins.get(2);
                if(a.op==42&&b.op==180&&c.op==returnOp(field.desc)&&refers(b.cp,field))result.add(obj("name",m.name,"descriptor",m.desc,"access",m.access,"evidence","exact aload_0/getfield/typed-return; no handlers"));
            }
            return result;
        }
        boolean refers(int cpIndex,M f) { C ref=at(cpIndex,9);C nt=at(ref.b,12);return cls((Integer)ref.a).equals(name)&&utf((Integer)nt.a).equals(f.name)&&utf(nt.b).equals(f.desc); }
        List<Object> correlations() {
            List<Object> out=new ArrayList<>();
            for(M f:fields)if((f.access&8)==0)out.add(obj("field",obj("name",f.name,"descriptor",f.desc,"access",f.access),"exact_getter_methods",gettersFor(f)));
            return out;
        }
        List<Object> constructorRecipes() {
            List<Object> out=new ArrayList<>();
            for(M m:methods)if(m.name.equals("<init>")){
                List<Object> stores=new ArrayList<>();
                for(int j=0;j<m.ins.size();j++){I i=m.ins.get(j);if(i.op!=181)continue;C ref=at(i.cp,9);C nt=at(ref.b,12);
                    String d=utf(nt.b);I value=j>0?m.ins.get(j-1):null,receiver=j>1?m.ins.get(j-2):null;Integer slot=loadSlot(value,d);
                    stores.add(obj("offset",i.off,"field",constant(i.cp),"adjacent_this_parameter_slot",receiver!=null&&receiver.op==42?slot:null,"evidence","adjacency only; no control-flow or semantic constructor proof"));
                }
                out.add(obj("descriptor",m.desc,"access",m.access,"putfields",stores));
            }
            return out;
        }
        List<Object> recipes() {
            List<Object> result=new ArrayList<>();
            for(int bi=0;bi<bootstraps.size();bi++){
                B b=bootstraps.get(bi);C h=at(b.handle,15),ref=at(h.b,9,10,11);C nt=at(ref.b,12);
                if(!cls((Integer)ref.a).equals("java/lang/runtime/ObjectMethods"))continue;
                List<String> issues=new ArrayList<>();
                if((Integer)h.a!=6||ref.tag!=10||!utf((Integer)nt.a).equals("bootstrap")||!utf(nt.b).equals(OBJECT_METHODS_DESC))issues.add("mismatch: ObjectMethods bootstrap handle identity");
                String owner=null,names=null;
                if(b.args.length<2)issues.add("mismatch: fewer than two bootstrap arguments");
                else {
                    if(at(b.args[0],1,3,4,5,6,7,8,15,16,17).tag==7)owner=cls(b.args[0]);else issues.add("mismatch: first argument is not Class");
                    if(at(b.args[1],1,3,4,5,6,7,8,15,16,17).tag==8)names=utf((Integer)cp[b.args[1]].a);else issues.add("mismatch: second argument is not String");
                }
                if(!name.equals(owner))issues.add("mismatch: bootstrap owner differs from this class");
                List<String> labels=names==null?List.of():names.isEmpty()?List.of():Arrays.asList(names.split(";",-1));
                if(labels.size()!=b.args.length-2)issues.add("mismatch: label/getter arity");
                if(new HashSet<>(labels).size()!=labels.size()||labels.contains(""))issues.add("ambiguous: empty or duplicate labels");
                List<Object> bindings=new ArrayList<>();Set<String> usedFields=new HashSet<>();
                for(int j=2;j<b.args.length;j++){
                    List<String> problems=new ArrayList<>();Object field=null;List<Object> getters=List.of();String label=j-2<labels.size()?labels.get(j-2):null;
                    C getter=at(b.args[j],3,4,5,6,7,8,15,16,17);
                    if(getter.tag!=15)problems.add("mismatch: getter argument is not a MethodHandle");
                    else {
                        C gr=at(getter.b,9,10,11);C gn=at(gr.b,12);String go=cls((Integer)gr.a),nn=utf((Integer)gn.a),dd=utf(gn.b);
                        if((Integer)getter.a!=1||gr.tag!=9)problems.add("ambiguous: getter is not REF_getField; no method-body inference");
                        else if(!go.equals(name))problems.add("mismatch: getter owner differs");
                        else {
                            List<M> fs=fields.stream().filter(f->f.name.equals(nn)&&f.desc.equals(dd)&&(f.access&8)==0).toList();
                            if(fs.size()!=1)problems.add("mismatch: field handle does not resolve to exactly one instance field");
                            else {M f=fs.get(0);field=obj("name",nn,"descriptor",dd,"access",f.access);getters=gettersFor(f);if(!usedFields.add(f.id()))problems.add("ambiguous: repeated field handle");}
                        }
                    }
                    if(components!=null){
                        int idx=j-2;if(idx>=components.size())problems.add("mismatch: getter exceeds Record arity");
                        else {Component c=components.get(idx);if(!Objects.equals(label,c.name))problems.add("mismatch: bootstrap label differs from Record component");if(field instanceof Map<?,?> fm&&(!c.name.equals(fm.get("name"))||!c.desc.equals(fm.get("descriptor"))))problems.add("mismatch: component identity differs from field handle");}
                    }
                    issues.addAll(problems);bindings.add(obj("ordinal",j-2,"bootstrap_label",label,"handle",constant(b.args[j]),"resolved_instance_field",field,"exact_getter_methods",getters,"issues",problems));
                }
                if(components!=null&&components.size()!=labels.size())issues.add("mismatch: Record/bootstrap arity");
                List<Object> calls=new ArrayList<>();
                for(M m:methods)for(I in:m.ins)if(in.op==186){C dyn=at(in.cp,18);if((Integer)dyn.a!=bi)continue;C dn=at(dyn.b,12);String callName=utf((Integer)dn.a),callDesc=utf(dn.b);
                    String expected=switch(callName){case "toString"->"(L"+name+";)Ljava/lang/String;";case "hashCode"->"(L"+name+";)I";case "equals"->"(L"+name+";Ljava/lang/Object;)Z";default->null;};
                    if(!Objects.equals(expected,callDesc))issues.add("mismatch: ObjectMethods invokedynamic name/type");
                    calls.add(obj("method",m.id(),"offset",in.off,"name",callName,"descriptor",callDesc));
                }
                result.add(obj("bootstrap_index_evidence_only",bi,"resolved_bootstrap",bootstrap(bi,0,new HashSet<>()),"labels",labels,"bindings",bindings,"invokedynamic_uses",calls,"correlation_status",issues.isEmpty()?"CORRELATED_EXACT_IDENTITIES":issues.stream().anyMatch(s->s.startsWith("mismatch"))?"MISMATCH":"AMBIGUOUS","issues",issues,
                    "component_names_recovered",false,"note",components==null?"Record absent: labels are bootstrap strings, not recovered Record components":"Record component identities are independently preserved"));
            }
            return result;
        }
        List<Object> componentIdentities() {
            List<Object> out=new ArrayList<>();if(components==null)return out;
            StringBuilder ctor=new StringBuilder("(");for(Component c:components)ctor.append(c.desc);ctor.append(")V");
            for(Component c:components){
                List<String> issues=new ArrayList<>();List<Object> fs=new ArrayList<>(),ms=new ArrayList<>();
                for(M f:fields)if(f.name.equals(c.name)&&f.desc.equals(c.desc)){fs.add(obj("name",f.name,"descriptor",f.desc,"access",f.access));if((f.access&0x1f)!=0x12)issues.add("field is not private final instance");}
                for(M m:methods)if(m.name.equals(c.name)&&m.desc.equals("()"+c.desc)){ms.add(obj("name",m.name,"descriptor",m.desc,"access",m.access));if((m.access&0x109)!=1)issues.add("accessor not public nonstatic nonnative");}
                if(fs.size()!=1)issues.add("missing/ambiguous exact field identity");if(ms.size()!=1)issues.add("missing/ambiguous exact accessor identity");
                long ct=methods.stream().filter(m->m.name.equals("<init>")&&m.desc.equals(ctor.toString())).count();if(ct!=1)issues.add("missing/ambiguous canonical descriptor constructor");
                out.add(obj("component",c.name,"descriptor",c.desc,"exact_fields",fs,"exact_accessors",ms,"canonical_constructor_descriptor",ctor.toString(),"canonical_constructor_identity_count",ct,"status",issues.isEmpty()?"EXACT_IDENTITIES_PRESENT":"MISMATCH","issues",issues));
            }
            if(components.isEmpty())out.add(obj("zero_component_canonical_constructor","()V","identity_count",methods.stream().filter(m->m.name.equals("<init>")&&m.desc.equals("()V")).count()));
            return out;
        }
    }
    static List<Object> attributeFacts(List<A> attrs) {
        List<A> order=new ArrayList<>(attrs);order.sort(Comparator.comparing(a->a.name));List<Object> out=new ArrayList<>();
        for(A a:order){if(Set.of("SourceFile","LineNumberTable","LocalVariableTable","LocalVariableTypeTable","StackMapTable","SourceDebugExtension").contains(a.name))continue;out.add(a.fact());}return out;
    }
    static boolean unqualified(String s) { return !s.isEmpty()&&s.chars().noneMatch(c->".;[/<>".indexOf(c)>=0); }
    static int typeEnd(String s,int p,boolean allowVoid) {
        require(p<s.length(),"truncated descriptor");int start=p;char c=s.charAt(p++);
        if("BCDFIJSZ".indexOf(c)>=0||(allowVoid&&c=='V'))return p;
        if(c=='['){int dims=1;while(p<s.length()&&s.charAt(p)=='['){p++;dims++;}require(dims<=255,"array dimensions");return typeEnd(s,p,false);}
        if(c=='L'){int e=s.indexOf(';',p);require(e>p,"invalid object descriptor");String n=s.substring(p,e);require(Arrays.stream(n.split("/",-1)).allMatch(RecordStructureAudit::unqualified),"invalid object name");return e+1;}
        throw new Bad("invalid descriptor at " + start + ": " + s);
    }
    static void fieldDesc(String s) { require(typeEnd(s,0,false)==s.length(),"trailing field descriptor"); }
    static void methodDesc(String s) {
        require(s.startsWith("("),"bad method descriptor");int p=1,slots=0;
        while(p<s.length()&&s.charAt(p)!=')'){int start=p;p=typeEnd(s,p,false);char c=s.charAt(start);slots+=c=='J'||c=='D'?2:1;require(slots<=255,"parameter slot bound");}
        require(p<s.length()&&s.charAt(p)==')',"bad method descriptor end");require(typeEnd(s,p+1,true)==s.length(),"trailing method descriptor");
    }
    /** Syntax only: does not resolve type variables or assert generic type compatibility. */
    static final class Sig {
        final String s;int p,depth;Sig(String s){this.s=s;}
        char peek(){require(p<s.length(),"truncated component Signature");return s.charAt(p);}
        void ident(){int start=p;while(p<s.length()&&".;[/<>:".indexOf(s.charAt(p))<0)p++;require(p>start,"invalid Signature identifier");}
        void ref(){require(++depth<=MAX_DEPTH,"Signature depth bound");char c=peek();p++;
            if(c=='T'){ident();require(peek()==';',"type variable terminator");p++;}
            else if(c=='['){char a=peek();if("BCDFIJSZ".indexOf(a)>=0)p++;else ref();}
            else if(c=='L'){ident();while(p<s.length()&&peek()=='/'){p++;ident();}args();while(peek()=='.'){p++;ident();args();}require(peek()==';',"class Signature terminator");p++;}
            else throw new Bad("invalid component field Signature");depth--;
        }
        void args(){if(peek()!='<')return;p++;int n=0;while(peek()!='>'){n++;char c=peek();if(c=='*')p++;else{if(c=='+'||c=='-')p++;ref();}}require(n>0,"empty type arguments");p++;}
        void parse(){ref();require(p==s.length(),"trailing component Signature");}
    }
    static int returnOp(String d){return switch(d.charAt(0)){case 'J'->173;case 'F'->174;case 'D'->175;case 'L','['->176;default->172;};}
    static Integer loadSlot(I i,String desc){
        if(i==null)return null;int base=switch(desc.charAt(0)){case 'J'->22;case 'F'->23;case 'D'->24;case 'L','['->25;default->21;};
        if(i.op==base)return i.args.get(0);int compact=26+(base-21)*4;if(i.op>=compact&&i.op<compact+4)return i.op-compact;
        if(i.op==196&&i.args.get(0)==base)return i.args.get(1);return null;
    }
    static List<I> decode(byte[] code){
        R r=new R(code);List<I> out=new ArrayList<>();List<Integer> branches=new ArrayList<>();Set<Integer> starts=new HashSet<>();
        while(r.p<r.end){int off=r.p,op=r.u1(),cp=0;List<Integer> args=new ArrayList<>();starts.add(off);require(op<=201,"reserved opcode " + op);
            if(op==18)cp=r.u1();
            else if(op==19||op==20||(op>=178&&op<=187)||op==189||op==192||op==193||op==197){cp=r.u2();if(op==185){int count=r.u1();require(count>0&&r.u1()==0,"bad invokeinterface operands");args.add(count);}if(op==186)require(r.u2()==0,"bad invokedynamic reserved bytes");if(op==197){int dims=r.u1();require(dims>0,"bad multianewarray");args.add(dims);}}
            else if(op==170||op==171){while(r.p%4!=0)require(r.u1()==0,"nonzero switch padding");int def=(int)r.u4();args.add(def);branches.add(off+def);
                if(op==170){int lo=(int)r.u4(),hi=(int)r.u4();long n=(long)hi-lo+1;require(n>=0&&n<=16384,"tableswitch bound");args.add(lo);args.add(hi);while(n-->0){int jump=(int)r.u4();args.add(jump);branches.add(off+jump);}}
                else {int n=(int)r.u4();require(n>=0&&n<=8192,"lookupswitch bound");args.add(n);long prior=Long.MIN_VALUE;while(n-->0){int key=(int)r.u4(),jump=(int)r.u4();require(key>prior,"unsorted lookup keys");prior=key;args.add(key);args.add(jump);branches.add(off+jump);}}}
            else if(op==196){int sub=r.u1();require((sub>=21&&sub<=25)||(sub>=54&&sub<=58)||sub==132||sub==169,"bad wide opcode");args.add(sub);args.add(r.u2());if(sub==132)args.add((int)(short)r.u2());}
            else if((op>=153&&op<=168)||op==198||op==199){int d=(short)r.u2();args.add(d);branches.add(off+d);}
            else if(op==200||op==201){int d=(int)r.u4();args.add(d);branches.add(off+d);}
            else if(op==17)args.add((int)(short)r.u2());
            else if(op==132){args.add(r.u1());args.add((int)(byte)r.u1());}
            else if(op==16)args.add((int)(byte)r.u1());
            else if((op>=21&&op<=25)||(op>=54&&op<=58)||op==169||op==188){int v=r.u1();if(op==188)require(v>=4&&v<=11,"bad newarray type");args.add(v);}
            out.add(new I(off,op,args,cp));
        }
        for(int target:branches)require(starts.contains(target),"branch not at instruction boundary");return out;
    }
    static byte[] readBounded(InputStream in)throws IOException {byte[] b=in.readNBytes(MAX_BYTES+1);require(b.length<=MAX_BYTES,"input byte limit");return b;}
    static byte[] input(String spec)throws IOException {
        int bang=spec.indexOf('!');if(bang<0){Path p=Path.of(spec);require(Files.size(p)<=MAX_BYTES,"input size limit");try(InputStream in=Files.newInputStream(p)){return readBounded(in);}}
        Path p=Path.of(spec.substring(0,bang));String entry=spec.substring(bang+1);safeEntry(entry);
        try(ZipFile z=new ZipFile(p.toFile())){ZipEntry found=null;int count=0;Enumeration<? extends ZipEntry> es=z.entries();while(es.hasMoreElements()){ZipEntry e=es.nextElement();require(++count<=200000,"zip entry bound");if(e.getName().equals(entry)){require(found==null,"duplicate zip entry");found=e;}}if(found==null)throw new FileNotFoundException(spec);require(found.getSize()<=MAX_BYTES,"zip inflated size bound");try(InputStream in=z.getInputStream(found)){return readBounded(in);}}
    }
    static void safeEntry(String e){require(!e.isEmpty()&&!e.startsWith("/")&&!e.contains("\\")&&!e.contains(":"),"unsafe entry");for(String s:e.split("/",-1))require(!s.isEmpty()&&!s.equals(".")&&!s.equals(".."),"unsafe entry segment");require(e.endsWith(".class"),"not a .class entry");}
    static String spec(String root,String entry){safeEntry(entry);Path p=Path.of(root);return Files.isDirectory(p)?p.resolve(entry).toString():root+"!"+entry;}
    static Map<String,Object> audit(String source,String expected) {
        Map<String,Object> out=obj("input",source,"status","INVALID");byte[] bytes=null;
        try {
            bytes=input(source);out.put("bytes",bytes.length);out.put("sha256",sha(bytes));CF c=new CF(bytes);
            if(expected!=null)require((c.name+".class").equals(expected),"entry/this_class mismatch");
            out.put("status",c.unsupported.isEmpty()?"PARSED":"UNSUPPORTED");out.put("facts",c.facts());out.put("unsupported",c.unsupported);
            out.put("representation",c.components!=null?"RECORD_ATTRIBUTE_PRESENT":"java/lang/Record".equals(c.sup)?"RECORD_SUPERCLASS_WITHOUT_RECORD_ATTRIBUTE":"NOT_RECORD_SHAPED");
            out.put("component_identity_correlations",c.componentIdentities());out.put("field_accessor_correlations",c.correlations());out.put("constructor_store_recipes",c.constructorRecipes());out.put("object_methods_recipes",c.recipes());
            out.put("record_component_names_inferred",false);
        } catch(FileNotFoundException|NoSuchFileException e){out.put("status","MISSING");out.put("error",e.toString());}
        catch(Bad|IOException e){out.put("status","INVALID");out.put("error",e.toString());if(bytes!=null){out.put("raw_class_sha256",sha(bytes));out.put("raw_class_hex",hex(bytes));}}
        return out;
    }
    static Map<String,Object> envelope(String mode) {
        return obj("schema_version",1,"tool","RecordStructureAudit","policy","supplemental-record-structure-v4","mode",mode,
            "strict_match_proven",false,"runtime",false,"whole",false,"runtime_proven",false,"whole_original_jar_proven",false,
            "target_classes_loaded_or_executed",false,"supplemental_record_facts_only",true,
            "bounds",obj("class_bytes",MAX_BYTES,"selected_classes",MAX_CLASSES,"nesting_depth",MAX_DEPTH,"zip_entries",200000,"major_version_range","45..65; Record only >=60"),
            "limitations",List.of("Not the existing strict oracle; no runtime, verifier, whole-jar or source-equivalence proof", "Preserves ordered components, annotation elements, labels and handles; never invents missing components or accessors", "Unknown attributes retain complete raw bytes and block supplemental equivalence", "Signature syntax is checked for components; type-variable resolution, erasure compatibility and annotation type-path semantics are not proven", "Accessor proof accepts only exact three-instruction field getters without handlers; all other code remains explicit, not guessed", "Constructor stores are adjacency observations, not dataflow proof", "Code offsets, opcode widths, max stack/locals, exception handlers and bootstrap order remain conservative comparison facts", "Source/debug/StackMapTable excluded from supplemental comparison; use unchanged strict oracle for those and all other strict facts", "Parser checks selected structural constraints; it is not a complete JVMS verifier"));
    }
    static void differences(Object a,Object b,String path,List<Object> result) {
        if(Objects.equals(a,b))return;
        if(a instanceof Map<?,?> am&&b instanceof Map<?,?> bm){Set<String> keys=new TreeSet<>();am.keySet().forEach(k->keys.add(k.toString()));bm.keySet().forEach(k->keys.add(k.toString()));for(String key:keys)differences(am.get(key),bm.get(key),path+"/"+key,result);}
        else if(a instanceof List<?> al&&b instanceof List<?> bl){int n=Math.max(al.size(),bl.size());for(int i=0;i<n;i++)differences(i<al.size()?al.get(i):null,i<bl.size()?bl.get(i):null,path+"/"+i,result);}
        else result.add(obj("fact",path,"original",a,"generation",b));
    }
    static Map<String,Object> compare(String original,String generation,String entry) {
        Map<String,Object> a=audit(spec(original,entry),entry),b=audit(spec(generation,entry),entry);List<Object> diffs=new ArrayList<>();
        String status;
        if(!a.get("status").equals("PARSED")||!b.get("status").equals("PARSED"))status="UNPROVEN_INPUT";
        else {differences(a.get("facts"),b.get("facts"),"facts",diffs);status=diffs.isEmpty()?"SUPPLEMENTAL_FACTS_EQUAL":"MISMATCH";}
        return obj("entry",entry,"status",status,"strict_match_proven",false,"original",a,"generation",b,"differences",diffs);
    }
    static String json(Object x) {StringBuilder s=new StringBuilder();json(x,s,0);return s.toString();}
    static void json(Object x,StringBuilder s,int depth){
        if(x==null){s.append("null");return;}if(x instanceof Boolean||x instanceof Number){s.append(x);return;}
        if(x instanceof Map<?,?> m){s.append('{');boolean first=true;for(var e:m.entrySet()){if(!first)s.append(',');s.append('\n').append("  ".repeat(depth+1));json(e.getKey().toString(),s,depth+1);s.append(": ");json(e.getValue(),s,depth+1);first=false;}if(!first)s.append('\n').append("  ".repeat(depth));s.append('}');return;}
        if(x instanceof Iterable<?> values){s.append('[');boolean first=true;for(Object value:values){if(!first)s.append(',');s.append('\n').append("  ".repeat(depth+1));json(value,s,depth+1);first=false;}if(!first)s.append('\n').append("  ".repeat(depth));s.append(']');return;}
        s.append('"');String text=x.toString();for(int i=0;i<text.length();i++){char c=text.charAt(i);switch(c){case '"'->s.append("\\\"");case '\\'->s.append("\\\\");case '\n'->s.append("\\n");case '\r'->s.append("\\r");case '\t'->s.append("\\t");default->{if(c<32||Character.isSurrogate(c))s.append(String.format("\\u%04x",(int)c));else s.append(c);}}}s.append('"');
    }
    static void save(String file,Object value)throws IOException {Path path=Path.of(file);if(path.getParent()!=null)Files.createDirectories(path.getParent());String text=json(value)+"\n";require(text.length()<=128*1024*1024,"report output limit");Files.writeString(path,text,StandardCharsets.UTF_8);}

    // Tests use audited fixture bytes and local byte edits. No target class definition/reflection.
    static void put2(byte[] b,int p,int n){b[p]=(byte)(n>>>8);b[p+1]=(byte)n;}
    static void put4(byte[] b,int p,int n){put2(b,p,n>>>16);put2(b,p+2,n);}
    static int u2(byte[] b,int p){return ((b[p]&255)<<8)|(b[p+1]&255);}
    static byte[] insert(byte[] b,int p,byte[] add){byte[] result=new byte[b.length+add.length];System.arraycopy(b,0,result,0,p);System.arraycopy(add,0,result,p,add.length);System.arraycopy(b,p,result,p+add.length,b.length-p);return result;}
    static byte[] utfAppend(byte[] bytes,String text)throws IOException {CF c=new CF(bytes);ByteArrayOutputStream out=new ByteArrayOutputStream();DataOutputStream d=new DataOutputStream(out);d.writeByte(1);d.writeUTF(text);byte[] x=insert(bytes,c.cpEnd,out.toByteArray());put2(x,8,c.cp.length+1);return x;}
    static byte[] componentAttribute(byte[] original,String name,byte[] payload)throws IOException {
        byte[] b=utfAppend(original,name);CF c=new CF(b);require(c.components!=null&&!c.components.isEmpty(),"test needs component");Component comp=c.components.get(0);
        ByteArrayOutputStream out=new ByteArrayOutputStream();DataOutputStream d=new DataOutputStream(out);d.writeShort(c.cp.length-1);d.writeInt(payload.length);d.write(payload);
        byte[] add=out.toByteArray();byte[] result=insert(b,comp.end,add);put2(result,comp.countOffset,u2(b,comp.countOffset)+1);put4(result,c.recordAttr.header+2,c.recordAttr.end-c.recordAttr.start+add.length);return result;
    }
    static void test(List<Object> tests,String name,Runnable action){action.run();tests.add(obj("test",name,"passed",true));}
    static void bad(byte[] b,String expected){try{new CF(b);throw new AssertionError("accepted malformed input: "+expected);}catch(Bad e){require(e.getMessage().contains(expected),"unexpected failure: "+e.getMessage()+" wanted "+expected);}}
    static void selftest(String root,String report)throws Exception {
        Path dir=Path.of(root);byte[] normal=Files.readAllBytes(dir.resolve("Normal.class"));CF n=new CF(normal);List<Object> tests=new ArrayList<>();
        test(tests,"normal record exact identities and ObjectMethods",()->{require(n.components.size()==2,"normal components");require(n.recipes().size()==1,"normal bootstrap");require(json(n.componentIdentities()).contains("EXACT_IDENTITIES_PRESENT"),"normal identity");require(json(n.recipes()).contains("CORRELATED_EXACT_IDENTITIES"),"normal recipe");});
        test(tests,"zero component is present empty Record, not absent",()->{try{CF c=new CF(Files.readAllBytes(dir.resolve("Zero.class")));require(c.components!=null&&c.components.isEmpty(),"zero Record");require(json(c.recipes()).contains("CORRELATED_EXACT_IDENTITIES"),"zero recipe");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"nested generic Signature and visible/invisible component/type annotations",()->{try{CF c=new CF(Files.readAllBytes(dir.resolve("Fixtures$Generic.class")));String f=json(c.facts());require(f.contains("Ljava/util/List<TT;>;"),"generic Signature");for(String a:List.of("RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations","InnerClasses","NestHost"))require(f.contains(a),"missing "+a);require(c.unsupported.isEmpty(),"generic unsupported");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"all strict prefixes fail closed",()->{for(int i=0;i<normal.length;i++){try{new CF(Arrays.copyOf(normal,i));throw new AssertionError("accepted prefix "+i);}catch(Bad expected){}}});
        test(tests,"trailing data fails closed",()->bad(Arrays.copyOf(normal,normal.length+1),"trailing bytes"));
        test(tests,"bad magic fails closed",()->{byte[] b=normal.clone();b[0]=0;bad(b,"bad class magic");});
        test(tests,"oversized declared attribute fails closed",()->{byte[] b=normal.clone();put4(b,n.recordAttr.header+2,MAX_BYTES+1);bad(b,"length bound exceeded");});
        test(tests,"illegal component Code attribute fails closed",()->{try{bad(componentAttribute(normal,"Code",new byte[0]),"illegal component attribute");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"unknown component attribute retained and blocks equality",()->{try{CF c=new CF(componentAttribute(normal,"VendorComponent",new byte[]{0,1,(byte)255}));String f=json(c.facts());require(!c.unsupported.isEmpty()&&f.contains("0001ff"),"unknown raw bytes");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"malformed component Signature rejected",()->{try{byte[] b=utfAppend(normal,"I");CF c=new CF(b);byte[] payload={(byte)((c.cp.length-1)>>>8),(byte)(c.cp.length-1)};bad(componentAttribute(b,"Signature",payload),"invalid component field Signature");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"illegal component type annotation target rejected",()->{try{bad(componentAttribute(normal,"RuntimeVisibleTypeAnnotations",new byte[]{0,1,0x14}),"illegal record component type annotation target");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"malformed component annotation constant index rejected",()->{try{bad(componentAttribute(normal,"RuntimeVisibleAnnotations",new byte[]{0,1,0,0,0,0}),"invalid CP index");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"duplicate component Signature attribute rejected",()->{try{byte[] b=utfAppend(normal,"Ljava/lang/String;");CF c=new CF(b);byte[] p={(byte)((c.cp.length-1)>>>8),(byte)(c.cp.length-1)};byte[] first=componentAttribute(b,"Signature",p);bad(componentAttribute(first,"Signature",p),"duplicate attribute component/Signature");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"missing Record is not zero-component; constructor/getters still observed",()->{byte[] b=normal.clone();int p=n.recordAttr.header; // Remove last class Record attribute and decrement class attributes count, using its exact envelope.
            int countOffset=classAttributeCountOffset(n);int size=n.recordAttr.end-p;byte[] x=new byte[b.length-size];System.arraycopy(b,0,x,0,p);System.arraycopy(b,n.recordAttr.end,x,p,b.length-n.recordAttr.end);put2(x,countOffset,u2(b,countOffset)-1);CF c=new CF(x);require(c.components==null&&c.sup.equals("java/lang/Record"),"absent record");require(c.constructorRecipes().size()==1&&c.correlations().size()==2,"record-shaped evidence");require(json(c.recipes()).contains("component_names_recovered"),"label caveat");});
        test(tests,"component identity rename does not rename field or accessor",()->{try{byte[] b=utfAppend(normal,"renamed");CF c=new CF(b);Component component=c.components.get(0);put2(b,component.countOffset-4,c.cp.length-1);CF changed=new CF(b);require(json(changed.componentIdentities()).contains("MISMATCH"),"identity mismatch not reported");require(json(changed.recipes()).contains("MISMATCH"),"recipe mismatch not reported");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"unused CP extension canonical equality",()->{try{CF c=new CF(utfAppend(normal,"unused"));require(n.facts().equals(c.facts()),"CP layout leaked into canonical facts");}catch(IOException e){throw new UncheckedIOException(e);}});
        test(tests,"instruction truncation and illegal wide rejected",()->{try{decode(new byte[]{(byte)186,0,1,0});throw new AssertionError();}catch(Bad expected){}try{decode(new byte[]{(byte)196,0,0,0});throw new AssertionError();}catch(Bad expected){}});
        test(tests,"unsafe input entry rejected",()->{try{safeEntry("../X.class");throw new AssertionError();}catch(Bad expected){}});
        Map<String,Object> out=envelope("selftest");out.put("tests",tests);out.put("passed",tests.size());out.put("failed",0);out.put("fixture_sha256",obj("Normal.class",sha(normal),"Zero.class",sha(Files.readAllBytes(dir.resolve("Zero.class"))),"Fixtures$Generic.class",sha(Files.readAllBytes(dir.resolve("Fixtures$Generic.class")))));save(report,out);
    }
    static int classAttributeCountOffset(CF c){ // Locate using the already validated structural lengths, not byte search.
        R r=new R(c.bytes,c.cpEnd,c.bytes.length);r.bytes(6);r.bytes(r.u2()*2);
        for(int group=0;group<2;group++)for(int n=r.u2();n>0;n--){r.bytes(6);for(int a=r.u2();a>0;a--){r.u2();r.bytes(r.len());}}
        return r.p;
    }
    public static void main(String[] args)throws Exception {
        require(args.length>=3,"usage: inspect OUT CLASS_OR_JAR!ENTRY... | compare OUT ORIGINAL_ROOT GENERATION_ROOT ENTRY... | selftest FIXTURE_CLASSES OUT");
        if(args[0].equals("selftest")){require(args.length==3,"selftest requires fixture classes and output");selftest(args[1],args[2]);return;}
        Map<String,Object> out=envelope(args[0]);List<Object> results=new ArrayList<>();
        if(args[0].equals("inspect")){require(args.length-2<=MAX_CLASSES,"too many selected inputs");for(int i=2;i<args.length;i++)results.add(audit(args[i],null));}
        else if(args[0].equals("compare")){require(args.length>=5&&args.length-4<=MAX_CLASSES,"compare requires 1..32 entries");out.put("original_root",args[2]);out.put("generation_root",args[3]);for(int i=4;i<args.length;i++)results.add(compare(args[2],args[3],args[i]));}
        else throw new Bad("unknown mode");out.put("results",results);save(args[1],out);
    }
}
