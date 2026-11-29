import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Read-only ALL-fact export from the compiled, unchanged strict oracle parser.
 * Adds directory baseline support; never changes names, parser policy or bytes.
 */
public final class PipelineFacts {
    public static void main(String[] args)throws Exception {
        Path baseline=Path.of(args[0]).toRealPath(),generated=Path.of(args[1]).toRealPath(),out=Path.of(args[2]);
        List<Object> results=new ArrayList<>();
        try(ZipFile zip=Files.isDirectory(baseline)?null:new ZipFile(baseline.toFile());var stream=Files.walk(generated)) {
            for(Path file:stream.filter(p->Files.isRegularFile(p)&&p.toString().endsWith(".class")).sorted().toList()) {
                String entry=generated.relativize(file).toString().replace('\\','/'); byte[] a;
                if(zip==null)a=Files.readAllBytes(baseline.resolve(entry));
                else try(InputStream in=zip.getInputStream(Objects.requireNonNull(zip.getEntry(entry)))){a=in.readAllBytes();}
                byte[] b=Files.readAllBytes(file);Map<String,String>x=facts(a),y=facts(b);SortedSet<String>keys=new TreeSet<>(x.keySet());keys.addAll(y.keySet());
                List<Object> differences=new ArrayList<>();int equal=0;
                for(String key:keys)if(Objects.equals(x.get(key),y.get(key)))equal++;else differences.add(RestoreSyntheticMethodNames.map("fact",key,"baseline",x.get(key),"candidate",y.get(key)));
                results.add(RestoreSyntheticMethodNames.map("entry",entry,"baselineSha256",RestoreSyntheticMethodNames.sha(a),"candidateSha256",RestoreSyntheticMethodNames.sha(b),
                    "baselineFactCount",x.size(),"candidateFactCount",y.size(),"equalFactCount",equal,"allDifferenceCount",differences.size(),"allDifferences",differences));
            }
        }
        Files.writeString(out,RestoreSyntheticMethodNames.json(RestoreSyntheticMethodNames.map("schema","unchanged-oracle-all-facts-v1","label",args[3],
            "parser","unchanged RecoveredClassVerifier$Parser.parse().facts","factExporterRenamesAnything",false,"targetClassesLoaded",false,
            "selected",results.size(),"results",results))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println(args[3]+": exported every differing unchanged-parser fact for "+results.size()+" classes");
    }
    @SuppressWarnings("unchecked") static Map<String,String> facts(byte[] bytes)throws Exception {
        Class<?> parser=Class.forName("RecoveredClassVerifier$Parser");Constructor<?> ctor=parser.getDeclaredConstructor(byte[].class);ctor.setAccessible(true);
        Method parse=parser.getDeclaredMethod("parse");parse.setAccessible(true);Object snapshot=parse.invoke(ctor.newInstance((Object)bytes));
        Field f=snapshot.getClass().getDeclaredField("facts");f.setAccessible(true);return (Map<String,String>)f.get(snapshot);
    }
}
