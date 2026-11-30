/* Scope-limited inert full-fact export. Calls the unchanged oracle parser only. */
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import java.lang.reflect.*;
import java.security.*;

public final class NetworkSelectedFactsV7 {
    static Constructor<?> parser;
    static Method parse, facts, name, json;
    static String sha(byte[] bytes) throws Exception {return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));}
    static void need(boolean ok,String message) {if(!ok)throw new IllegalArgumentException(message);}
    static void safe(String n) {need(n.endsWith(".class")&&!n.startsWith("/")&&!n.contains("\\")&&!n.contains(":")&&!n.contains("..")&&!n.startsWith("META-INF/"),"unsafe class entry");}
    static SortedMap<String,String> extract(String entry,byte[] bytes) throws Exception {
        safe(entry); Object p=parser.newInstance((Object)bytes);Object snapshot=parse.invoke(p);
        need((entry.substring(0,entry.length()-6)).equals(name.invoke(snapshot)),"path/internal-owner mismatch");
        @SuppressWarnings("unchecked") SortedMap<String,String> out=(SortedMap<String,String>)facts.invoke(snapshot);
        return out;
    }
    static Map<String,byte[]> zip(Path path,String expected,boolean selectedOnly,Set<String> selected) throws Exception {
        need(sha(Files.readAllBytes(path)).equals(expected),"archive hash mismatch");
        Map<String,byte[]> out=new TreeMap<>();Set<String> seen=new HashSet<>();
        try(ZipFile z=new ZipFile(path.toFile())){
            var entries=z.entries();
            while(entries.hasMoreElements()){
                ZipEntry e=entries.nextElement();String n=e.getName();need(seen.add(n),"duplicate archive entry");
                if(!n.endsWith(".class"))continue;
                for(String s:selected)need(!(n.startsWith("META-INF/versions/")&&n.endsWith("/"+s)),"ambiguous MR selected owner");
                if(selectedOnly&&!selected.contains(n))continue;
                safe(n);byte[] b=z.getInputStream(e).readAllBytes();need(b.length<=64*1024*1024,"oversize class");out.put(n,b);
            }
        }
        return out;
    }
    public static void main(String[] args) throws Exception {
        need(args.length==3,"expected archive-manifest selected-entry-list new-output");
        Class<?> p=Class.forName("RecoveredClassVerifier$Parser");Class<?> s=Class.forName("RecoveredClassVerifier$Snapshot");
        parser=p.getDeclaredConstructor(byte[].class);parser.setAccessible(true);parse=p.getDeclaredMethod("parse");parse.setAccessible(true);
        facts=s.getDeclaredMethod("facts");facts.setAccessible(true);name=s.getDeclaredMethod("name");name.setAccessible(true);
        json=Class.forName("RecoveredClassVerifier").getDeclaredMethod("json",Object.class);json.setAccessible(true);
        Set<String> selected=new TreeSet<>();for(String n:Files.readAllLines(Path.of(args[1]))){safe(n);need(selected.add(n),"duplicate selection");}
        need(selected.size()==10,"exact v7 network selection must have ten original owners, including failures");
        List<String> controls=new ArrayList<>();
        for(String bad:List.of("../x.class","/x.class","x\\y.class","x:foo.class","META-INF/versions/17/x.class")){
            try{safe(bad);throw new AssertionError("accepted unsafe entry");}catch(IllegalArgumentException expected){controls.add(bad);}
        }
        List<Map<String,Object>> outputs=new ArrayList<>();Map<String,byte[]> originals=null;
        for(String line:Files.readAllLines(Path.of(args[0]))){
            String[] a=line.split("\t",-1);need(a.length==3,"archive row shape");Path path=Path.of(a[1]);
            Map<String,byte[]> bytes=zip(path,a[2],a[0].equals("original"),selected);
            if(a[0].equals("original")){need(originals==null&&bytes.keySet().equals(selected),"original exact-owner set");originals=bytes;}
            else need(originals!=null,"original row first");
            List<Map<String,Object>> classes=new ArrayList<>();
            for(var e:bytes.entrySet()){
                String entry=e.getKey();Map<String,Object> row=new LinkedHashMap<>();
                row.put("entry",entry);row.put("sha256",sha(e.getValue()));SortedMap<String,String> fs=extract(entry,e.getValue());row.put("facts",fs);
                List<Map<String,String>> differences=new ArrayList<>();
                if(!a[0].equals("original")){
                    byte[] original=originals.get(entry);row.put("original_present",original!=null);
                    if(original!=null){SortedMap<String,String> of=extract(entry,original);Set<String> keys=new TreeSet<>(of.keySet());keys.addAll(fs.keySet());
                        for(String key:keys)if(!Objects.equals(of.get(key),fs.get(key))){Map<String,String> d=new LinkedHashMap<>();d.put("fact",key);d.put("original",of.getOrDefault(key,"<absent>"));d.put("recompiled",fs.getOrDefault(key,"<absent>"));differences.add(d);}}
                }
                row.put("all_differences_unclipped",differences);classes.add(row);
            }
            outputs.add(Map.of("stage",a[0],"archive",path.toString(),"archive_sha256",a[2],"classes",classes));
        }
        Path out=Path.of(args[2]);need(!Files.exists(out),"fresh output required");
        Files.writeString(out,(String)json.invoke(null,Map.of("schema","network-selected-full-facts-v7","oracle_parser_source_unchanged",true,"all_selected_failures_retained",true,"target_classes_loaded_or_executed",false,"new_path_rejection_controls",controls,"stages",outputs))+"\n",StandardOpenOption.CREATE_NEW);
        System.out.println("Full facts exported without clipping; stages="+outputs.size()+"; sha256="+sha(Files.readAllBytes(out)));
    }
}
