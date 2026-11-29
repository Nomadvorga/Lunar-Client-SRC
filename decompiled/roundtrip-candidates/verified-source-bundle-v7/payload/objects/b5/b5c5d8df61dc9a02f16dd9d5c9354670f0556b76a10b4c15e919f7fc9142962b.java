import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import org.objectweb.asm.*;

/** New, deliberately narrow candidate-only tool, derived from the unchanged
 * RestoreCapturedFieldNames safety architecture. No original/JAR/classpath input.
 * Exactly 0x1018 (package-private static final synthetic), exactly [I.
 * Only declaration name indices and exact typed CONSTANT_Fieldref identities
 * may change. Instruction bytes, frames, literals and existing UTF8s never do.
 * TSV: static-synthetic-int-array-field-names-v5; then all class/SHA pins;
 * field TAB owner TAB oldName TAB newName TAB [I TAB 1018 TAB ownerSHA.
 */
public final class RestoreStaticSyntheticIntArrayFieldNamesV5 {
    static final int MAX_CLASS=4*1024*1024, MAX_CLASSES=64, MAX_RULES=8;
    static final long MAX_TOTAL=32L*1024*1024;
    record Key(String owner,String name,String desc) {}
    record Rule(Key from,String to,int flags,String sha) {}
    record Spec(SortedMap<String,String> pins,Map<Key,Rule> rules) {}
    record Field(int flags,String name,String desc,int nameOffset,Set<String> attrs) {}
    record Cp(int tag,int offset,int end,int a,int b,String text) {}
    record Slice(String identity,int start,int end) {}
    static void check(boolean b,String m) { if(!b)throw new IllegalArgumentException(m); }

