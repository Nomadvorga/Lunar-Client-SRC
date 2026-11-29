import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.*;
import java.util.*;
import java.util.jar.Manifest;
import java.util.regex.*;
import java.util.zip.*;

/** Bounded offline supplier search. No target loading, network, or class generation. */
public class FindRecoveryDependencyInputsV5 {
    static final Path ROOT = Path.of("").toAbsolutePath().normalize();
    static final Path OUT = ROOT.resolve("decompiled/roundtrip-candidates/dependency-inputs-v5");
    static final int MAX_CLASS = 8 * 1024 * 1024, MAX_ENTRIES = 200000;
    static final long MAX_ARCHIVE = 256L * 1024 * 1024;
    static final String ICHOR = "com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
    static final List<String> TARGETS = List.of("com/mojang/authlib/minecraft/MinecraftSessionService", "com/mojang/authlib/properties/PropertyMap", ICHOR, "io/sentry/Attachment", "io/sentry/Hint");
    static final List<String> REFERRERS = List.of("com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO", "com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO");
    static final Map<String,String> PROTECTED = Map.of("lunar-original.jar", "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441", "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java", "cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991", "fabric-mod/tools/deobfuscation/BytecodeIndex.java", "8c92401cf9f73afc07ec8a5e5334ef75ba35c6b6bb0fa9a3f073cd95b20318df");
    static final Set<String> EXCLUDED = Set.of(".git", "node_modules", "build", ".baseline-snapshot", "raw", "original-full", "render-complete", "cfr-lenient", "verified-source-bundles", "dependency-inputs-v5");
    static final List<Object> ERRORS = new ArrayList<>(), ARCHIVES = new ArrayList<>(), ROOT_REPORTS = new ArrayList<>();
    static final Map<Path,String> PATHS = new LinkedHashMap<>();
    static final Map<String,List<Map<String,Object>>> HITS = new TreeMap<>();
    static final Map<Path,Map<String,Object>> METADATA = new HashMap<>();
    static final Map<Path,String> HASHES = new HashMap<>();
    static final Map<String,ClassInfo> CLASSES = new HashMap<>();
    static int totalEntries;
    record Root(String alias, Path path, String template, int depth, int files, int archives, boolean any) {}
    record ClassInfo(BytecodeIndex.Data data, BytecodeIndex.Pool pool, Set<String> refs) {}

