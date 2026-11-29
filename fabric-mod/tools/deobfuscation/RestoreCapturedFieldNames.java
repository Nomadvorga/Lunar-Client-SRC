import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import org.objectweb.asm.*;

/** Candidate-only, explicit captured-field identity restoration. No hierarchy remapping,
 * target loading, original input, COMPUTE_*, code/frame graft, or literal replacement.
 * TSV: captured-field-names-v1; class TAB owner TAB candidateSHA256 for EVERY class;
 * field TAB owner TAB old TAB new TAB descriptor TAB exactAccessHex TAB candidateSHA256.
 * Renames only exact declared/CONSTANT_Fieldref owner+name+descriptor identities.
 * Handles and recursively nested condy refer to those same typed CP Fieldrefs.
 * Actual output is a bounded raw CP/declaration patch; an independent ASM visitor
 * supplies full normalized forward and inverse gates. Unknown attributes fail closed.
 */
public final class RestoreCapturedFieldNames {
    static final int MAX_CLASS=8*1024*1024, MAX_CLASSES=4096, MAX_RULES=256;
    static final long MAX_TOTAL=128L*1024*1024;
    record Key(String owner,String name,String desc) {}
    record Rule(Key from,String to,int flags,String sha) {}
    record Spec(SortedMap<String,String> pins,Map<Key,Rule> rules) {}
    record Field(int flags,String name,String desc,int nameOffset) {}
    record Cp(int tag,int offset,int end,int a,int b,String text) {}
    static void check(boolean ok,String text) { if(!ok)throw new IllegalArgumentException(text); }

