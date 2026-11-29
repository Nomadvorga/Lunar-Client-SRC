import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Compiler lookup extraction only. Does not define, initialize or execute donor classes. */
public final class ExactSentryLookupV5 {
    static void need(boolean ok,String why){if(!ok)throw new IllegalArgumentException(why);}
    static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
    static String sha(Path p)throws Exception{try(InputStream in=Files.newInputStream(p)){MessageDigest d=MessageDigest.getInstance("SHA-256");byte[] b=new byte[65536];for(int n;(n=in.read(b))!=-1;)d.update(b,0,n);return HexFormat.of().formatHex(d.digest());}}
    static Map<String,Object> obj(Object... a){Map<String,Object> r=new LinkedHashMap<>();for(int i=0;i<a.length;i+=2)r.put((String)a[i],a[i+1]);return r;}
    static void safe(String s){need(!s.startsWith("/")&&!s.contains("\\")&&!s.contains(":"),"unsafe ZIP name");for(String p:s.split("/",-1))need(!p.isEmpty()&&!p.equals(".")&&!p.equals(".."),"unsafe ZIP component");}
    static SortedMap<String,ZipEntry> entries(ZipFile z,String prefix){
        SortedMap<String,ZipEntry> result=new TreeMap<>();Set<String> names=new HashSet<>(),folded=new HashSet<>();int count=0;
        for(Enumeration<? extends ZipEntry> it=z.entries();it.hasMoreElements();){
            ZipEntry e=it.nextElement();String n=e.getName();need(++count<=200000,"entry count bound");need(names.add(n),"duplicate donor/original ZIP name: "+n);
            if(n.startsWith("META-INF/versions/")){String[] p=n.split("/",4);need(p.length!=4||!p[3].startsWith(prefix),"versioned selected package entry rejected: "+n);}
            if(e.isDirectory()||!n.startsWith(prefix))continue;
            safe(n);need(folded.add(n.toLowerCase(Locale.ROOT)),"case-folded selected entry collision");need(e.getSize()>=0&&e.getSize()<=8*1024*1024,"entry byte bound");need(result.put(n,e)==null,"duplicate selected entry");
        }
        return result;
    }
    public static void main(String[] args)throws Exception{
        need(args.length==5,"usage: CONFIG ORIGINAL NEW.jar NEW-inventory.json NEW-verification.json");
        Path config=Path.of(args[0]),original=Path.of(args[1]),out=Path.of(args[2]),inventory=Path.of(args[3]),verification=Path.of(args[4]);
        need(!Files.exists(out)&&!Files.exists(inventory)&&!Files.exists(verification),"existing output");
        Properties p=new Properties();try(Reader r=Files.newBufferedReader(config,StandardCharsets.UTF_8)){p.load(r);}
        need(p.size()==8,"unknown/missing configuration property");need(p.getProperty("schema").equals("events-dependency-v5-exact-sentry-package-v1"),"wrong schema");
        String prefix=p.getProperty("packagePrefix");need(prefix.equals("io/sentry/"),"selection must be declared exact io/sentry package");
        String template=p.getProperty("donorPathTemplate");need(template.startsWith("${USERPROFILE}/"),"unexpected donor template");Path donor=Path.of(System.getenv("USERPROFILE"),template.substring("${USERPROFILE}/".length()));
        String donorSha=sha(donor),originalSha=sha(original);need(donorSha.equals(p.getProperty("donorSha256")),"donor archive pin differs");need(originalSha.equals(p.getProperty("originalSha256")),"original archive pin differs");
        SortedMap<String,byte[]> selected=new TreeMap<>();List<Object> rows=new ArrayList<>();long total=0;String buildVersion=null;
        try(ZipFile z=new ZipFile(donor.toFile());ZipFile o=new ZipFile(original.toFile())){
            SortedMap<String,ZipEntry> selection=entries(z,prefix);SortedMap<String,ZipEntry> collisions=entries(o,prefix);need(collisions.isEmpty(),"selected package overlaps original archive");need(!selection.isEmpty()&&selection.size()<=4096,"selected entry count bound");
            for(var e:selection.entrySet()){
                byte[] b;try(InputStream in=z.getInputStream(e.getValue())){b=in.readNBytes(8*1024*1024+1);}need(b.length==e.getValue().getSize()&&b.length<=8*1024*1024,"truncated/large selected entry");total+=b.length;need(total<=64L*1024*1024,"selected total byte bound");
                String n=e.getKey(),owner=null;Integer major=null;
                if(n.endsWith(".class")){
                    need(b.length>=8,"short class");ClassReader cr=new ClassReader(b);owner=cr.getClassName();need(n.equals(owner+".class"),"entry/this_class mismatch: "+n);major=cr.readUnsignedShort(6);need(major>=45&&major<=65,"unsupported supplier class version");
                    if(n.equals("io/sentry/BuildConfig.class")){ClassNode node=new ClassNode(Opcodes.ASM9);cr.accept(node,ClassReader.SKIP_CODE|ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES);for(FieldNode f:node.fields)if(f.name.equals("VERSION_NAME")&&f.desc.equals("Ljava/lang/String;"))buildVersion=(String)f.value;}
                }
                selected.put(n,b);rows.add(obj("donorEntry",n,"lookupEntry",n,"owner",owner,"major",major,"bytes",b.length,"donorEntrySha256",sha(b),"lookupEntrySha256",sha(b),"bytesUnchanged",true));
            }
        }
        need(selected.containsKey("io/sentry/Hint.class")&&sha(selected.get("io/sentry/Hint.class")).equals(p.getProperty("hintSha256")),"Hint pin differs");
        need(selected.containsKey("io/sentry/Attachment.class")&&sha(selected.get("io/sentry/Attachment.class")).equals(p.getProperty("attachmentSha256")),"Attachment pin differs");
        need(p.getProperty("buildVersion").equals(buildVersion),"embedded Sentry version differs");
        // All input and package checks finish before publishing any dependency bytes.
        Path staging=out.resolveSibling(out.getFileName()+".staging");need(!Files.exists(staging),"stale staging output");
        try(ZipOutputStream zip=new ZipOutputStream(Files.newOutputStream(staging,StandardOpenOption.CREATE_NEW))){for(var e:selected.entrySet()){ZipEntry entry=new ZipEntry(e.getKey());entry.setTime(0);zip.putNextEntry(entry);zip.write(e.getValue());zip.closeEntry();}}
        try(ZipFile z=new ZipFile(staging.toFile())){SortedMap<String,ZipEntry> check=entries(z,prefix);need(check.keySet().equals(selected.keySet())&&z.size()==selected.size(),"lookup entry set differs");for(var e:check.entrySet())try(InputStream in=z.getInputStream(e.getValue())){need(Arrays.equals(in.readAllBytes(),selected.get(e.getKey())),"lookup changed bytes: "+e.getKey());}}
        need(sha(donor).equals(donorSha)&&sha(original).equals(originalSha),"protected archive changed during extraction");
        Files.move(staging,out,StandardCopyOption.ATOMIC_MOVE);
        String configHash=sha(config),outputHash=sha(out);
        Files.writeString(inventory,RestoreSyntheticMethodNames.json(obj("schema","events-dependency-v5-exact-sentry-inventory-v1","donorPathTemplate",template,"donorArchiveSha256",donorSha,"originalArchiveSha256",originalSha,"configSha256",configHash,"selection","Every unchanged base file entry under io/sentry/ only; directories and all other packages excluded","embeddedBuildConfigVersion",buildVersion,"selectedEntries",selected.size(),"selectedBytes",total,"lookupJarSha256",outputHash,"entries",rows))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        Files.writeString(verification,RestoreSyntheticMethodNames.json(obj("status","VERIFIED_EXACT_PACKAGE_LOOKUP","everyOutputEntryByteEqualToDonor",true,"allClassOwnersVerified",true,"duplicatesIncludingIdenticalRejected",true,"selectedMultiReleaseVariantsRejected",true,"originalPackageOverlap",0,"donorOtherPackagesIncluded",false,"rewrittenEntryBytes",0,"targetClassesLoadedOrExecuted",false,"runtimeCompatibilityClaim",false,"inventorySha256",sha(inventory),"lookupSha256",outputHash))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println("Extracted "+selected.size()+" exact unchanged io/sentry entries; version "+buildVersion+"; lookup SHA256="+outputHash);
    }
}