    public static void main(String[] args) throws Exception {
        if(Arrays.equals(args,new String[]{"--referrers-only"})){
            Map<String,Object> before=protectedHashes();
            write("referrer-members-corrected.json",m("schema","dependency-inputs-v5-corrected-referrer-members","reason","Original measured exporter used target-member column as owner. Only the two exact original referrers are re-read; no archive search or historical experiment is repeated.","tool_sha256",sha(ROOT.resolve("fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java")),"protected_before",before,"referring_original_classes",referrerMembers(),"protected_after",protectedHashes()));
            System.out.println("corrected member export complete: two original referrers only; no supplier search");return;
        }
        if (!Arrays.equals(args, new String[]{"--measure-once"})) throw new IllegalArgumentException("only --measure-once is accepted");
        if (!Files.isDirectory(OUT) || Files.exists(OUT.resolve("supplier-catalog.json")) || Files.exists(OUT.resolve("measurement-start.json"))) throw new IOException("missing owned output or existing measurement; refuse replay");
        write("measurement-start.json", m("schema","dependency-inputs-v5-start", "args",List.of(args), "tool_sha256",sha(ROOT.resolve("fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java")), "java_runtime",System.getProperty("java.runtime.version"), "protected_before",protectedHashes()));
        List<Object> tests = selfTest();
        Path profile = Path.of(System.getenv("USERPROFILE")), appdata = Path.of(System.getenv("APPDATA"));
        List<Root> roots = List.of(
            new Root("workspace",ROOT,"${WORKSPACE}",16,250000,3500,false),
            new Root("downloads",profile.resolve("Downloads"),"${USERPROFILE}/Downloads",5,100000,1500,false),
            new Root("gradle-modules",profile.resolve(".gradle/caches/modules-2/files-2.1"),"${USERPROFILE}/.gradle/caches/modules-2/files-2.1",8,100000,3000,false),
            new Root("maven",profile.resolve(".m2/repository"),"${USERPROFILE}/.m2/repository",10,50000,1000,false),
            new Root("minecraft-libraries",appdata.resolve(".minecraft/libraries"),"${APPDATA}/.minecraft/libraries",12,100000,3000,false),
            new Root("minecraft-versions",appdata.resolve(".minecraft/versions"),"${APPDATA}/.minecraft/versions",3,10000,500,false),
            new Root("minecraft-ichor",appdata.resolve(".minecraft/.ichor"),"${APPDATA}/.minecraft/.ichor",6,10000,500,true),
            new Root("lunar-offline",profile.resolve(".lunarclient/offline"),"${USERPROFILE}/.lunarclient/offline",6,20000,1000,false),
            new Root("lunar-ichor",profile.resolve(".lunarclient/.ichor"),"${USERPROFILE}/.lunarclient/.ichor",6,10000,500,true),
            new Root("lunar-cache",profile.resolve(".lunarclient/cache"),"${USERPROFILE}/.lunarclient/cache",4,10000,500,false),
            new Root("lunar-shared",profile.resolve(".lunarclient/shared"),"${USERPROFILE}/.lunarclient/shared",5,10000,500,false),
            new Root("lunar-game-cache",profile.resolve(".lunarclient/game-cache"),"${USERPROFILE}/.lunarclient/game-cache",4,10000,500,false));
        for (Root root : roots) collect(root);
        TreeSet<String> requested = new TreeSet<>(TARGETS);
        requested.addAll(List.of("com/mojang/authlib/GameProfile", "com/mojang/authlib/properties/Property", "com/google/common/collect/ForwardingMultimap", "com/google/common/collect/LinkedHashMultimap", "com/google/common/collect/Multimap", "com/google/gson/Gson", "org/slf4j/Logger", "org/apache/logging/log4j/Logger", "org/jetbrains/annotations/Nullable", "org/jspecify/annotations/Nullable", "io/sentry/Sentry", "io/sentry/SentryEvent"));
        for (var item : PATHS.entrySet()) inspect(item.getKey(),item.getValue(),requested,true);
        List<Object> targetRows = new ArrayList<>();
        TreeSet<String> closure = new TreeSet<>();
        for (String owner : TARGETS) {
            List<Map<String,Object>> hits = HITS.getOrDefault(owner,List.of());
            for (var hit : hits) {
                if (!Boolean.TRUE.equals(hit.get("admissible_base"))) continue;
                ClassInfo ci = CLASSES.get(hit.get("class_sha256"));
                if(ci != null) closure.addAll(ci.refs());
            }
            targetRows.add(m("owner",owner,"status",hits.isEmpty()?"NOT_FOUND_IN_BOUNDED_SEARCH":"LOCAL_CANDIDATES_NOT_CLASSPATH_SELECTION", "suppliers",hits));
        }
        closure.removeAll(requested);
        if(closure.size()>800) throw new IOException("closure name budget exceeded");
        // Reopen for exact getEntry lookups; enumerate only newly relevant archives for duplicates/MR.
        for (var item : PATHS.entrySet()) inspect(item.getKey(),item.getValue(),closure,false);
        List<Object> closureRows = new ArrayList<>();
        FileSystem jrt = FileSystems.getFileSystem(java.net.URI.create("jrt:/"));
        List<Path> modules;
        try(var st=Files.list(jrt.getPath("/modules"))){modules=st.toList();}
        TreeSet<String> allClosure = new TreeSet<>(closure); allClosure.addAll(requested); allClosure.removeAll(TARGETS);
        for (String owner : allClosure) {
            List<String> platform = new ArrayList<>();
            for(Path module : modules) if(Files.isRegularFile(module.resolve(owner+".class"))) platform.add(module.getFileName().toString());
            var hits=HITS.getOrDefault(owner,List.of());
            closureRows.add(m("owner",owner,"platform_modules",platform,"suppliers",hits,"status",!platform.isEmpty()?"ACTUAL_CURRENT_JDK":hits.isEmpty()?"NOT_FOUND_IN_BOUNDED_SEARCH":"LOCAL_CANDIDATES_NOT_CLASSPATH_SELECTION"));
        }
        List<Object> referrers = referrerMembers();
        long realValid = HITS.values().stream().flatMap(List::stream).filter(h->Boolean.TRUE.equals(h.get("admissible_base"))).count();
        check(tests,"real_supplier_header_identity_hits",realValid>0,m("count",realValid));
        for(var e:HASHES.entrySet()){
            String afterSha=sha(e.getKey());
            if(!afterSha.equals(e.getValue()))throw new IOException("supplier changed during measurement");
            METADATA.get(e.getKey()).put("after_sha256",afterSha);
        }
        Map<String,Object> after=protectedHashes();
        write("protected-hashes.json",m("schema","protected-inputs-v5","expected",PROTECTED,"after",after,"all_unchanged",true));
        write("supplier-catalog.json",m("schema","local-dependency-suppliers-v5","targets",targetRows,"support_and_depth1_symbolic_closure",closureRows,"referring_original_classes",referrers,"archive_metadata",METADATA.values().stream().sorted(Comparator.comparing(v->v.get("path").toString())).toList(),"semantics","No target loading. Base entries only are admissible candidates; duplicate exact entries and MR variants retained. No supplier version is asserted to be the original build version; no implicit classpath choice. Depth-one constant-pool class/member and declared descriptor references only; annotation/generic/debug payloads are opaque. Not full runtime or source closure."));
        write("search-receipt.json",m("schema","bounded-local-search-v5","roots",ROOT_REPORTS,"excluded_directory_names",new TreeSet<>(EXCLUDED),"archive_max_bytes",MAX_ARCHIVE,"class_max_bytes",MAX_CLASS,"archive_entry_max",MAX_ENTRIES,"total_entry_max",8000000,"total_entries_enumerated",totalEntries,"candidate_archive_paths",PATHS.size(),"archives",ARCHIVES,"errors",ERRORS,"nested_archive_policy","No nested JAR extraction or traversal; downloadable archives count only for their own exact root class entries.","selection","Case-sensitive exact base owner.class; MR alternatives retained, never flattened; no client execution or network."));
        write("validation.json",m("schema","supplier-inputs-validation-v5","passed",tests.size(),"checks",tests));
        write("measurement-exit.json",m("exit_code",0,"targets",TARGETS.size(),"archive_paths",PATHS.size(),"real_admissible_entry_observations",realValid,"errors",ERRORS.size()));
        System.out.println("measurement complete: archives="+PATHS.size()+" entries="+totalEntries+" real admissible observations="+realValid+" checks="+tests.size()+" errors="+ERRORS.size());
    }