    public static void main(String[] args) throws Exception {
        check(args.length==4,"usage: candidate-directory mapping.tsv NEW-output-directory NEW-audit.json");
        Path input=Path.of(args[0]).toRealPath(), specPath=Path.of(args[1]).toRealPath();
        Path out=Path.of(args[2]).toAbsolutePath().normalize(), audit=Path.of(args[3]).toAbsolutePath().normalize();
        rejectLinks(input); rejectLinks(specPath); rejectLinks(out); rejectLinks(audit);
        check(Files.isDirectory(input)&&Files.isRegularFile(specPath),"candidate/spec input type");
        check(!Files.exists(out,LinkOption.NOFOLLOW_LINKS)&&!Files.exists(audit,LinkOption.NOFOLLOW_LINKS),"output/audit already exists");
        check(!out.startsWith(input)&&!input.startsWith(out)&&!specPath.startsWith(out),"output overlaps input/spec");
        check(!audit.startsWith(out)&&!out.startsWith(audit)&&!audit.startsWith(input)&&!audit.equals(specPath),"audit overlaps input/output/spec");
        byte[] specBytes=bounded(specPath,1024*1024); Spec spec=parseSpec(specBytes);
        SortedMap<String,Raw> classes=new TreeMap<>(); long total=0;
        try(var walk=Files.walk(input,32)) {
            for(Iterator<Path> it=walk.iterator();it.hasNext();) {
                Path p=it.next(); check(!Files.isSymbolicLink(p),"candidate symlink");
                if(Files.isDirectory(p,LinkOption.NOFOLLOW_LINKS))continue;
                check(Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS)&&p.toString().endsWith(".class"),"non-class candidate entry");
                check(classes.size()<MAX_CLASSES,"too many classes");
                byte[] bytes=bounded(p,MAX_CLASS); total+=bytes.length; check(total<=MAX_TOTAL,"candidate total bound");
                Raw raw=new Raw(bytes); check(input.relativize(p).toString().replace('\\','/').equals(raw.owner+".class"),"entry/owner mismatch");
                check(classes.put(raw.owner,raw)==null,"duplicate owner");
            }
        }
        check(!classes.isEmpty()&&classes.keySet().equals(spec.pins.keySet()),"pins must cover all selected generated classes exactly");
        for(var e:classes.entrySet())check(sha(e.getValue().bytes).equals(spec.pins.get(e.getKey())),"candidate SHA mismatch: "+e.getKey());
        validate(classes,spec);
        Map<Key,Rule> inverse=new LinkedHashMap<>();
        for(Rule r:spec.rules.values()) {
            Key key=new Key(r.from.owner,r.to,r.from.desc);
            check(inverse.put(key,new Rule(key,r.from.name,r.flags,r.sha))==null,"non-bijective inverse");
        }
        SortedMap<String,byte[]> outputs=new TreeMap<>(); List<Object> results=new ArrayList<>();
        for(var e:classes.entrySet()) {
            Raw before=e.getValue(); byte[] afterBytes=patch(before,spec.rules); Raw after=new Raw(afterBytes);
            Map<String,Object> rawGate=onlyAuthorized(before,after,spec.rules);
            byte[] beforeNorm=asm(before.bytes,Map.of()), afterNorm=asm(afterBytes,Map.of());
            byte[] expected=asm(before.bytes,spec.rules);
            check(Arrays.equals(afterNorm,expected),"normalized forward identity failed: "+e.getKey());
            check(Arrays.equals(beforeNorm,asm(afterBytes,inverse)),"normalized inverse identity failed: "+e.getKey());
            byte[] undone=patch(after,inverse);
            check(Arrays.equals(beforeNorm,asm(undone,Map.of())),"raw inverse normalized identity failed: "+e.getKey());
            check(Arrays.equals(afterNorm,asm(undone,spec.rules)),"inverse/forward normalized identity failed: "+e.getKey());
            outputs.put(e.getKey(),afterBytes);
            results.add(map("owner",e.getKey(),"candidateSha256",sha(before.bytes),"restoredSha256",sha(afterBytes),
                "candidateBytes",before.bytes.length,"restoredBytes",afterBytes.length,"byteIdentical",Arrays.equals(before.bytes,afterBytes),
                "authorizedRawGate",rawGate,"normalizedForwardIdentity",true,"normalizedInverseIdentity",true,
                "rawInverseNormalizedIdentity",true,"inverseForwardNormalizedIdentity",true));
        }
        // No writes until EVERY selected class, rule and identity gate has passed.
        Files.createDirectories(out.getParent()); Files.createDirectory(out);
        for(var e:outputs.entrySet()) {
            Path p=out.resolve(e.getKey()+".class"); Files.createDirectories(p.getParent());
            Files.write(p,e.getValue(),StandardOpenOption.CREATE_NEW);
        }
        List<Object> rules=new ArrayList<>();
        for(Rule r:spec.rules.values())rules.add(map("owner",r.from.owner,"oldName",r.from.name,"newName",r.to,
            "descriptor",r.from.desc,"exactFlags",String.format("%04x",r.flags),"candidateSha256",r.sha));
        Files.createDirectories(audit.getParent());
        Files.writeString(audit,json(map("schema","captured-field-restoration-v1","mappingSha256",sha(specBytes),"selected",classes.size(),
            "rules",rules,"classes",results,"originalInputRequired",false,"originalReadByTransformer",false,
            "targetClassesLoaded",false,"unknownAttributesRejected",true,"hierarchyRemapping",false,
            "codeFramesFlagsOrderInstructionsPreserved",true,"literalReplacement",false,"computeFramesOrMaxs",false))+"\n",
            StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println("Restored "+rules.size()+" authorized captured-field identities; "+classes.size()+" classes passed raw and full normalized forward/inverse gates.");
    }

