import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;

/** Read-only supplement: export ALL differing facts from the unchanged oracle parser.
 * Does not change its decision, original 40-fact report, class names, or class bytes.
 * Only the verifier's own tool classes are loaded; target classes are byte arrays.
 */
public final class FullStrictFacts {
    public static void main(String[] args) throws Exception {
        if(args.length!=4)throw new IllegalArgumentException("original.jar generated-directory output.json evidence-label");
        Path original=Path.of(args[0]).toRealPath(), generated=Path.of(args[1]).toRealPath(), output=Path.of(args[2]).toAbsolutePath();
        if(Files.exists(output))throw new IllegalArgumentException("output exists");
        List<Map<String,Object>> results=new ArrayList<>();
        try(ZipFile zip=new ZipFile(original.toFile());var stream=Files.walk(generated)){
            for(Path file:stream.filter(p->Files.isRegularFile(p)&&p.toString().endsWith(".class")).sorted().toList()){
                String entry=generated.relativize(file).toString().replace('\\','/');
                ZipEntry old=zip.getEntry(entry);if(old==null)throw new IllegalArgumentException("no original entry: "+entry);
                byte[] a;try(InputStream in=zip.getInputStream(old)){a=in.readAllBytes();}byte[] b=Files.readAllBytes(file);
                Map<String,String> x=facts(a),y=facts(b);SortedSet<String> keys=new TreeSet<>(x.keySet());keys.addAll(y.keySet());
                List<Map<String,Object>> differences=new ArrayList<>();int equal=0;
                for(String key:keys){if(Objects.equals(x.get(key),y.get(key))){equal++;continue;}
                    differences.add(map("fact",key,"original",x.get(key),"recompiled",y.get(key)));}
                SortedSet<String> methods = new TreeSet<>();
                for (String key : keys) if (key.startsWith("method/")) methods.add(key.substring(0, key.indexOf("]/", 7) + 1));
                List<Map<String,Object>> methodResults = new ArrayList<>();
                for (String method : methods) {
                    int same = 0, different = 0, instructions = 0, instructionDifferences = 0;
                    for (String key : keys) if (key.startsWith(method + "/")) {
                        boolean matches = Objects.equals(x.get(key), y.get(key));
                        if (matches) same++; else different++;
                        if (key.startsWith(method + "/Code/instruction/")) { instructions++; if (!matches) instructionDifferences++; }
                    }
                    methodResults.add(map("method",method,"originalPresent",x.containsKey(method+"/declaration"),"recompiledPresent",y.containsKey(method+"/declaration"),
                        "equalFacts",same,"differentFacts",different,"instructionFacts",instructions,"differentInstructionFacts",instructionDifferences));
                }
                results.add(map("entry",entry,"originalSha256",sha(a),"recompiledSha256",sha(b),"originalFactCount",x.size(),"recompiledFactCount",y.size(),
                    "equalFactCount",equal,"allDifferenceCount",differences.size(),"allDifferences",differences,"everyMethod",methodResults,
                    "originalFacts",x,"recompiledFacts",y));
            }
        }
        Files.writeString(output,json(map("role","Supplement to unchanged oracle results; no clipping or 40-fact limit, identical original parser facts",
            "label",args[3],"targetClassesLoadedOrExecuted",false,"methodNamesAlignedOrRenamed",false,"selected",results.size(),"results",results))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println(args[3]+": selected="+results.size()+" all differing facts="+results.stream().mapToInt(r->((Number)r.get("allDifferenceCount")).intValue()).sum());
    }
    @SuppressWarnings("unchecked") static Map<String,String> facts(byte[] bytes)throws Exception{
        Class<?> parser=Class.forName("RecoveredClassVerifier$Parser");Constructor<?> ctor=parser.getDeclaredConstructor(byte[].class);ctor.setAccessible(true);
        Method parse=parser.getDeclaredMethod("parse");parse.setAccessible(true);Object snapshot=parse.invoke(ctor.newInstance((Object)bytes));
        Field f=snapshot.getClass().getDeclaredField("facts");f.setAccessible(true);return (Map<String,String>)f.get(snapshot);
    }
    static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
    static Map<String,Object> map(Object... fields){Map<String,Object> out=new LinkedHashMap<>();for(int i=0;i<fields.length;i+=2)out.put((String)fields[i],fields[i+1]);return out;}
    static String json(Object o){
        if(o==null)return "null";if(o instanceof Number||o instanceof Boolean)return o.toString();
        if(o instanceof String s){StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray())switch(c){case '\\'->b.append("\\\\");case '"'->b.append("\\\"");case '\n'->b.append("\\n");case '\r'->b.append("\\r");case '\t'->b.append("\\t");default->{if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c);}}return b.append('"').toString();}
        if(o instanceof Map<?,?> m){List<String>a=new ArrayList<>();for(var e:m.entrySet())a.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",a)+"}";}
        if(o instanceof Collection<?> c){List<String>a=new ArrayList<>();for(Object v:c)a.add(json(v));return "["+String.join(",",a)+"]";}
        throw new IllegalArgumentException("unsupported value");
    }
}