    static List<Object> referrerMembers()throws Exception{
        List<Object> referrers=new ArrayList<>();
        try(ZipFile zip=new ZipFile(ROOT.resolve("lunar-original.jar").toFile())){
            for(String owner:REFERRERS){
                byte[] bytes=read(zip,zip.getEntry(owner+".class"),MAX_CLASS);ClassInfo ci=parse(bytes,owner+".class");List<Object> refs=new ArrayList<>();
                for(var row:ci.data().rows.get("references.csv"))if(row.get(8).startsWith("io/sentry/")||row.get(8).startsWith("com/mojang/authlib/"))refs.add(m("source_method",row.get(2),"source_descriptor",row.get(3),"offset",row.get(4),"opcode",row.get(5),"owner",row.get(8),"name",row.get(9),"descriptor",row.get(10)));
                referrers.add(m("owner",owner,"class_sha256",sha(bytes),"typed_code_references",refs,"authlib_descriptor_members",ci.data().rows.get("methods.csv").stream().filter(r->r.get(3).contains("com/mojang/authlib/")).toList()));
            }
        }
        return referrers;
    }

    static void collect(Root r) throws Exception {
        Map<String,Object> report=m("alias",r.alias(),"path_template",r.template(),"exists",Files.isDirectory(r.path()),"max_depth",r.depth(),"max_files",r.files(),"max_archives",r.archives(),"probe_any_file_zip_magic",r.any());
        ROOT_REPORTS.add(report);
        if(!Files.isDirectory(r.path()))return;
        int[] n={0,0,0,0}; List<String> stops=new ArrayList<>();
        Files.walkFileTree(r.path(),EnumSet.noneOf(FileVisitOption.class),r.depth(),new SimpleFileVisitor<>(){
            public FileVisitResult preVisitDirectory(Path p,BasicFileAttributes a){if(!p.equals(r.path())&&(EXCLUDED.contains(p.getFileName().toString())||Files.isSymbolicLink(p))){n[2]++;return FileVisitResult.SKIP_SUBTREE;}return FileVisitResult.CONTINUE;}
            public FileVisitResult visitFile(Path p,BasicFileAttributes a)throws IOException{
                if(++n[0]>r.files()){stops.add("file_budget");return FileVisitResult.TERMINATE;}
                if(a.isDirectory()){n[3]++;return FileVisitResult.CONTINUE;}
                if(!a.isRegularFile()||Files.isSymbolicLink(p))return FileVisitResult.CONTINUE;
                String name=p.getFileName().toString().toLowerCase(Locale.ROOT);
                boolean archive=name.endsWith(".jar")||name.endsWith(".zip");
                if(r.any()&&!archive){try(InputStream in=Files.newInputStream(p)){byte[] h=in.readNBytes(4);archive=h.length==4&&h[0]=='P'&&h[1]=='K'&&h[2]==3&&h[3]==4;}}
                if(!archive)return FileVisitResult.CONTINUE;
                if(++n[1]>r.archives()){stops.add("archive_budget");return FileVisitResult.TERMINATE;}
                PATHS.putIfAbsent(p.toAbsolutePath().normalize(),r.alias()+"/"+r.path().relativize(p).toString().replace('\\','/'));
                return FileVisitResult.CONTINUE;
            }
            public FileVisitResult visitFileFailed(Path p,IOException e){ERRORS.add(m("root",r.alias(),"operation","walk","exception",e.getClass().getSimpleName()));return FileVisitResult.CONTINUE;}
        });
        report.putAll(m("files_seen",n[0],"archive_candidates",n[1],"excluded_subtrees",n[2],"directories_at_depth_boundary",n[3],"budget_stops",stops));
    }

