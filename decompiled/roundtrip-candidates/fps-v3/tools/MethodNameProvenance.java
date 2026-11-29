import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Independent read-only derivation. Only metadata/hashes escape this process.
 * This program is never used as the transformer or supplied to its process.
 */
public final class MethodNameProvenance {
    public static void main(String[] args)throws Exception {
        Path jar=Path.of(args[0]),candidate=Path.of(args[1]),specFile=Path.of(args[2]),out=Path.of(args[3]);
        var spec=RestoreSyntheticMethodNames.parse(Files.readAllBytes(specFile));List<Object> mappings=new ArrayList<>();
        try(ZipFile zip=new ZipFile(jar.toFile())) {
            for(var rule:spec.rules().values()) {
                String owner=rule.from().owner(),entry=owner+".class";byte[] original;
                try(InputStream in=zip.getInputStream(Objects.requireNonNull(zip.getEntry(entry)))){original=in.readNBytes(RestoreSyntheticMethodNames.MAX_CLASS+1);}
                byte[] emitted=Files.readAllBytes(candidate.resolve(entry));
                ClassNode a=node(original),b=node(emitted);
                List<MethodNode> old=a.methods.stream().filter(m->m.name.equals(rule.to())&&m.desc.equals(rule.from().descriptor())).toList();
                List<MethodNode> generated=b.methods.stream().filter(m->m.name.equals(rule.from().name())&&m.desc.equals(rule.from().descriptor())).toList();
                RestoreSyntheticMethodNames.check(old.size()==1&&generated.size()==1,"exact unique method provenance");
                MethodNode x=old.get(0),y=generated.get(0);
                RestoreSyntheticMethodNames.check(x.access==rule.access()&&y.access==rule.access()&&(x.access&Opcodes.ACC_SYNTHETIC)!=0,"incompatible provenance flags");
                RestoreSyntheticMethodNames.check(RestoreSyntheticMethodNames.sha(emitted).equals(spec.pins().get(owner)),"candidate pin drift");
                mappings.add(RestoreSyntheticMethodNames.map("owner",owner,"descriptor",x.desc,"originalMethodName",x.name,"generatedMethodName",y.name,
                    "originalAccess",x.access,"candidateAccess",y.access,"bothSynthetic",true,"originalClassSha256",RestoreSyntheticMethodNames.sha(original),
                    "candidateClassSha256",RestoreSyntheticMethodNames.sha(emitted),"sameDescriptor",true,
                    "originalSyntheticMethodsWithDescriptor",a.methods.stream().filter(m->m.desc.equals(x.desc)&&(m.access&Opcodes.ACC_SYNTHETIC)!=0).count(),
                    "candidateSyntheticMethodsWithDescriptor",b.methods.stream().filter(m->m.desc.equals(y.desc)&&(m.access&Opcodes.ACC_SYNTHETIC)!=0).count()));
            }
        }
        Files.writeString(out,RestoreSyntheticMethodNames.json(RestoreSyntheticMethodNames.map("schema","read-only-method-name-provenance-v1",
            "originalJarSha256",RestoreSyntheticMethodNames.sha(Files.readAllBytes(jar)),"mappingSha256",RestoreSyntheticMethodNames.sha(Files.readAllBytes(specFile)),
            "classParsing","SKIP_CODE | SKIP_DEBUG | SKIP_FRAMES","originalCodeOrFramesExported",false,"mappings",mappings))+"\n",StandardOpenOption.CREATE_NEW);
        System.out.println("Read-only method identity provenance: "+mappings.size()+" exact synthetic descriptors/access pairs; no code/frames exported.");
    }
    static ClassNode node(byte[] bytes){ClassNode n=new ClassNode(Opcodes.ASM9);new ClassReader(bytes).accept(n,ClassReader.SKIP_CODE|ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES);return n;}
}
