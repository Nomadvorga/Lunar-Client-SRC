import java.nio.file.*;
import java.util.*;
import javax.tools.*;
import com.sun.source.tree.*;
import com.sun.source.util.*;

/** Parse declarations only. Does not analyze, generate, define, or execute targets. */
public final class SourceInventory {
    static void declarations(ClassTree type, String parent, Map<String,String> result) {
        String owner = parent + "/" + type.getSimpleName();
        result.put(owner + "/type", type.getKind()+" "+type.getModifiers()+" "+type.getTypeParameters()+" extends "+type.getExtendsClause()+" implements "+type.getImplementsClause());
        int initializers = 0;
        for (Tree member : type.getMembers()) {
            if (member instanceof ClassTree nested) declarations(nested, owner, result);
            else if (member instanceof VariableTree field) result.put(owner+"/field/"+field.getName(), field.getModifiers()+" "+field.getType());
            else if (member instanceof MethodTree method) {
                String signature = method.getName()+"("+String.join(",",method.getParameters().stream().map(p->p.getType().toString()).toList())+")";
                String value = method.getModifiers()+" "+method.getTypeParameters()+" "+method.getReturnType()+" throws "+method.getThrows();
                if (result.put(owner+"/method/"+signature,value) != null) throw new IllegalArgumentException("duplicate method");
            } else if (member instanceof BlockTree block) result.put(owner+"/initializer/"+(initializers++),Boolean.toString(block.isStatic()));
        }
    }
    static Map<String,String> parse(Path path) throws Exception {
        JavaCompiler compiler=ToolProvider.getSystemJavaCompiler();
        try (StandardJavaFileManager files=compiler.getStandardFileManager(null,Locale.ROOT,null)) {
            DiagnosticCollector<JavaFileObject> diagnostics=new DiagnosticCollector<>();
            JavacTask task=(JavacTask)compiler.getTask(null,files,diagnostics,List.of("-proc:none","-implicit:none","--release","17"),null,files.getJavaFileObjects(path.toFile()));
            Map<String,String> result=new TreeMap<>();
            for (CompilationUnitTree unit : task.parse()) for (Tree declaration : unit.getTypeDecls()) if (declaration instanceof ClassTree type) declarations(type,unit.getPackageName().toString(),result);
            if(diagnostics.getDiagnostics().stream().anyMatch(d->d.getKind()==Diagnostic.Kind.ERROR))throw new IllegalArgumentException(diagnostics.getDiagnostics().toString());
            return result;
        }
    }
    public static void main(String[] args) throws Exception {
        if(args.length!=3)throw new IllegalArgumentException("baseline-source repaired-source fresh-report");
        Map<String,String> a=parse(Path.of(args[0])),b=parse(Path.of(args[1]));
        Files.writeString(Path.of(args[2]),FullStrictFacts.json(FullStrictFacts.map("operation","parse only; no analyze or generate", "baseline",args[0],"repaired",args[1],"declarationsIdentical",a.equals(b),"baselineDeclarationCount",a.size(),"repairedDeclarationCount",b.size(),"baselineDeclarations",a,"repairedDeclarations",b)),StandardOpenOption.CREATE_NEW);
        if(!a.equals(b))throw new IllegalArgumentException("declaration inventory changed");
        System.out.println("identical source declarations="+a.size());
    }
}