    static void inspect(Path p,String label,Set<String> requested,boolean enumerate) throws Exception {
        if(Files.size(p)>MAX_ARCHIVE){if(enumerate)ARCHIVES.add(m("path",label,"status","ARCHIVE_SIZE_LIMIT","bytes",Files.size(p)));return;}
        try(ZipFile zip=new ZipFile(p.toFile())){
            Map<String,List<ZipEntry>> matches=new TreeMap<>();
            int count=0;
            if(enumerate){
                Enumeration<? extends ZipEntry> en=zip.entries();
                while(en.hasMoreElements()){
                    ZipEntry e=en.nextElement();if(++count>MAX_ENTRIES||++totalEntries>8000000)throw new IOException("entry budget exceeded");
                    String owner=logicalOwner(e.getName());if(requested.contains(owner))matches.computeIfAbsent(owner,k->new ArrayList<>()).add(e);
                }
                ARCHIVES.add(m("path",label,"status","ZIP_ENUMERATED","bytes",Files.size(p),"entries",count,"matched_requested_owners",new TreeSet<>(matches.keySet())));
            }else{
                for(String owner:requested){ZipEntry e=zip.getEntry(owner+".class");if(e!=null)matches.put(owner,new ArrayList<>(List.of(e)));}
                // A relevant closure archive is enumerated once here to detect all duplicates/MR variants.
                if(!matches.isEmpty()){
                    Set<String> found=new HashSet<>(matches.keySet());matches.clear();
                    Enumeration<? extends ZipEntry> en=zip.entries();int k=0;
                    while(en.hasMoreElements()){ZipEntry e=en.nextElement();if(++k>MAX_ENTRIES)throw new IOException("entry budget exceeded");String owner=logicalOwner(e.getName());if(found.contains(owner))matches.computeIfAbsent(owner,x->new ArrayList<>()).add(e);}
                }
            }
            if(matches.isEmpty())return;
            String archiveSha=HASHES.computeIfAbsent(p,k->{try{return sha(k);}catch(Exception e){throw new RuntimeException(e);}});
            if(!METADATA.containsKey(p))METADATA.put(p,metadata(zip,p,label,archiveSha));
            for(var match:matches.entrySet()){
                String owner=match.getKey();var entries=match.getValue();long base=entries.stream().filter(e->e.getName().equals(owner+".class")).count();
                for(ZipEntry entry:entries){
                    Map<String,Object> hit=m("path",label,"archive_sha256",archiveSha,"entry",entry.getName(),"duplicate_exact_base_entries",base,"multi_release_variants",entries.stream().filter(e->e.getName().startsWith("META-INF/versions/")).map(ZipEntry::getName).sorted().toList(),"requires_explicit_release_policy",entries.stream().anyMatch(e->e.getName().startsWith("META-INF/versions/")),"zip_crc32",entry.getCrc(),"admissible_base",false);
                    long exactCount=entries.stream().filter(e->e.getName().equals(entry.getName())).count();
                    if(exactCount>1){hit.put("class_parse_failure","DUPLICATE_EXACT_ENTRY_BYTES_NOT_ATTRIBUTED_BY_NAME");HITS.computeIfAbsent(owner,k->new ArrayList<>()).add(hit);continue;}
                    try{
                        byte[] b=read(zip,entry,MAX_CLASS);ClassInfo ci=parse(b,entry.getName());String h=sha(b);CLASSES.putIfAbsent(h,ci);
                        boolean exact=ci.data().name.equals(owner);boolean admissible=base==1&&entry.getName().equals(owner+".class")&&exact;
                        hit.putAll(m("class_sha256",h,"bytes",b.length,"class_header",ci.data().rows.get("classes.csv").get(0),"identity_matches",exact,"admissible_base",admissible,"declared_methods",ci.data().rows.get("methods.csv").stream().map(r->m("name",r.get(2),"descriptor",r.get(3),"access",r.get(4))).toList(),"declared_fields",ci.data().rows.get("fields.csv").stream().map(r->m("name",r.get(2),"descriptor",r.get(3),"access",r.get(4))).toList(),"depth1_symbolic_owners",new TreeSet<>(ci.refs())));
                    }catch(Exception e){hit.put("class_parse_failure",e.getClass().getSimpleName());}
                    HITS.computeIfAbsent(owner,k->new ArrayList<>()).add(hit);
                }
            }
        }catch(ZipException e){if(enumerate)ARCHIVES.add(m("path",label,"status","NOT_READABLE_ZIP","exception",e.getClass().getSimpleName()));}
        catch(IOException e){ERRORS.add(m("path",label,"phase",enumerate?"initial_enumeration":"exact_closure_lookups","exception",e.getClass().getSimpleName()));}
    }

