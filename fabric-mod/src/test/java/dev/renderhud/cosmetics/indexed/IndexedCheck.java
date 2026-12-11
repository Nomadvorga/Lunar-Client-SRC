package dev.renderhud.cosmetics.indexed;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import static dev.renderhud.cosmetics.indexed.IndexedDefinitions.*;
import static dev.renderhud.cosmetics.indexed.IndexedPose.*;
import static dev.renderhud.cosmetics.indexed.IndexedTransform.*;

/** Standalone corpus checks. Reads frozen resources; initializes no client or graphics code. */
public final class IndexedCheck {
    static int assertions;
    static void check(boolean value,String message) { assertions++; if (!value) throw new AssertionError(message); }
    static void bits(float a,float b,String message) { check(Float.floatToRawIntBits(a)==Float.floatToRawIntBits(b),message+": "+a+" != "+b); }
    static String hash(Path path) throws Exception {
        var digest=MessageDigest.getInstance("SHA-256");
        try(var input=Files.newInputStream(path)) { byte[] buffer=new byte[65536]; int n; while((n=input.read(buffer))>=0) digest.update(buffer,0,n); }
        return java.util.HexFormat.of().formatHex(digest.digest());
    }
    static JsonObject json(Path path) throws Exception { try(var reader=Files.newBufferedReader(path)) { return JsonParser.parseReader(reader).getAsJsonObject(); } }
    static Path assets(Path root) { return root.resolve("fabric-mod/src/main/resources/assets/renderhud/cosmetics"); }
    static Index index(Path root) throws Exception {
        Path base=assets(root).resolve("original/assets/lunar/cosmetics/indexes");
        return readRetained(json(base.resolve("hats.json")),json(base.resolve("bodywear.json")));
    }
    static Bounds bounds(Path mesh) throws Exception {
        double[] min={Double.POSITIVE_INFINITY,Double.POSITIVE_INFINITY,Double.POSITIVE_INFINITY};
        double[] max={Double.NEGATIVE_INFINITY,Double.NEGATIVE_INFINITY,Double.NEGATIVE_INFINITY};
        try(var lines=Files.lines(mesh)) {
            for(var line:(Iterable<String>)lines::iterator) if(line.startsWith("v ")) {
                var fields=line.trim().split("\\s+");
                for(int i=0;i<3;i++) { // Original OBJ parser stores floats before creating its double AABB.
                    double value=Float.parseFloat(fields[i+1]); min[i]=Math.min(min[i],value); max[i]=Math.max(max[i],value);
                }
            }
        }
        return new Bounds(min[0],min[1],min[2],max[0],max[1],max[2]);
    }
    public static void main(String[] args) throws Exception {
        Path root=Path.of(args[0]),assets=assets(root); Index index=index(root);
        var catalog=json(assets.resolve("catalog.json"));
        var resources=new LinkedHashMap<String,Path>(); var resourceHashes=new LinkedHashMap<String,String>();
        for(var item:catalog.getAsJsonArray("assets")) {
            var asset=item.getAsJsonObject(); String path=asset.get("resourcePath").getAsString();
            resources.put(asset.get("id").getAsString(),root.resolve("fabric-mod/src/main/resources").resolve(path));
            resourceHashes.put(asset.get("id").getAsString(),asset.get("sha256").getAsString());
        }
        var counts=new LinkedHashMap<String,Integer>(); var rows=new ArrayList<Map<String,Object>>();
        var meshes=new LinkedHashMap<String,Bounds>(); var keys=new java.util.HashSet<String>(); int hats=0,bodywear=0,aliases=0;
        for(var item:catalog.getAsJsonArray("cosmetics")) {
            var entry=item.getAsJsonObject(); if(entry.get("geckolibCosmetic").getAsBoolean()) continue;
            String mesh=null;
            for(var asset:entry.getAsJsonObject("availability").getAsJsonArray("assets"))
                if(asset.getAsString().endsWith(".obj")) { check(mesh==null,"Single OBJ per indexed entry"); mesh=asset.getAsString(); }
            if(mesh==null) continue;
            String key=entry.get("indexType").getAsString(); var definition=index.find(key).orElseThrow();
            check(definition.evidence()==Evidence.SUPPLEMENTAL_SPARSE,"Explicit supplemental profile");
            boolean isHat=mesh.contains("/models/hats/"); if(isHat) hats++; else bodywear++;
            check(definition.family()==(isHat ? Family.HATS : Family.BODYWEAR),"Lookup matches resource family: "+key);
            boolean alias=!mesh.substring(mesh.lastIndexOf('/')+1).equals(key+".obj"); if(alias) aliases++;
            check(resources.containsKey(mesh),"Retained mesh exists"); check(Files.isRegularFile(resources.get(mesh)),"Readable OBJ");
            keys.add(definition.family()+":"+key);
            if(!meshes.containsKey(mesh)) {
                check(hash(resources.get(mesh)).equals(resourceHashes.get(mesh)),"Frozen OBJ SHA-256: "+mesh);
                meshes.put(mesh,bounds(resources.get(mesh)));
            }
            var bound=meshes.get(mesh);
            check(Double.isFinite(bound.minX()) && Double.isFinite(bound.maxY()),"Finite OBJ bounds");
            String category=entry.get("category").getAsString(); counts.merge(category,1,Integer::sum);
            boolean renderAsHat=List.of("hat","bandanna","mask","glasses").contains(category);
            var eligibility=new Eligibility(true,false,false,true,false,true,false);
            var context=new Context(8,renderAsHat,eligibility,false,true,false,0,null,true,false,false,false);
            var plan=plan(definition,bound,context);
            check(plan.eligible() && plan.attachment()==Attachment.NATIVE_PART,"Ordinary indexed attachment");
            check(plan.local().operations().getLast().equals(new Scale(-1,-1,1)),"Source basis flip is last");
            var row=new LinkedHashMap<String,Object>(); row.put("id",entry.get("id").getAsInt()); row.put("category",category);
            row.put("indexType",key); row.put("family",definition.family()); row.put("bodyPart",definition.bodyPart());
            row.put("evidence",definition.evidence()); row.put("showWithArmor",definition.showWithArmor());
            row.put("compat",definition.compatibilityPreset()); row.put("skinLayerFit",definition.skinLayerFit());
            row.put("heightOffsetRange",definition.heightOffsetRange()); row.put("unconsumedKeys",definition.unconsumedKeys());
            row.put("mesh",mesh); row.put("catalogMeshAlias",alias); row.put("bounds",bound); row.put("armorRegion",region(definition.bodyPart(),bound)); rows.add(row);
        }
        check(counts.equals(Map.of("hat",346,"bandanna",456,"belts",35,"mask",255,"glasses",32,"backpack",106,"neckwear",54,"bodywear",95)),"All eight category counts: "+counts);
        check(rows.size()==1379 && hats==1089 && bodywear==290,"Complete 1,379 indexed coverage");
        check(meshes.size()==270 && keys.size()==269,"270 meshes / 269 family keys");
        var panda=index.find("PANDA").orElseThrow(); check(panda.showWithArmor() && panda.bodyPart()==BodyPart.HEAD,"Sparse empty hat defaults");
        check(index.find("missing").isEmpty(),"No guessed missing key");
        var bandanna=index.find("bandanna").orElseThrow(); bits(bandanna.skinLayerFit().translateY(),.04f,"Bandanna skin translation");
        bits(bandanna.skinLayerFit().scale(),1.1f,"Bandanna skin scale");
        check(!bandanna.heightOffsetRange().contains(-1) && !bandanna.heightOffsetRange().contains(.5f) && bandanna.heightOffsetRange().contains(0),"Open UI range");
        var glasses=index.bodywear().get("catglasses"); check(glasses.bodyPart()==BodyPart.HEAD,"Bodywear HEAD override");
        check(glasses.heightOffsetRange()==null && glasses.unconsumedKeys().contains("heightOffsetRange"),"Bodywear ignores hat-only UI range");
        check(!index.find("tie").orElseThrow().showWithArmor(),"Explicit armor exclusion");
        var expanded=JsonParser.parseString("{\"name\":\"panda\",\"cosmeticType\":\"HATS\",\"bodyPart\":\"BODY\",\"animated\":false,\"transformations\":[]}").getAsJsonObject();
        var primary=OriginalIndexedDefinitions.decodeExpanded(expanded);
        check(!primary.showWithArmor() && primary.scale()==1 && primary.bodyPart()==BodyPart.HEAD,"Primary defaults differ from sparse defaults");
        try { OriginalIndexedDefinitions.decodeExpanded(new JsonObject()); throw new AssertionError("Sparse accepted as primary"); }
        catch(NullPointerException expected) { assertions++; }
        try { index.hats().clear(); throw new AssertionError("Mutable index"); } catch(UnsupportedOperationException expected) { assertions++; }
        String catalogHash=hash(assets.resolve("catalog.json")),manifestHash=hash(assets.resolve("SHA256SUMS"));
        check(catalogHash.equals("13dbc94f32ab20f7024e349ee653be515f0e50f13d55c5401206dca4d26787cd"),"Frozen catalog");
        check(manifestHash.equals("86256ce45e361f04d066f038802baaacefb698f4495c78a8352ee988d31f8159"),"Frozen manifest");
        for(var family:List.of("hats","bodywear")) {
            String id="lunar:cosmetics/indexes/"+family+".json";
            check(hash(resources.get(id)).equals(resourceHashes.get(id)),"Frozen retained index SHA-256: "+id);
        }
        var evidence=new LinkedHashMap<String,Object>(); evidence.put("scope","Supplemental sparse definitions; main-JAR per-entry expanded transformations remain unestablished");
        evidence.put("categories",counts); evidence.put("rows",rows.size()); evidence.put("meshes",meshes.size()); evidence.put("familyKeys",keys.size()); evidence.put("catalogMeshAliases",aliases);
        evidence.put("catalogSha256",catalogHash); evidence.put("manifestSha256",manifestHash); evidence.put("assertions",assertions); evidence.put("entries",rows);
        Path output=root.resolve("fabric-mod/build/indexed-check/coverage.json"); Files.createDirectories(output.getParent());
        Files.writeString(output,new GsonBuilder().serializeNulls().setPrettyPrinting().create().toJson(evidence)+"\n");
        System.out.println("Indexed corpus checks passed: "+assertions+" assertions; "+rows.size()+" entries; "+meshes.size()+" OBJ resources; "+counts);
    }
}