    public static void main(String[] args) throws Exception {
        check(args.length==4,"usage: candidate-directory mapping.tsv NEW-output-directory NEW-audit.json");
        Path input=Path.of(args[0]).toAbsolutePath().normalize(),specPath=Path.of(args[1]).toAbsolutePath().normalize();
        Path out=Path.of(args[2]).toAbsolutePath().normalize(),audit=Path.of(args[3]).toAbsolutePath().normalize();
        rejectLinks(input);rejectLinks(specPath);rejectLinks(out);rejectLinks(audit);
        check(Files.isDirectory(input,LinkOption.NOFOLLOW_LINKS)&&Files.isRegularFile(specPath,LinkOption.NOFOLLOW_LINKS),"candidate/spec input type");
        check(!Files.exists(out,LinkOption.NOFOLLOW_LINKS)&&!Files.exists(audit,LinkOption.NOFOLLOW_LINKS),"output/audit already exists");
        check(!out.startsWith(input)&&!input.startsWith(out)&&!specPath.startsWith(out),"output overlaps input/spec");
        check(!audit.startsWith(out)&&!out.startsWith(audit)&&!audit.startsWith(input)&&!audit.equals(specPath),"audit overlaps input/output/spec");
        byte[] specBytes=bounded(specPath,1024*1024);Spec spec=parseSpec(specBytes);
        SortedMap<String,Raw> classes=new TreeMap<>();SortedMap<String,Path> paths=new TreeMap<>();long total=0;
        try(var walk=Files.walk(input,32)) {
            for(Iterator<Path> it=walk.iterator();it.hasNext();) {
                Path p=it.next();check(!Files.isSymbolicLink(p),"candidate symlink");
                if(Files.isDirectory(p,LinkOption.NOFOLLOW_LINKS))continue;
                check(Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS)&&p.toString().endsWith(".class"),"non-class candidate entry");
                check(classes.size()<MAX_CLASSES,"class count bound");byte[] bytes=bounded(p,MAX_CLASS);total+=bytes.length;check(total<=MAX_TOTAL,"candidate total bound");
                Raw raw=new Raw(bytes);check(input.relativize(p).toString().replace('\\','/').equals(raw.owner+".class"),"entry/owner mismatch");
                check(classes.put(raw.owner,raw)==null,"duplicate owner");paths.put(raw.owner,p);
            }
        }
        check(!classes.isEmpty()&&classes.keySet().equals(spec.pins.keySet()),"pins must cover complete candidate inventory exactly");
        for(var e:classes.entrySet())check(sha(e.getValue().bytes).equals(spec.pins.get(e.getKey())),"candidate SHA mismatch: "+e.getKey());
        Map<Key,Integer> uses=validate(classes,spec);
        Map<Key,Rule> inverse=new LinkedHashMap<>();
        for(Rule r:spec.rules.values()) {
            Key k=new Key(r.from.owner,r.to,r.from.desc);check(inverse.put(k,new Rule(k,r.from.name,r.flags,r.sha))==null,"non-bijective inverse");
        }
        SortedMap<String,byte[]> outputs=new TreeMap<>();List<Object> results=new ArrayList<>();
        for(var e:classes.entrySet()) {
            Raw before=e.getValue();byte[] bytes=patch(before,spec.rules);Raw after=new Raw(bytes);
            Map<String,Object> gate=onlyAuthorized(before,after,spec.rules);
            byte[] beforeNorm=asm(before.bytes,Map.of(),null),afterNorm=asm(bytes,Map.of(),null);
            check(Arrays.equals(afterNorm,asm(before.bytes,spec.rules,null)),"normalized forward identity");
            check(Arrays.equals(beforeNorm,asm(bytes,inverse,null)),"normalized inverse identity");
            byte[] undone=patch(after,inverse);
            check(Arrays.equals(beforeNorm,asm(undone,Map.of(),null)),"raw inverse normalized identity");
            check(Arrays.equals(afterNorm,asm(undone,spec.rules,null)),"inverse/forward normalized identity");
            outputs.put(e.getKey(),bytes);
            results.add(map("owner",e.getKey(),"inputSha256",sha(before.bytes),"outputSha256",sha(bytes),"byteIdentical",Arrays.equals(before.bytes,bytes),
                "protectedStructuralFacts",gate,"normalizedForwardIdentity",true,"normalizedInverseIdentity",true,"rawInverseNormalizedIdentity",true,"inverseForwardNormalizedIdentity",true));
        }
        // Reject changing input/spec bytes before committing any transformed output.
        check(Arrays.equals(specBytes,bounded(specPath,1024*1024)),"mapping changed during transformation");
        for(var e:paths.entrySet())check(Arrays.equals(classes.get(e.getKey()).bytes,bounded(e.getValue(),MAX_CLASS)),"candidate changed during transformation");
        List<Object> rules=new ArrayList<>();
        for(Rule r:spec.rules.values())rules.add(map("owner",r.from.owner,"oldName",r.from.name,"newName",r.to,"descriptor",r.from.desc,"exactFlags","1018","ownerInputSha256",r.sha,"typedUses",uses.get(r.from)));
        // Every selected class/rule/gate passed. No writes precede this point.
        Files.createDirectories(out.getParent());Files.createDirectory(out);
        for(var e:outputs.entrySet()) { Path p=out.resolve(e.getKey()+".class");Files.createDirectories(p.getParent());Files.write(p,e.getValue(),StandardOpenOption.CREATE_NEW); }
        Files.createDirectories(audit.getParent());
        Files.writeString(audit,json(map("schema","static-synthetic-int-array-field-restoration-v5","mappingSha256",sha(specBytes),"selected",classes.size(),"rules",rules,"classes",results,
            "allIdentityGatesPassed",true,"originalJarRead",false,"originalFramesOrInstructionsRead",false,"targetClassesLoadedOrExecuted",false,
            "unknownUnsupportedFormsRejected",true,"literalReplacement",false,"hierarchyRemapping",false,"computeFramesOrMaxs",false,
            "onlyDeclarationAndExactTypedFieldIdentityChanges",true,"inputAndMappingRecheckedBeforeWrites",true))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println("Restored "+rules.size()+" static synthetic int[] field identity; all "+classes.size()+" classes passed raw and normalized identity gates.");
    }

