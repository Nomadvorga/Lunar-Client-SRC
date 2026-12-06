package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.*;

/** C_03013/C_03015 and C_03016 generation, specialized to Pack's Boolean options.
 * Source construction, selection, previous-release retention and docs are local;
 * all reads/writes go through the same inert-capable primitives as the manager. */
public final class MetadataGeneration {
    public record Options(String languagePath,List<Setting<?>> options) { }
    private record Retired(List<String> fields,boolean simple,boolean number,boolean color) { }
    private static final String RELEASE="%release_version%",PACKAGE="com.lunarclient.apollo.mods.impl";
    private static final Path EXISTING=Path.of("./apollo/api/src/main/java/com/lunarclient/apollo/mods/impl/");
    private static final Pattern FIELDS=Pattern.compile("public static final\\s\\w+<?\\w+>\\s(\\w+)\\s");
    private static final String LICENSE="""
            /*
             * This file is part of Apollo, licensed under the MIT License.
             *
             * Copyright (c) 2026 Moonsworth
             *
             * Permission is hereby granted, free of charge, to any person obtaining a copy
             * of this software and associated documentation files (the "Software"), to deal
             * in the Software without restriction, including without limitation the rights
             * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
             * copies of the Software, and to permit persons to whom the Software is
             * furnished to do so, subject to the following conditions:
             *
             * The above copyright notice and this permission notice shall be included in all
             * copies or substantial portions of the Software.
             *
             * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
             * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
             * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
             * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
             * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
             * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
             * SOFTWARE.
             */
            """;
    private final MetadataManager.Primitives io;
    private final Map<String,Options> options=new LinkedHashMap<>();
    private final Set<String> retiredClasses=new LinkedHashSet<>();
    public MetadataGeneration(MetadataManager.Primitives primitives){io=primitives;}
    public void register(String id,String languagePath,List<Setting<?>> selected){options.put(id,new Options(languagePath,selected));}
    public List<Setting<?>> options(String id){return options.get(id).options();}
    public Map<String,Options> registered(){return options;}
    public void export(Path api){
        Map<String,String> sources=new LinkedHashMap<>();
        for(var entry:options.entrySet()){
            if(entry.getValue().options().isEmpty())continue;
            String description=io.translate(entry.getValue().languagePath(),"description");if("description".equals(description))description="A mod class";
            String id=entry.getKey(),name="Mod"+className(id),old=existing(name);
            List<String> fields=new ArrayList<>();
            for(Setting<?> setting:entry.getValue().options())fields.add(field(id,setting,old));
            Retired retired=retired(old,entry.getValue().options());fields.addAll(retired.fields());
            sources.put(PACKAGE+"."+name,type(name,PACKAGE,imports(retired,true),documentation(description,sinceClass(old,name),0),fields,false));
        }
        if(io.exists(EXISTING)){
            Set<String> active=new HashSet<>();for(String id:options.keySet())active.add("Mod"+className(id));
            List<String> files=io.list(EXISTING);
            if(files!=null)for(String file:files)if(file.startsWith("Mod")&&file.endsWith(".java")){
                String name=file.replace(".java","");if(active.contains(name))continue;
                String old=existing(name);if(old==null)continue;
                Retired retired=retired(old,List.of());
                sources.put(PACKAGE+"."+name,type(name,PACKAGE,imports(retired,false),documentation(null,sinceClass(old,name),0),retired.fields(),true));retiredClasses.add(name);
            }
        }
        List<String> imports=new ArrayList<>(),names=new ArrayList<>();
        for(String id:options.keySet()){String name="Mod"+className(id);imports.add(PACKAGE+"."+name);names.add(name);}
        for(String name:retiredClasses){imports.add(PACKAGE+"."+name);names.add(name);}Collections.sort(imports);
        imports.add("java.util.Arrays");imports.add("java.util.List");
        StringBuilder all=new StringBuilder(documentation("List of all current mod classes","1.0.0",1));
        all.append("    public static final List<Class<?>> ALL_MODS = Arrays.asList(\n");
        for(int i=0;i<names.size();i++)all.append("            ").append(names.get(i)).append(".class").append(i+1==names.size()?"":",").append('\n');
        all.append("        );");
        sources.put("com.lunarclient.apollo.mods.Mods",type("Mods","com.lunarclient.apollo.mods",imports,documentation("Mod container","1.0.0",0),List.of(all.toString()),false));
        for(var entry:sources.entrySet()){
            Path file=api.resolve(entry.getKey().replace('.', '/')+".java");
            try{io.directories(file.getParent());Writer writer=io.writer(file);writer.write(entry.getValue());writer.close();}
            catch(IOException failure){throw new RuntimeException(failure);}
        }
    }
    private String field(String owner,Setting<?> setting,String old){
        Object current=setting.get();String valueType=current.getClass().getSimpleName(),id=setting.id(),constant=constant(id);
        String descriptionKey=id+"Description",description=setting.translate(descriptionKey),since=sinceField(old,constant);
        if(!description.equals(descriptionKey))description=description.replaceAll("§[0-9a-fk-orA-FK-OR]|\\n","");else description=null;
        StringBuilder result=new StringBuilder(documentation(description,since,1));
        result.append("    public static final SimpleOption<").append(valueType).append("> ").append(constant).append(" = SimpleOption.<").append(valueType).append(">builder()\n");
        if(description!=null)result.append("        .comment(\"").append(description.replace("\"","\\\"")).append("\")\n");
        result.append("        .node(\"").append(owner.toLowerCase(Locale.ROOT).replace('_','-')).append("\", \"").append(kebab(id)).append("\").type(TypeToken.get(").append(valueType).append(".class))\n");
        result.append("        .defaultValue(").append(literal(setting.initial())).append(")\n        .notifyClient()\n        .build();");
        return result.toString();
    }
    private static List<String> imports(Retired retired,boolean simple){
        List<String> imports=new ArrayList<>();if(retired.number())imports.add("com.lunarclient.apollo.option.NumberOption");
        if(simple||retired.simple())imports.add("com.lunarclient.apollo.option.SimpleOption");imports.add("io.leangen.geantyref.TypeToken");if(retired.color())imports.add("java.awt.Color");return imports;
    }
    private static String type(String name,String pkg,List<String> imports,String doc,List<String> fields,boolean deprecated){
        StringBuilder result=new StringBuilder(LICENSE).append("package ").append(pkg).append(";\n\n");
        for(String imported:imports)result.append("import ").append(imported).append(";\n");result.append('\n').append(doc);if(deprecated)result.append("@Deprecated\n");result.append("public final class ").append(name).append(" {\n");
        if(!fields.isEmpty())result.append('\n');for(String field:fields)result.append(field).append("\n\n");
        return result.append("    private ").append(name).append("() {\n    }\n\n}\n").toString();
    }
    private static String documentation(String description,String since,int depth){
        String indent="    ".repeat(depth);StringBuilder result=new StringBuilder(indent).append("/**\n");boolean any=false;
        if(description!=null)for(String line:description.split("\n"))if(!line.isEmpty()){any=true;result.append(indent).append(" * ").append(line).append(line.endsWith(".")?"":".").append('\n');}
        if(!any)result.append(indent).append(" * No documentation available.\n");
        return result.append(indent).append(" *\n").append(indent).append(" * @since ").append(since).append('\n').append(indent).append(" */\n").toString();
    }
    private String existing(String name){
        Path path=EXISTING.resolve(name+".java");if(!io.exists(path))return null;
        try(Reader reader=io.reader(path)){StringWriter output=new StringWriter();reader.transferTo(output);return output.toString();}catch(IOException ignored){return null;}
    }
    static String sinceClass(String old,String name){
        if(old!=null){Matcher match=Pattern.compile("@since (\\d\\.\\d\\.\\d)\\n\\s*\\*/\\n(?:@Deprecated\\n)?public final class "+name+" \\{").matcher(old);if(match.find())return match.group(1);}return RELEASE;
    }
    static String sinceField(String old,String constant){
        if(old!=null){Matcher match=Pattern.compile("@since (\\d\\.\\d\\.\\d)\\n\\s*\\*/\\n\\s.*SimpleOption<.*> "+constant+" = SimpleOption\\.<.*>builder\\(\\)").matcher(old);if(match.find())return match.group(1);}return RELEASE;
    }
    private static Retired retired(String old,List<Setting<?>> active){
        if(old==null)return new Retired(List.of(),false,false,false);
        List<String> names=new ArrayList<>();Matcher fields=FIELDS.matcher(old);while(fields.find())names.add(fields.group(1));for(Setting<?> setting:active)names.remove(constant(setting.id()));
        List<String> retained=new ArrayList<>();boolean simple=false,number=false,color=false;
        for(String name:names){Matcher match=Pattern.compile("(/\\*\\*(?:(?!\\*\\*).)*?)(?= "+name+" )(.*?;)",Pattern.DOTALL).matcher(old);
            if(match.find()){
                String doc=match.group(1),declaration=match.group(2),field;
                if(doc.contains("@Deprecated"))field=doc+declaration;
                else {int end=doc.indexOf("*/")+2;field=doc.substring(0,end)+"\n    @Deprecated"+doc.substring(end)+declaration;}
                if(field.contains("SimpleOption<Color>"))color=true;else if(field.contains("NumberOption"))number=true;else simple=true;
                retained.add("    "+field);
            }
        }return new Retired(retained,simple,number,color);
    }
    public void docs(Path root,Map<String,FeatureMetadata.Entry> metadata) throws IOException {
        Path directory=root.resolve("docs").resolve("developers").resolve("mods");io.directories(directory);
        Path index=directory.resolve("_meta.json");io.createFile(index);Writer meta=io.writer(index);meta.write("{\n");
        List<Map.Entry<String,FeatureMetadata.Entry>> sorted=metadata.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList();int count=0;
        for(var entry:sorted){
            String id=entry.getKey(),language=entry.getValue().languageRoot(id)+".details",filename=camel(id,false).toLowerCase()+".mdx";
            Path file=directory.resolve(filename);io.createFile(file);count++;
            meta.write("    \""+filename.replace(".mdx","")+"\": \""+camel(id,true)+"\""+(count!=metadata.entrySet().size()?",":"")+"\n");
            Writer output=io.writer(file);String name=io.translate(language,"name");output.write("# "+name+"\n\n");String description=io.translate(language,"description");if(!"description".equals(description))output.write(description+"\n\n");
            output.write("## Integration\n\n### How to toggle the mod\n\n");
            output.write("```java\npublic void toggle%sExample(Player viewer, boolean value) {\n    Optional<ApolloPlayer> apolloPlayerOpt = Apollo.getPlayerManager().getPlayer(viewer.getUniqueId());\n    apolloPlayerOpt.ifPresent(apolloPlayer -> this.modSettingModule.getOptions().set(apolloPlayer, %s.ENABLED, value));\n}\n```\n\n".formatted(name.replaceAll("[ ./]",""),"Mod"+className(id)));
            output.write("## Available options\n\n");
            for(Setting<?> option:options(id)){
                Object current=option.get();String valueType=current.getClass().getSimpleName(),descriptionKey=option.id()+"Description",optionDescription=option.translate(descriptionKey);
                output.write("- __`"+constant(option.id())+"`__\n");if(!descriptionKey.equals(optionDescription))output.write("    - "+optionDescription+"\n");
                output.write("    - Config Key: `"+kebab(option.id())+"`\n    - Values\n        - Type: `"+valueType+"`\n        - Default: `"+literal(current)+"`\n\n");
            }output.close();
        }meta.write("}");meta.close();
    }
    public static String className(String value){return camel(value.replace('.','_'),true);}
    static String camel(String value,boolean upper){
        value=value.replace('-','_');StringBuilder result=new StringBuilder();boolean lower=!upper;
        for(char c:value.toCharArray())if(c=='_')lower=false;else if(lower)result.append(Character.toLowerCase(c));else {result.append(Character.toUpperCase(c));lower=true;}return result.toString();
    }
    public static String constant(String value){
        value=value.replace('-','_');StringBuilder result=new StringBuilder(String.valueOf(Character.toUpperCase(value.charAt(0))));boolean separator=false;
        for(int i=1;i<value.length();i++){char c=value.charAt(i);if(c=='_'){separator=true;result.append(c);}else if(Character.isLowerCase(c)){separator=false;result.append(Character.toUpperCase(c));}else {if(!separator)result.append('_');separator=true;result.append(c);}}return result.toString();
    }
    static String kebab(String value){StringBuilder result=new StringBuilder();for(char c:value.toCharArray()){if(c>='A'&&c<='Z'){if(!result.isEmpty())result.append('-');result.append(Character.toLowerCase(c));}else result.append(c);}return result.toString();}
    static String literal(Object value){return value.toString()+(value instanceof Float?"F":value instanceof Double?"D":value instanceof Long?"L":"");}
}
