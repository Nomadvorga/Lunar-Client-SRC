import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** Candidate-only byte-identity evidence for stages with no applicable rules. */
public final class NativeNoopAudit {
    static void need(boolean b,String message){if(!b)throw new IllegalArgumentException(message);}
    static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
    static String q(String s){return "\""+s.replace("\\","\\\\").replace("\"","\\\"")+"\"";}
    static String json(Object o){if(o==null)return "null";if(o instanceof String s)return q(s);if(o instanceof Number||o instanceof Boolean)return o.toString();if(o instanceof Map<?,?> m){List<String> parts=new ArrayList<>();for(var e:m.entrySet())parts.add(q(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",parts)+"}";}if(o instanceof List<?> l)return "["+String.join(",",l.stream().map(NativeNoopAudit::json).toList())+"]";throw new IllegalArgumentException();}
    static Map<String,Object> map(Object... args){Map<String,Object> m=new LinkedHashMap<>();for(int i=0;i<args.length;i+=2)m.put((String)args[i],args[i+1]);return m;}
    static void attrs(DataInputStream d)throws Exception{for(int n=d.readUnsignedShort();n>0;n--){d.readUnsignedShort();int size=d.readInt();need(size>=0,"attribute length");d.skipNBytes(size);}}
    static int[] synthetics(byte[] b)throws Exception{
        DataInputStream d=new DataInputStream(new ByteArrayInputStream(b));need(d.readInt()==0xcafebabe,"class magic");d.readUnsignedShort();d.readUnsignedShort();int count=d.readUnsignedShort();
        for(int i=1;i<count;i++){int tag=d.readUnsignedByte();switch(tag){case 1->d.readUTF();case 3,4->d.skipNBytes(4);case 5,6->{d.skipNBytes(8);i++;}case 7,8,16,19,20->d.skipNBytes(2);case 9,10,11,12,17,18->d.skipNBytes(4);case 15->d.skipNBytes(3);default->throw new IllegalArgumentException("CP tag "+tag);}}
        d.skipNBytes(6);d.skipNBytes(2L*d.readUnsignedShort());int[] result=new int[2];for(int kind=0;kind<2;kind++){for(int n=d.readUnsignedShort();n>0;n--){if((d.readUnsignedShort()&0x1000)!=0)result[kind]++;d.skipNBytes(4);attrs(d);}}attrs(d);need(d.available()==0,"class trailing bytes");return result;
    }
    public static void main(String[] args)throws Exception{
        need(args.length==4,"stage input new-output new-audit");String stage=args[0];need(Set.of("namespace","synthetic-names","captured-fields").contains(stage),"unsupported identity stage");
        Path input=Path.of(args[1]).toRealPath(),output=Path.of(args[2]).toAbsolutePath().normalize(),audit=Path.of(args[3]).toAbsolutePath().normalize();need(!Files.exists(output)&&!Files.exists(audit),"stale destination");need(!output.startsWith(input)&&!input.startsWith(output)&&!audit.startsWith(output)&&!audit.startsWith(input),"overlap");
        List<Path> files;try(var stream=Files.walk(input)){files=stream.filter(Files::isRegularFile).sorted().toList();}need(!files.isEmpty()&&files.size()<=4096,"class count");List<Object> records=new ArrayList<>();List<byte[]> payloads=new ArrayList<>();List<String> names=new ArrayList<>();
        for(Path file:files){need(!Files.isSymbolicLink(file),"symlink");String entry=input.relativize(file).toString().replace('\\','/');need(entry.endsWith(".class")&&!entry.contains(".."),"class entry");need(Files.size(file)<16*1024*1024,"class size");byte[] bytes=Files.readAllBytes(file);int[] synthetic=synthetics(bytes);if(stage.equals("synthetic-names"))need(synthetic[1]==0,"synthetic method needs an explicit identity rule");if(stage.equals("captured-fields"))need(synthetic[0]==0,"synthetic field needs an explicit identity rule");payloads.add(bytes);names.add(entry);records.add(map("entry",entry,"inputSha256",sha(bytes),"outputSha256",sha(bytes),"inputBytes",bytes.length,"outputBytes",bytes.length,"byteIdentical",true,"syntheticFieldCount",synthetic[0],"syntheticMethodCount",synthetic[1],"status","NOOP"));}
        Files.createDirectories(output);for(int i=0;i<names.size();i++){Path file=output.resolve(names.get(i));Files.createDirectories(file.getParent());Files.write(file,payloads.get(i),StandardOpenOption.CREATE_NEW);need(Arrays.equals(payloads.get(i),Files.readAllBytes(file)),"copy readback");}
        Files.createDirectories(audit.getParent());Files.writeString(audit,json(map("schema","candidate-native-noop-audit-v1","stage",stage,"status","NOOP","selected",records.size(),"classes",records,"targetClassesLoaded",false,"originalArchiveRead",false,"attributesChanged",false,"computeFramesOrMaxs",false,"allCandidateBytesIdentical",true))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);System.out.println(stage+": "+records.size()+" candidate classes byte-identical; native readback passed.");
    }
}