    static Spec parseSpec(byte[] bytes) {
        String text=new String(bytes,StandardCharsets.UTF_8);check(Arrays.equals(text.getBytes(StandardCharsets.UTF_8),bytes),"invalid UTF-8 mapping");
        String[] lines=text.split("\\R",-1);check(lines.length>1&&lines[0].equals("static-synthetic-int-array-field-names-v5"),"mapping schema");
        SortedMap<String,String> pins=new TreeMap<>();Map<Key,Rule> rules=new LinkedHashMap<>();Set<Key> destinations=new HashSet<>();
        for(int i=1;i<lines.length;i++) {
            if(lines[i].isEmpty()||lines[i].startsWith("#"))continue;
            String[] f=lines[i].split("\t",-1);
            if(f[0].equals("class")) {
                check(f.length==3&&owner(f[1])&&hash(f[2]),"invalid class pin");check(pins.size()<MAX_CLASSES&&pins.put(f[1],f[2])==null,"duplicate/excess class pin");
            } else {
                check(f.length==7&&f[0].equals("field"),"invalid field rule");
                check(owner(f[1])&&name(f[2])&&name(f[3])&&!f[2].equals(f[3]),"invalid/no-op field identity");
                check(f[4].equals("[I")&&f[5].equals("1018"),"only exact static final synthetic 0x1018 int[] fields are supported");
                check(hash(f[6]),"invalid owner SHA");Key key=new Key(f[1],f[2],f[4]);
                check(rules.size()<MAX_RULES&&rules.put(key,new Rule(key,f[3],0x1018,f[6]))==null,"duplicate/excess/conflicting source rule");
                check(destinations.add(new Key(f[1],f[3],f[4])),"non-bijective destination");
            }
        }
        check(!rules.isEmpty(),"no field mappings");
        for(Rule r:rules.values())check(r.sha.equals(pins.get(r.from.owner)),"rule owner/SHA not pinned");
        return new Spec(pins,rules);
    }
    static Map<Key,Integer> validate(Map<String,Raw> classes,Spec spec) {
        Map<Key,Integer> uses=new HashMap<>();
        for(Rule r:spec.rules.values()) {
            Raw raw=classes.get(r.from.owner);check(raw!=null,"mapped declaration owner missing");
            List<Field> hits=raw.fields.stream().filter(f->f.name.equals(r.from.name)&&f.desc.equals(r.from.desc)).toList();
            check(hits.size()==1,"missing/ambiguous source declaration");Field f=hits.get(0);
            check(f.flags==r.flags&&f.flags==0x1018&&f.desc.equals("[I")&&!f.attrs.contains("ConstantValue"),"mapped declaration shape/flags mismatch");
            check(raw.fields.stream().noneMatch(x->x.name.equals(r.to)&&x.desc.equals(r.from.desc)),"destination declaration collision");
        }
        for(Raw raw:classes.values()) {
            for(Cp cp:raw.cp)if(cp!=null) {
                if(cp.tag==9) {
                    Key key=raw.fieldKey(cp);
                    for(Rule r:spec.rules.values())check(!key.equals(new Key(r.from.owner,r.to,r.from.desc)),"pre-existing destination Fieldref collision");
                    if(!spec.rules.containsKey(key)) { Key resolved=resolve(key,classes,new HashSet<>());check(resolved==null||!spec.rules.containsKey(resolved),"inherited Fieldref alias unsupported"); }
                } else if(cp.tag==15&&cp.a<=4&&spec.rules.containsKey(raw.fieldKey(raw.at(cp.b,9)))) {
                    check(cp.a==Opcodes.H_GETSTATIC||cp.a==Opcodes.H_PUTSTATIC,"mapped field has non-static handle");
                }
            }
            asm(raw.bytes,spec.rules,uses);
        }
        for(Rule r:spec.rules.values())check(uses.getOrDefault(r.from,0)>0,"unused mapping: no typed instruction or handle use");
        return uses;
    }
    static Key resolve(Key k,Map<String,Raw> classes,Set<String> seen) {
        check(seen.add(k.owner),"cyclic selected hierarchy");Raw raw=classes.get(k.owner);if(raw==null)return null;
        if(raw.fields.stream().anyMatch(f->f.name.equals(k.name)&&f.desc.equals(k.desc)))return k;
        for(String iface:raw.interfaces) { Key found=resolve(new Key(iface,k.name,k.desc),classes,new HashSet<>(seen));if(found!=null)return found; }
        return raw.parent==null?null:resolve(new Key(raw.parent,k.name,k.desc),classes,seen);
    }
    static String renamed(Map<Key,Rule> rules,String owner,String name,String desc) { Rule r=rules.get(new Key(owner,name,desc));return r==null?name:r.to; }
    static void use(Map<Key,Integer> uses,Key key) { if(uses!=null)uses.merge(key,1,Integer::sum); }
    static Object value(Object value,Map<Key,Rule> rules,Map<Key,Integer> uses,int depth) {
        check(depth<32,"dynamic constant nesting bound");
        if(value instanceof Handle h) {
            if(h.getTag()>=Opcodes.H_GETFIELD&&h.getTag()<=Opcodes.H_PUTSTATIC) {
                Key k=new Key(h.getOwner(),h.getName(),h.getDesc());
                if(rules.containsKey(k)) { check(h.getTag()==Opcodes.H_GETSTATIC||h.getTag()==Opcodes.H_PUTSTATIC,"mapped field has non-static handle");use(uses,k); }
                return new Handle(h.getTag(),h.getOwner(),renamed(rules,h.getOwner(),h.getName(),h.getDesc()),h.getDesc(),h.isInterface());
            }
            return h;
        }
        if(value instanceof ConstantDynamic c) {
            Object[] args=new Object[c.getBootstrapMethodArgumentCount()];for(int i=0;i<args.length;i++)args[i]=value(c.getBootstrapMethodArgument(i),rules,uses,depth+1);
            return new ConstantDynamic(c.getName(),c.getDescriptor(),(Handle)value(c.getBootstrapMethod(),rules,uses,depth+1),args);
        }
        return value; // Strings, Types, primitives and dynamic-constant names never change.
    }
    static byte[] asm(byte[] bytes,Map<Key,Rule> rules,Map<Key,Integer> uses) {
        ClassWriter writer=new ClassWriter(0);
        ClassVisitor visitor=new ClassVisitor(Opcodes.ASM9,writer) {
            String current;
            @Override public void visit(int v,int a,String n,String s,String p,String[] is) { current=n;super.visit(v,a,n,s,p,is); }
            @Override public void visitAttribute(Attribute a) { throw new IllegalArgumentException("unknown class attribute: "+a.type); }
            @Override public RecordComponentVisitor visitRecordComponent(String n,String d,String s) { throw new IllegalArgumentException("record form unsupported"); }
            @Override public ModuleVisitor visitModule(String n,int a,String v) { throw new IllegalArgumentException("module form unsupported"); }
            @Override public FieldVisitor visitField(int a,String n,String d,String s,Object v) {
                return new FieldVisitor(Opcodes.ASM9,super.visitField(a,renamed(rules,current,n,d),d,s,v)) { @Override public void visitAttribute(Attribute x) { throw new IllegalArgumentException("unknown field attribute: "+x.type); } };
            }
            @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] ex) {
                return new MethodVisitor(Opcodes.ASM9,super.visitMethod(a,n,d,s,ex)) {
                    @Override public void visitAttribute(Attribute x) { throw new IllegalArgumentException("unknown method/code attribute: "+x.type); }
                    @Override public void visitFieldInsn(int op,String o,String n,String d) {
                        check(op>=Opcodes.GETSTATIC&&op<=Opcodes.PUTFIELD&&descriptor(d),"invalid typed field instruction");Key k=new Key(o,n,d);
                        if(rules.containsKey(k)) { check(op==Opcodes.GETSTATIC||op==Opcodes.PUTSTATIC,"mapped field has non-static instruction");use(uses,k); }
                        super.visitFieldInsn(op,o,renamed(rules,o,n,d),d);
                    }
                    @Override public void visitLdcInsn(Object v) { super.visitLdcInsn(value(v,rules,uses,0)); }
                    @Override public void visitInvokeDynamicInsn(String n,String d,Handle h,Object... args) {
                        Object[] mapped=new Object[args.length];for(int i=0;i<args.length;i++)mapped[i]=value(args[i],rules,uses,0);
                        super.visitInvokeDynamicInsn(n,d,(Handle)value(h,rules,uses,0),mapped);
                    }
                };
            }
        };
        new ClassReader(bytes).accept(visitor,0);return writer.toByteArray();
    }
    static byte[] patch(Raw raw,Map<Key,Rule> rules) throws IOException {
        byte[] pool=raw.bytes.clone(),body=Arrays.copyOfRange(raw.bytes,raw.bodyOffset,raw.bytes.length);
        ByteArrayOutputStream extra=new ByteArrayOutputStream();DataOutputStream append=new DataOutputStream(extra);
        Map<String,Integer> utf=new HashMap<>(),nat=new HashMap<>();int[] count={raw.cp.length};boolean changed=false;
        for(int i=1;i<raw.cp.length;i++)if(raw.cp[i]!=null&&raw.cp[i].tag==1)utf.putIfAbsent(raw.cp[i].text,i);
        for(Field f:raw.fields) { Rule r=rules.get(new Key(raw.owner,f.name,f.desc));if(r!=null) { put2(body,f.nameOffset-raw.bodyOffset,utfIndex(r.to,utf,count,append));changed=true; } }
        for(Cp cp:raw.cp)if(cp!=null&&cp.tag==9) {
            Rule r=rules.get(raw.fieldKey(cp));if(r==null)continue;
            int ni=utfIndex(r.to,utf,count,append),di=raw.cp[cp.b].b;String key=ni+":"+di;Integer idx=nat.get(key);
            if(idx==null) { idx=next(count);append.writeByte(12);append.writeShort(ni);append.writeShort(di);nat.put(key,idx); }
            put2(pool,cp.offset+3,idx);changed=true;
        }
        if(!changed)return raw.bytes;
        ByteArrayOutputStream result=new ByteArrayOutputStream();result.write(pool,0,8);new DataOutputStream(result).writeShort(count[0]);
        result.write(pool,10,raw.bodyOffset-10);extra.writeTo(result);result.write(body);check(result.size()<=MAX_CLASS,"output class bound");return result.toByteArray();
    }
    static int next(int[] count) { check(count[0]<65535,"constant pool exhausted");return count[0]++; }
    static int utfIndex(String s,Map<String,Integer> utf,int[] count,DataOutputStream out) throws IOException {
        Integer i=utf.get(s);if(i!=null)return i;i=next(count);out.writeByte(1);out.writeUTF(s);utf.put(s,i);return i;
    }
    static void put2(byte[] b,int p,int n) { b[p]=(byte)(n>>>8);b[p+1]=(byte)n; }

    /** Independent raw gate: existing pool entries and the entire post-pool body
     * stay byte-for-byte exact except authorized declaration name/Fieldref NAT indices.
     * Includes exact per-method Code payload hashes, hence code/maxima/handlers/frames. */
    static Map<String,Object> onlyAuthorized(Raw a,Raw b,Map<Key,Rule> rules) throws Exception {
        check(a.owner.equals(b.owner)&&b.cp.length>=a.cp.length&&a.fields.size()==b.fields.size(),"raw class shape changed");
        Set<Integer> used=new HashSet<>();List<Object> changes=new ArrayList<>();ByteArrayOutputStream pa=new ByteArrayOutputStream(),pb=new ByteArrayOutputStream();
        for(int i=1;i<a.cp.length;i++) {
            Cp x=a.cp[i],y=b.cp[i];check((x==null)==(y==null),"raw CP hole changed");if(x==null)continue;check(x.tag==y.tag,"raw CP tag changed");
            byte[] xb=Arrays.copyOfRange(a.bytes,x.offset,x.end),yb=Arrays.copyOfRange(b.bytes,y.offset,y.end);Rule r=x.tag==9?rules.get(a.fieldKey(x)):null;
            if(r==null)check(Arrays.equals(xb,yb),"unauthorized existing CP mutation");
            else {
                check(x.a==y.a&&b.fieldKey(y).equals(new Key(r.from.owner,r.to,r.from.desc)),"wrong exact typed Fieldref patch");
                used.add(y.b);used.add(b.cp[y.b].a);put2(xb,3,0);put2(yb,3,0);
                check(Arrays.equals(xb,yb),"other Fieldref bytes changed");changes.add(map("kind","CONSTANT_Fieldref","index",i,"owner",r.from.owner,"oldName",r.from.name,"newName",r.to,"descriptor",r.from.desc));
            }
            pa.write(xb);pb.write(yb);
        }
        byte[] ba=Arrays.copyOfRange(a.bytes,a.bodyOffset,a.bytes.length),bb=Arrays.copyOfRange(b.bytes,b.bodyOffset,b.bytes.length);
        for(int i=0;i<a.fields.size();i++) {
            Field x=a.fields.get(i),y=b.fields.get(i);Rule r=rules.get(new Key(a.owner,x.name,x.desc));
            check(x.flags==y.flags&&x.desc.equals(y.desc)&&y.name.equals(r==null?x.name:r.to),"field shape/unauthorized name changed");
            if(r!=null) {
                int p=x.nameOffset-a.bodyOffset;check(p==y.nameOffset-b.bodyOffset,"field order changed");int index=((bb[p]&255)<<8)|(bb[p+1]&255);used.add(index);
                put2(ba,p,0);put2(bb,p,0);changes.add(map("kind","declaration","owner",a.owner,"oldName",x.name,"newName",y.name,"descriptor",x.desc,"flags",x.flags));
            }
        }
        check(Arrays.equals(ba,bb),"unauthorized post-pool bytes changed (code/frames/flags/methods/attributes/order)");
        Set<String> names=new HashSet<>();for(Rule r:rules.values())names.add(r.to);
        for(int i=a.cp.length;i<b.cp.length;i++) {
            Cp c=b.cp[i];check(c!=null&&used.contains(i),"unexplained appended CP entry");
            check(c.tag==1?names.contains(c.text):c.tag==12&&names.contains(b.utf(c.a))&&b.utf(c.b).equals("[I"),"unapproved appended CP value");
        }
        check(a.codes.size()==b.codes.size(),"method Code count changed");List<Object> codeFacts=new ArrayList<>();
        for(int i=0;i<a.codes.size();i++) {
            Slice x=a.codes.get(i),y=b.codes.get(i);byte[] xb=Arrays.copyOfRange(a.bytes,x.start,x.end),yb=Arrays.copyOfRange(b.bytes,y.start,y.end);
            check(x.identity.equals(y.identity)&&Arrays.equals(xb,yb),"Code payload changed");codeFacts.add(map("method",x.identity,"beforeSha256",sha(xb),"afterSha256",sha(yb),"byteIdentical",true));
        }
        check(Arrays.equals(pa.toByteArray(),pb.toByteArray()),"protected existing CP differs");
        return map("onlyAuthorizedFieldIdentityChanges",true,"changes",changes,"protectedExistingPoolBeforeSha256",sha(pa.toByteArray()),"protectedExistingPoolAfterSha256",sha(pb.toByteArray()),
            "protectedBodyBeforeSha256",sha(ba),"protectedBodyAfterSha256",sha(bb),"everyOtherExistingPoolEntryByteIdentical",true,"everyOtherPostPoolByteIdentical",true,
            "literalUtf8AndStringEntriesByteIdentical",true,"classAndFieldAndMethodFlagsUnchanged",true,"attributesAndOrderingUnchanged",true,"codePayloads",codeFacts,"appendedAuthorizedPoolEntries",b.cp.length-a.cp.length);
    }

    static final class Raw {
        final byte[] bytes;final Cp[] cp;final int bodyOffset;int p;
        final String owner,parent;final List<String> interfaces=new ArrayList<>();final List<Field> fields=new ArrayList<>();final List<Slice> codes=new ArrayList<>();
        String currentMethod;
        Raw(byte[] bytes) throws IOException {
            this.bytes=bytes;check(bytes.length<=MAX_CLASS,"class byte bound");check(u4()==0xcafebabeL,"class magic");int minor=u2(),major=u2();check(minor==0&&major>=45&&major<=61,"unsupported class version/preview");
            int count=u2();check(count>0,"empty CP");cp=new Cp[count];
            for(int i=1;i<count;i++) {
                int start=p,tag=u1(),a=0,b=0;String text=null;
                switch(tag) {
                    case 1 -> { int len=u2();skip(len);try(var in=new DataInputStream(new ByteArrayInputStream(bytes,start+1,len+2))) { text=in.readUTF(); } }
                    case 3,4 -> skip(4);
                    case 5,6 -> { skip(8);check(i+1<count,"wide CP at end"); }
                    case 7,8,16 -> a=u2();
                    case 9,10,11,12,17,18 -> { a=u2();b=u2(); }
                    case 15 -> { a=u1();b=u2(); }
                    default -> throw new IllegalArgumentException("unknown/unsupported CP tag "+tag);
                }
                cp[i]=new Cp(tag,start,p,a,b,text);if(tag==5||tag==6)i++;
            }
            for(Cp c:cp)if(c!=null)switch(c.tag) {
                case 7,8,16 -> at(c.a,1);
                case 9,10,11 -> { at(c.a,7);at(c.b,12); }
                case 12 -> { at(c.a,1);at(c.b,1); }
                case 17,18 -> at(c.b,12);
                case 15 -> { check(c.a>=1&&c.a<=9,"invalid handle kind");at(c.b,c.a<=4?new int[]{9}:c.a==9?new int[]{11}:c.a==5||c.a==8?new int[]{10}:new int[]{10,11}); }
                default -> { }
            }
            bodyOffset=p;int flags=u2();check((flags&Opcodes.ACC_MODULE)==0,"module form unsupported");owner=className(u2());check(owner(owner),"invalid owner");int sup=u2();parent=sup==0?null:className(sup);
            int ni=u2();for(int i=0;i<ni;i++)interfaces.add(className(u2()));
            Set<Key> keys=new HashSet<>();int nf=u2();for(int i=0;i<nf;i++) {
                int a=u2(),offset=p;String n=utf(u2()),d=utf(u2());check(name(n)&&descriptor(d)&&keys.add(new Key(owner,n,d)),"malformed/duplicate field");fields.add(new Field(a,n,d,offset,attrs("field",0)));
            }
            int nm=u2();for(int i=0;i<nm;i++) { u2();String n=utf(u2()),d=utf(u2());currentMethod=n+d;attrs("method",0); }
            attrs("class",0);check(p==bytes.length,"trailing/malformed class bytes");
            for(Cp c:cp)if(c!=null&&c.tag==9) { Key k=fieldKey(c);check(owner(k.owner)&&name(k.name)&&descriptor(k.desc),"invalid Fieldref identity"); }
        }
        Cp at(int i,int... tags) { check(i>0&&i<cp.length&&cp[i]!=null,"invalid CP index");for(int t:tags)if(cp[i].tag==t)return cp[i];throw new IllegalArgumentException("CP tag mismatch"); }
        String utf(int i) { return at(i,1).text; }
        String className(int i) { return utf(at(i,7).a); }
        Key fieldKey(Cp c) { Cp n=at(c.b,12);return new Key(className(c.a),utf(n.a),utf(n.b)); }
        int u1() { check(p<bytes.length,"truncated class");return bytes[p++]&255; }
        int u2() { return (u1()<<8)|u1(); }
        long u4() { return ((long)u2()<<16)|u2(); }
        void skip(long n) { check(n>=0&&n<=bytes.length-p,"truncated/oversized payload");p+=(int)n; }
        Set<String> attrs(String context,int depth) {
            check(depth<16,"attribute nesting bound");int count=u2();Set<String> names=new HashSet<>();
            for(int i=0;i<count;i++) {
                String n=utf(u2());long size=u4();check(size<=bytes.length-p,"attribute length");int start=p,end=p+(int)size;
                Set<String> allowed=switch(context) {
                    case "class" -> Set.of("SourceFile","SourceDebugExtension","InnerClasses","EnclosingMethod","Synthetic","Signature","Deprecated","RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations","BootstrapMethods","NestHost","NestMembers","PermittedSubclasses");
                    case "field" -> Set.of("ConstantValue","Synthetic","Signature","Deprecated","RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations");
                    case "method" -> Set.of("Code","Exceptions","Synthetic","Signature","Deprecated","RuntimeVisibleAnnotations","RuntimeInvisibleAnnotations","RuntimeVisibleParameterAnnotations","RuntimeInvisibleParameterAnnotations","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations","AnnotationDefault","MethodParameters");
                    case "code" -> Set.of("StackMapTable","LineNumberTable","LocalVariableTable","LocalVariableTypeTable","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations");
                    default -> throw new IllegalArgumentException("attribute context");
                };
                check(allowed.contains(n),"unknown/unsupported "+context+" attribute: "+n);check(names.add(n),"duplicate attribute: "+n);
                if(n.equals("Code")) {
                    u2();u2();long len=u4();check(len>0&&len<=65535,"code length");skip(len);int ex=u2();for(int j=0;j<ex;j++) { int a=u2(),b=u2(),h=u2(),t=u2();check(a<b&&b<=len&&h<len,"exception range");if(t!=0)at(t,7); }
                    attrs("code",depth+1);codes.add(new Slice(currentMethod,start,end));
                } else if(n.equals("Synthetic")||n.equals("Deprecated"))check(size==0,"marker attribute length");
                else if(Set.of("SourceFile","Signature","ConstantValue","NestHost").contains(n)) { check(size==2,"scalar attribute length");int ix=u2();if(n.equals("ConstantValue"))at(ix,3,4,5,6,8);else at(ix,n.equals("NestHost")?7:1); }
                else if(n.equals("EnclosingMethod")) { check(size==4,"enclosing length");at(u2(),7);int ix=u2();if(ix!=0)at(ix,12); }
                else if(n.equals("BootstrapMethods")) { int nb=u2();for(int j=0;j<nb;j++) { at(u2(),15);int na=u2();for(int k=0;k<na;k++)at(u2(),3,4,5,6,7,8,15,16,17); } }
                else skip(size);
                check(p==end,"attribute payload mismatch: "+n);
            }
            return names;
        }
    }
    static boolean name(String s) { if(s.isEmpty()||s.equals(".")||s.equals(".."))return false;for(char c:s.toCharArray())if(c<=32||".;[/\\<>:".indexOf(c)>=0)return false;return true; }
    static boolean owner(String s) { return !s.isEmpty()&&!s.startsWith("/")&&!s.endsWith("/")&&!s.contains("//")&&Arrays.stream(s.split("/",-1)).allMatch(RestoreStaticSyntheticIntArrayFieldNamesV5::name); }
    static boolean descriptor(String s) { try { int p=0,dims=0;while(s.charAt(p)=='[') { p++;dims++; }if(dims>255)return false;char c=s.charAt(p++);if("BCDFIJSZ".indexOf(c)>=0)return p==s.length();return c=='L'&&s.endsWith(";")&&owner(s.substring(p,s.length()-1)); } catch(RuntimeException e) { return false; } }
    static boolean hash(String s) { return s.matches("[0-9a-f]{64}"); }
    static byte[] bounded(Path p,int max) throws IOException { try(InputStream in=Files.newInputStream(p)) { byte[] bytes=in.readNBytes(max+1);check(bytes.length<=max,"input byte bound");return bytes; } }
    static void rejectLinks(Path p) { for(Path q=p;q!=null;q=q.getParent())check(!Files.isSymbolicLink(q),"symlink ancestor"); }
    static String sha(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static Map<String,Object> map(Object... es) { Map<String,Object> m=new LinkedHashMap<>();for(int i=0;i<es.length;i+=2)m.put((String)es[i],es[i+1]);return m; }
    static String json(Object v) {
        if(v==null)return "null";if(v instanceof Boolean||v instanceof Number)return v.toString();
        if(v instanceof String s) { StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray())switch(c) { case '\\' -> b.append("\\\\");case '"' -> b.append("\\\"");case '\n' -> b.append("\\n");case '\r' -> b.append("\\r");case '\t' -> b.append("\\t");default -> { if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c); } }return b.append('"').toString(); }
        List<String> xs=new ArrayList<>();if(v instanceof Map<?,?> m) { for(var e:m.entrySet())xs.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",xs)+"}"; }
        if(v instanceof Collection<?> c) { for(Object x:c)xs.add(json(x));return "["+String.join(",",xs)+"]"; }throw new IllegalArgumentException("JSON value");
    }
}
