import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** One saved-coordinates-v3 trial. No target-source compilation. The transformer
 * receives ONLY candidate directory+mapping, before the original is opened here. */
public final class RealTrial {
    static final String PREFIX="com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/";
    static final String BASE=PREFIX+"CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
    static final Map<String,String> PINS=Map.of(
        BASE,"c47a9fc878995a9a81547db9fbe3ca7cfb211480208ce8266f627c4d33f0f429",
        BASE+"$1","905b06218224277b9953ebf8c71eb78949052989da72b40823c28d601b0cb49e",
        BASE+"$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC","2cfd0987a397df23036ea100dd8aed1ee54907814e880c26d7ff15c292650ea2");
    static void runVerifier(Path root,String name,Path original,Path candidate,int expectedExit) throws Exception {
        Path output=root.resolve(name+".json");
        List<String> command=List.of(Path.of(System.getProperty("java.home"),"bin","java.exe").toString(),"-Xmx768m","-cp",System.getProperty("java.class.path"),
            "RecoveredClassVerifier","--original",original.toString(),"--recompiled",candidate.toString(),"--output",output.toString());
        Files.writeString(root.resolve(name+"-command.json"),RestoreCapturedFieldNames.json(RestoreCapturedFieldNames.map("arguments",command,"expectedExit",expectedExit,"unchangedVerifier",true))+"\n",StandardOpenOption.CREATE_NEW);
        Process p=new ProcessBuilder(command).redirectOutput(root.resolve(name+"-stdout.log").toFile()).redirectError(root.resolve(name+"-stderr.log").toFile()).start();
        int exit=p.waitFor(); Files.writeString(root.resolve(name+"-exit.json"),"{\"exit\":"+exit+"}\n",StandardOpenOption.CREATE_NEW);
        RestoreCapturedFieldNames.check(exit==expectedExit,"unexpected verifier exit for "+name+": "+exit);
    }
    public static void main(String[] args) throws Exception {
        Path prior=Path.of(args[0]).toRealPath(), jar=Path.of(args[1]).toAbsolutePath(), root=Path.of(args[2]).toAbsolutePath();
        RestoreCapturedFieldNames.check(!Files.exists(root),"real trial already started: never repeat"); Files.createDirectories(root);
        Files.writeString(root.resolve("STARTED.json"),"{\"realTrial\":1,\"maxRealTrials\":1,\"freshTargetCompilation\":false}\n",StandardOpenOption.CREATE_NEW);
        Map<String,byte[]> classes=new TreeMap<>();
        try(var walk=Files.walk(prior)) {
            for(Path p:walk.filter(Files::isRegularFile).toList()) {
                RestoreCapturedFieldNames.check(p.toString().endsWith(".class"),"unexpected saved candidate file");
                String owner=prior.relativize(p).toString().replace('\\','/').replaceFirst("\\.class$","");
                byte[] bytes=Files.readAllBytes(p); RestoreCapturedFieldNames.check(RestoreCapturedFieldNames.sha(bytes).equals(PINS.get(owner)),"saved candidate hash/scope mismatch: "+owner);
                classes.put(owner,bytes);
            }
        }
        RestoreCapturedFieldNames.check(classes.keySet().equals(PINS.keySet()),"not the whole saved selected closure");
        Path input=root.resolve("candidate"), output=root.resolve("restored"); Files.createDirectories(input);
        for(var e:classes.entrySet()) { Path p=input.resolve(e.getKey()+".class"); Files.createDirectories(p.getParent()); Files.write(p,e.getValue(),StandardOpenOption.CREATE_NEW); }
        var mapping=List.of(new FixtureSuite.Mapping(BASE+"$1","val$string3","OHHHHIOIRHIRORIHOOIOIORHIOOHIO","Ljava/lang/String;",0x1010));
        String spec=FixtureSuite.spec(classes,mapping); Path specPath=root.resolve("mapping.tsv"); Files.writeString(specPath,spec,StandardOpenOption.CREATE_NEW);
        Files.writeString(root.resolve("transform-command.json"),RestoreCapturedFieldNames.json(RestoreCapturedFieldNames.map("main","RestoreCapturedFieldNames","arguments",List.of(input.toString(),specPath.toString(),output.toString(),root.resolve("restore-audit.json").toString()),"originalArgumentAbsent",true))+"\n",StandardOpenOption.CREATE_NEW);
        RestoreCapturedFieldNames.main(new String[]{input.toString(),specPath.toString(),output.toString(),root.resolve("restore-audit.json").toString()});
        List<Object> authorized=new ArrayList<>(), originals=new ArrayList<>();
        for(var e:classes.entrySet())authorized.add(OracleBridge.authorized(e.getKey(),e.getValue(),Files.readAllBytes(output.resolve(e.getKey()+".class")),FixtureSuite.rules(spec)));
        Files.writeString(root.resolve("raw-to-restored-unchanged-oracle.json"),RestoreCapturedFieldNames.json(RestoreCapturedFieldNames.map("selected",classes.size(),"allClassesCompared",true,"onlyAuthorizedFieldIdentityDifferences",true,"classes",authorized))+"\n",StandardOpenOption.CREATE_NEW);
        // Originals are comparison inputs ONLY; they are not given to the transformer.
        String originalSha;
        try(InputStream in=Files.newInputStream(jar)) { var md=java.security.MessageDigest.getInstance("SHA-256"); byte[] buffer=new byte[65536]; for(int n;(n=in.read(buffer))!=-1;)md.update(buffer,0,n); originalSha=HexFormat.of().formatHex(md.digest()); }
        RestoreCapturedFieldNames.check(originalSha.equals("6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"),"original comparison JAR pin mismatch");
        int matchedRaw=0,matchedRestored=0;
        try(ZipFile zip=new ZipFile(jar.toFile())) {
            for(var e:classes.entrySet()) {
                byte[] old; try(InputStream in=zip.getInputStream(zip.getEntry(e.getKey()+".class"))) { old=in.readAllBytes(); }
                var oldFacts=OracleBridge.facts(old); var rawFacts=OracleBridge.facts(e.getValue());
                var restoredFacts=OracleBridge.facts(Files.readAllBytes(output.resolve(e.getKey()+".class")));
                List<Object> rawDiff=OracleBridge.differences(oldFacts,rawFacts), restoredDiff=OracleBridge.differences(oldFacts,restoredFacts);
                if(rawDiff.isEmpty())matchedRaw++; if(restoredDiff.isEmpty())matchedRestored++;
                originals.add(RestoreCapturedFieldNames.map("owner",e.getKey(),"originalSha256",RestoreCapturedFieldNames.sha(old),
                    "rawFactCount",rawFacts.size(),"restoredFactCount",restoredFacts.size(),"originalFactCount",oldFacts.size(),
                    "rawAllDifferenceCount",rawDiff.size(),"restoredAllDifferenceCount",restoredDiff.size(),"rawAllDifferences",rawDiff,"restoredAllDifferences",restoredDiff));
            }
        }
        Files.writeString(root.resolve("original-comparison-full-facts.json"),RestoreCapturedFieldNames.json(RestoreCapturedFieldNames.map("unchangedVerifierParser",true,"untruncated",true,"classes",originals))+"\n",StandardOpenOption.CREATE_NEW);
        runVerifier(root,"raw-vs-original-strict",jar,input,1);
        runVerifier(root,"restored-vs-original-strict",jar,output,1);
        runVerifier(root,"raw-vs-restored-strict",input,output,1);
        RestoreCapturedFieldNames.check(matchedRaw==0&&matchedRestored==1,"unexpected real trial parity counts");
        Files.writeString(root.resolve("result.json"),RestoreCapturedFieldNames.json(RestoreCapturedFieldNames.map("schema","captured-fields-v4-real-trial-v1","realTrials",1,"freshTargetCompilations",0,
            "selected",3,"rawMatches",matchedRaw,"rawMismatches",3-matchedRaw,"restoredMatches",matchedRestored,"restoredMismatches",3-matchedRestored,
            "helperStatus","MATCH","wholeSelectedClosureStatus","MISMATCH","allSelectedClassesCompared",true,"onlyAuthorizedFieldIdentityDifferences",true,
            "originalReadByTransformer",false,"targetClassesLoadedOrExecuted",false,"codeFramesGrafted",false,"runtimeTested",false,"fullClientParity",false))+"\n",StandardOpenOption.CREATE_NEW);
        System.out.println("ONE real trial complete: raw 0/3 MATCH; restored 1/3 MATCH, 2 MISMATCH. Complete closure still fails parity.");
    }
}
