import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Read-only evidence export through the unchanged strict parser. No target loading. */
public final class ExportScopeFacts {
    static final String PREFIX = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/";
    static final Set<String> TOP = Set.of("CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC", "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", "CRRRHIIOROHIIOHRHHHRHOHIHCROHC", "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO");
    public static void main(String[] args) throws Exception {
        if (args.length != 4) throw new IllegalArgumentException("original.jar raw-classes restored-classes new-output.json");
        Path original = Path.of(args[0]).toRealPath(), raw = Path.of(args[1]).toRealPath(), restored = Path.of(args[2]).toRealPath(), output = Path.of(args[3]);
        if (Files.exists(output)) throw new IllegalArgumentException("output exists");
        List<Map<String,Object>> results = new ArrayList<>();
        try (ZipFile zip = new ZipFile(original.toFile())) {
            List<String> entries = zip.stream().map(ZipEntry::getName).filter(n -> {
                if (!n.startsWith(PREFIX) || !n.endsWith(".class")) return false;
                String stem=n.substring(PREFIX.length(),n.length()-6); int dollar=stem.indexOf('$');
                return TOP.contains(dollar<0?stem:stem.substring(0,dollar));
            }).sorted().toList();
            if(entries.size()!=12) throw new IllegalArgumentException("Expected all twelve original identities");
            for(String entry:entries){
                byte[] bytes; try(var in=zip.getInputStream(zip.getEntry(entry))){bytes=in.readAllBytes();}
                Map<String,Object> row=new LinkedHashMap<>();row.put("entry",entry);row.put("originalSha256",FullStrictFacts.sha(bytes));
                try {
                    row.put("originalFacts",FullStrictFacts.facts(bytes));row.put("originalParserStatus","PARSED");
                } catch (java.lang.reflect.InvocationTargetException failure) {
                    if(Files.isRegularFile(raw.resolve(entry)) || Files.isRegularFile(restored.resolve(entry))) throw failure;
                    Throwable cause=failure;while(cause.getCause()!=null) cause=cause.getCause();
                    row.put("originalFacts",null);row.put("originalParserStatus","UNSUPPORTED_UNSELECTED_ORIGINAL");row.put("originalParserError",cause.toString());
                }
                for(var stage:List.of(Map.entry("raw",raw),Map.entry("restored",restored))){
                    Path file=stage.getValue().resolve(entry);
                    if(Files.isRegularFile(file)){
                        byte[] generated=Files.readAllBytes(file);Map<String,String> generatedFacts=FullStrictFacts.facts(generated);
                        row.put(stage.getKey(),FullStrictFacts.map("sha256",FullStrictFacts.sha(generated),"facts",generatedFacts));
                    } else row.put(stage.getKey(),null);
                }
                results.add(row);
            }
        }
        Map<String,Object> report=FullStrictFacts.map("role","Read-only full fact export through the unchanged RecoveredClassVerifier parser, supplementary to its unchanged strict decisions","originalJarSha256",FullStrictFacts.sha(Files.readAllBytes(original)),"originalIdentities",results.size(),"targetClassesLoadedOrExecuted",false,"classBytesChanged",false,"results",results);
        Files.writeString(output,FullStrictFacts.json(report)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println("Exported all 12 original scopes plus every emitted raw/restored class without modifying classes or oracle");
    }
}