    static Spec parseSpec(byte[] bytes) {
        String text=new String(bytes,StandardCharsets.UTF_8);
        check(Arrays.equals(text.getBytes(StandardCharsets.UTF_8),bytes),"invalid UTF-8 spec");
        String[] lines=text.split("\\R",-1); check(lines.length>1&&lines[0].equals("captured-field-names-v1"),"mapping schema");
        SortedMap<String,String> pins=new TreeMap<>(); Map<Key,Rule> rules=new LinkedHashMap<>(); Set<Key> destinations=new HashSet<>();
        for(int i=1;i<lines.length;i++) {
            if(lines[i].isEmpty()||lines[i].startsWith("#"))continue;
            String[] f=lines[i].split("\t",-1);
            if(f[0].equals("class")) {
                check(f.length==3&&owner(f[1])&&hash(f[2]),"invalid class pin line "+(i+1));
                check(pins.size()<MAX_CLASSES&&pins.put(f[1],f[2])==null,"duplicate/excess class pin");
            } else {
                check(f.length==7&&f[0].equals("field"),"invalid field rule line "+(i+1));
                check(owner(f[1])&&name(f[2])&&name(f[3])&&!f[2].equals(f[3])&&descriptor(f[4]),"invalid field identity");
                check(f[5].matches("[0-9a-fA-F]{4}")&&hash(f[6]),"invalid flags/SHA");
                int flags=Integer.parseInt(f[5],16);
                check((flags&(Opcodes.ACC_FINAL|Opcodes.ACC_SYNTHETIC|Opcodes.ACC_STATIC))==(Opcodes.ACC_FINAL|Opcodes.ACC_SYNTHETIC),"capture must be final synthetic instance field");
                check((flags&~0x50df)==0&&Integer.bitCount(flags&7)<=1&&(flags&Opcodes.ACC_VOLATILE)==0,"invalid capture access mask");
                Key key=new Key(f[1],f[2],f[4]);
                check(rules.size()<MAX_RULES&&rules.put(key,new Rule(key,f[3],flags,f[6]))==null,"duplicate/excess source rule");
                check(destinations.add(new Key(f[1],f[3],f[4])),"non-bijective destination");
            }
        }
        check(!rules.isEmpty(),"no field mappings");
        for(Rule r:rules.values())check(r.sha.equals(pins.get(r.from.owner)),"rule SHA/owner not covered by class pin");
        return new Spec(pins,rules);
    }
    static boolean name(String s) {
        if(s.isEmpty()||s.equals(".")||s.equals(".."))return false;
        for(char c:s.toCharArray())if(c<=32||".;[/\\<>:".indexOf(c)>=0)return false;
        return true;
    }
    static boolean owner(String s) {
        if(s.isEmpty()||s.startsWith("/")||s.endsWith("/")||s.contains("//"))return false;
        return Arrays.stream(s.split("/",-1)).allMatch(RestoreCapturedFieldNames::name);
    }
    static boolean descriptor(String s) {
        try {
            int p=0,dims=0; while(s.charAt(p)=='[') { p++; dims++; }
            if(dims>255)return false;
            char c=s.charAt(p++);
            if("BCDFIJSZ".indexOf(c)>=0)return p==s.length();
            return c=='L'&&s.endsWith(";")&&owner(s.substring(p,s.length()-1));
        } catch(RuntimeException e) { return false; }
    }
    static boolean hash(String s) { return s.matches("[0-9a-f]{64}"); }
    static void validate(Map<String,Raw> classes,Spec spec) {
        for(Rule r:spec.rules.values()) {
            Raw raw=classes.get(r.from.owner);
            List<Field> hits=raw.fields.stream().filter(f->f.name.equals(r.from.name)&&f.desc.equals(r.from.desc)).toList();
            check(hits.size()==1,"missing/ambiguous source field: "+r.from);
            check(hits.get(0).flags==r.flags,"exact flags mismatch: "+r.from);
            check(raw.fields.stream().noneMatch(f->f.name.equals(r.to)&&f.desc.equals(r.from.desc)),"destination declaration collision: "+r.from);
        }
        for(Raw raw:classes.values()) {
            for(Cp cp:raw.cp)if(cp!=null&&cp.tag==9) {
                Key k=raw.fieldKey(cp);
                for(Rule r:spec.rules.values())check(!k.equals(new Key(r.from.owner,r.to,r.from.desc)),"pre-existing destination Fieldref collision");
                // No virtual dispatch or inherited-owner renaming: reject a known inherited
                // alias of a mapped declaration rather than guessing a new symbolic owner.
                if(!spec.rules.containsKey(k)) {
                    Key resolved=resolve(k,classes,new HashSet<>());
                    check(resolved==null||!spec.rules.containsKey(resolved),"inherited Fieldref requires separate exact-owner policy: "+k);
                }
            }
            // Traversal validates all code, handles, nested condy, descriptors and attribute callbacks.
            asm(raw.bytes,spec.rules);
        }
    }
    static Key resolve(Key key,Map<String,Raw> classes,Set<String> seen) {
        check(seen.add(key.owner),"cyclic selected field hierarchy");
        Raw raw=classes.get(key.owner); if(raw==null)return null;
        if(raw.fields.stream().anyMatch(f->f.name.equals(key.name)&&f.desc.equals(key.desc)))return key;
        for(String iface:raw.interfaces) {
            Key k=resolve(new Key(iface,key.name,key.desc),classes,new HashSet<>(seen)); if(k!=null)return k;
        }
        return raw.parent==null?null:resolve(new Key(raw.parent,key.name,key.desc),classes,seen);
    }

