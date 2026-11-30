import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.ClassNode;

/** Inert, exact-donor selector only. No target loading, writing or class transformation. */
public final class EventDonorClosure {
  static void check(boolean ok,String why){if(!ok)throw new IllegalArgumentException(why);}
  static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
  static Set<String> refs(byte[] b,boolean code){
    Set<String> r=new TreeSet<>();
    Remapper collector=new Remapper(){@Override public String map(String t){r.add(t);return t;}};
    new ClassReader(b).accept(new ClassRemapper(new ClassNode(Opcodes.ASM9),collector),code?0:ClassReader.SKIP_CODE|ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES);
    return r;
  }
  public static void main(String[] args)throws Exception{
    check(args.length==3||args.length==4,"usage: ORIGINAL-JAR TARGET-ENTRIES NEW-OUTPUT-DIRECTORY [SOURCE-DEPENDENCY-ENTRIES]");
    Path jar=Path.of(args[0]),list=Path.of(args[1]),out=Path.of(args[2]);check(!Files.exists(out),"stale output");
    Set<String> targets=new TreeSet<>();for(String s:Files.readAllLines(list,StandardCharsets.UTF_8)){check(s.endsWith(".class")&&!s.contains("..")&&!s.startsWith("/"),"target path");check(targets.add(s),"duplicate target");}check(!targets.isEmpty(),"empty targets");
    Map<String,byte[]> classes=new TreeMap<>();Set<String> physical=new HashSet<>(),folded=new HashSet<>();
    try(ZipFile z=new ZipFile(jar.toFile())){var it=z.entries();while(it.hasMoreElements()){
      ZipEntry e=it.nextElement();String n=e.getName();check(physical.add(n),"duplicate ZIP entry: "+n);
      check(!n.contains("\\")&&!n.startsWith("/")&&!Arrays.asList(n.split("/")).contains(".."),"unsafe ZIP path");
      if(!n.endsWith(".class"))continue;check(!n.startsWith("META-INF/versions/"),"multi-release donor requires explicit policy");check(folded.add(n.toLowerCase(Locale.ROOT)),"folded donor collision");
      byte[] b;try(InputStream in=z.getInputStream(e)){b=in.readNBytes(64*1024*1024+1);}check(b.length<=64*1024*1024,"class bound");check(n.equals(new ClassReader(b).getClassName()+".class"),"entry/owner mismatch");classes.put(n,b);
    }}
    check(classes.keySet().containsAll(targets),"missing original target");
    Set<String> donor=new TreeSet<>(),external=new TreeSet<>();Deque<String> q=new ArrayDeque<>(targets);Set<String> scanned=new HashSet<>();
    if(args.length==4)for(String dep:Files.readAllLines(Path.of(args[3]),StandardCharsets.UTF_8)){check(classes.containsKey(dep),"source dependency absent in original: "+dep);if(!targets.contains(dep)&&donor.add(dep))q.add(dep);}
    while(!q.isEmpty()){
      String e=q.remove();if(!scanned.add(e))continue;
      for(String r:refs(classes.get(e),targets.contains(e))){String dep=r+".class";if(classes.containsKey(dep)){if(!targets.contains(dep)&&donor.add(dep))q.add(dep);}else external.add(r);}
    }
    check(Collections.disjoint(donor,targets),"selected implementation used as donor");
    Files.createDirectory(out);
    Files.write(out.resolve("donor-entries.txt"),donor,StandardCharsets.UTF_8);Files.write(out.resolve("external-types.txt"),external,StandardCharsets.UTF_8);
    List<String> hashes=new ArrayList<>();hashes.add("role\tentry\tsha256\tbytes");
    for(String e:targets)hashes.add("target-original-inspection-only\t"+e+"\t"+sha(classes.get(e))+"\t"+classes.get(e).length);
    try(ZipOutputStream zip=new ZipOutputStream(Files.newOutputStream(out.resolve("unchanged-donors.zip"),StandardOpenOption.CREATE_NEW))){
      for(String e:donor){byte[] b=classes.get(e);hashes.add("unchanged-declaration-donor\t"+e+"\t"+sha(b)+"\t"+b.length);ZipEntry ze=new ZipEntry(e);ze.setTime(0);zip.putNextEntry(ze);zip.write(b);zip.closeEntry();}
    }
    Files.write(out.resolve("entry-hashes.tsv"),hashes,StandardCharsets.UTF_8);
    try(ZipFile z=new ZipFile(out.resolve("unchanged-donors.zip").toFile())){check(z.size()==donor.size(),"donor readback count");for(String e:donor){byte[] b;try(InputStream in=z.getInputStream(z.getEntry(e))){b=in.readAllBytes();}check(Arrays.equals(b,classes.get(e)),"donor readback bytes");}}
    System.out.println("targets="+targets.size()+" donors="+donor.size()+" external="+external.size()+" targetReplacementCount=0; archive fully read back");
  }
}
