import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;

/** Independent byte framing audit; parses bytes only and never loads target code. */
public final class AuditFrameBytes {
    static final class Cursor {
        final byte[] b; int p;
        Cursor(byte[] b) { this.b=b; }
        int u1() { if(p>=b.length) throw new IllegalArgumentException("Truncated class"); return b[p++]&255; }
        int u2() { return u1()<<8|u1(); }
        int u4() { long n=((long)u2()<<16)|u2(); if(n>Integer.MAX_VALUE)throw new IllegalArgumentException("Oversize"); return (int)n; }
        byte[] take(int n) { if(n<0 || n>b.length-p)throw new IllegalArgumentException("Truncated span"); byte[] r=Arrays.copyOfRange(b,p,p+n);p+=n;return r; }
        byte[] span(int start) { return Arrays.copyOfRange(b,start,p); }
    }
    record Method(String key, byte[] raw, byte[] code, byte[] invariant) {}
    record Parsed(byte[] raw, byte[] cp, byte[] invariant, List<Method> methods) {}
    static String hash(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static void eq(boolean ok,String what) { if(!ok)throw new IllegalArgumentException(what); }
    static byte[] attributes(Cursor c,String[] cp,boolean method, List<byte[]> codes) throws Exception {
        ByteArrayOutputStream bytes=new ByteArrayOutputStream();DataOutputStream out=new DataOutputStream(bytes);
        int count=c.u2();out.writeShort(count);
        for(int i=0;i<count;i++) {
            int name=c.u2(),len=c.u4();byte[] payload=c.take(len);
            if(method && "Code".equals(cp[name])) {
                Cursor x=new Cursor(payload);ByteArrayOutputStream cooked=new ByteArrayOutputStream();DataOutputStream d=new DataOutputStream(cooked);
                d.writeShort(x.u2());d.writeShort(x.u2());int n=x.u4();byte[] code=x.take(n);codes.add(code);d.writeInt(n);d.write(code);
                int handlers=x.u2();d.writeShort(handlers);d.write(x.take(8*handlers));int nested=x.u2();d.writeShort(nested);
                for(int k=0;k<nested;k++) { int id=x.u2(),size=x.u4();byte[] val=x.take(size); if(!"StackMapTable".equals(cp[id])) {d.writeShort(id);d.writeInt(size);d.write(val);} }
                eq(x.p==payload.length,"Trailing Code bytes");payload=cooked.toByteArray();
            }
            out.writeShort(name);out.writeInt(payload.length);out.write(payload);
        }
        return bytes.toByteArray();
    }
    static Parsed parse(byte[] b) throws Exception {
        eq(b.length<16*1024*1024,"Class bound");Cursor c=new Cursor(b);
        eq(c.u2()==0xcafe && c.u2()==0xbabe,"Magic");c.u2();c.u2();int count=c.u2(),cpStart=c.p;String[] utf=new String[count];
        for(int i=1;i<count;i++) {
            int tag=c.u1();
            switch(tag) {
                case 1 -> { int n=c.u2();byte[] text=c.take(n);ByteArrayOutputStream v=new ByteArrayOutputStream();DataOutputStream d=new DataOutputStream(v);d.writeShort(n);d.write(text);utf[i]=new DataInputStream(new ByteArrayInputStream(v.toByteArray())).readUTF(); }
                case 3,4,9,10,11,12,17,18 -> c.take(4);
                case 5,6 -> { c.take(8);i++; }
                case 7,8,16,19,20 -> c.take(2);
                case 15 -> c.take(3);
                default -> throw new IllegalArgumentException("CP tag "+tag);
            }
        }
        int cpEnd=c.p;c.take(6);int interfaces=c.u2();c.take(2*interfaces);int fields=c.u2();
        for(int i=0;i<fields;i++) {c.take(6);attributes(c,utf,false,new ArrayList<>());}
        int methods=c.u2();ByteArrayOutputStream all=new ByteArrayOutputStream();all.write(Arrays.copyOfRange(b,0,c.p));List<Method> result=new ArrayList<>();
        for(int i=0;i<methods;i++) {
            int start=c.p;int access=c.u2(),name=c.u2(),desc=c.u2();List<byte[]> codes=new ArrayList<>();byte[] attrs=attributes(c,utf,true,codes);
            ByteArrayOutputStream invariant=new ByteArrayOutputStream();DataOutputStream d=new DataOutputStream(invariant);d.writeShort(access);d.writeShort(name);d.writeShort(desc);d.write(attrs);byte[] normalized=invariant.toByteArray();
            result.add(new Method(utf[name]+utf[desc],c.span(start),codes.isEmpty()?new byte[0]:codes.get(0),normalized));all.write(normalized);
        }
        int suffix=c.p;attributes(c,utf,false,new ArrayList<>());eq(c.p==b.length,"Trailing class bytes");all.write(Arrays.copyOfRange(b,suffix,b.length));
        return new Parsed(b,Arrays.copyOfRange(b,cpStart,cpEnd),all.toByteArray(),result);
    }
    static String json(Object x) {
        if(x==null)return "null";if(x instanceof Boolean || x instanceof Number)return x.toString();
        if(x instanceof String s)return "\""+s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r")+"\"";
        if(x instanceof Map<?,?> m) {List<String> a=new ArrayList<>();for(var e:m.entrySet())a.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",a)+"}";}
        if(x instanceof Collection<?> l) {List<String> a=new ArrayList<>();for(Object v:l)a.add(json(v));return "["+String.join(",",a)+"]";}
        throw new IllegalArgumentException("JSON type");
    }
    public static void main(String[] args) throws Exception {
        eq(args.length==3,"Expected before.class after.class new-report.json");Path report=Path.of(args[2]);eq(!Files.exists(report),"Report already exists");
        Parsed a=parse(Files.readAllBytes(Path.of(args[0]))),b=parse(Files.readAllBytes(Path.of(args[1])));eq(a.methods.size()==b.methods.size(),"Method count");
        List<Object> methods=new ArrayList<>();int unchanged=0;
        for(int i=0;i<a.methods.size();i++) {Method x=a.methods.get(i),y=b.methods.get(i);eq(x.key.equals(y.key),"Method identity/order");eq(Arrays.equals(x.code,y.code),"Code changed");eq(Arrays.equals(x.invariant,y.invariant),"Nonframe method bytes changed");boolean noop=Arrays.equals(x.raw,y.raw);if(noop)unchanged++;Map<String,Object> r=new LinkedHashMap<>();r.put("method",x.key);r.put("before_method_sha256",hash(x.raw));r.put("after_method_sha256",hash(y.raw));r.put("method_bytes_noop",noop);r.put("before_code_sha256",hash(x.code));r.put("after_code_sha256",hash(y.code));r.put("code_bytes_unchanged",true);r.put("nonframe_method_bytes_sha256",hash(x.invariant));methods.add(r);}
        eq(Arrays.equals(a.cp,b.cp),"CP changed");eq(Arrays.equals(a.invariant,b.invariant),"Nonframe class bytes changed");
        Map<String,Object> r=new LinkedHashMap<>();r.put("schema","independent-frame-byte-audit-v1");r.put("status","PASS");r.put("before_class_sha256",hash(a.raw));r.put("after_class_sha256",hash(b.raw));r.put("before_cp_sha256",hash(a.cp));r.put("after_cp_sha256",hash(b.cp));r.put("constant_pool_byte_identical",true);r.put("class_bytes_excluding_stackmaps_and_enclosing_lengths_sha256",hash(a.invariant));r.put("all_nonframe_bytes_preserved",true);r.put("methods",methods);r.put("unchanged_methods",unchanged);r.put("changed_methods",methods.size()-unchanged);r.put("target_classes_loaded_or_executed",false);r.put("oracle_acceptance_granted",false);
        Files.writeString(report,json(r)+"\n",StandardOpenOption.CREATE_NEW);System.out.println("PASS; methods="+methods.size()+"; unchanged="+unchanged);
    }
}