    static byte[] patch(Raw raw,Map<Key,Rule> rules) throws IOException {
        byte[] pool=raw.bytes.clone(), body=Arrays.copyOfRange(raw.bytes,raw.bodyOffset,raw.bytes.length);
        ByteArrayOutputStream extra=new ByteArrayOutputStream(); DataOutputStream append=new DataOutputStream(extra);
        Map<String,Integer> utf=new HashMap<>(), nat=new HashMap<>(); int[] count={raw.cp.length}; boolean changed=false;
        for(int i=1;i<raw.cp.length;i++)if(raw.cp[i]!=null&&raw.cp[i].tag==1)utf.putIfAbsent(raw.cp[i].text,i);
        for(Field field:raw.fields) {
            Rule r=rules.get(new Key(raw.owner,field.name,field.desc)); if(r==null)continue;
            int ni=utfIndex(r.to,utf,count,append); put2(body,field.nameOffset-raw.bodyOffset,ni); changed=true;
        }
        for(Cp cp:raw.cp)if(cp!=null&&cp.tag==9) {
            Rule r=rules.get(raw.fieldKey(cp)); if(r==null)continue;
            int ni=utfIndex(r.to,utf,count,append), di=raw.cp[cp.b].b;
            String key=ni+":"+di; Integer idx=nat.get(key);
            if(idx==null) { idx=next(count); append.writeByte(12); append.writeShort(ni); append.writeShort(di); nat.put(key,idx); }
            put2(pool,cp.offset+3,idx); changed=true;
        }
        if(!changed)return raw.bytes;
        ByteArrayOutputStream result=new ByteArrayOutputStream();
        result.write(pool,0,8); DataOutputStream out=new DataOutputStream(result); out.writeShort(count[0]);
        result.write(pool,10,raw.bodyOffset-10); extra.writeTo(result); result.write(body);
        check(result.size()<=MAX_CLASS,"output class bound"); return result.toByteArray();
    }
    static int next(int[] count) { check(count[0]<65535,"constant pool exhausted"); return count[0]++; }
    static int utfIndex(String s,Map<String,Integer> utf,int[] count,DataOutputStream out) throws IOException {
        Integer i=utf.get(s); if(i!=null)return i;
        i=next(count); out.writeByte(1); out.writeUTF(s); utf.put(s,i); return i;
    }
    static void put2(byte[] bytes,int offset,int value) { bytes[offset]=(byte)(value>>>8); bytes[offset+1]=(byte)value; }

