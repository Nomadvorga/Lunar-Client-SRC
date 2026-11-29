import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Read-only uncapped evidence through the unchanged verifier parser. */
public final class CandidateFactsV5 {
    public static void main(String[] args) throws Exception {
        Path generated=Path.of(args[1]), output=Path.of(args[2]);
        if(Files.exists(output)) throw new IllegalArgumentException("output already exists");
        List<Map<String,Object>> rows=new ArrayList<>();
        try(ZipFile zip=new ZipFile(args[0]);var walk=Files.walk(generated)) {
            for(Path file:walk.filter(p->Files.isRegularFile(p)&&p.toString().endsWith(".class")).sorted().toList()) {
                String entry=generated.relativize(file).toString().replace('\\','/');
                byte[] candidate=Files.readAllBytes(file);
                Map<String,Object> row=FullStrictFacts.map("entry",entry,"candidateSha256",FullStrictFacts.sha(candidate));
                ZipEntry original=zip.getEntry(entry);
                if(original==null) { row.put("status","ORIGINAL_MISSING");rows.add(row);continue; }
                byte[] old;try(var in=zip.getInputStream(original)){old=in.readAllBytes();}
                row.put("originalSha256",FullStrictFacts.sha(old));
                try {
                    Map<String,String> a=FullStrictFacts.facts(old), b=FullStrictFacts.facts(candidate);
                    SortedSet<String> keys=new TreeSet<>(a.keySet());keys.addAll(b.keySet());
                    List<Map<String,Object>> differences=new ArrayList<>();int equal=0;
                    for(String key:keys) {if(Objects.equals(a.get(key),b.get(key))){equal++;continue;}
                        differences.add(FullStrictFacts.map("fact",key,"original",a.get(key),"candidate",b.get(key)));}
                    row.put("status",differences.isEmpty()?"MATCH":"MISMATCH");row.put("equalFactCount",equal);
                    row.put("allDifferenceCount",differences.size());row.put("allDifferences",differences);
                } catch(InvocationTargetException failure) {
                    Throwable cause=failure;while(cause.getCause()!=null)cause=cause.getCause();
                    row.put("status","UNRESOLVED");row.put("error",cause.toString());
                }
                rows.add(row);
            }
        }
        Files.writeString(output,FullStrictFacts.json(FullStrictFacts.map("supplementOnly",true,"targetClassesLoadedOrExecuted",false,"selected",rows.size(),"results",rows))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
    }
}
