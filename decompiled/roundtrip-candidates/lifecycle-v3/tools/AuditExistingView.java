import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.ClassReader;

/** Audit the already-used compiler view and generated classes without rewriting them. */
public final class AuditExistingView {
    public static void main(String[] args)throws Exception {
        if(args.length!=7)throw new IllegalArgumentException("original.jar existing-view.jar raw2 restored2 raw3 restored3 fresh-evidence");
        Path evidence=Path.of(args[6]);LifecycleAlias.require(!Files.exists(evidence),"evidence exists");Files.createDirectories(evidence);
        long count=0;Set<String> expectedEntries=new TreeSet<>();
        try(JarFile original=new JarFile(args[0]);JarFile view=new JarFile(args[1])){
            for(JarEntry entry:original.stream().filter(e->!e.isDirectory()&&e.getName().endsWith(".class")).sorted(Comparator.comparing(JarEntry::getName)).toList()){
                byte[] before;try(InputStream in=original.getInputStream(entry)){before=in.readAllBytes();}
                String owner=new ClassReader(before).getClassName();String prefix=entry.getName().substring(0,entry.getName().length()-owner.length()-6);
                String mapped=prefix+(owner.equals(LifecycleAlias.ORIGINAL)?LifecycleAlias.ALIAS:owner)+".class";expectedEntries.add(mapped);
                JarEntry existing=view.getJarEntry(mapped);LifecycleAlias.require(existing!=null,"view entry absent: "+mapped);
                byte[] actual;try(InputStream in=view.getInputStream(existing)){actual=in.readAllBytes();}
                LifecycleAlias.require(Arrays.equals(LifecycleAlias.transform(before,new LifecycleAlias.Binding(false)),actual),"used view differs from exact forward binding");
                LifecycleAlias.require(Arrays.equals(LifecycleAlias.normalized(before),LifecycleAlias.transform(actual,new LifecycleAlias.Binding(true))),"original/view inverse differs from no-op serialization: "+entry.getName());
                count++;
            }
            Set<String> actualEntries=new TreeSet<>();view.stream().filter(e->!e.isDirectory()).forEach(e->actualEntries.add(e.getName()));
            LifecycleAlias.require(expectedEntries.equals(actualEntries),"view entry set differs");
        }
        LifecycleAlias.auditRestored(Path.of(args[2]),Path.of(args[3]),Files.createDirectory(evidence.resolve("trial-02")));
        LifecycleAlias.auditRestored(Path.of(args[4]),Path.of(args[5]),Files.createDirectory(evidence.resolve("trial-03")));
        LifecycleAlias.write(evidence.resolve("summary.json"),LifecycleAlias.map("role","Read-only stronger audit of already-used view and previously verified generated classfiles","viewClassEntries",count,
            "originalJarSha256",LifecycleAlias.sha(Path.of(args[0])),"usedViewJarSha256",LifecycleAlias.sha(Path.of(args[1])),"inverseEqualsNoOpSerialization",true,
            "allPreviouslyEmittedGeneratedClassesCovered",true,"sourceTrialsRepeated",0,"classfilesRewritten",0,"targetClassesLoadedOrExecuted",false));
        System.out.println("existing view audit classes="+count+"; existing generated classes audited=4; source trials repeated=0");
    }
}