    /** Independent oracle over raw structures: all old CP entries and the entire
     * post-pool class body must be byte-identical except explicitly authorized identities.
     * In particular code arrays, flags, frames, order, attrs and literal CPs stay exact. */
    static Map<String,Object> onlyAuthorized(Raw a,Raw b,Map<Key,Rule> rules) {
        check(a.owner.equals(b.owner)&&b.cp.length>=a.cp.length&&a.fields.size()==b.fields.size(),"raw shape changed");
        Set<Integer> used=new HashSet<>(); int refs=0,decls=0;
        for(int i=1;i<a.cp.length;i++) {
            Cp x=a.cp[i],y=b.cp[i]; check((x==null)==(y==null),"raw CP holes changed"); if(x==null)continue;
            check(x.tag==y.tag,"raw CP tag changed");
            Rule r=x.tag==9?rules.get(a.fieldKey(x)):null;
            if(r==null)check(Arrays.equals(Arrays.copyOfRange(a.bytes,x.offset,x.end),Arrays.copyOfRange(b.bytes,y.offset,y.end)),"unauthorized CP mutation at "+i);
            else {
                check(x.a==y.a&&b.fieldKey(y).equals(new Key(r.from.owner,r.to,r.from.desc)),"wrong exact Fieldref patch");
                used.add(y.b); used.add(b.cp[y.b].a); refs++;
            }
        }
        byte[] expected=Arrays.copyOfRange(a.bytes,a.bodyOffset,a.bytes.length);
        byte[] actual=Arrays.copyOfRange(b.bytes,b.bodyOffset,b.bytes.length);
        for(int i=0;i<a.fields.size();i++) {
            Field x=a.fields.get(i),y=b.fields.get(i); Rule r=rules.get(new Key(a.owner,x.name,x.desc));
            check(x.flags==y.flags&&x.desc.equals(y.desc),"field flags/descriptor changed");
            check(y.name.equals(r==null?x.name:r.to),"unauthorized declaration mutation");
            if(r!=null) {
                int offset=y.nameOffset-b.bodyOffset;
                check(offset==x.nameOffset-a.bodyOffset,"declaration order changed");
                int idx=((actual[offset]&255)<<8)|(actual[offset+1]&255);
                put2(expected,offset,idx); used.add(idx); decls++;
            }
        }
        check(Arrays.equals(expected,actual),"unauthorized post-pool bytes changed (code/frames/flags/order/attributes)");
        Set<String> names=new HashSet<>(); for(Rule r:rules.values())names.add(r.to);
        for(int i=a.cp.length;i<b.cp.length;i++) {
            Cp cp=b.cp[i]; check(cp!=null&&used.contains(i),"unexplained appended CP entry");
            if(cp.tag==1)check(names.contains(cp.text),"unapproved appended UTF8");
            else check(cp.tag==12&&names.contains(b.utf(cp.a))&&descriptor(b.utf(cp.b)),"unapproved appended CP tag/value");
        }
        return map("onlyAuthorizedFieldIdentityDifferences",true,"declarationNames",decls,"exactFieldrefIdentities",refs,
            "allOtherPoolEntriesByteIdentical",true,"allOtherPostPoolBytesByteIdentical",true,"appendedPoolEntries",b.cp.length-a.cp.length);
    }