    static ClassInfo parse(byte[] b,String entry)throws Exception{
        BytecodeIndex.Parser parser=new BytecodeIndex.Parser(b,entry,0);BytecodeIndex.Data d=parser.parse();
        TreeSet<String> refs=new TreeSet<>();
        for(int i=1;i<parser.cp.tags.length;i++){
            int t=parser.cp.tags[i];if(t==7)addType(refs,parser.cp.cls(i));
            if(t==9||t==10||t==11){var m=parser.cp.member(i);addType(refs,m.owner());descriptorOwners(refs,m.descriptor());}
            if(t==16)descriptorOwners(refs,parser.cp.utf(parser.cp.pair(i)[0]));
        }
        for(String file:List.of("fields.csv","methods.csv"))for(var row:d.rows.get(file))descriptorOwners(refs,row.get(3));
        refs.remove(d.name);return new ClassInfo(d,parser.cp,refs);
    }
    static void descriptorOwners(Set<String> refs,String text){Matcher m=Pattern.compile("L([^;<]+);").matcher(text);while(m.find())refs.add(m.group(1));}
    static void addType(Set<String> refs,String text){if(text.startsWith("["))descriptorOwners(refs,text);else refs.add(text);}
    static String logicalOwner(String path){if(!path.endsWith(".class"))return "";if(path.startsWith("META-INF/versions/")){int slash=path.indexOf('/',18);if(slash<0)return "";try{if(Integer.parseInt(path.substring(18,slash))<9)return "";}catch(NumberFormatException e){return "";}path=path.substring(slash+1);}return path.substring(0,path.length()-6);}
    static Map<String,Object> metadata(ZipFile zip,Path p,String label,String hash)throws Exception{
        Map<String,Object> out=m("path",label,"archive_sha256",hash,"bytes",Files.size(p));
        ZipEntry manifest=zip.getEntry("META-INF/MANIFEST.MF");
        if(manifest!=null){byte[] bytes=read(zip,manifest,256*1024);Manifest mf=new Manifest(new ByteArrayInputStream(bytes));Map<String,Object> attrs=new TreeMap<>();for(String k:List.of("Implementation-Title","Implementation-Version","Specification-Version","Bundle-Version","Automatic-Module-Name","Multi-Release")){String v=mf.getMainAttributes().getValue(k);if(v!=null)attrs.put(k,v);}out.put("manifest",m("entry_sha256",sha(bytes),"selected_attributes",attrs));}
        List<Object> props=new ArrayList<>();Enumeration<? extends ZipEntry> en=zip.entries();
        while(en.hasMoreElements()){ZipEntry e=en.nextElement();if(e.getName().startsWith("META-INF/maven/")&&e.getName().endsWith("/pom.properties")){byte[] bytes=read(zip,e,256*1024);Properties pr=new Properties();pr.load(new ByteArrayInputStream(bytes));Map<String,Object> values=new TreeMap<>();for(String k:List.of("groupId","artifactId","version"))if(pr.containsKey(k))values.put(k,pr.getProperty(k));props.add(m("entry",e.getName(),"sha256",sha(bytes),"coordinates",values));}}
        out.put("pom_properties",props);return out;
    }
    static byte[] read(ZipFile zip,ZipEntry e,int max)throws Exception{if(e==null||e.getSize()>max)throw new IOException("missing/oversized entry");try(InputStream in=zip.getInputStream(e)){byte[] b=in.readNBytes(max+1);if(b.length>max)throw new IOException("entry size limit");return b;}}
    static Map<String,Object> protectedHashes()throws Exception{Map<String,Object> out=new TreeMap<>();for(var e:PROTECTED.entrySet()){String hash=sha(ROOT.resolve(e.getKey()));if(!hash.equals(e.getValue()))throw new IOException("protected input differs: "+e.getKey());out.put(e.getKey(),m("sha256",hash,"bytes",Files.size(ROOT.resolve(e.getKey()))));}return out;}
    static List<Object> selfTest()throws Exception{
        List<Object> tests=new ArrayList<>();
        check(tests,"base_exact_identity",logicalOwner("io/sentry/Hint.class").equals("io/sentry/Hint"),null);
        check(tests,"multi_release_owner_retained",logicalOwner("META-INF/versions/17/io/sentry/Hint.class").equals("io/sentry/Hint"),null);
        check(tests,"invalid_multi_release_not_flattened",logicalOwner("META-INF/versions/8/io/sentry/Hint.class").isEmpty(),null);
        check(tests,"suffix_not_exact",!logicalOwner("prefix/io/sentry/Hint.class").equals("io/sentry/Hint"),null);
        check(tests,"dollar_identity_preserved",logicalOwner("a/B$C.class").equals("a/B$C"),null);
        byte[] real;try(ZipFile zip=new ZipFile(ROOT.resolve("lunar-original.jar").toFile())){real=read(zip,zip.getEntry(REFERRERS.get(0)+".class"),MAX_CLASS);}
        check(tests,"real_original_parse",parse(real,REFERRERS.get(0)+".class").data().name.equals(REFERRERS.get(0)),m("sha256",sha(real)));
        byte[] bad=real.clone();bad[0]=0;boolean rejected=false;try{parse(bad,"Bad.class");}catch(Exception e){rejected=true;}check(tests,"corrupt_magic_rejected",rejected,null);
        rejected=false;try{parse(Arrays.copyOf(real,7),"Bad.class");}catch(Exception e){rejected=true;}check(tests,"truncation_rejected",rejected,null);
        Set<String> owners=new TreeSet<>();descriptorOwners(owners,"([[Lcom/mojang/authlib/GameProfile;)Lio/sentry/Hint;");check(tests,"array_and_return_descriptors",owners.equals(Set.of("com/mojang/authlib/GameProfile","io/sentry/Hint")),null);
        // ZIP negative fixtures contain real original bytes, never fabricated dependency classes.
        Path fixtures=ROOT.resolve("fabric-mod/build/dependency-inputs-v5-fixtures");Files.createDirectories(fixtures);
        Path wrong=fixtures.resolve("wrong-owner.zip");try(ZipOutputStream z=new ZipOutputStream(Files.newOutputStream(wrong,StandardOpenOption.CREATE_NEW))){z.putNextEntry(new ZipEntry("io/sentry/Hint.class"));z.write(real);z.closeEntry();}
        try(ZipFile z=new ZipFile(wrong.toFile())){check(tests,"renamed_entry_wrong_this_class_rejected",!parse(read(z,z.getEntry("io/sentry/Hint.class"),MAX_CLASS),"io/sentry/Hint.class").data().name.equals("io/sentry/Hint"),m("fixture_sha256",sha(wrong)));}
        Path absent=fixtures.resolve("absent.zip");try(ZipOutputStream z=new ZipOutputStream(Files.newOutputStream(absent,StandardOpenOption.CREATE_NEW))){z.putNextEntry(new ZipEntry("other/Hint.class"));z.write(real);z.closeEntry();}
        try(ZipFile z=new ZipFile(absent.toFile())){check(tests,"exact_entry_absence",z.getEntry("io/sentry/Hint.class")==null,m("fixture_sha256",sha(absent)));}
        Path mr=fixtures.resolve("multi-release.zip");
        String owner=REFERRERS.get(0);
        try(ZipOutputStream z=new ZipOutputStream(Files.newOutputStream(mr,StandardOpenOption.CREATE_NEW))){for(String entry:List.of(owner+".class","META-INF/versions/17/"+owner+".class")){z.putNextEntry(new ZipEntry(entry));z.write(real);z.closeEntry();}}
        try(ZipFile z=new ZipFile(mr.toFile())){var es=Collections.list(z.entries());check(tests,"real_bytes_base_and_mr_retained",es.size()==2&&es.stream().allMatch(e->logicalOwner(e.getName()).equals(owner)),m("fixture_sha256",sha(mr)));}
        Path duplicate=fixtures.resolve("duplicate.zip");
        try(ZipOutputStream z=new ZipOutputStream(Files.newOutputStream(duplicate,StandardOpenOption.CREATE_NEW))){for(String entry:List.of("a/H.class","b/H.class")){z.putNextEntry(new ZipEntry(entry));z.write(real);z.closeEntry();}}
        byte[] db=Files.readAllBytes(duplicate);byte[] needle="b/H.class".getBytes(StandardCharsets.US_ASCII);int replacements=0;
        for(int i=0;i<=db.length-needle.length;i++){boolean match=true;for(int k=0;k<needle.length;k++)if(db[i+k]!=needle[k]){match=false;break;}if(match){db[i]='a';replacements++;}}
        Files.write(duplicate,db,StandardOpenOption.TRUNCATE_EXISTING);
        try(ZipFile z=new ZipFile(duplicate.toFile())){long count=Collections.list(z.entries()).stream().filter(e->e.getName().equals("a/H.class")).count();check(tests,"byte_identical_duplicate_entries_are_ambiguous",replacements==2&&count==2&&count!=1,m("fixture_sha256",sha(duplicate),"exact_occurrences",count));}
        byte[] unsupported=real.clone();unsupported[6]=0;unsupported[7]=99;rejected=false;try{parse(unsupported,"Bad.class");}catch(Exception e){rejected=true;}check(tests,"unsupported_class_major_rejected",rejected,null);
        return tests;
    }
    static void check(List<Object> list,String name,boolean ok,Object evidence)throws Exception{if(!ok)throw new IOException("validation failed: "+name);list.add(m("name",name,"passed",true,"evidence",evidence));}
    static String sha(Path p)throws Exception{MessageDigest md=MessageDigest.getInstance("SHA-256");try(InputStream in=Files.newInputStream(p)){byte[] b=new byte[65536];int n;while((n=in.read(b))!=-1)md.update(b,0,n);}return HexFormat.of().formatHex(md.digest());}
    static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
    static Map<String,Object> m(Object... kv){Map<String,Object> m=new LinkedHashMap<>();for(int i=0;i<kv.length;i+=2)m.put(kv[i].toString(),kv[i+1]);return m;}
    static String json(Object o){if(o==null)return "null";if(o instanceof String s)return BytecodeIndex.q(s);if(o instanceof Number||o instanceof Boolean)return o.toString();if(o instanceof Map<?,?> m){List<String> rows=new ArrayList<>();for(var e:m.entrySet())rows.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",rows)+"}";}if(o instanceof Collection<?> c)return "["+String.join(",",c.stream().map(FindRecoveryDependencyInputsV5::json).toList())+"]";throw new IllegalArgumentException(o.getClass().getSimpleName());}
    static void write(String name,Object value)throws Exception{Files.writeString(OUT.resolve(name),json(value)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);}
}
