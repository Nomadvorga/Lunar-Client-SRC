import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Read-only, complete ASM-tree diagnostic supplement. Never an equivalence certificate. */
public final class LifecycleDiagnosticFacts {
    static final Set<String> DEBUG=Set.of("sourceFile","sourceDebug","localVariables");
    public static void main(String[] args)throws Exception {
        if(args.length!=3)throw new IllegalArgumentException("original.jar generated-directory output.json");
        Path original=Path.of(args[0]),generated=Path.of(args[1]),output=Path.of(args[2]);
        if(Files.exists(output))throw new IllegalArgumentException("output exists");
        List<Object> results=new ArrayList<>();
        try(JarFile jar=new JarFile(original.toFile());var paths=Files.walk(generated)){
            for(Path file:paths.filter(p->Files.isRegularFile(p)&&p.toString().endsWith(".class")).sorted().toList()){
                String entry=generated.relativize(file).toString().replace('\\','/');JarEntry old=jar.getJarEntry(entry);
                if(old==null)throw new IllegalArgumentException("missing original: "+entry);
                byte[] a;try(InputStream stream=jar.getInputStream(old)){a=stream.readAllBytes();}byte[] b=Files.readAllBytes(file);
                SortedMap<String,String> x=facts(a),y=facts(b);TreeSet<String> keys=new TreeSet<>(x.keySet());keys.addAll(y.keySet());
                List<Object> differences=new ArrayList<>();int equal=0;
                for(String key:keys){if(Objects.equals(x.get(key),y.get(key))){equal++;continue;}
                    differences.add(CompilationNamespaceView.map("fact",key,"original",x.get(key),"recompiled",y.get(key)));}
                results.add(CompilationNamespaceView.map("entry",entry,"originalSha256",CompilationNamespaceView.sha(a),"recompiledSha256",CompilationNamespaceView.sha(b),"originalFactCount",x.size(),"recompiledFactCount",y.size(),"equalFactCount",equal,"allDifferenceCount",differences.size(),"allDifferences",differences));
            }
        }
        CompilationNamespaceView.write(output,CompilationNamespaceView.map("role","Read-only diagnostic supplement; unchanged RecoveredClassVerifier UNRESOLVED remains authoritative.","selected",results.size(),"allDifferencesUnclipped",true,"targetClassesLoadedOrExecuted",false,"methodNamesAlignedOrRenamed",false,"normalization","Resolve CP references through ASM. Label targets are semantic instruction indices. Ignore SourceFile/SourceDebugExtension, line numbers and local-variable debug tables only. Keep all code, frame forms, flags, signatures and annotation facts.","results",results));
        System.out.println("diagnostic classes="+results.size());
    }
    static SortedMap<String,String> facts(byte[] bytes)throws Exception {
        ClassNode node=new ClassNode();new ClassReader(bytes).accept(node,0);SortedMap<String,String> result=new TreeMap<>();
        for(Field field:ClassNode.class.getFields()){
            String name=field.getName();if(Modifier.isStatic(field.getModifiers())||DEBUG.contains(name)||Set.of("fields","methods").contains(name))continue;
            result.put("class/"+name,CompilationNamespaceView.json(value(field.get(node),new IdentityHashMap<>())));
        }
        for(FieldNode field:node.fields)result.put("field/"+field.name+field.desc,CompilationNamespaceView.json(object(field,new IdentityHashMap<>(),Set.of())));
        for(MethodNode method:node.methods){
            IdentityHashMap<LabelNode,Integer> labels=new IdentityHashMap<>();int index=0;
            for(AbstractInsnNode instruction:method.instructions){if(instruction instanceof LabelNode label)labels.put(label,index);else if(instruction.getOpcode()>=0)index++;}
            String key="method/"+method.name+method.desc;
            for(Field field:MethodNode.class.getFields()){
                String name=field.getName();if(Modifier.isStatic(field.getModifiers())||DEBUG.contains(name)||name.equals("instructions"))continue;
                result.put(key+"/"+name,CompilationNamespaceView.json(value(field.get(method),labels)));
            }
            List<Object> instructions=new ArrayList<>(),frames=new ArrayList<>();index=0;
            for(AbstractInsnNode instruction:method.instructions){
                if(instruction instanceof LabelNode||instruction instanceof LineNumberNode)continue;
                Map<String,Object> data=object(instruction,labels,Set.of());
                if(instruction instanceof FrameNode){data.put("atInstruction",index);frames.add(data);}
                else{data.put("opcode",instruction.getOpcode());instructions.add(data);index++;}
            }
            result.put(key+"/instructions",CompilationNamespaceView.json(instructions));result.put(key+"/frames",CompilationNamespaceView.json(frames));
        }
        return result;
    }
    static Map<String,Object> object(Object source,IdentityHashMap<LabelNode,Integer> labels,Set<String> excluded)throws Exception {
        Map<String,Object> result=new TreeMap<>();result.put("nodeType",source.getClass().getSimpleName());
        for(Field field:source.getClass().getFields()){
            if(Modifier.isStatic(field.getModifiers())||excluded.contains(field.getName())||DEBUG.contains(field.getName()))continue;
            result.put(field.getName(),value(field.get(source),labels));
        }
        return result;
    }
    static Object value(Object source,IdentityHashMap<LabelNode,Integer> labels)throws Exception {
        if(source==null||source instanceof String||source instanceof Boolean||source instanceof Number)return source;
        if(source instanceof LabelNode label){if(!labels.containsKey(label))throw new IllegalArgumentException("unmapped label");return CompilationNamespaceView.map("targetInstruction",labels.get(label));}
        if(source instanceof org.objectweb.asm.Type type)return CompilationNamespaceView.map("typeDescriptor",type.getDescriptor());
        if(source instanceof Handle h)return CompilationNamespaceView.map("tag",h.getTag(),"owner",h.getOwner(),"name",h.getName(),"descriptor",h.getDesc(),"isInterface",h.isInterface());
        if(source instanceof ConstantDynamic c){List<Object> args=new ArrayList<>();for(int i=0;i<c.getBootstrapMethodArgumentCount();i++)args.add(value(c.getBootstrapMethodArgument(i),labels));return CompilationNamespaceView.map("name",c.getName(),"descriptor",c.getDescriptor(),"bootstrap",value(c.getBootstrapMethod(),labels),"arguments",args);}
        if(source instanceof Collection<?> collection){List<Object> list=new ArrayList<>();for(Object item:collection)list.add(value(item,labels));return list;}
        if(source.getClass().isArray()){List<Object> list=new ArrayList<>();for(int i=0;i<Array.getLength(source);i++)list.add(value(Array.get(source,i),labels));return list;}
        if(source instanceof Attribute attribute)throw new IllegalArgumentException("Unenumerated ASM custom attribute: "+attribute.type);
        if(source.getClass().getPackageName().equals("org.objectweb.asm.tree"))return object(source,labels,Set.of());
        throw new IllegalArgumentException("Unenumerated ASM value: "+source.getClass().getName());
    }
}