    static String renamed(Map<Key,Rule> rules,String owner,String name,String desc) {
        Rule r=rules.get(new Key(owner,name,desc)); return r==null?name:r.to;
    }
    static Object value(Object value,Map<Key,Rule> rules,int depth) {
        check(depth<64,"nested constant bound");
        if(value instanceof Handle h) {
            if(h.getTag()>=Opcodes.H_GETFIELD&&h.getTag()<=Opcodes.H_PUTSTATIC) {
                Rule r=rules.get(new Key(h.getOwner(),h.getName(),h.getDesc()));
                if(r!=null)check(h.getTag()==Opcodes.H_GETFIELD||h.getTag()==Opcodes.H_PUTFIELD,"static handle of mapped instance field");
                return new Handle(h.getTag(),h.getOwner(),renamed(rules,h.getOwner(),h.getName(),h.getDesc()),h.getDesc(),h.isInterface());
            }
            return h;
        }
        if(value instanceof ConstantDynamic c) {
            Object[] args=new Object[c.getBootstrapMethodArgumentCount()];
            for(int i=0;i<args.length;i++)args[i]=value(c.getBootstrapMethodArgument(i),rules,depth+1);
            return new ConstantDynamic(c.getName(),c.getDescriptor(),(Handle)value(c.getBootstrapMethod(),rules,depth+1),args);
        }
        return value; // Strings, Types, primitives and dynamic constant names stay unchanged.
    }
    static byte[] asm(byte[] bytes,Map<Key,Rule> rules) {
        ClassWriter writer=new ClassWriter(0);
        ClassVisitor visitor=new ClassVisitor(Opcodes.ASM9,writer) {
            String current;
            @Override public void visit(int v,int a,String n,String s,String p,String[] is) { current=n; super.visit(v,a,n,s,p,is); }
            @Override public void visitAttribute(Attribute a) { throw new IllegalArgumentException("unknown class attribute: "+a.type); }
            @Override public FieldVisitor visitField(int access,String name,String desc,String sig,Object val) {
                FieldVisitor fv=super.visitField(access,renamed(rules,current,name,desc),desc,sig,val);
                return new FieldVisitor(Opcodes.ASM9,fv) { @Override public void visitAttribute(Attribute a) { throw new IllegalArgumentException("unknown field attribute: "+a.type); } };
            }
            @Override public RecordComponentVisitor visitRecordComponent(String n,String d,String s) {
                return new RecordComponentVisitor(Opcodes.ASM9,super.visitRecordComponent(n,d,s)) {
                    @Override public void visitAttribute(Attribute a) { throw new IllegalArgumentException("unknown record attribute: "+a.type); }
                };
            }
            @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] ex) {
                return new MethodVisitor(Opcodes.ASM9,super.visitMethod(a,n,d,s,ex)) {
                    @Override public void visitAttribute(Attribute a) { throw new IllegalArgumentException("unknown method/code attribute: "+a.type); }
                    @Override public void visitFieldInsn(int op,String o,String n,String d) {
                        check(op>=Opcodes.GETSTATIC&&op<=Opcodes.PUTFIELD&&descriptor(d),"invalid field instruction");
                        if(rules.containsKey(new Key(o,n,d)))check(op==Opcodes.GETFIELD||op==Opcodes.PUTFIELD,"static instruction of mapped instance field");
                        super.visitFieldInsn(op,o,renamed(rules,o,n,d),d);
                    }
                    @Override public void visitLdcInsn(Object v) { super.visitLdcInsn(value(v,rules,0)); }
                    @Override public void visitInvokeDynamicInsn(String n,String d,Handle h,Object... args) {
                        Object[] mapped=new Object[args.length]; for(int i=0;i<args.length;i++)mapped[i]=value(args[i],rules,0);
                        super.visitInvokeDynamicInsn(n,d,(Handle)value(h,rules,0),mapped);
                    }
                };
            }
        };
        new ClassReader(bytes).accept(visitor,0); return writer.toByteArray();
    }

    /** Bounded structural reader. Unknown attributes cannot be silently discarded by ASM.
     * Attribute payloads are retained raw; ASM separately parses their supported structure. */
    static final class Raw {
        final byte[] bytes; final Cp[] cp; final int bodyOffset; int p;
        final String owner,parent; final List<String> interfaces=new ArrayList<>(); final List<Field> fields=new ArrayList<>();
        Raw(byte[] bytes) throws IOException {
            this.bytes=bytes; check(bytes.length<=MAX_CLASS,"class bound");
            check(u4()==0xcafebabeL,"class magic"); u2(); int major=u2(); check(major>=45&&major<=69,"unsupported class version");
            int count=u2(); check(count>0,"empty CP"); cp=new Cp[count];
            for(int i=1;i<count;i++) {
                int start=p,tag=u1(),a=0,b=0; String text=null;
                switch(tag) {
                    case 1 -> { int len=u2(); skip(len); try(var in=new DataInputStream(new ByteArrayInputStream(bytes,start+1,len+2))) { text=in.readUTF(); } }
                    case 3,4 -> skip(4);
                    case 5,6 -> { skip(8); check(i+1<count,"wide CP at end"); }
                    case 7,8,16,19,20 -> a=u2();
                    case 9,10,11,12,17,18 -> { a=u2(); b=u2(); }
                    case 15 -> { a=u1(); b=u2(); }
                    default -> throw new IllegalArgumentException("unknown CP tag "+tag);
                }
                cp[i]=new Cp(tag,start,p,a,b,text); if(tag==5||tag==6)i++;
            }
            for(Cp c:cp)if(c!=null)switch(c.tag) {
                case 7,8,16,19,20 -> at(c.a,1);
                case 9,10,11 -> { at(c.a,7); at(c.b,12); }
                case 12 -> { at(c.a,1); at(c.b,1); }
                case 17,18 -> at(c.b,12);
                case 15 -> { check(c.a>=1&&c.a<=9,"invalid handle kind"); at(c.b,c.a<=4?new int[]{9}:c.a==9?new int[]{11}:c.a==5||c.a==8?new int[]{10}:new int[]{10,11}); }
                default -> { }
            }
            bodyOffset=p; u2(); owner=className(u2()); check(owner(owner),"invalid class owner"); int sup=u2(); parent=sup==0?null:className(sup);
            int ni=u2(); for(int i=0;i<ni;i++)interfaces.add(className(u2()));
            Set<Key> keys=new HashSet<>(); int nf=u2();
            for(int i=0;i<nf;i++) {
                int flags=u2(),offset=p; String name=utf(u2()),desc=utf(u2());
                check(name(name)&&descriptor(desc),"malformed field name/descriptor"); check(keys.add(new Key(owner,name,desc)),"duplicate field declaration");
                fields.add(new Field(flags,name,desc,offset)); attrs("field",0);
            }
            int nm=u2(); for(int i=0;i<nm;i++) { u2(); utf(u2()); utf(u2()); attrs("method",0); }
            attrs("class",0); check(p==bytes.length,"trailing/malformed class bytes");
            for(Cp c:cp)if(c!=null&&c.tag==9) { Key k=fieldKey(c); check(owner(k.owner)&&name(k.name)&&descriptor(k.desc),"invalid Fieldref identity"); }
        }
        Cp at(int i,int... tags) { check(i>0&&i<cp.length&&cp[i]!=null,"invalid CP index"); for(int tag:tags)if(cp[i].tag==tag)return cp[i]; throw new IllegalArgumentException("CP tag mismatch"); }
        String utf(int i) { return at(i,1).text; }
        String className(int i) { return utf(at(i,7).a); }
        Key fieldKey(Cp c) { Cp n=at(c.b,12); return new Key(className(c.a),utf(n.a),utf(n.b)); }
        int u1() { check(p<bytes.length,"truncated class"); return bytes[p++]&255; }
        int u2() { return (u1()<<8)|u1(); }
        long u4() { return ((long)u2()<<16)|u2(); }
        void skip(long n) { check(n>=0&&n<=bytes.length-p,"truncated/oversized payload"); p+=(int)n; }
        void attrs(String context,int depth) {
            check(depth<16,"attribute nesting bound"); int count=u2(); Set<String> unique=new HashSet<>();
            for(int i=0;i<count;i++) {
                String n=utf(u2()); long size=u4(); check(size<=bytes.length-p,"attribute length"); int end=p+(int)size;
                Set<String> allowed=switch(context) {
                    case "class" -> Set.of("SourceFile","SourceDebugExtension","InnerClasses","EnclosingMethod","Synthetic","Signature","Deprecated","RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations","BootstrapMethods","Module","ModulePackages","ModuleMainClass","NestHost","NestMembers","Record","PermittedSubclasses");
                    case "field" -> Set.of("ConstantValue","Synthetic","Signature","Deprecated","RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations");
                    case "method" -> Set.of("Code","Exceptions","Synthetic","Signature","Deprecated","RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleParameterAnnotations","RuntimeInvisibleParameterAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations","AnnotationDefault","MethodParameters");
                    case "code" -> Set.of("StackMapTable","LineNumberTable","LocalVariableTable","LocalVariableTypeTable","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations");
                    case "record" -> Set.of("Signature","RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations");
                    default -> throw new IllegalArgumentException("attribute context");
                };
                check(allowed.contains(n),"unknown/unsupported "+context+" attribute: "+n);
                check(unique.add(n),"duplicate attribute: "+n);
                if(n.equals("Code")) {
                    u2(); u2(); long len=u4(); check(len>0&&len<=65535,"code length"); skip(len);
                    int ex=u2(); for(int j=0;j<ex;j++) { int start=u2(),stop=u2(),handler=u2(),type=u2(); check(start<stop&&stop<=len&&handler<len,"exception range"); if(type!=0)at(type,7); }
                    attrs("code",depth+1);
                } else if(n.equals("Record")) {
                    int nr=u2(); for(int j=0;j<nr;j++) { check(name(utf(u2()))&&descriptor(utf(u2())),"record component"); attrs("record",depth+1); }
                } else if(n.equals("Synthetic")||n.equals("Deprecated"))check(size==0,"marker attribute length");
                else if(Set.of("SourceFile","Signature","ConstantValue","NestHost","ModuleMainClass").contains(n)) {
                    check(size==2,"scalar attribute length"); int index=u2();
                    if(n.equals("ConstantValue"))at(index,3,4,5,6,8); else at(index,n.equals("NestHost")||n.equals("ModuleMainClass")?7:1);
                } else if(n.equals("EnclosingMethod")) { check(size==4,"enclosing length"); at(u2(),7); int method=u2(); if(method!=0)at(method,12); }
                else if(n.equals("BootstrapMethods")) {
                    int nb=u2(); for(int j=0;j<nb;j++) { at(u2(),15); int na=u2(); for(int k=0;k<na;k++)at(u2(),3,4,5,6,7,8,15,16,17); }
                } else skip(size);
                check(p==end,"attribute payload mismatch: "+n);
            }
        }
    }

    static byte[] bounded(Path p,int max) throws IOException { try(InputStream in=Files.newInputStream(p)) { byte[] b=in.readNBytes(max+1); check(b.length<=max,"input bound"); return b; } }
    static void rejectLinks(Path p) { for(Path q=p;q!=null;q=q.getParent())check(!Files.isSymbolicLink(q),"symlink ancestor"); }
    static String sha(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static Map<String,Object> map(Object... es) { Map<String,Object> m=new LinkedHashMap<>(); for(int i=0;i<es.length;i+=2)m.put((String)es[i],es[i+1]); return m; }
    static String json(Object v) {
        if(v==null)return "null"; if(v instanceof Boolean||v instanceof Number)return v.toString();
        if(v instanceof String s) { StringBuilder b=new StringBuilder("\""); for(char c:s.toCharArray())switch(c) { case '\\' -> b.append("\\\\"); case '"' -> b.append("\\\""); case '\n' -> b.append("\\n"); case '\r' -> b.append("\\r"); case '\t' -> b.append("\\t"); default -> { if(c<32)b.append(String.format("\\u%04x",(int)c)); else b.append(c); } } return b.append('"').toString(); }
        List<String> xs=new ArrayList<>(); if(v instanceof Map<?,?> m) { for(var e:m.entrySet())xs.add(json(e.getKey().toString())+":"+json(e.getValue())); return "{"+String.join(",",xs)+"}"; }
        if(v instanceof Collection<?> c) { for(Object x:c)xs.add(json(x)); return "["+String.join(",",xs)+"]"; }
        throw new IllegalArgumentException("JSON value");
    }
}
