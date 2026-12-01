import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Synthetic bytes only. This class never defines, reflects on or executes a fixture. */
public final class RecordComponentProbe39 {
    static final List<Object> tests = new ArrayList<>();
    static final List<Object> cases = new ArrayList<>();
    static Path classes, evidence;
    static boolean patched;
    interface Check { void run() throws Exception; }
    static void check(boolean b, String message) { if (!b) throw new AssertionError(message); }
    static void test(String name, Check action) {
        try { action.run(); tests.add(RecordStructureAudit.obj("test",name,"passed",true)); }
        catch (Throwable t) { tests.add(RecordStructureAudit.obj("test",name,"passed",false,"error",t.toString())); }
    }
    static byte[] bytes(String name) throws IOException { return Files.readAllBytes(classes.resolve(name+".class")); }
    static RecordStructureAudit.CF parse(byte[] b) { return new RecordStructureAudit.CF(b); }
    static RecordStructureAudit.CF fixture(String name) throws IOException { return parse(bytes(name)); }
    static RecordStructureAudit.A attr(RecordStructureAudit.Component c, String name) {
        return c.attrs.stream().filter(a->a.name.equals(name)).findFirst().orElseThrow();
    }
    @SuppressWarnings("unchecked") static Map<String,Object> map(Object x) { return (Map<String,Object>)x; }
    @SuppressWarnings("unchecked") static List<Object> list(Object x) { return (List<Object>)x; }
    static Map<String,Object> annotation(RecordStructureAudit.Component c, String name, String type) {
        return list(attr(c,name).value).stream().map(RecordComponentProbe39::map)
            .filter(a->type.equals(a.get("type"))).findFirst().orElseThrow();
    }
    static Map<String,Object> elements(Map<String,Object> annotation) {
        Map<String,Object> out=new LinkedHashMap<>();
        for(Object x:list(annotation.get("elements"))) { Map<String,Object> e=map(x);out.put((String)e.get("name"),e.get("value")); }
        return out;
    }
    static void value(Map<String,Object> es,String name,char tag,Object expected) {
        Map<String,Object> actual=map(es.get(name));
        check(String.valueOf(tag).equals(actual.get("tag")),"tag "+name+": "+actual);
        check(Objects.equals(expected,actual.get("value")),"value "+name+": "+actual+" expected "+expected);
    }
    static Object cp(int tag,String value) { return RecordStructureAudit.obj("tag",tag,"value",value); }
    static int utf(RecordStructureAudit.CF c, String value) {
        for(int i=1;i<c.cp.length;i++) if(c.cp[i]!=null&&c.cp[i].tag==1&&value.equals(c.cp[i].a))return i;
        throw new AssertionError("UTF absent: "+value);
    }
    static int cpIndex(RecordStructureAudit.CF c,int tag) {
        for(int i=1;i<c.cp.length;i++)if(c.cp[i]!=null&&c.cp[i].tag==tag)return i;
        throw new AssertionError("CP tag absent: "+tag);
    }
    static byte[] u2(int n) { return new byte[]{(byte)(n>>>8),(byte)n}; }
    static byte[] add(byte[] b,String name,byte[] payload)throws Exception { return RecordStructureAudit.componentAttribute(b,name,payload); }
    static byte[] concat(byte[]... arrays)throws Exception {
        ByteArrayOutputStream out=new ByteArrayOutputStream();for(byte[] a:arrays)out.write(a);return out.toByteArray();
    }
    static byte[] declaration(byte[] base,char tag,int index)throws Exception {
        byte[] b=RecordStructureAudit.utfAppend(base,"LProbe39;");
        b=RecordStructureAudit.utfAppend(b,"value");RecordStructureAudit.CF c=parse(b);
        return add(b,"RuntimeVisibleAnnotations",concat(u2(1),u2(utf(c,"LProbe39;")),u2(1),u2(utf(c,"value")),new byte[]{(byte)tag},u2(index)));
    }
    static void reject(String name,byte[] b,String expected) {
        try { parse(b); throw new AssertionError("accepted "+name); }
        catch(RecordStructureAudit.Bad ex) {
            check(ex.getMessage().contains(expected),name+": "+ex.getMessage()+" expected "+expected);
            cases.add(RecordStructureAudit.obj("case",name,"bytes",b.length,"sha256",RecordStructureAudit.sha(b),"outcome","REJECTED","error",ex.getMessage()));
        }
    }
    static byte[] replaceComponentPayload(byte[] b,String name,byte[] payload) {
        RecordStructureAudit.CF c=parse(b);RecordStructureAudit.A a=attr(c.components.get(0),name);
        int delta=payload.length-(a.end-a.start);byte[] x=new byte[b.length+delta];
        System.arraycopy(b,0,x,0,a.start);System.arraycopy(payload,0,x,a.start,payload.length);
        System.arraycopy(b,a.end,x,a.start+payload.length,b.length-a.end);
        RecordStructureAudit.put4(x,a.header+2,payload.length);
        RecordStructureAudit.put4(x,c.recordAttr.header+2,c.recordAttr.end-c.recordAttr.start+delta);return x;
    }
    static List<Object> orderedRawComponents(RecordStructureAudit.CF c) {
        List<Object> out=new ArrayList<>();
        for(int i=0;i<c.components.size();i++) {
            RecordStructureAudit.Component component=c.components.get(i);List<Object> attrs=new ArrayList<>();
            for(int j=0;j<component.attrs.size();j++) {
                RecordStructureAudit.A a=component.attrs.get(j);
                byte[] payload=Arrays.copyOfRange(c.bytes,a.start,a.end);
                attrs.add(RecordStructureAudit.obj("attribute_index",j,"name",a.name,"header_offset",a.header,
                    "payload_offset",a.start,"payload_length",payload.length,"raw_hex",RecordStructureAudit.hex(payload),
                    "sha256",RecordStructureAudit.sha(payload),"decoded",a.value));
            }
            out.add(RecordStructureAudit.obj("component_index",i,"name",component.name,"descriptor",component.desc,"attributes",attrs));
        }
        return out;
    }
    static void tests() throws Exception {
        byte[] plain=bytes("Plain39"),values=bytes("ValuesRecord39");
        test("ordered exact component and member identities",()->{
            RecordStructureAudit.CF c=parse(plain);check(c.components.size()==2,"count");
            check(c.components.get(0).name.equals("count")&&c.components.get(0).desc.equals("I"),"first identity");
            check(c.components.get(1).name.equals("text")&&c.components.get(1).desc.equals("Ljava/lang/String;"),"second identity");
            for(Object x:c.componentIdentities())check(map(x).get("status").equals("EXACT_IDENTITIES_PRESENT"),"correlation");
            check(c.unsupported.isEmpty(),"unexpected opaque");
        });
        test("zero components distinct from absent Record",()->{
            RecordStructureAudit.CF zero=fixture("Zero39"),c=parse(plain);
            check(zero.components!=null&&zero.components.isEmpty(),"zero");
            int h=c.recordAttr.header,end=c.recordAttr.end;byte[] absent=new byte[plain.length-(end-h)];
            System.arraycopy(plain,0,absent,0,h);System.arraycopy(plain,end,absent,h,plain.length-end);
            int count=RecordStructureAudit.classAttributeCountOffset(c);
            RecordStructureAudit.put2(absent,count,RecordStructureAudit.u2(plain,count)-1);
            RecordStructureAudit.CF a=parse(absent);check(a.components==null,"absent reconstructed");
            check(a.sup.equals("java/lang/Record"),"superclass");
            check(RecordStructureAudit.json(a.recipes()).contains("Record absent"),"absence caveat");
        });
        test("all 13 element_value tags and exact scalar bit patterns",()->{
            Map<String,Object> es=elements(annotation(parse(values).components.get(0),"RuntimeVisibleAnnotations","LValues39;"));
            value(es,"b",'B',cp(3,"fffffff9"));value(es,"ch",'C',cp(3,"000020ac"));
            value(es,"d",'D',cp(6,"c029000000000000"));value(es,"f",'F',cp(4,"80000000"));
            value(es,"i",'I',cp(3,"ffed2979"));value(es,"j",'J',cp(5,"8000000000000000"));
            value(es,"sh",'S',cp(3,"fffffb2e"));value(es,"z",'Z',cp(3,"00000001"));
            value(es,"text",'s',"record-\u0000-\u20ac-\ud83d\ude80");
            value(es,"choice",'e',RecordStructureAudit.obj("type","LChoice39;","name","SECOND"));
            value(es,"cls",'c',"[[Ljava/lang/String;");value(es,"voidClass",'c',"V");
            check(map(es.get("nested")).get("tag").equals("@"),"nested tag");
            Map<String,Object> nested=map(map(es.get("nested")).get("value"));check(nested.get("type").equals("LNested39;"),"nested type");
            value(elements(nested),"value",'s',"inside");
            List<Object> ints=list(map(es.get("ints")).get("value"));
            check(ints.equals(List.of(RecordStructureAudit.obj("tag","I","value",cp(3,"00000003")),RecordStructureAudit.obj("tag","I","value",cp(3,"fffffffb")),RecordStructureAudit.obj("tag","I","value",cp(3,"00000008")))),"int array order");
            check(map(es.get("ints")).get("tag").equals("["),"array tag");
            value(es,"empty",'[',List.of());
            List<Object> nestedArray=list(map(es.get("nestedArray")).get("value"));check(nestedArray.size()==2,"nested array size");
            value(elements(map(map(nestedArray.get(0)).get("value"))),"value",'s',"first");
            value(elements(map(map(nestedArray.get(1)).get("value"))),"value",'s',"second");
            check(new ArrayList<>(es.keySet()).equals(List.of("b","ch","d","f","i","j","sh","z","text","choice","cls","nested","ints","nestedArray","empty","voidClass")),"element order");
        });
        test("visible invisible source retention and repeatable container preserved",()->{
            RecordStructureAudit.CF c=parse(values);RecordStructureAudit.Component first=c.components.get(0);
            List<Object> visible=list(attr(first,"RuntimeVisibleAnnotations").value);
            check(visible.stream().map(RecordComponentProbe39::map).map(a->a.get("type")).toList().equals(List.of("LValues39;","LTags39;")),"visible declarations/container");
            value(elements(annotation(first,"RuntimeInvisibleAnnotations","LHidden39;")),"value",'s',"invisible");
            Map<String,Object> tags=elements(annotation(first,"RuntimeVisibleAnnotations","LTags39;"));
            List<Object> array=list(map(tags.get("value")).get("value"));check(array.size()==2,"repeat count");
            value(elements(map(map(array.get(0)).get("value"))),"value",'s',"alpha");
            value(elements(map(map(array.get(1)).get("value"))),"value",'s',"beta");
            check(!RecordStructureAudit.json(c.facts()).contains("LSource39;"),"SOURCE annotation retained");
            check(c.components.get(1).attrs.isEmpty(),"second component contaminated");
            for(RecordStructureAudit.M f:c.fields)check(f.attrs.stream().noneMatch(a->a.name.endsWith("Annotations")),"component-only annotation propagated to field");
        });
        test("generic signatures and four type_path kinds with 0x13 target",()->{
            RecordStructureAudit.CF c=fixture("PathsRecord39");
            List<String> signatures=List.of("Ljava/util/List<Ljava/lang/String;>;","Ljava/util/List<+Ljava/lang/Number;>;","LOuter39<Ljava/lang/String;>.Inner39<Ljava/lang/Integer;>;","","","TT;");
            List<List<Object>> paths=List.of(List.of(List.of(3,0)),List.of(List.of(3,0),List.of(2,0)),List.of(List.of(1,0)),List.of(),List.of(List.of(0,0)),List.of());
            List<String> labels=List.of("argument","wildcard","inner","array","element","variable");
            Set<Integer> kinds=new HashSet<>();
            for(int i=0;i<c.components.size();i++) {
                RecordStructureAudit.Component component=c.components.get(i);
                if(!signatures.get(i).isEmpty())check(attr(component,"Signature").value.equals(signatures.get(i)),"Signature "+i);
                List<Object> annotations=list(attr(component,"RuntimeVisibleTypeAnnotations").value);check(annotations.size()==1,"type count "+i);
                Map<String,Object> annotation=map(annotations.get(0));
                check(annotation.get("target_type").equals(0x13)&&annotation.get("target").equals(List.of()),"target "+i);
                check(annotation.get("path").equals(paths.get(i)),"path "+i+": "+annotation.get("path"));
                value(elements(map(annotation.get("annotation"))),"value",'s',labels.get(i));
                for(Object p:list(annotation.get("path")))kinds.add((Integer)list(p).get(0));
            }
            check(kinds.equals(Set.of(0,1,2,3)),"all path kinds");
            Map<String,Object> invisible=map(list(attr(c.components.get(0),"RuntimeInvisibleTypeAnnotations").value).get(0));
            check(invisible.get("path").equals(List.of(List.of(3,0))),"invisible path");
            value(elements(map(invisible.get("annotation"))),"value",'s',"hidden-argument");
        });
        test("annotation pair ordering remains conservative",()->{
            RecordStructureAudit.CF c=parse(values);RecordStructureAudit.A a=attr(c.components.get(0),"RuntimeVisibleAnnotations");
            byte[] b=values.clone();int begin=a.start+6; // first annotation: count, type, pairs, then pair bytes
            byte[] first=Arrays.copyOfRange(b,begin,begin+5),second=Arrays.copyOfRange(b,begin+5,begin+10);
            System.arraycopy(second,0,b,begin,5);System.arraycopy(first,0,b,begin+5,5);
            RecordStructureAudit.CF changed=parse(b);check(!c.facts().equals(changed.facts()),"annotation element order was erased");
        });
        test("single unknown attribute retains raw hash and blocks even identical comparison",()->{
            byte[] b=add(plain,"Vendor39",new byte[]{0,1,(byte)255});RecordStructureAudit.CF c=parse(b);
            Map<String,Object> value=map(attr(c.components.get(0),"Vendor39").value);
            check(value.get("raw_hex").equals("0001ff")&&value.get("sha256").equals(RecordStructureAudit.sha(new byte[]{0,1,(byte)255}))&&Boolean.TRUE.equals(value.get("cp_sensitive")),"opaque retention");
            check(c.unsupported.size()==1,"unsupported");
            Path dir=evidence.resolve("unknown-single");Files.createDirectories(dir);Files.write(dir.resolve("Plain39.class"),b);
            Map<String,Object> result=RecordStructureAudit.compare(dir.toString(),dir.toString(),"Plain39.class");
            check(result.get("status").equals("UNPROVEN_INPUT"),"unknown earned equality");
            RecordStructureAudit.save(evidence.resolve("unknown-identical-comparison.json").toString(),result);
        });
        test("duplicate opaque component attribute gap reproduced or closed",()->{
            byte[] one=add(plain,"Vendor39",new byte[]{0,1,(byte)255});
            byte[] two=add(one,"Vendor39",new byte[0]);
            Files.write(evidence.resolve("duplicate-unknown.class"),two);
            if(!patched) { reject("duplicate unknown baseline",two,"duplicate attribute component/Vendor39");return; }
            RecordStructureAudit.CF c=parse(two);List<RecordStructureAudit.A> attrs=c.components.get(0).attrs;
            check(attrs.size()==2&&attrs.get(0).name.equals("Vendor39")&&attrs.get(1).name.equals("Vendor39"),"duplicate count/order");
            check(map(attrs.get(0).value).get("raw_hex").equals("0001ff")&&map(attrs.get(1).value).get("raw_hex").equals(""),"duplicate payloads lost");
            check(c.unsupported.size()==2,"duplicates must both block equivalence");
            Map<String,Object> result=RecordStructureAudit.audit(evidence.resolve("duplicate-unknown.class").toString(),null);
            check(result.get("status").equals("UNSUPPORTED"),"duplicate opaque status");
            RecordStructureAudit.save(evidence.resolve("duplicate-unknown-audit.json").toString(),result);
            RecordStructureAudit.save(evidence.resolve("duplicate-unknown-ordered-raw.json").toString(),orderedRawComponents(c));
            Path dir=evidence.resolve("unknown-duplicate");Files.createDirectories(dir);Files.write(dir.resolve("Plain39.class"),two);
            check(RecordStructureAudit.compare(dir.toString(),dir.toString(),"Plain39.class").get("status").equals("UNPROVEN_INPUT"),"duplicate unknown earned equality");
            byte[] truncated=Arrays.copyOf(two,two.length-1);reject("truncated duplicate opaque class",truncated,"truncated");
            byte[] oversized=two.clone();RecordStructureAudit.put4(oversized,attrs.get(1).header+2,c.recordAttr.end-attrs.get(1).start+1);reject("opaque payload crossing Record bound",oversized,"truncated");
            byte[] three=add(two,"Vendor39",new byte[]{0,1,(byte)255});RecordStructureAudit.CF repeated=parse(three);
            List<RecordStructureAudit.A> repeatedAttrs=repeated.components.get(0).attrs;
            check(repeatedAttrs.size()==3&&map(repeatedAttrs.get(0).value).get("raw_hex").equals("0001ff")&&map(repeatedAttrs.get(1).value).get("raw_hex").equals("")&&map(repeatedAttrs.get(2).value).get("raw_hex").equals("0001ff"),"identical opaque occurrences deduplicated or reordered");
        });
        test("all proper byte prefixes of declaration and type annotation fixtures rejected",()->{
            for(String fixture:List.of("ValuesRecord39","PathsRecord39")) {
                byte[] complete=bytes(fixture);
                for(int i=0;i<complete.length;i++) {
                    try {parse(Arrays.copyOf(complete,i));throw new AssertionError("accepted "+fixture+" prefix "+i);}
                    catch(RecordStructureAudit.Bad expected) {}
                }
                cases.add(RecordStructureAudit.obj("case","all proper "+fixture+" prefixes","rejected",complete.length,"outcome","REJECTED"));
            }
        });
        test("known legal component singleton attributes still reject duplicates",()->{
            RecordStructureAudit.CF rich=parse(values);RecordStructureAudit.A visible=attr(rich.components.get(0),"RuntimeVisibleAnnotations");
            reject("duplicate visible declaration attribute",add(values,"RuntimeVisibleAnnotations",Arrays.copyOfRange(values,visible.start,visible.end)),"duplicate attribute component/RuntimeVisibleAnnotations");
            byte[] paths=bytes("PathsRecord39");RecordStructureAudit.CF c=parse(paths);
            for(String name:List.of("Signature","RuntimeVisibleTypeAnnotations","RuntimeInvisibleTypeAnnotations")) {
                RecordStructureAudit.A a=attr(c.components.get(0),name);
                reject("duplicate "+name,add(paths,name,Arrays.copyOfRange(paths,a.start,a.end)),"duplicate attribute component/"+name);
            }
            RecordStructureAudit.A invisible=attr(rich.components.get(0),"RuntimeInvisibleAnnotations");
            reject("duplicate invisible declaration attribute",add(values,"RuntimeInvisibleAnnotations",Arrays.copyOfRange(values,invisible.start,invisible.end)),"duplicate attribute component/RuntimeInvisibleAnnotations");
        });
        test("malformed annotation tag index tag-kind and element duplicates rejected",()->{
            reject("unknown element tag",declaration(plain,'?',0),"bad annotation element tag");
            reject("zero value CP index",declaration(plain,'I',0),"invalid CP index");
            reject("wrong value CP tag",declaration(plain,'I',utf(parse(plain),"Plain39")),"CP tag mismatch");
            byte[] b=values.clone();RecordStructureAudit.CF c=parse(b);RecordStructureAudit.A a=attr(c.components.get(0),"RuntimeVisibleAnnotations");
            int begin=a.start+6;RecordStructureAudit.put2(b,begin+5,RecordStructureAudit.u2(b,begin));
            reject("duplicate annotation element name",b,"duplicate annotation element");
            byte[] shortPayload=Arrays.copyOfRange(values,a.start,a.end-1);
            reject("nested annotation array truncation",replaceComponentPayload(values,"RuntimeVisibleAnnotations",shortPayload),"truncated");
        });
        test("malformed component type annotation targets and paths rejected",()->{
            byte[] paths=bytes("PathsRecord39");RecordStructureAudit.CF c=parse(paths);RecordStructureAudit.A a=attr(c.components.get(0),"RuntimeVisibleTypeAnnotations");
            for(int target=0;target<=255;target++)if(target!=0x13) {
                byte[] badTarget=paths.clone();badTarget[a.start+2]=(byte)target;
                reject("component target "+target,badTarget,"illegal record component type annotation target");
            }
            byte[] badKind=paths.clone();badKind[a.start+4]=4;reject("path kind 4",badKind,"invalid type path");
            byte[] badArgument=paths.clone();badArgument[a.start+4]=0;badArgument[a.start+5]=1;reject("array kind with nonzero index",badArgument,"invalid type path");
            reject("type path truncated",add(plain,"RuntimeVisibleTypeAnnotations",new byte[]{0,1,0x13,1,3}),"truncated");
        });
        test("malformed component name descriptor signature and envelopes rejected",()->{
            RecordStructureAudit.CF c=parse(plain);
            byte[] badName=plain.clone();RecordStructureAudit.put2(badName,c.components.get(0).countOffset-4,utf(c,"Ljava/lang/String;"));reject("component illegal name",badName,"illegal component name");
            byte[] sameName=plain.clone();RecordStructureAudit.put2(sameName,c.components.get(1).countOffset-4,utf(c,"count"));reject("component duplicate name",sameName,"duplicate component name");
            byte[] badDesc=plain.clone();RecordStructureAudit.put2(badDesc,c.components.get(0).countOffset-2,utf(c,"()I"));reject("method descriptor on component",badDesc,"invalid descriptor");
            byte[] noCp=plain.clone();RecordStructureAudit.put2(noCp,c.components.get(0).countOffset-2,0);reject("component zero descriptor CP",noCp,"invalid CP index");
            byte[] sig=RecordStructureAudit.utfAppend(plain,"Ljava/util/List<>;");reject("empty Signature type arguments",add(sig,"Signature",u2(utf(parse(sig),"Ljava/util/List<>;"))),"empty type arguments");
            byte[] primitiveSig=RecordStructureAudit.utfAppend(plain,"I");reject("primitive Signature",add(primitiveSig,"Signature",u2(utf(parse(primitiveSig),"I"))),"invalid component field Signature");
            for(String name:new TreeSet<>(RecordStructureAudit.ILLEGAL_COMPONENT))reject("illegal component "+name,add(plain,name,new byte[0]),"illegal component attribute "+name);
            byte[] wrongLength=plain.clone();RecordStructureAudit.put4(wrongLength,c.recordAttr.header+2,RecordStructureAudit.MAX_BYTES+1);reject("oversize Record length",wrongLength,"length bound exceeded");
            byte[] trailing=Arrays.copyOf(plain,plain.length+1);reject("trailing byte",trailing,"trailing bytes");
        });
        test("nested annotation budget rejects adversarial depth",()->{
            byte[] b=RecordStructureAudit.utfAppend(plain,"LProbe39;");b=RecordStructureAudit.utfAppend(b,"value");RecordStructureAudit.CF c=parse(b);
            ByteArrayOutputStream stream=new ByteArrayOutputStream();DataOutputStream out=new DataOutputStream(stream);
            out.writeShort(1);
            for(int i=0;i<70;i++) {out.writeShort(utf(c,"LProbe39;"));out.writeShort(1);out.writeShort(utf(c,"value"));out.writeByte('@');}
            out.writeShort(utf(c,"LProbe39;"));out.writeShort(0);
            reject("annotation depth 70",add(b,"RuntimeVisibleAnnotations",stream.toByteArray()),"nesting bound exceeded");
        });
    }
    public static void main(String[] args) throws Exception {
        check(args.length==3,"usage: baseline|patched FIXTURE_CLASSES OUT_DIR");patched=args[0].equals("patched");
        classes=Path.of(args[1]);evidence=Path.of(args[2]);Files.createDirectories(evidence);
        tests();long failed=tests.stream().map(RecordComponentProbe39::map).filter(t->Boolean.FALSE.equals(t.get("passed"))).count();
        Map<String,Object> report=RecordStructureAudit.obj("schema_version",1,"mode",args[0],"synthetic_only",true,
            "target_classes_loaded_or_executed",false,"fixture_classes_loaded_or_executed",false,"strict_match_proven",false,
            "passed",tests.size()-failed,"failed",failed,"tests",tests,"malformed_cases",cases,
            "plain_fixture_bytes",bytes("Plain39").length,"rich_fixture_bytes",bytes("ValuesRecord39").length,
            "rich_components_ordered",orderedRawComponents(fixture("ValuesRecord39")),
            "path_components_ordered",orderedRawComponents(fixture("PathsRecord39")));
        RecordStructureAudit.save(evidence.resolve("probe.json").toString(),report);
        System.out.println("mode="+args[0]+" passed="+(tests.size()-failed)+" failed="+failed);
        if(failed!=0)throw new AssertionError("failed synthetic checks: "+failed);
    }
}
