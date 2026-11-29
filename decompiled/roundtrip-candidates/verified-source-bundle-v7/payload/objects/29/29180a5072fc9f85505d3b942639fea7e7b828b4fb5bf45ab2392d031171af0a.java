import java.io.*;
import java.lang.reflect.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.*;
import java.util.zip.*;

/** Offline complete fact diagnostics through the unchanged verifier parser. */
public final class FactExport {
    public static void main(String[] args) throws Exception {
        Path original=Path.of(args[0]), classes=Path.of(args[1]), output=Path.of(args[2]);
        List<Object> results=new ArrayList<>();
        try(ZipFile zip=new ZipFile(original.toFile());var files=Files.walk(classes)) {
            for(Path file:files.filter(p->p.toString().endsWith(".class")).sorted().toList()) {
                String entry=classes.relativize(file).toString().replace('\\','/');
                byte[] a;try(var in=zip.getInputStream(Objects.requireNonNull(zip.getEntry(entry)))){a=in.readAllBytes();}
                byte[] b=Files.readAllBytes(file);
                Map<String,String> x=facts(a), y=facts(b);
                Set<String> keys=new TreeSet<>(x.keySet());keys.addAll(y.keySet());
                List<Object> differences=new ArrayList<>();int equal=0;
                for(String key:keys){if(Objects.equals(x.get(key),y.get(key)))equal++;else differences.add(map("key",key,"original",x.get(key),"candidate",y.get(key)));}
                results.add(map("entry",entry,"original_sha256",sha(a),"candidate_sha256",sha(b),"original_facts",x.size(),"candidate_facts",y.size(),"equal_facts",equal,"differences",differences));
            }
        }
        Files.writeString(output,json(map("schema","unchanged-parser-full-facts-v6","target_loading",false,"results",results))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
    }
    @SuppressWarnings("unchecked") static Map<String,String> facts(byte[] bytes)throws Exception{
        Class<?> c=Class.forName("RecoveredClassVerifier$Parser");Constructor<?> ctor=c.getDeclaredConstructor(byte[].class);ctor.setAccessible(true);
        Method parse=c.getDeclaredMethod("parse");parse.setAccessible(true);Object snapshot=parse.invoke(ctor.newInstance((Object)bytes));
        Field facts=snapshot.getClass().getDeclaredField("facts");facts.setAccessible(true);return (Map<String,String>)facts.get(snapshot);
    }
    static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
    static Map<String,Object> map(Object... a){Map<String,Object>m=new LinkedHashMap<>();for(int i=0;i<a.length;i+=2)m.put((String)a[i],a[i+1]);return m;}
    static String json(Object x){
        if(x==null)return "null";if(x instanceof Number||x instanceof Boolean)return x.toString();
        if(x instanceof String s){StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray()){if(c=='\"'||c=='\\')b.append('\\').append(c);else if(c<32||c>=127)b.append(String.format("\\u%04x",(int)c));else b.append(c);}return b.append('"').toString();}
        if(x instanceof Map<?,?>m){StringJoiner j=new StringJoiner(",","{","}");for(var e:m.entrySet())j.add(json(e.getKey().toString())+":"+json(e.getValue()));return j.toString();}
        if(x instanceof Collection<?>a){StringJoiner j=new StringJoiner(",","[","]");for(Object e:a)j.add(json(e));return j.toString();}throw new IllegalArgumentException();
    }
}
