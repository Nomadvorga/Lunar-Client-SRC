import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Read-only typed-callsite evidence; field handles are never treated as method declarations. */
public final class DispatcherMapV5 {
    static void need(boolean ok,String why){if(!ok)throw new IllegalArgumentException(why);}
    static List<Handle> methodHandles(MethodNode m,String owner){List<Handle> out=new ArrayList<>();for(Handle h:EventEvidence.handles(m,owner))if(h.getTag()>=Opcodes.H_INVOKEVIRTUAL&&h.getTag()<=Opcodes.H_INVOKEINTERFACE)out.add(h);return out;}
    public static void main(String[] args)throws Exception{
        need(args.length==4,"usage: ORIGINAL CANDIDATE NEW.tsv NEW-basis.json");Path jar=Path.of(args[0]),dir=Path.of(args[1]),tsv=Path.of(args[2]),basis=Path.of(args[3]);need(!Files.exists(tsv)&&!Files.exists(basis),"existing mapping evidence");
        StringBuilder text=new StringBuilder("synthetic-method-names-v1\n");List<Object> reasons=new ArrayList<>(),coverage=new ArrayList<>();Map<String,String> rules=new LinkedHashMap<>();
        try(ZipFile z=new ZipFile(jar.toFile())){for(Path p:EventEvidence.classes(dir)){
            byte[] b=Files.readAllBytes(p);ClassNode candidate=EventEvidence.node(b),original=EventEvidence.node(EventEvidence.original(z,candidate.name+".class"));
            text.append("class\t").append(candidate.name).append('\t').append(EventEvidence.sha(b)).append('\n');Map<String,MethodNode> cm=EventEvidence.methods(candidate),om=EventEvidence.methods(original);
            Deque<String[]> queue=new ArrayDeque<>();Set<String> seen=new HashSet<>(),mapped=new HashSet<>();for(String key:cm.keySet())if(om.containsKey(key))queue.add(new String[]{key,key});
            while(!queue.isEmpty()){
                String[] pair=queue.remove();if(!seen.add(pair[0]+"=>"+pair[1]))continue;
                List<Handle> ch=methodHandles(cm.get(pair[0]),candidate.name),oh=methodHandles(om.get(pair[1]),original.name);need(ch.size()==oh.size(),"typed method-handle count differs");
                for(int i=0;i<ch.size();i++){
                    Handle c=ch.get(i),o=oh.get(i);need(c.getTag()==o.getTag()&&c.isInterface()==o.isInterface()&&c.getDesc().equals(o.getDesc()),"typed method-handle shape differs");MethodNode cd=cm.get(c.getName()+c.getDesc()),od=om.get(o.getName()+o.getDesc());
                    need(cd!=null&&od!=null&&(cd.access&Opcodes.ACC_SYNTHETIC)!=0&&(od.access&Opcodes.ACC_SYNTHETIC)!=0&&cd.access==od.access,"handle not to corresponding existing synthetic declarations");
                    if(!c.getName().equals(o.getName())){
                        String key=candidate.name+"\t"+c.getName()+"\t"+c.getDesc();String prior=rules.putIfAbsent(key,o.getName());need(prior==null||prior.equals(o.getName()),"conflicting one-to-many mapping");mapped.add(c.getName()+c.getDesc());
                        if(prior==null){text.append("method\t").append(candidate.name).append('\t').append(c.getName()).append('\t').append(o.getName()).append('\t').append(c.getDesc()).append('\t').append(String.format("%04x",cd.access)).append('\n');reasons.add(EventEvidence.obj("owner",candidate.name,"candidateMethod",c.getName(),"originalMethod",o.getName(),"descriptor",c.getDesc(),"access",cd.access,"enclosingCandidate",pair[0],"enclosingOriginal",pair[1],"typedMethodHandleOrdinal",i));}
                    }
                    queue.add(new String[]{c.getName()+c.getDesc(),o.getName()+o.getDesc()});
                }
            }
            for(MethodNode m:candidate.methods)if(m.name.startsWith("lambda$"))need(mapped.contains(EventEvidence.key(m)),"unmapped emitted lambda: "+m.name);
            coverage.add(EventEvidence.obj("entry",candidate.name+".class","candidateSha256",EventEvidence.sha(b),"physicalMethods",candidate.methods.size(),"mappedLambdaMethods",mapped.size(),"fieldBootstrapHandlesExcludedFromMethodMapping",true));
        }}
        need(!rules.isEmpty(),"no nonidentity mappings");
        Files.writeString(tsv,text,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        EventEvidence.write(basis,EventEvidence.obj("basis","Existing matching original/candidate methods; corresponding ordered typed lambda method handles; recursively checked existing synthetic declarations. ObjectMethods field handles are not method handles.","mappingCount",rules.size(),"rules",reasons,"completeClassCoverage",coverage,"targetClassesLoadedOrExecuted",false,"transformerReadsOriginal",false));
        System.out.println("Proved "+rules.size()+" synthetic method-name mappings across every emitted class.");
    }
}
