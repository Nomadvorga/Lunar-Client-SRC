package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;

/** Local generation selection/retention/serialization; files stay in Memory. */
public final class MetadataGenerationTest {
    private static int checks;
    private static void eq(Object actual,Object expected){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(actual+" != "+expected);}
    private static void yes(boolean value){eq(value,true);}
    private static String old(String name,String field,String type){return "/**\n * Old.\n *\n * @since 1.2.3\n */\npublic final class "+name+" {\n    /**\n     * Legacy.\n     *\n     * @since 2.3.4\n     */\n    public static final "+type+" "+field+" = "+type.substring(0,type.indexOf('<'))+".<Boolean>builder()\n        .build();\n}";}
    public static void main(String[] args) throws Exception {
        MetadataManagerTest.Memory io=new MetadataManagerTest.Memory();MetadataGeneration generation=new MetadataGeneration(io);List<Setting<?>> selected=new ArrayList<>();BooleanSetting enabled=new BooleanSetting("enabled",true);BooleanSetting option=new BooleanSetting("showIncompatible",true);
        option.translations(key->"§aA \"quote\"\nline");selected.add(enabled);selected.add(option);generation.register("PACK_ORGANIZER","features.PACK_ORGANIZER.details",selected);
        Path existing=Path.of("./apollo/api/src/main/java/com/lunarclient/apollo/mods/impl");String active=old("ModPackOrganizer","OLD_OPTION","SimpleOption<Boolean>");
        io.files.put(existing.resolve("ModPackOrganizer.java").toString(),active);io.files.put(existing.resolve("ModLegacy.java").toString(),old("ModLegacy","GONE","NumberOption<Integer>"));io.present.add(existing.toString());
        generation.export(Path.of("api"));String source=io.files.get(Path.of("api/com/lunarclient/apollo/mods/impl/ModPackOrganizer.java").toString());
        yes(source.contains("@since 1.2.3"));yes(source.contains("@Deprecated"));yes(source.contains("OLD_OPTION"));yes(source.contains(".comment(\"A \\\"quote\\\"line\")"));eq(source.indexOf("public static final SimpleOption<Boolean> ENABLED")<source.indexOf("SHOW_INCOMPATIBLE"),true);yes(source.contains("@since %release_version%"));
        String legacy=io.files.get(Path.of("api/com/lunarclient/apollo/mods/impl/ModLegacy.java").toString());yes(legacy.contains("@Deprecated\npublic final class ModLegacy"));yes(legacy.contains("NumberOption"));yes(legacy.contains("GONE"));
        String container=io.files.get(Path.of("api/com/lunarclient/apollo/mods/Mods.java").toString());yes(container.contains("ModPackOrganizer.class,"));yes(container.contains("ModLegacy.class"));yes(container.indexOf("import com.lunarclient.apollo.mods.impl.ModLegacy")<container.indexOf("import com.lunarclient.apollo.mods.impl.ModPackOrganizer"));
        for(var sink:io.sinks.values())yes(sink.closed);
        eq(MetadataGeneration.sinceClass(active,"ModPackOrganizer"),"1.2.3");eq(MetadataGeneration.sinceClass(active.replace("1.2.3","10.2.3"),"ModPackOrganizer"),"%release_version%");eq(MetadataGeneration.sinceField(active,"OLD_OPTION"),"2.3.4");
        eq(generation.options("PACK_ORGANIZER"),selected);selected.remove(option);eq(generation.options("PACK_ORGANIZER").size(),1);
        generation.register("EMPTY","empty",List.of());generation.export(Path.of("second"));eq(io.files.containsKey(Path.of("second/com/lunarclient/apollo/mods/impl/ModEmpty.java").toString()),false);yes(io.files.get(Path.of("second/com/lunarclient/apollo/mods/Mods.java").toString()).contains("ModEmpty.class"));
        Map<String,FeatureMetadata.Entry> entries=new LinkedHashMap<>();entries.put("Z_LAST",new FeatureMetadata.Entry(null,null,null,"z"));entries.put("A_FIRST",new FeatureMetadata.Entry(null,null,null,"a"));
        generation.register("Z_LAST","z",List.of(enabled));generation.register("A_FIRST","a",List.of(option));generation.docs(Path.of("docs"),entries);
        String index=io.files.get(Path.of("docs/docs/developers/mods/_meta.json").toString());eq(index,"{\n    \"afirst\": \"AFirst\",\n    \"zlast\": \"ZLast\"\n}");
        String page=io.files.get(Path.of("docs/docs/developers/mods/afirst.mdx").toString());yes(page.contains("Config Key: `show-incompatible`"));yes(page.contains("Type: `Boolean`"));yes(page.contains("§aA \"quote\"\nline"));
        StringWriter json=new StringWriter();Map<String,Object> tree=new LinkedHashMap<>();tree.put("a",Arrays.asList("<>&='\"\\\n",null));tree.put("omitted",null);MetadataJson.write(tree,json,false);eq(json.toString(),"{\"a\":[\"\\u003c\\u003e\\u0026\\u003d\\u0027\\\"\\\\\\n\",null]}");
        for(String id:List.of("PACK_ORGANIZER","some-name","A_B_C","alreadyCamel"))yes(!MetadataGeneration.className(id).isEmpty());
        System.out.println("MetadataGenerationTest: "+checks+" checks");
    }
}
