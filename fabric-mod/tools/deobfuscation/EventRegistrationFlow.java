// Standalone JDK 21 source launcher; original classes are data, never loaded.
import java.io.*;
import java.nio.charset.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.function.*;
import java.util.zip.*;
import javax.tools.*;

public class EventRegistrationFlow {
    static final String BASE = "docs/generated/event-registration-flow";
    static final String TEST = "build/deobfuscation/event-registration-flow-self-test";
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final int MAX_CLASS = 64 * 1024 * 1024, MAX_STEPS = 200_000;
    static final String C = "Ljava/lang/Class;", U = "Ljava/util/function/Consumer;", R = "Ljava/lang/Runnable;";
    static final String P = "com/moonsworth/lunar/client/", O = "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", Q = "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
    static final String BUS = P + "OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
    static final String MOD = P + "OHICCRROROHOORIOHHOIHIHHIRCOHC/" + O;
    static final String SCOPE = P + "OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC";
    static final String RESOURCE = P + "IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC";
    static final String BATCH = RESOURCE + "/" + Q;
    static final String META = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;";
    static final String ALT = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;";
    static final String[] FLAGS = {"invocation_proven", "execution_proven", "event_registration_proven", "activation_proven", "dynamic_dispatch_resolved", "runtime_ownership_proven", "captured_argument_values_proven"};
    static final List<String> OUTPUTS = List.of("registration-sites.csv", "api-candidates.csv", "api-declarations.csv", "class-coverage.csv", "method-coverage.csv", "boundaries.csv", "README.md", "report.json", "SHA256SUMS");
    static final Map<String,String> HEADERS = new LinkedHashMap<>();
    static {
        HEADERS.put("registration-sites.csv", "entry,source_class,source_method,source_descriptor,pc,debug_line,opcode,cp_index,target_owner,target_name,target_descriptor,operation,api_alias,api_status,declaration_entry,declaration_owner,declaration_name,declaration_descriptor,hierarchy_evidence,class_argument_index,callback_argument_index,priority_argument_index,class_value,class_status,class_reason,callback_status,callback_reason,callback_producer_pc,callback_cp_index,callback_bootstrap_index,implementation_owner,implementation_name,implementation_descriptor,implementation_handle_kind,implementation_declaration_status,priority,priority_status,dataflow_status,reason," + String.join(",", FLAGS));
        HEADERS.put("api-candidates.csv", "entry,source_class,source_method,source_descriptor,pc,target_owner,target_name,target_descriptor,status,declaration_entry,declaration_owner,hierarchy_evidence");
        HEADERS.put("api-declarations.csv", "api_alias,operation,owner,name,descriptor,class_argument_index,callback_argument_index,priority_argument_index,status,entry,access");
        HEADERS.put("class-coverage.csv", "entry,class,sha256,bytes,status,methods,code_methods,recognized_sites,reason");
        HEADERS.put("method-coverage.csv", "entry,class,method,descriptor,has_code,instructions,recognized_sites,dataflow_status,visited_instructions,steps,reason");
        HEADERS.put("boundaries.csv", "entry,class,method,descriptor,pc,kind,reason");
    }
    static class Problem extends IOException { Problem(String s) { super(s); } }
    static void need(boolean b, String s) throws Problem { if (!b) throw new Problem(s); }
    public static void main(String[] args) {
        try { run(args); } catch (Exception e) {
            System.err.println("EventRegistrationFlow: " + (e instanceof Problem ? e.getMessage() : "failure (" + e.getClass().getSimpleName() + ")"));
            System.exit(2);
        }
    }
    static void run(String[] args) throws Exception {
        need(Runtime.version().feature() == 21, "full JDK 21 required");
        if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
            System.out.println("Usage from fabric-mod: java tools/deobfuscation/EventRegistrationFlow.java --jar ../lunar-original.jar --bytecode-dir build/deobfuscation/bytecode --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output " + BASE + "\nOffline tests: java tools/deobfuscation/EventRegistrationFlow.java --self-test\nExit 0: complete static report (unresolved included); 2: fatal/unsafe input. No target execution."); return;
        }
        Path root = Path.of("").toRealPath();
        need(Files.isRegularFile(root.resolve("tools/deobfuscation/EventRegistrationFlow.java")), "run from fabric-mod root");
        if (Arrays.equals(args, new String[]{"--self-test"})) { selfTest(root); return; }
        Map<String,Path> opts = new HashMap<>();
        for (int i=0;i<args.length;i+=2) {
            need(i+1<args.length && Set.of("--jar","--bytecode-dir","--lambda-sites","--output").contains(args[i]), "invalid option or missing value");
            need(!args[i+1].isBlank() && opts.put(args[i], Path.of(args[i+1])) == null, "empty or duplicate option");
        }
        need(opts.size()==4, "all four extraction options required");
        Path out = guard(root, opts.get("--output"), BASE, true);
        analyze(opts.get("--jar").toRealPath(), opts.get("--bytecode-dir").toRealPath(), opts.get("--lambda-sites").toRealPath(), out, catalog());
    }
    static Path guard(Path root, Path path, String allowed, boolean exact) throws Exception {
        Path p = root.resolve(path).toAbsolutePath().normalize(), b = root.resolve(allowed).normalize();
        need(exact ? p.equals(b) || auditOutput(p) : p.startsWith(b) || auditOutput(p), "output outside exact task-owned location");
        noRedirect(p); return p;
    }
    static boolean auditOutput(Path path) {
        String configured = System.getProperty(AUDIT_OUTPUT_PROPERTY, "");
        if (configured.isBlank()) return false;
        try {
            return path.toAbsolutePath().normalize().startsWith(Path.of(configured).toAbsolutePath().normalize());
        } catch (InvalidPathException e) {
            return false;
        }
    }
    static void noRedirect(Path p) throws Exception {
        for (Path a=p.toAbsolutePath().normalize(); a!=null; a=a.getParent())
            if (Files.exists(a, LinkOption.NOFOLLOW_LINKS)) need(!Files.isSymbolicLink(a) && a.toRealPath().equals(a), "redirected output ancestor");
    }
    static String sha(Path p) throws Exception {
        MessageDigest d=MessageDigest.getInstance("SHA-256");
        try(InputStream in=Files.newInputStream(p)) { byte[] b=new byte[65536]; int n; while((n=in.read(b))!=-1)d.update(b,0,n); }
        return HexFormat.of().formatHex(d.digest());
    }
    static String sha(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static String key(Object... x) { return String.join("\u0000", Arrays.stream(x).map(String::valueOf).toList()); }
    static String json(String s) {
        StringBuilder b=new StringBuilder("\""); for(char c:s.toCharArray()) {
            if(c=='"'||c=='\\') b.append('\\').append(c); else if(c<32||c>=127)b.append(String.format(Locale.ROOT,"\\u%04x",(int)c)); else b.append(c);
        } return b.append('"').toString();
    }
    // Streaming strict CSV: bounded UTF-8, cells, records, columns; never loads references.csv wholesale.
    static class Csv implements AutoCloseable {
        final PushbackReader r; final List<String> header; long rows;
        Csv(Path p) throws Exception {
            r=new PushbackReader(new InputStreamReader(Files.newInputStream(p), StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT)),2);
            header=next(); need(header!=null && !header.isEmpty() && new HashSet<>(header).size()==header.size(), "invalid CSV header");
        }
        List<String> next() throws Exception {
            List<String> a=new ArrayList<>(); StringBuilder s=new StringBuilder(); boolean quoted=false, closed=false, start=true, any=false; int size=0;
            while(true) {
                int n=r.read(); if(n<0) { need(!quoted,"truncated quoted CSV"); if(!any)return null; a.add(s.toString()); break; }
                any=true; need(++size<=4_194_304,"CSV record bound"); char c=(char)n;
                if(quoted) { if(c=='"') { int t=r.read(); if(t=='"')s.append('"'); else { quoted=false;closed=true;if(t>=0)r.unread(t); } } else s.append(c); }
                else if(c==','||c=='\n'||c=='\r') {
                    a.add(s.toString()); need(a.size()<=64,"CSV column bound"); s.setLength(0);closed=false;start=true;
                    if(c!=',') { if(c=='\r')need(r.read()=='\n',"bare CR CSV"); break; }
                } else { need(!closed,"characters after CSV quote"); if(c=='"') { need(start,"CSV quote in bare cell"); quoted=true; } else { need(c!='\ufeff',"CSV BOM unsupported");s.append(c); } start=false; }
                need(s.length()<=1_048_576,"CSV cell bound");
            }
            need(a.size()<=64,"CSV column bound");need(++rows<=2_000_000,"CSV row bound"); return a;
        }
        Map<String,String> row() throws Exception { List<String> v=next();if(v==null)return null;need(v.size()==header.size(),"CSV row width");Map<String,String> m=new HashMap<>();for(int i=0;i<v.size();i++)m.put(header.get(i),v.get(i));return m; }
        void columns(String... names) throws Exception { for(String s:names)need(header.contains(s),"missing CSV column"); }
        public void close() throws IOException { r.close(); }
    }
    static void row(Writer w,Object... cells) throws IOException {
        for(int i=0;i<cells.length;i++) {if(i>0)w.write(','); w.write('"');w.write(String.valueOf(cells[i]).replace("\"","\"\""));w.write('"');} w.write('\n');
    }
    record Api(String alias,String owner,String name,String desc,String operation,int ci,int li,int pi) {}
    static List<Api> catalog() {
        List<Api> a=new ArrayList<>();
        for(String owner:List.of(MOD,SCOPE,RESOURCE)) {
            String alias=owner.equals(MOD)?"NativeModuleBase":owner.equals(SCOPE)?"ModuleSubscriptionScope":"DynamicResourceBase";
            a.add(new Api(alias,owner,"handle","("+C+U+")V","REGISTER",0,1,-1));
            a.add(new Api(alias,owner,O,"("+C+U+"I)V","REGISTER",0,1,2));
            if(owner.equals(MOD)) for(boolean priority:List.of(false,true))a.add(new Api(alias,owner,Q,"("+C+R+(priority?"I":"")+")V","REGISTER_RUNNABLE",0,1,priority?2:-1));
        }
        for(boolean priority:List.of(false,true)) {
            a.add(new Api("EventBus",BUS,Q,"("+C+U+(priority?"I":"")+")V","REGISTER",0,1,priority?2:-1));
            a.add(new Api("EventBus",BUS,O,"("+C+R+(priority?"I":"")+")V","REGISTER_RUNNABLE",0,1,priority?2:-1));
        }
        a.add(new Api("EventBus",BUS,"CRRRHIIOROHIIOHRHHHRHOHIHCROHC","("+C+U+")V","UNREGISTER",0,1,-1));
        a.add(new Api("EventBus",BUS,"CRRRHIIOROHIIOHRHHHRHOHIHCROHC","("+C+U+"I)V","REGISTER_INTERNAL",0,1,2));
        a.add(new Api("EventBus",BUS,"CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC","("+C+U+")V","UNREGISTER_INTERNAL",0,1,-1));
        a.add(new Api("DeferredListenerBatch",BATCH,O,"("+U+"I"+C+")V","DEFERRED_ADD",2,0,1));
        return a;
    }
    static class Cls {
        String entry,name,parent,hash; int access; List<String> interfaces; Map<String,Decl> methods=new HashMap<>();
    }
    record Decl(String name,String desc,int access,boolean code,int bytes) {}
    record Resolution(Api api,String status,Cls declaration,String path) {}
    static class Model {
        final Map<String,Cls> entries=new TreeMap<>(); final Map<String,List<Cls>> owners=new HashMap<>();
        final Map<String,List<Api>> shapes=new HashMap<>(); final List<Api> apis;
        final Set<String> invalidEntries=new HashSet<>();
        final Map<String,Map<String,String>> lambdas=new HashMap<>(); final Map<String,Site> sites=new TreeMap<>();
        long referenceRows;
        Model(List<Api> a) {apis=a;for(Api x:a)shapes.computeIfAbsent(key(x.name,x.desc),k->new ArrayList<>()).add(x);}
        void add(Cls c) throws Exception {need(entries.put(c.entry,c)==null,"duplicate physical class index");owners.computeIfAbsent(c.name,k->new ArrayList<>()).add(c);}
        Cls unique(String name,Cls context) throws Exception {
            if(context!=null && context.name.equals(name)){need(!invalidEntries.contains(context.entry),"UNVERIFIED_DECLARATION_CLASS");return context;}
            List<Cls> cs=owners.getOrDefault(name,List.of()); need(cs.size()==1,"MISSING_OR_AMBIGUOUS_PHYSICAL_OWNER");return cs.getFirst();
        }
        Resolution resolve(String owner,String name,String desc,String opcode,Cls context) {
            if(!shapes.containsKey(key(name,desc)))return new Resolution(null,"NOT_CATALOG_SHAPE",null,"");
            List<String> path=new ArrayList<>();
            try {
                Cls c=unique(owner,context); Set<String> seen=new HashSet<>();
                // Class method resolution: first exact declaration on a unique superclass chain.
                // Interface fallback is deliberately unresolved (no maximally-specific dispatch inference).
                while(true) {
                    need(!invalidEntries.contains(c.entry),"UNVERIFIED_DECLARATION_CLASS");need(path.size()<128 && seen.add(c.entry),"HIERARCHY_CYCLE_OR_DEPTH");path.add(c.entry);
                    Decl d=c.methods.get(key(name,desc));
                    if(d!=null) {
                        Api found=null;for(Api a:shapes.get(key(name,desc)))if(a.owner.equals(c.name))found=a;
                        if(found==null)return new Resolution(null,"OTHER_EXACT_DECLARATION",c,String.join(" -> ",path));
                        need((d.access&8)==0 && !opcode.equals("invokestatic"),"STATIC_INSTANCE_API_MISMATCH");
                        need(opcode.equals("invokevirtual")||opcode.equals("invokespecial")||opcode.equals("invokeinterface"),"INVALID_API_OPCODE");
                        need(!opcode.equals("invokeinterface") || (c.access&0x200)!=0,"INTERFACE_RESOLUTION_UNSUPPORTED");
                        need(path.size()==1 || (d.access&2)==0,"INHERITED_PRIVATE_DECLARATION");
                        return new Resolution(found,path.size()==1?"EXACT_DECLARATION":"EXACT_SUPERCLASS_DECLARATION",c,String.join(" -> ",path));
                    }
                    need((c.access&0x200)==0,"INTERFACE_HIERARCHY_UNSUPPORTED");
                    if(c.parent.equals("java/lang/Object")||c.parent.isEmpty())return new Resolution(null,c.interfaces.isEmpty()?"NO_CATALOG_DECLARATION":"INTERFACE_FALLBACK_UNRESOLVED",null,String.join(" -> ",path));
                    c=unique(c.parent,context);
                }
            } catch(Exception e) {return new Resolution(null,e instanceof Problem?e.getMessage():"HIERARCHY_FAILURE",null,String.join(" -> ",path));}
        }
    }
    static class Site {
        final String entry,owner,method,desc,opcode; final int pc,cp; final Ref target; final Resolution resolution;
        String line="", status="UNANALYSED_STATIC_SITE",reason="SOURCE_NOT_DECODED"; V cv,lv,pv; boolean original;
        Site(String e,String o,String m,String d,int p,int cp,String op,Ref t,Resolution r) {entry=e;owner=o;method=m;desc=d;pc=p;this.cp=cp;opcode=op;target=t;resolution=r;}
        String id() {return key(entry,method,desc,pc);}
    }
    record Ref(String owner,String name,String desc) {}
    record Handle(int kind,Ref ref) {}
    record Boot(int handle,int[] args) {}
    static class Bytes {
        final byte[] b; int p; final int end;
        Bytes(byte[] b) {this(b,0,b.length);} Bytes(byte[] b,int p,int end) {this.b=b;this.p=p;this.end=end;}
        int u1() throws Exception {need(p<end,"TRUNCATED_CLASS");return b[p++]&255;}
        int u2() throws Exception {return u1()*256+u1();} int i4() throws Exception {return u2()<<16|u2();}
        int length() throws Exception {int n=i4();need(n>=0,"OVERSIZED_ATTRIBUTE");return n;}
        Bytes slice(int n) throws Exception {need(n>=0&&n<=end-p,"TRUNCATED_CLASS");Bytes r=new Bytes(b,p,p+n);p+=n;return r;}
        void done() throws Exception {need(p==end,"TRAILING_STRUCTURE_BYTES");}
    }
    static class Pool {
        int[] tags; Object[] v;
        Pool(Bytes b) throws Exception {
            int n=b.u2();need(n>0,"EMPTY_CP");tags=new int[n];v=new Object[n];
            for(int i=1;i<n;i++) switch(tags[i]=b.u1()) {
                case 1 -> {int len=b.u2();Bytes t=b.slice(len);byte[] x=new byte[len+2];x[0]=(byte)(len>>>8);x[1]=(byte)len;System.arraycopy(t.b,t.p,x,2,len);v[i]=new DataInputStream(new ByteArrayInputStream(x)).readUTF();}
                case 3 -> v[i]=b.i4(); case 4 -> b.i4();
                case 5,6 -> {b.i4();b.i4();need(i+1<n,"WIDE_CP_LAST_SLOT");tags[++i]=-1;}
                case 7,8,16,19,20 -> v[i]=new int[]{b.u2()};
                case 9,10,11,12,17,18 -> v[i]=new int[]{b.u2(),b.u2()};
                case 15 -> v[i]=new int[]{b.u1(),b.u2()};
                default -> throw new Problem("UNSUPPORTED_CP_TAG");
            }
            for(int i=1;i<n;i++)switch(tags[i]) {
                case 7,8,16,19,20 -> {utf(pair(i)[0]);if(tags[i]==7)className(utf(pair(i)[0]),true);if(tags[i]==16)types(utf(pair(i)[0]));}
                case 9,10,11 -> {Ref r=ref(i);memberName(r.name,tags[i]!=9);if(tags[i]!=9)types(r.desc);else type(r.desc);}
                case 12 -> {utf(pair(i)[0]);utf(pair(i)[1]);}
                case 17,18 -> {expect(pair(i)[1],12);Ref r=dynamic(i);if(tags[i]==18)types(r.desc);else type(r.desc);}
                case 15 -> handle(i);
                default -> {}
            }
        }
        int tag(int i) throws Exception {need(i>0&&i<tags.length&&tags[i]>0,"INVALID_CP_INDEX");return tags[i];}
        void expect(int i,int... a) throws Exception {int t=tag(i);for(int k:a)if(t==k)return;throw new Problem("CP_TYPE_MISMATCH");}
        int[] pair(int i) {return (int[])v[i];}
        String utf(int i) throws Exception {expect(i,1);return (String)v[i];}
        String cls(int i) throws Exception {expect(i,7);return utf(pair(i)[0]);}
        Ref ref(int i) throws Exception {expect(i,9,10,11);int[] a=pair(i);expect(a[1],12);int[] n=pair(a[1]);return new Ref(cls(a[0]),utf(n[0]),utf(n[1]));}
        Ref dynamic(int i) throws Exception {expect(i,17,18);int nt=pair(i)[1];expect(nt,12);return new Ref("",utf(pair(nt)[0]),utf(pair(nt)[1]));}
        Handle handle(int i) throws Exception {
            expect(i,15);int k=pair(i)[0],r=pair(i)[1];need(k>=1&&k<=9,"INVALID_HANDLE_KIND");
            if(k<=4)expect(r,9);else if(k==9)expect(r,11);else if(k==6||k==7)expect(r,10,11);else expect(r,10);
            Ref ref=ref(r);need(k<=4 || (k==8?ref.name.equals("<init>"):!ref.name.startsWith("<")),"INVALID_HANDLE_NAME");return new Handle(k,ref);
        }
    }
    static String kind(int k) {return switch(k) {case 5->"invokeVirtual";case 6->"invokeStatic";case 7->"invokeSpecial";case 8->"newInvokeSpecial";case 9->"invokeInterface";default->"fieldHandle";};}
    static void className(String n,boolean array) throws Exception {
        if(array&&n.startsWith("[")){type(n);return;}
        need(!n.isEmpty()&&!n.startsWith("/")&&!n.endsWith("/")&&!n.contains("//"),"BAD_CLASS_NAME");
        for(char c:n.toCharArray())need(".;[\u0000".indexOf(c)<0,"BAD_CLASS_NAME");
    }
    static void memberName(String n,boolean method) throws Exception {
        if(method&&(n.equals("<init>")||n.equals("<clinit>")))return;
        need(!n.isEmpty(),"EMPTY_MEMBER_NAME");for(char c:n.toCharArray())need((method?".;[/<>\u0000":".;[/\u0000").indexOf(c)<0,"BAD_MEMBER_NAME");
    }
    static String type(String d) throws Exception {int[] p={0};String t=typeAt(d,p,false);need(p[0]==d.length(),"BAD_FIELD_DESCRIPTOR");return t;}
    static String typeAt(String d,int[] p,boolean allowVoid) throws Exception {
        need(p[0]<d.length(),"TRUNCATED_DESCRIPTOR");int start=p[0];char c=d.charAt(p[0]++);
        if("BCDFIJSZ".indexOf(c)>=0 || allowVoid&&c=='V')return d.substring(start,p[0]);
        if(c=='L') {int end=d.indexOf(';',p[0]);need(end>p[0],"BAD_OBJECT_DESCRIPTOR");className(d.substring(p[0],end),false);p[0]=end+1;return d.substring(start,p[0]);}
        if(c=='[') {int dim=1;while(p[0]<d.length()&&d.charAt(p[0])=='['){p[0]++;dim++;}need(dim<=255,"ARRAY_DIMENSION_BOUND");typeAt(d,p,false);return d.substring(start,p[0]);}
        throw new Problem("BAD_DESCRIPTOR_TYPE");
    }
    static List<String> types(String d) throws Exception {
        need(d.startsWith("("),"BAD_METHOD_DESCRIPTOR");int[] p={1};List<String> t=new ArrayList<>();int slots=0;
        while(p[0]<d.length()&&d.charAt(p[0])!=')'){String x=typeAt(d,p,false);t.add(x);slots+=width(x);}
        need(slots<=255&&p[0]<d.length()&&d.charAt(p[0]++)==')',"BAD_PARAMETER_DESCRIPTOR");t.add(typeAt(d,p,true));need(p[0]==d.length(),"TRAILING_DESCRIPTOR");return t;
    }
    static int width(String t) {return t.equals("J")||t.equals("D")?2:t.equals("V")?0:1;}
    static String category(String t) {return t.startsWith("L")||t.startsWith("[")?"R":"BCSZ".contains(t)?"I":t;}
    static class Method {
        Decl decl; byte[] code; int fileOffset,maxStack,maxLocals,handlers; TreeMap<Integer,Integer> lines=new TreeMap<>();
        String line(int pc) {var e=lines.floorEntry(pc);return e==null?"":String.valueOf(e.getValue());}
    }
    static class Parsed {
        int byteSize;Pool cp; Cls cls=new Cls(); List<Method> methods=new ArrayList<>(); List<Boot> boots=new ArrayList<>();
    }
    static Parsed parse(byte[] raw,String entry) throws Exception {
        Bytes in=new Bytes(raw);need(in.i4()==0xcafebabe,"BAD_CLASS_MAGIC");int minor=in.u2(),major=in.u2();need(major>=45&&major<=65&&(major<56||minor==0||minor==65535),"UNSUPPORTED_CLASS_VERSION");
        Parsed p=new Parsed();p.byteSize=raw.length;Pool cp=p.cp=new Pool(in);Cls c=p.cls;c.entry=entry;c.hash=sha(raw);c.access=in.u2();c.name=cp.cls(in.u2());int su=in.u2();c.parent=su==0?"":cp.cls(su);c.interfaces=new ArrayList<>();
        for(int n=in.u2();n>0;n--)c.interfaces.add(cp.cls(in.u2()));
        className(c.name,false);if(!c.parent.isEmpty())className(c.parent,false);for(String iface:c.interfaces)className(iface,false);
        for(int n=in.u2();n>0;n--) {in.u2();memberName(cp.utf(in.u2()),false);type(cp.utf(in.u2()));skipAttrs(in,cp);}
        for(int n=in.u2();n>0;n--) {
            Method m=new Method();int access=in.u2();String name=cp.utf(in.u2()),desc=cp.utf(in.u2());memberName(name,true);types(desc);
            for(int a=in.u2();a>0;a--) {
                String attr=cp.utf(in.u2());Bytes b=in.slice(in.length());
                if(attr.equals("Code")) {
                    need(m.code==null,"DUPLICATE_CODE");m.maxStack=b.u2();m.maxLocals=b.u2();int len=b.length();need(len>0&&len<=65535,"CODE_LENGTH_BOUND");Bytes code=b.slice(len);m.fileOffset=code.p;m.code=Arrays.copyOfRange(code.b,code.p,code.end);
                    m.handlers=b.u2();for(int h=0;h<m.handlers;h++){int start=b.u2(),end=b.u2(),handler=b.u2(),catchType=b.u2();need(start<end&&end<=len&&handler<len,"BAD_HANDLER_RANGE");if(catchType!=0)cp.cls(catchType);}
                    for(int ca=b.u2();ca>0;ca--) {String an=cp.utf(b.u2());Bytes ab=b.slice(b.length());if(an.equals("LineNumberTable")){for(int l=ab.u2();l>0;l--){int pc=ab.u2(),line=ab.u2();need(pc<len,"BAD_LINE_OFFSET");m.lines.put(pc,line);}ab.done();}}
                    b.done();
                }
            }
            need((m.code!=null)==((access&0x500)==0),"CODE_ACCESS_MISMATCH");m.decl=new Decl(name,desc,access,m.code!=null,m.code==null?0:m.code.length);need(c.methods.put(key(name,desc),m.decl)==null,"DUPLICATE_METHOD");p.methods.add(m);
        }
        boolean bootstrap=false;
        for(int n=in.u2();n>0;n--) {
            String an=cp.utf(in.u2());Bytes ab=in.slice(in.length());if(an.equals("BootstrapMethods")) {
                need(!bootstrap,"DUPLICATE_BOOTSTRAPS");bootstrap=true;for(int b=ab.u2();b>0;b--){int h=ab.u2();cp.handle(h);int[] a=new int[ab.u2()];for(int j=0;j<a.length;j++){a[j]=ab.u2();cp.tag(a[j]);}p.boots.add(new Boot(h,a));}ab.done();
            }
        }
        in.done();for(int i=1;i<cp.tags.length;i++)if(cp.tags[i]==17||cp.tags[i]==18)need(cp.pair(i)[0]<p.boots.size(),"MISSING_BOOTSTRAP");return p;
    }
    static void skipAttrs(Bytes b,Pool cp) throws Exception {for(int a=b.u2();a>0;a--){cp.utf(b.u2());b.slice(b.length());}}
    record Ins(int pc,int op,int next,int operand,int extra,int[] targets) {}
    static TreeMap<Integer,Ins> decode(byte[] code,Pool cp) throws Exception {
        TreeMap<Integer,Ins> map=new TreeMap<>();Bytes b=new Bytes(code);
        while(b.p<b.end) {
            int pc=b.p,op=b.u1(),arg=0,extra=0;int[] targets=new int[0];
            if(op==16)arg=(byte)b.u1();else if(op==17)arg=(short)b.u2();
            else if(op==18){arg=b.u1();cp.tag(arg);}else if(op==19||op==20||op>=178&&op<=184||op==187||op==189||op==192||op==193){arg=b.u2();cp.tag(arg);}
            else if(op>=21&&op<=25||op>=54&&op<=58||op==169||op==188)arg=b.u1();
            else if(op==132){arg=b.u1();extra=(byte)b.u1();}
            else if(op>=153&&op<=168||op==198||op==199)targets=new int[]{pc+(short)b.u2()};
            else if(op==200||op==201)targets=new int[]{pc+b.i4()};
            else if(op==185||op==186){arg=b.u2();extra=b.u1();int z=b.u1();need(z==0&&(op!=186||extra==0),"BAD_INVOKE_PADDING");cp.expect(arg,op==186?18:11);}
            else if(op==197){arg=b.u2();extra=b.u1();cp.expect(arg,7);need(extra>0,"BAD_MULTIANEWARRAY");}
            else if(op==196){int sub=b.u1();need(sub>=21&&sub<=25||sub>=54&&sub<=58||sub==132||sub==169,"BAD_WIDE_OPCODE");arg=b.u2();extra=sub;if(sub==132)b.u2();}
            else if(op==170||op==171) {
                while(b.p%4!=0)need(b.u1()==0,"BAD_SWITCH_PADDING");int def=pc+b.i4();List<Integer> ts=new ArrayList<>();ts.add(def);
                if(op==170){int low=b.i4(),high=b.i4();long n=(long)high-low+1;need(n>=1&&n<=16384,"TABLESWITCH_BOUND");for(int i=0;i<n;i++)ts.add(pc+b.i4());}
                else {int n=b.i4();need(n>=0&&n<=8192,"LOOKUPSWITCH_BOUND");int last=0;for(int i=0;i<n;i++){int k=b.i4();need(i==0||k>last,"UNSORTED_LOOKUPSWITCH");last=k;ts.add(pc+b.i4());}}
                targets=ts.stream().mapToInt(Integer::intValue).toArray();
            } else need(op>=0&&op<=201,"RESERVED_OPCODE");
            map.put(pc,new Ins(pc,op,b.p,arg,extra,targets));
        }
        for(Ins i:map.values())for(int t:i.targets)need(map.containsKey(t),"BRANCH_NOT_INSTRUCTION_BOUNDARY");return map;
    }
    record Link(int pc,int cp,int bootstrap,Handle handle,String returnType,String declarationStatus) {}
    record V(String type,String fact,Object value,String reason) {
        int width() {return EventRegistrationFlow.width(type);}
    }
    static V unknown(String type,String why) {return new V(category(type),"UNKNOWN",null,why);}
    static V integer(int n) {return new V("I","INT",n,"");}
    static V merge(V a,V b) {
        if(Objects.equals(a,b))return a;
        if(a==null||b==null||!a.type.equals(b.type))return null;
        return unknown(a.type,"MERGE_CONFLICT_OR_UNKNOWN");
    }
    static class Frame {
        final V[] locals; final ArrayList<V> stack=new ArrayList<>(); final int maxStack;
        Frame(int l,int s) {locals=new V[l];maxStack=s;}
        Frame(Frame f) {locals=f.locals.clone();stack.addAll(f.stack);maxStack=f.maxStack;}
        void push(V v) throws Exception {need(v!=null,"INCOMPLETE_FRAME_VALUE");stack.add(v);int slots=0;for(V x:stack)slots+=x.width();need(slots<=maxStack,"MAX_STACK_EXCEEDED");}
        V pop(String t) throws Exception {need(!stack.isEmpty(),"STACK_UNDERFLOW");V v=stack.removeLast();need(v.type.equals(category(t)),"STACK_CATEGORY_MISMATCH");return v;}
        List<V> group(int slots) throws Exception {
            ArrayList<V> a=new ArrayList<>();int n=0;while(n<slots){need(!stack.isEmpty(),"STACK_UNDERFLOW");V v=stack.removeLast();n+=v.width();a.addFirst(v);}need(n==slots,"CATEGORY2_SPLIT");return a;
        }
        void store(int i,V v) throws Exception {
            need(i>=0&&i+v.width()<=locals.length,"LOCAL_INDEX_BOUND");
            if(i>0&&locals[i-1]!=null&&locals[i-1].width()==2)locals[i-1]=null;
            if(locals[i]!=null&&locals[i].width()==2&&i+1<locals.length)locals[i+1]=null;
            locals[i]=v;if(v.width()==2){if(locals[i+1]!=null&&locals[i+1].width()==2&&i+2<locals.length)locals[i+2]=null;locals[i+1]=null;}
        }
        V load(int i,String t) throws Exception {need(i>=0&&i<locals.length&&locals[i]!=null,"UNINITIALIZED_OR_MERGED_LOCAL");V v=locals[i];need(v.type.equals(category(t))&&i+v.width()<=locals.length,"LOCAL_CATEGORY_MISMATCH");if(v.width()==2)need(locals[i+1]==null,"BROKEN_CATEGORY2_LOCAL");return v;}
        boolean join(Frame other) throws Exception {
            need(stack.size()==other.stack.size(),"MERGE_STACK_HEIGHT_MISMATCH");boolean changed=false;
            for(int i=0;i<stack.size();i++){V v=merge(stack.get(i),other.stack.get(i));need(v!=null,"MERGE_STACK_CATEGORY_MISMATCH");if(!v.equals(stack.get(i))){stack.set(i,v);changed=true;}}
            for(int i=0;i<locals.length;i++){V v=merge(locals[i],other.locals[i]);if(!Objects.equals(v,locals[i])){locals[i]=v;changed=true;}}
            return changed;
        }
    }
    static V literal(Parsed p,Ins i,Model model) throws Exception {
        Pool cp=p.cp;int tag=cp.tag(i.operand);need(i.op==20 ? tag==5||tag==6||tag==17 : tag!=5&&tag!=6,"LDC_WIDTH_MISMATCH");
        return switch(tag) {
            case 3 -> integer((Integer)cp.v[i.operand]);
            case 4 -> unknown("F","NUMERIC_NON_PRIORITY");case 5 -> unknown("J","NUMERIC_NON_PRIORITY");case 6 -> unknown("D","NUMERIC_NON_PRIORITY");
            case 8 -> unknown("R","STRING_REDACTED");
            case 7 -> {
                String name=cp.cls(i.operand);String element=name;while(element.startsWith("["))element=element.substring(1);if(element.startsWith("L")&&element.endsWith(";"))element=element.substring(1,element.length()-1);
                boolean primitive=name.startsWith("[")&&element.length()==1;
                List<Cls> cs=model.owners.getOrDefault(element,List.of());
                if(primitive || element.equals(p.cls.name) || cs.size()==1&&!model.invalidEntries.contains(cs.getFirst().entry))yield new V("R","CLASS",name,"");
                if(cs.size()==1&&model.invalidEntries.contains(cs.getFirst().entry))yield unknown("R","UNVERIFIED_LITERAL_CLASS");
                yield unknown("R",cs.isEmpty()?"EXTERNAL_CLASS_LITERAL":"AMBIGUOUS_CLASS_LITERAL_PHYSICAL_ENTRY");
            }
            case 15,16 -> unknown("R","METHOD_HANDLE_OR_TYPE_NOT_CALLBACK");
            case 17 -> {String t=type(cp.dynamic(i.operand).desc);need(width(t)==(i.op==20?2:1),"CONDY_WIDTH_MISMATCH");yield unknown(t,"UNSUPPORTED_DYNAMIC_CONSTANT");}
            default -> throw new Problem("UNSUPPORTED_LDC_KIND");
        };
    }
    static V lambda(Parsed p,Method m,Ins i,Model model) throws Exception {
        Pool cp=p.cp;Ref indy=cp.dynamic(i.operand);List<String> ts=types(indy.desc);String ret=ts.getLast();
        if(!category(ret).equals("R"))return unknown(ret,"NON_REFERENCE_INVOKEDYNAMIC");
        try {
            int bi=cp.pair(i.operand)[0];Boot b=p.boots.get(bi);Handle h=cp.handle(b.handle);Ref r=h.ref;
            need(h.kind==6&&r.owner.equals("java/lang/invoke/LambdaMetafactory")&&((r.name.equals("metafactory")&&r.desc.equals(META))||(r.name.equals("altMetafactory")&&r.desc.equals(ALT))),"NON_EXACT_LAMBDA_METAFACTORY");
            int[] a=b.args;need(a.length>=3,"MALFORMED_LAMBDA_ARGUMENTS");cp.expect(a[0],16);cp.expect(a[1],15);cp.expect(a[2],16);
            if(r.name.equals("metafactory"))need(a.length==3,"MALFORMED_METAFACTORY_ARITY");
            else {
                need(a.length>=4,"MALFORMED_ALT_METAFACTORY");cp.expect(a[3],3);int flags=(Integer)cp.v[a[3]],at=4;need((flags&~7)==0,"UNSUPPORTED_ALT_FLAGS");
                for(int flag:new int[]{2,4})if((flags&flag)!=0){need(at<a.length,"TRUNCATED_ALT_ARGUMENTS");cp.expect(a[at],3);int count=(Integer)cp.v[a[at++]];need(count>=0&&count<=a.length-at,"ALT_COUNT_BOUND");for(int j=0;j<count;j++)cp.expect(a[at++],flag==2?7:16);}
                need(at==a.length,"TRAILING_ALT_ARGUMENTS");
            }
            Handle impl=cp.handle(a[1]);need(impl.kind>=5,"FIELD_HANDLE_NOT_CALLBACK");
            List<String> it=types(impl.ref.desc);need(impl.kind!=8||it.getLast().equals("V"),"BAD_CONSTRUCTOR_HANDLE");
            String sam=cp.utf(cp.pair(a[0])[0]);
            need(ret.equals(U)&&indy.name.equals("accept")&&sam.equals("(Ljava/lang/Object;)V") || ret.equals(R)&&indy.name.equals("run")&&sam.equals("()V"),"UNSUPPORTED_CALLBACK_INTERFACE");
            Map<String,String> meta=model.lambdas.get(key(p.cls.entry,p.cls.name,m.decl.name,m.decl.desc,i.pc));
            need(meta!=null,"MISSING_EXACT_LAMBDA_SITE_METADATA");
            need(meta.get("cp_index").equals(String.valueOf(i.operand))&&meta.get("bootstrap_index").equals(String.valueOf(bi))&&meta.get("invoked_name").equals(indy.name)&&meta.get("invoked_descriptor").equals(indy.desc)&&meta.get("target_owner").equals(impl.ref.owner)&&meta.get("target_name").equals(impl.ref.name)&&meta.get("target_descriptor").equals(impl.ref.desc)&&meta.get("target_handle_kind").equals(kind(impl.kind))&&meta.get("linkage_status").equals("STATIC_IMPLEMENTATION_HANDLE")&&meta.get("source_site_status").equals("EXACT_SOURCE_CODE_DECLARATION"),"LAMBDA_METADATA_OR_PHYSICAL_BOOTSTRAP_MISMATCH");
            return new V("R","LAMBDA",new Link(i.pc,i.operand,bi,impl,ret,meta.getOrDefault("target_declaration_status","UNRESOLVED")),"");
        } catch(Problem e) {return unknown(ret,e.getMessage());}
    }
    static String localType(int n) {return switch(n){case 0->"I";case 1->"J";case 2->"F";case 3->"D";default->"R";};}
    static void transfer(Parsed p,Method m,Ins i,Frame f,Model model) throws Exception {
        int op=i.op,idx=i.operand;
        if(op==0)return;
        if(op==1){f.push(unknown("R","NULL_VALUE"));return;}
        if(op>=2&&op<=8){f.push(integer(op-3));return;}
        if(op>=9&&op<=15){f.push(unknown(op<=10?"J":op<=13?"F":"D","NUMERIC_NON_PRIORITY"));return;}
        if(op==16||op==17){f.push(integer(idx));return;}
        if(op>=18&&op<=20){f.push(literal(p,i,model));return;}
        if(op>=21&&op<=25){f.push(f.load(idx,localType(op-21)));return;}
        if(op>=26&&op<=45){f.push(f.load((op-26)%4,localType((op-26)/4)));return;}
        if(op>=46&&op<=53){f.pop("I");f.pop("R");f.push(unknown(switch(op){case 47->"J";case 48->"F";case 49->"D";case 50->"R";default->"I";},"ARRAY_ELEMENT_UNKNOWN"));return;}
        if(op>=54&&op<=58){f.store(idx,f.pop(localType(op-54)));return;}
        if(op>=59&&op<=78){f.store((op-59)%4,f.pop(localType((op-59)/4)));return;}
        if(op>=79&&op<=86){f.pop(switch(op){case 80->"J";case 81->"F";case 82->"D";case 83->"R";default->"I";});f.pop("I");f.pop("R");return;}
        if(op==87||op==88){f.group(op==87?1:2);return;}
        if(op>=89&&op<=94){int top=op<=91?1:2,below=switch(op){case 89,92->0;case 90,93->1;default->2;};List<V> a=f.group(top),b=f.group(below);for(V v:a)f.push(v);for(V v:b)f.push(v);for(V v:a)f.push(v);return;}
        if(op==95){List<V>a=f.group(1),b=f.group(1);f.push(a.getFirst());f.push(b.getFirst());return;}
        if(op>=96&&op<=115){String t=localType((op-96)%4);f.pop(t);f.pop(t);f.push(unknown(t,"ARITHMETIC_VALUE_UNSUPPORTED"));return;}
        if(op>=116&&op<=119){String t=localType(op-116);f.pop(t);f.push(unknown(t,"ARITHMETIC_VALUE_UNSUPPORTED"));return;}
        if(op>=120&&op<=131){String t=(op%2==0)?"I":"J";f.pop(op<=125?"I":t);f.pop(t);f.push(unknown(t,"ARITHMETIC_VALUE_UNSUPPORTED"));return;}
        if(op==132){f.load(idx,"I");f.store(idx,unknown("I","IINC_VALUE_UNSUPPORTED"));return;}
        if(op>=133&&op<=147){String from="IIIJJJFFFDDDIII".substring(op-133,op-132),to="JFDIFD IJD IJFIII".replace(" ","").substring(op-133,op-132);f.pop(from);f.push(unknown(to,"CONVERTED_VALUE_UNSUPPORTED"));return;}
        if(op>=148&&op<=152){String t=op==148?"J":op<=150?"F":"D";f.pop(t);f.pop(t);f.push(unknown("I","COMPARISON_VALUE"));return;}
        if(op>=153&&op<=158){f.pop("I");return;}
        if(op>=159&&op<=166){String t=op<=164?"I":"R";f.pop(t);f.pop(t);return;}
        if(op==167||op==200)return;
        if(op==168||op==169||op==201)throw new Problem("UNSUPPORTED_JSR_RET");
        if(op==170||op==171){f.pop("I");return;}
        if(op>=172&&op<=177){String ret=types(m.decl.desc).getLast(),t=op==177?"V":localType(op-172);need(category(ret).equals(t),"RETURN_TYPE_MISMATCH");if(op!=177)f.pop(t);need(f.stack.isEmpty(),"RETURN_INCOMPLETE_FRAME");return;}
        if(op>=178&&op<=181){p.cp.expect(idx,9);Ref r=p.cp.ref(idx);String t=type(r.desc);if(op==179||op==181)f.pop(t);if(op==180||op==181)f.pop("R");if(op==178||op==180)f.push(unknown(t,"FIELD_VALUE_NOT_TRACKED"));return;}
        if(op>=182&&op<=186) {
            Ref r;if(op==186){p.cp.expect(idx,18);r=p.cp.dynamic(idx);}else {p.cp.expect(idx,op==185?11:10,op==183||op==184?11:10);r=p.cp.ref(idx);}
            List<String> ts=types(r.desc);int slots=1;for(int n=ts.size()-2;n>=0;n--){f.pop(ts.get(n));slots+=width(ts.get(n));}if(op!=184&&op!=186)f.pop("R");
            if(op==185)need(i.extra==slots,"INVOKEINTERFACE_SLOT_COUNT");String ret=ts.getLast();
            if(!ret.equals("V"))f.push(op==186?lambda(p,m,i,model):unknown(ret,"INTERPROCEDURAL_RETURN_UNSUPPORTED"));return;
        }
        if(op==187){p.cp.cls(idx);f.push(unknown("R","NEW_OBJECT_NOT_LAMBDA"));return;}
        if(op==188||op==189){if(op==188)need(idx>=4&&idx<=11,"BAD_NEWARRAY_TYPE");else p.cp.cls(idx);f.pop("I");f.push(unknown("R","ARRAY_VALUE_UNKNOWN"));return;}
        if(op==190){f.pop("R");f.push(unknown("I","ARRAY_LENGTH_UNKNOWN"));return;}
        if(op==191){f.pop("R");return;}
        if(op==192){p.cp.cls(idx);V v=f.pop("R");f.push(v);return;}
        if(op==193){p.cp.cls(idx);f.pop("R");f.push(unknown("I","INSTANCEOF_VALUE"));return;}
        if(op==194||op==195){f.pop("R");return;}
        if(op==196){int sub=i.extra;if(sub>=21&&sub<=25)f.push(f.load(idx,localType(sub-21)));else if(sub>=54&&sub<=58)f.store(idx,f.pop(localType(sub-54)));else if(sub==132){f.load(idx,"I");f.store(idx,unknown("I","IINC_VALUE_UNSUPPORTED"));}else throw new Problem("UNSUPPORTED_JSR_RET");return;}
        if(op==197){String name=p.cp.cls(idx);need(name.startsWith("[")&&i.extra<=name.lastIndexOf('[')+1,"BAD_MULTIANEWARRAY_DIMENSIONS");for(int n=0;n<i.extra;n++)f.pop("I");f.push(unknown("R","ARRAY_VALUE_UNKNOWN"));return;}
        if(op==198||op==199){f.pop("R");return;}
        throw new Problem("UNSUPPORTED_OPCODE");
    }
    static class Flow {String status="FIXPOINT_COMPLETE",reason="";int steps,visited;Map<Integer,Frame> frames=new HashMap<>();}
    static Flow flow(Parsed p,Method m,TreeMap<Integer,Ins> ins,Model model) {
        Flow result=new Flow();
        try {
            need(m.handlers==0,"EXCEPTION_FLOW_UNANALYSED");
            need(m.maxLocals<=4096&&m.maxStack<=4096&&(long)ins.size()*(m.maxLocals+m.maxStack+1)<=2_000_000,"FRAME_MEMORY_BOUND");
            Frame initial=new Frame(m.maxLocals,m.maxStack);int slot=0;if((m.decl.access&8)==0)initial.store(slot++,unknown("R","RECEIVER_UNKNOWN"));
            List<String> args=types(m.decl.desc);for(int i=0;i<args.size()-1;i++){String t=args.get(i);initial.store(slot,unknown(t,"PARAMETER_VALUE_UNKNOWN"));slot+=width(t);}
            need(ins.containsKey(0),"MISSING_ENTRY_INSTRUCTION");result.frames.put(0,initial);ArrayDeque<Integer> work=new ArrayDeque<>();Set<Integer> queued=new HashSet<>();work.add(0);queued.add(0);
            while(!work.isEmpty()) {
                int pc=work.removeFirst();queued.remove(pc);need(++result.steps<=MAX_STEPS,"CFG_ITERATION_BOUND");Ins i=ins.get(pc);Frame f=new Frame(result.frames.get(pc));transfer(p,m,i,f,model);
                List<Integer> next=new ArrayList<>();for(int t:i.targets)next.add(t);
                if(!(i.op>=172&&i.op<=177||i.op==191||i.op==167||i.op==200||i.op==170||i.op==171)) {need(ins.containsKey(i.next),"FALLTHROUGH_OUTSIDE_CODE");next.add(i.next);}
                for(int n:next){Frame old=result.frames.get(n);boolean change;if(old==null){result.frames.put(n,new Frame(f));change=true;}else change=old.join(f);if(change&&queued.add(n))work.add(n);}
            }
            result.visited=result.frames.size();
        } catch(Exception e) {result.status="UNRESOLVED_METHOD";result.reason=e instanceof Problem?e.getMessage():"FRAME_ANALYSIS_FAILURE";result.visited=result.frames.size();result.frames.clear();}
        return result;
    }
    static String opcode(int op) {return switch(op){case 182->"invokevirtual";case 183->"invokespecial";case 184->"invokestatic";case 185->"invokeinterface";default->"other";};}
    static int number(String n) throws Exception {try{return Integer.parseInt(n);}catch(NumberFormatException e){throw new Problem("INVALID_CSV_INTEGER");}}
    static Model load(Path dir,Path lambdas,List<Api> apis) throws Exception {
        Model model=new Model(apis);
        try(Csv csv=new Csv(dir.resolve("classes.csv"))) {
            csv.columns("entry","class","super","interfaces","access","sha256");Map<String,String> r;
            while((r=csv.row())!=null){Cls c=new Cls();c.entry=r.get("entry");c.name=r.get("class");c.parent=r.get("super");c.interfaces=r.get("interfaces").isEmpty()?List.of():List.of(r.get("interfaces").split(";",-1));c.hash=r.get("sha256");c.access=Integer.decode(r.get("access"));model.add(c);need(model.entries.size()<=250_000,"CLASS_COUNT_BOUND");}
        }
        try(Csv csv=new Csv(dir.resolve("methods.csv"))) {
            csv.columns("entry","class","name","descriptor","access","has_code","code_bytes");Map<String,String> r;int count=0;
            while((r=csv.row())!=null){need(++count<=1_000_000,"METHOD_COUNT_BOUND");Cls c=model.entries.get(r.get("entry"));need(c!=null&&c.name.equals(r.get("class")),"METHOD_CLASS_JOIN_MISMATCH");String d=r.get("descriptor");types(d);need(Set.of("true","false").contains(r.get("has_code")),"INVALID_HAS_CODE");boolean code=r.get("has_code").equals("true");Decl m=new Decl(r.get("name"),d,Integer.decode(r.get("access")),code,code?number(r.get("code_bytes")):0);need(c.methods.put(key(m.name,m.desc),m)==null,"DUPLICATE_METHOD_INDEX");}
        }
        try(Csv csv=new Csv(lambdas)) {
            csv.columns("entry","source_class","source_method","source_descriptor","offset","cp_index","bootstrap_index","invoked_name","invoked_descriptor","target_owner","target_name","target_descriptor","target_handle_kind","source_site_status","linkage_status");Map<String,String> r;
            while((r=csv.row())!=null){need(model.lambdas.size()<500_000,"LAMBDA_SITE_BOUND");String k=key(r.get("entry"),r.get("source_class"),r.get("source_method"),r.get("source_descriptor"),number(r.get("offset")));need(model.lambdas.put(k,r)==null,"DUPLICATE_LAMBDA_SITE");}
        }
        return model;
    }
    static byte[] classBytes(ZipFile zip,ZipEntry e) throws Exception {need(e.getSize()<=MAX_CLASS,"CLASS_SIZE_BOUND");try(InputStream in=zip.getInputStream(e)){byte[] b=in.readNBytes(MAX_CLASS+1);need(b.length<=MAX_CLASS,"CLASS_SIZE_BOUND");return b;}}
    static void validate(Parsed p,Cls c) throws Exception {
        need(c!=null&&p.cls.hash.equals(c.hash)&&p.cls.name.equals(c.name)&&p.cls.parent.equals(c.parent)&&p.cls.interfaces.equals(c.interfaces)&&p.cls.access==c.access&&p.cls.methods.equals(c.methods),"ORIGINAL_JAR_INDEX_DECLARATION_MISMATCH");
    }
    static Map<String,String> verifyArchive(Path jar,Model model) throws Exception {
        Map<String,String> bad=new TreeMap<>();Set<String> seen=new HashSet<>();
        try(ZipFile zip=new ZipFile(jar.toFile())) {
            for(ZipEntry e:Collections.list(zip.entries()))if(!e.isDirectory()&&e.getName().endsWith(".class")) {
                need(seen.add(e.getName()),"DUPLICATE_PHYSICAL_ARCHIVE_ENTRY");byte[] b=classBytes(zip,e);Cls c=model.entries.get(e.getName());need(c!=null&&c.hash.equals(sha(b)),"ORIGINAL_JAR_CLASS_HASH_MISMATCH");
                Parsed p;try {p=parse(b,e.getName());}catch(Exception ex){bad.put(e.getName(),ex instanceof Problem?ex.getMessage():"CLASS_PARSE_FAILURE");continue;}validate(p,c);
            }
        }
        need(seen.equals(model.entries.keySet()),"JAR_INDEX_CLASS_COVERAGE_MISMATCH");model.invalidEntries.addAll(bad.keySet());return bad;
    }
    static class Tables implements AutoCloseable {
        final Map<String,BufferedWriter>w=new LinkedHashMap<>();final Map<String,Long> counts=new TreeMap<>();
        Tables(Path stage) throws Exception {for(var e:HEADERS.entrySet()){BufferedWriter b=Files.newBufferedWriter(stage.resolve(e.getKey()),StandardCharsets.UTF_8);w.put(e.getKey(),b);b.write(e.getValue());b.write('\n');}}
        void put(String name,Object... cells) throws Exception {need(cells.length==HEADERS.get(name).split(",").length,"INTERNAL_OUTPUT_WIDTH");row(w.get(name),cells);counts.merge(name,1L,Long::sum);}
        public void close() throws IOException {for(Writer b:w.values())b.close();}
    }
    static void inventory(Path dir,Model model,Tables tables) throws Exception {
        try(Csv csv=new Csv(dir.resolve("references.csv"))) {
            csv.columns("entry","source_class","source_method","source_descriptor","offset","opcode","kind","cp_index","target_owner","target_name","target_descriptor","line");Map<String,String> r;
            while((r=csv.row())!=null) {
                model.referenceRows++;
                if(!model.shapes.containsKey(key(r.get("target_name"),r.get("target_descriptor"))))continue;
                String op=r.get("opcode");if(!Set.of("invokevirtual","invokespecial","invokestatic","invokeinterface").contains(op))continue;
                Cls context=model.entries.get(r.get("entry"));need(context!=null&&context.name.equals(r.get("source_class")),"REFERENCE_CLASS_JOIN_MISMATCH");
                Ref target=new Ref(r.get("target_owner"),r.get("target_name"),r.get("target_descriptor"));Resolution res=model.resolve(target.owner,target.name,target.desc,op,context);
                int pc=number(r.get("offset")),cp=number(r.get("cp_index"));
                tables.put("api-candidates.csv",context.entry,context.name,r.get("source_method"),r.get("source_descriptor"),pc,target.owner,target.name,target.desc,res.status,res.declaration==null?"":res.declaration.entry,res.declaration==null?"":res.declaration.name,res.path);
                if(res.api==null&&(res.status.equals("OTHER_EXACT_DECLARATION")||res.status.equals("NO_CATALOG_DECLARATION")))continue;
                Site s=new Site(context.entry,context.name,r.get("source_method"),r.get("source_descriptor"),pc,cp,op,target,res);s.line=r.get("line");need(model.sites.put(s.id(),s)==null,"DUPLICATE_REGISTRATION_REFERENCE_SITE");need(model.sites.size()<=500_000,"REGISTRATION_SITE_BOUND");
            }
        }
    }
    static void bind(Site s,Frame frame) throws Exception {
        Api a=s.resolution.api;if(a==null){s.status="UNRESOLVED_API_HIERARCHY";s.reason=s.resolution.status;return;}
        Frame f=new Frame(frame);List<String> ts=types(s.target.desc);V[] args=new V[ts.size()-1];for(int j=args.length-1;j>=0;j--)args[j]=f.pop(ts.get(j));if(!s.opcode.equals("invokestatic"))f.pop("R");
        s.cv=args[a.ci];s.lv=args[a.li];s.pv=a.pi<0?null:args[a.pi];
        if(s.lv.fact.equals("LAMBDA")&&!((Link)s.lv.value).returnType.equals(ts.get(a.li)))s.lv=unknown("R","CALLBACK_INTERFACE_MISMATCH");
        boolean cc=s.cv.fact.equals("CLASS"),lc=s.lv.fact.equals("LAMBDA");s.status=cc&&lc?"PROVEN_STATIC_ARGUMENT_BINDING":"UNRESOLVED_ARGUMENTS";
        s.reason=cc&&lc?"UNIQUE_INVARIANT_ARGUMENTS_AT_CFG_FIXPOINT":(!cc?"CLASS:"+s.cv.reason:"")+(!cc&&!lc?";":"")+(!lc?"CALLBACK:"+s.lv.reason:"");
    }
    static void emitSite(Tables t,Site s) throws Exception {
        Api a=s.resolution.api;Cls dc=s.resolution.declaration;Link l=s.lv!=null&&s.lv.fact.equals("LAMBDA")?(Link)s.lv.value:null;
        List<Object> r=new ArrayList<>(List.of(s.entry,s.owner,s.method,s.desc,s.pc,s.line,s.opcode,s.cp,s.target.owner,s.target.name,s.target.desc,a==null?"UNRESOLVED_CATALOG_CANDIDATE":a.operation,a==null?"":a.alias,s.resolution.status,dc==null?"":dc.entry,dc==null?"":dc.name,dc==null?"":s.target.name,dc==null?"":s.target.desc,s.resolution.path,a==null?"":a.ci,a==null?"":a.li,a==null||a.pi<0?"":a.pi,
            s.cv!=null&&s.cv.fact.equals("CLASS")?s.cv.value:"",s.cv!=null&&s.cv.fact.equals("CLASS")?"EXACT_INTERNAL_CLASS_LITERAL":"UNRESOLVED",s.cv==null?s.reason:s.cv.reason,l==null?"UNRESOLVED":"EXACT_LAMBDA_PRODUCER",s.lv==null?s.reason:s.lv.reason,l==null?"":l.pc,l==null?"":l.cp,l==null?"":l.bootstrap,l==null?"":l.handle.ref.owner,l==null?"":l.handle.ref.name,l==null?"":l.handle.ref.desc,l==null?"":kind(l.handle.kind),l==null?"":l.declarationStatus,
            a!=null&&a.pi>=0&&s.pv!=null&&s.pv.fact.equals("INT")?s.pv.value:"",a!=null&&a.pi<0?"NO_EXPLICIT_PRIORITY_ARGUMENT":s.pv!=null&&s.pv.fact.equals("INT")?"EXACT_PRIORITY_ARGUMENT":"UNRESOLVED",s.status,s.reason));
        for(String flag:FLAGS)r.add("false");t.put("registration-sites.csv",r.toArray());
        if(!s.status.equals("PROVEN_STATIC_ARGUMENT_BINDING"))t.put("boundaries.csv",s.entry,s.owner,s.method,s.desc,s.pc,"REGISTRATION_SITE",s.reason);
    }
    static void process(Parsed p,Model model,Tables t,Map<String,Long> stats) throws Exception {
        Map<String,List<Site>> byMethod=new HashMap<>();for(Site s:model.sites.values())if(s.entry.equals(p.cls.entry))byMethod.computeIfAbsent(key(s.method,s.desc),k->new ArrayList<>()).add(s);
        long siteCount=0,codeCount=0;
        for(Method m:p.methods) {
            List<Site> sites=byMethod.getOrDefault(key(m.decl.name,m.decl.desc),new ArrayList<>());Flow f=new Flow();TreeMap<Integer,Ins> ins=new TreeMap<>();
            if(m.code==null)f.status="NO_CODE";
            else {
                codeCount++;
                try {
                    ins=decode(m.code,p.cp);
                    for(Ins i:ins.values())if(i.op>=182&&i.op<=185) {
                        Ref r=p.cp.ref(i.operand);Resolution res=model.resolve(r.owner,r.name,r.desc,opcode(i.op),p.cls);
                        if(res.api!=null || model.shapes.containsKey(key(r.name,r.desc))&&!(res.status.equals("OTHER_EXACT_DECLARATION")||res.status.equals("NO_CATALOG_DECLARATION"))) {
                            String id=key(p.cls.entry,m.decl.name,m.decl.desc,i.pc);Site s=model.sites.get(id);
                            if(s==null){s=new Site(p.cls.entry,p.cls.name,m.decl.name,m.decl.desc,i.pc,i.operand,opcode(i.op),r,res);model.sites.put(id,s);sites.add(s);stats.merge("original_only_sites",1L,Long::sum);}
                            need(s.target.equals(r)&&s.cp==i.operand&&s.opcode.equals(opcode(i.op)),"REFERENCE_ORIGINAL_CODE_MISMATCH");s.original=true;s.line=m.line(i.pc);
                        }
                    }
                    f=flow(p,m,ins,model);
                }catch(Exception e){f.status="UNRESOLVED_METHOD";f.reason=e instanceof Problem?e.getMessage():"CODE_DECODE_FAILURE";f.frames.clear();}
            }
            for(Site s:sites) {
                if(!s.original){s.reason="STATIC_INDEX_SITE_NOT_CONFIRMED_IN_ORIGINAL_CODE";s.status="UNANALYSED_STATIC_SITE";}
                else if(!f.status.equals("FIXPOINT_COMPLETE")){s.reason=f.reason;s.status="UNRESOLVED_METHOD";}
                else if(!f.frames.containsKey(s.pc)){s.reason="NO_ENTRY_REACHABLE_NORMAL_CFG_FRAME";s.status="UNREACHABLE_STATIC_SITE";}
                else try {bind(s,f.frames.get(s.pc));}catch(Exception e){s.cv=s.lv=s.pv=null;s.status="UNRESOLVED_FRAME";s.reason="INCOMPLETE_INVOCATION_ARGUMENT_FRAME";}
                stats.merge("site:"+s.status,1L,Long::sum);
            }
            siteCount+=sites.size();stats.merge("method:"+f.status,1L,Long::sum);if(!f.reason.isEmpty())stats.merge("boundary:"+f.reason,1L,Long::sum);
            stats.merge("methods_attempted",1L,Long::sum);stats.merge("instructions_decoded",(long)ins.size(),Long::sum);stats.merge("instructions_with_final_frames",(long)f.frames.size(),Long::sum);
            t.put("method-coverage.csv",p.cls.entry,p.cls.name,m.decl.name,m.decl.desc,m.code!=null,ins.size(),sites.size(),f.status,f.visited,f.steps,f.reason);
            if(!f.reason.isEmpty())t.put("boundaries.csv",p.cls.entry,p.cls.name,m.decl.name,m.decl.desc,"","METHOD",f.reason);
        }
        t.put("class-coverage.csv",p.cls.entry,p.cls.name,p.cls.hash,p.byteSize,"PARSED_AND_INDEX_MATCHED",p.methods.size(),codeCount,siteCount,"");
    }
    static Map<String,String> fingerprints(Map<String,Path> paths) throws Exception {Map<String,String> h=new TreeMap<>();for(var e:paths.entrySet()){need(Files.isRegularFile(e.getValue()),"INPUT_NOT_REGULAR_FILE");h.put(e.getKey(),sha(e.getValue()));}return h;}
    static void unchanged(Map<String,Path> paths,Map<String,String> hashes) throws Exception {need(fingerprints(paths).equals(hashes),"INPUT_CHANGED_DURING_ANALYSIS");}
    static void preflight(Path out,Collection<Path> inputs) throws Exception {
        noRedirect(out);List<Path> outputs=OUTPUTS.stream().map(out::resolve).toList();
        for(Path input:inputs)need(!input.toRealPath().startsWith(out),"INPUT_INSIDE_OUTPUT");
        for(int i=0;i<outputs.size();i++) {
            Path p=outputs.get(i);noRedirect(p);if(!Files.exists(p,LinkOption.NOFOLLOW_LINKS))continue;
            need(Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS),"OUTPUT_NOT_REGULAR_FILE");
            for(Path input:inputs)need(!Files.isSameFile(p,input),"OUTPUT_ALIASES_INPUT");
            for(int j=0;j<i;j++)if(Files.exists(outputs.get(j)))need(!Files.isSameFile(p,outputs.get(j)),"OUTPUTS_ALIAS_EACH_OTHER");
        }
    }
    static Map<String,Long> analyze(Path jar,Path dir,Path lambdas,Path out,List<Api> apis) throws Exception {
        Map<String,Path> inputs=new TreeMap<>();inputs.put("original.jar",jar);inputs.put("lambda-sites.csv",lambdas);
        for(String n:List.of("classes.csv","methods.csv","references.csv"))inputs.put("bytecode/"+n,dir.resolve(n));
        preflight(out,inputs.values());Map<String,String> hashes=fingerprints(inputs);Model model=load(dir,lambdas,apis);Map<String,String> bad=verifyArchive(jar,model);
        Files.createDirectories(out);Path stage=Files.createTempDirectory(out,".stage-");Map<String,Long> stats=new TreeMap<>();Map<String,Long> rows;
        try {
            try(Tables tables=new Tables(stage)) {
                inventory(dir,model,tables);
                for(Api a:apis) {
                    List<Cls> cs=model.owners.getOrDefault(a.owner,List.of());Cls c=cs.size()==1?cs.getFirst():null;Decl d=c==null?null:c.methods.get(key(a.name,a.desc));
                    tables.put("api-declarations.csv",a.alias,a.operation,a.owner,a.name,a.desc,a.ci,a.li,a.pi<0?"":a.pi,c==null?"MISSING_OR_AMBIGUOUS_OWNER":d==null?"DECLARATION_ABSENT":model.invalidEntries.contains(c.entry)?"UNVERIFIED_CLASS":(d.access&8)!=0?"STATIC_API_REJECTED":"EXACT_ORIGINAL_DECLARATION",c==null?"":c.entry,d==null?"":String.format(Locale.ROOT,"0x%04x",d.access));
                }
                try(ZipFile zip=new ZipFile(jar.toFile())) {
                    List<? extends ZipEntry> es=Collections.list(zip.entries());es.sort(Comparator.comparing(ZipEntry::getName));
                    for(ZipEntry e:es)if(!e.isDirectory()&&e.getName().endsWith(".class")) {
                        Cls c=model.entries.get(e.getName());stats.merge("classes_attempted",1L,Long::sum);
                        if(bad.containsKey(e.getName())) {
                            String reason=bad.get(e.getName());stats.merge("classes_failed",1L,Long::sum);tables.put("class-coverage.csv",c.entry,c.name,c.hash,e.getSize(),"FAILED_CLASS",c.methods.size(),"","",reason);
                            tables.put("boundaries.csv",c.entry,c.name,"","","","CLASS",reason);
                            for(Decl d:c.methods.values().stream().sorted(Comparator.comparing(x->key(x.name,x.desc))).toList()){tables.put("method-coverage.csv",c.entry,c.name,d.name,d.desc,d.code,"","","CLASS_FAILED",0,0,reason);stats.merge("methods_attempted",1L,Long::sum);stats.merge("method:CLASS_FAILED",1L,Long::sum);}
                            for(Site s:model.sites.values())if(s.entry.equals(c.entry)){s.reason=reason;s.status="CLASS_FAILED";stats.merge("site:CLASS_FAILED",1L,Long::sum);}
                        } else {Parsed p=parse(classBytes(zip,e),e.getName());validate(p,c);process(p,model,tables,stats);}
                    }
                }
                for(Site s:model.sites.values())emitSite(tables,s);
                for(Site s:model.sites.values()) {
                    // Count every retained recognized site, including structurally failed classes.
                    if(s.resolution.api!=null){stats.merge("operation:"+s.resolution.api.operation,1L,Long::sum);stats.merge("api:"+s.resolution.api.alias,1L,Long::sum);if(s.status.equals("PROVEN_STATIC_ARGUMENT_BINDING"))stats.merge("proven_api:"+s.resolution.api.alias,1L,Long::sum);}
                    if(!s.status.equals("PROVEN_STATIC_ARGUMENT_BINDING"))stats.merge("site_reason:"+s.reason,1L,Long::sum);
                    if(s.cv!=null&&s.cv.fact.equals("CLASS"))stats.merge("exact_class_arguments",1L,Long::sum);
                    if(s.lv!=null&&s.lv.fact.equals("LAMBDA"))stats.merge("exact_callback_arguments",1L,Long::sum);
                    if(s.pv!=null&&s.pv.fact.equals("INT"))stats.merge("exact_priority_arguments",1L,Long::sum);
                }
                stats.put("registration_rows",(long)model.sites.size());stats.put("recognized_api_sites",model.sites.values().stream().filter(s->s.resolution.api!=null).count());stats.put("unresolved_api_candidates",model.sites.values().stream().filter(s->s.resolution.api==null).count());
                stats.putIfAbsent("original_only_sites",0L);stats.put("index_only_unconfirmed_sites",model.sites.values().stream().filter(s->!s.original).count());
                stats.put("reference_rows_streamed",model.referenceRows);stats.put("lambda_metadata_sites",(long)model.lambdas.size());stats.put("classes_failed",(long)bad.size());rows=new TreeMap<>(tables.counts);
            }
            unchanged(inputs,hashes);
            String guide="# Event registration argument flow\n\nOriginal JVM Code; normal-CFG invariant static argument evidence only. No class loading or target execution. Every runtime proof flag is false.\n\n"+
                "Regenerate from fabric-mod with full JDK 21:\n\n```sh\njava -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --jar ../lunar-original.jar --bytecode-dir build/deobfuscation/bytecode --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output "+BASE+"\njava tools/deobfuscation/EventRegistrationFlow.java --self-test\n```\n\n"+
                "See tools/deobfuscation/EVENT-REGISTRATION-FLOW.md for schemas, exact APIs, test boundaries and interpretation. Deploy by copying this directory; verify SHA256SUMS on Linux.\n\n"+
                "registration-sites.csv retains recognized calls and unresolved catalog-shaped hierarchy candidates. api-candidates.csv additionally retains exact unrelated/shadowing declarations. method-coverage.csv and class-coverage.csv cover the entire supplied archive/index, including failures and zero-site methods. boundaries.csv records method and site reasons.\n\n"+
                "Methods with any exception handler are entirely unresolved. Unknown locals/parameters/fields/arrays/interprocedural returns, differing merges, unsupported operations, frame/iteration bounds, unvisited sites, ambiguous physical hierarchy and external Class literals are never filled by adjacency. Priority is exported only from an exact catalog priority argument; no inferred default. Strings are always unknown/redacted. Lambda identity includes physical source entry, method, producer pc, CP and bootstrap index, cross-checked with the supplied lambda table. Captured values, JVM linkage, runtime overrides, activation and dispatch remain unproven.\n\nCounts:\n\n```json\n"+mapJson(stats)+"\n```\n\nInput SHA-256:\n\n";
            for(var e:hashes.entrySet())guide+="- `"+e.getKey()+"`: `"+e.getValue()+"`\n";
            Files.writeString(stage.resolve("README.md"),guide,StandardCharsets.UTF_8);
            StringBuilder report=new StringBuilder("{\n  \"schema_version\": 1,\n  \"tool\": \"EventRegistrationFlow\",\n  \"java_feature\": 21,\n  \"complete_static_report\": true,\n  \"inputs_preserved\": true,\n  \"all_runtime_proof_flags_false\": true,\n  \"counts\": "+mapJson(stats)+",\n  \"rows\": "+mapJson(rows)+",\n  \"inputs\": {");int n=0;
            for(var e:hashes.entrySet())report.append(n++==0?'\n':',').append(json(e.getKey())).append(": {\"sha256\": ").append(json(e.getValue())).append(", \"bytes\": ").append(Files.size(inputs.get(e.getKey()))).append("}");
            report.append("\n  },\n  \"artifacts\": {");n=0;
            for(String name:OUTPUTS)if(!name.equals("report.json")&&!name.equals("SHA256SUMS")) {Path p=stage.resolve(name);report.append(n++==0?'\n':',').append(json(name)).append(": {\"sha256\": ").append(json(sha(p))).append(", \"bytes\": ").append(Files.size(p)).append('}');}
            report.append("\n  },\n  \"limits\": {\"class_bytes\": 67108864, \"major\": 65, \"code_bytes\": 65535, \"frame_slots\": 4096, \"frame_cells_per_method\": 2000000, \"steps_per_method\": 200000, \"hierarchy_depth\": 128},\n  \"hash_scope\": \"Report hashes seven data/guide artifacts; SHA256SUMS also hashes report, excludes itself.\",\n  \"interpretation\": \"Unique invariant original-Code arguments on all conservatively explored entry-normal-CFG paths; exception-handler methods wholly unresolved. No runtime reachability, activation, dispatch, successful bootstrap linkage or interprocedural substitution.\"\n}\n");
            Files.writeString(stage.resolve("report.json"),report,StandardCharsets.UTF_8);
            StringBuilder sums=new StringBuilder();for(String name:OUTPUTS)if(!name.equals("SHA256SUMS"))sums.append(sha(stage.resolve(name))).append("  ").append(name).append('\n');Files.writeString(stage.resolve("SHA256SUMS"),sums,StandardCharsets.UTF_8);
            unchanged(inputs,hashes);preflight(out,inputs.values());
            Files.deleteIfExists(out.resolve("SHA256SUMS"));Files.deleteIfExists(out.resolve("report.json"));
            for(String name:OUTPUTS)Files.move(stage.resolve(name),out.resolve(name),StandardCopyOption.REPLACE_EXISTING);
            try {unchanged(inputs,hashes);}catch(Exception e){Files.deleteIfExists(out.resolve("SHA256SUMS"));Files.deleteIfExists(out.resolve("report.json"));throw e;}
            System.out.println("EventRegistrationFlow "+mapJson(stats));return stats;
        } finally {try(var files=Files.list(stage)){for(Path p:files.toList())Files.deleteIfExists(p);}Files.deleteIfExists(stage);}
    }
    static String mapJson(Map<String,Long> m) {List<String> p=new ArrayList<>();m.forEach((k,v)->p.add(json(k)+": "+v));return "{"+String.join(", ",p)+"}";}
    static int assertions;
    static void check(boolean b,String why) throws Exception {assertions++;need(b,"SELF_TEST: "+why);}
    interface Checked {void run() throws Exception;}
    static void rejects(Checked c,String why) throws Exception {boolean rejected=false;try{c.run();}catch(Exception e){rejected=true;}check(rejected,why);}
    static List<Map<String,String>> readRows(Path p) throws Exception {List<Map<String,String>> a=new ArrayList<>();try(Csv c=new Csv(p)){Map<String,String> r;while((r=c.row())!=null)a.add(r);}return a;}
    static List<Api> testCatalog() {
        return List.of(new Api("FixtureBus","fixture/Bus","register","("+C+U+"I)V","REGISTER",0,1,2),new Api("FixtureBus","fixture/Bus","register","("+C+U+")V","REGISTER",0,1,-1),new Api("FixtureBus","fixture/Bus","registerTask","("+C+R+"I)V","REGISTER_RUNNABLE",0,1,2),new Api("FixtureBus","fixture/Bus","unregister","("+C+U+")V","UNREGISTER",0,1,-1),new Api("FixtureBatch","fixture/Batch","add","("+U+"I"+C+")V","DEFERRED_ADD",2,0,1));
    }
    static String fixtureSource() {
        return """
            package fixture;
            import java.util.function.Consumer;
            class A {} class B {}
            class Bus {
              public void register(Class c,Consumer l,int p) {}
              public void register(Class c,Consumer l) {}
              public void register(Class c,Runnable l,int p) {}
              public void registerTask(Class c,Runnable l,int p) {}
              public void unregister(Class c,Consumer l) {}
            }
            class Child extends Bus {}
            class OverrideBus extends Bus { public void register(Class c,Consumer l,int p) {} }
            class StaticBus { public static void register(Class c,Consumer l,int p) {} }
            interface Contract { void register(Class c,Consumer l,int p); }
            class Batch { public void add(Consumer l,int p,Class c) {} }
            class Other {
              static void target(Object o) {}
              static void site(Bus b) { b.register(A.class, Other::target, 41); }
            }
            public class Flow {
              Class fieldClass; Consumer fieldCallback; static long wide; static double wideD;
              static void first(Object o) {} static void second(Object o) {}
              static Consumer factory() { return Flow::second; }
              static void multi(Bus b) {
                Consumer a=Flow::first, z=Flow::second;
                Class c=A.class, ignored=B.class;
                b.register(c,a,11); b.register(B.class,z,22);
              }
              static void ordering(Batch b) { b.add(Flow::second,33,B.class); }
              static void same(Bus b,boolean flag) {
                Consumer l=Flow::first; Class c; Consumer out;
                if(flag) {c=A.class;out=l;} else {c=A.class;out=l;}
                b.register(c,out,12);
              }
              static void different(Bus b,boolean flag) {
                Consumer l=Flow::first;Class c;
                if(flag)c=A.class;else c=B.class;
                b.register(c,l,13);
              }
              static void differentCallback(Bus b,boolean flag) {
                Consumer l;if(flag)l=Flow::first;else l=Flow::first;
                b.register(A.class,l,14);
              }
              static void loop(Bus b,boolean flag) {
                Class c=A.class;Consumer l=Flow::first;
                while(flag) { b.register(c,l,15);flag=false; }
                b.register(c,l,16);
              }
              static void changingLoop(Bus b,boolean flag) {
                Class c=A.class;Consumer l=Flow::first;
                while(flag) {c=B.class;flag=false;}
                b.register(c,l,17);
              }
              static void caught(Bus b) {
                try { b.register(A.class,Flow::first,18); } catch(RuntimeException e) {b.register(B.class,Flow::second,19);}
              }
              static void parameter(Bus b,Class c,Consumer l) { b.register(c,l,20); }
              void fields(Bus b) {b.register(fieldClass,fieldCallback,21);}
              static void external(Bus b) { b.register(String.class,Flow::first,22); }
              static void returned(Bus b) { b.register(A.class,factory(),23); }
              static void inherited(Child b) {b.register(A.class,Flow::first,24);}
              static void overridden(OverrideBus b) {b.register(A.class,Flow::first,25);}
              static void staticallyNamed(StaticBus b) {b.register(A.class,Flow::first,26);}
              static void contract(Contract b) {b.register(A.class,Flow::first,27);}
              static void overloaded(Bus b) {b.register(A.class,(Runnable)()->{},28);b.register(A.class,Flow::first);}
              static void remove(Bus b) {b.unregister(A.class,Flow::first);}
              static void serial(Bus b) {b.register(A.class,(Consumer & java.io.Serializable)Flow::first,34);}
              static void runnable(Bus b) {b.registerTask(B.class,()->{},35);}
              void instance(Object o) {}
              void captured(Bus b) {b.register(A.class,this::instance,36);}
              static void category2(Bus b,long x,double d) {
                long y=(wide=x);double z=(wideD=d);long a=x+x;double e=d+d;
                b.register(A.class,Flow::first,29);
              }
              static void switcher(Bus b,int n) {Class c;switch(n){case 2:c=A.class;break;case 4:c=A.class;break;default:c=A.class;}b.register(c,Flow::first,30);}
              static void conversions(Bus b,int i,long l,float f,double d) {
                long a=i;float c=i;double e=i;int g=(int)l;float h=l;double j=l;
                int k=(int)f;long m=(long)f;double n=f;int o=(int)d;long p=(long)d;float q=(float)d;
                b.register(A.class,Flow::first,31);
              }
              static void text(Bus b) {String s="SECRET_FIXTURE_STRING_987";int noise=987654;b.register(A.class,Flow::first,32);}
            }
            """;
    }
    static void fixtureIndex(Path classes,Path jar,Path dir,Path lambda) throws Exception {
        Files.createDirectories(dir);List<Path> files;try(var walk=Files.walk(classes)){files=walk.filter(p->p.toString().endsWith(".class")).sorted().toList();}
        try(ZipOutputStream zip=new ZipOutputStream(Files.newOutputStream(jar));Writer cw=Files.newBufferedWriter(dir.resolve("classes.csv"));Writer mw=Files.newBufferedWriter(dir.resolve("methods.csv"));Writer rw=Files.newBufferedWriter(dir.resolve("references.csv"));Writer lw=Files.newBufferedWriter(lambda)) {
            cw.write("entry,class,super,interfaces,access,sha256\n");mw.write("entry,class,name,descriptor,access,has_code,code_bytes\n");rw.write("entry,source_class,source_method,source_descriptor,offset,opcode,kind,cp_index,target_owner,target_name,target_descriptor,line\n");
            lw.write("entry,source_class,source_method,source_descriptor,offset,cp_index,bootstrap_index,invoked_name,invoked_descriptor,target_owner,target_name,target_descriptor,target_handle_kind,source_site_status,linkage_status,target_declaration_status\n");
            for(Path file:files) {
                String entry=classes.relativize(file).toString().replace('\\','/');byte[] b=Files.readAllBytes(file);ZipEntry ze=new ZipEntry(entry);ze.setTime(0);zip.putNextEntry(ze);zip.write(b);zip.closeEntry();Parsed p=parse(b,entry);Cls c=p.cls;
                row(cw,entry,c.name,c.parent,String.join(";",c.interfaces),"0x"+Integer.toHexString(c.access),c.hash);
                for(Method m:p.methods) {
                    row(mw,entry,c.name,m.decl.name,m.decl.desc,"0x"+Integer.toHexString(m.decl.access),m.code!=null,m.code==null?"":m.code.length);
                    if(m.code==null)continue;for(Ins i:decode(m.code,p.cp).values()) {
                        if(i.op>=182&&i.op<=185){Ref r=p.cp.ref(i.operand);row(rw,entry,c.name,m.decl.name,m.decl.desc,i.pc,opcode(i.op),"invoke",i.operand,r.owner,r.name,r.desc,m.line(i.pc));}
                        if(i.op==186) {
                            Ref r=p.cp.dynamic(i.operand);int bi=p.cp.pair(i.operand)[0];Boot bt=p.boots.get(bi);Handle factory=p.cp.handle(bt.handle);
                            if(factory.ref.owner.equals("java/lang/invoke/LambdaMetafactory")){Handle h=p.cp.handle(bt.args[1]);row(lw,entry,c.name,m.decl.name,m.decl.desc,i.pc,i.operand,bi,r.name,r.desc,h.ref.owner,h.ref.name,h.ref.desc,kind(h.kind),"EXACT_SOURCE_CODE_DECLARATION","STATIC_IMPLEMENTATION_HANDLE","FIXTURE_DECLARATION");}
                        }
                    }
                }
            }
        }
    }
    static Map<String,String> only(List<Map<String,String>> rows,String method) throws Exception {List<Map<String,String>> rs=rows.stream().filter(r->r.get("source_method").equals(method)).toList();check(rs.size()==1,"one site "+method);return rs.getFirst();}
    static void selfTest(Path root) throws Exception {
        Path base=guard(root,Path.of(TEST),TEST,true);Files.createDirectories(base);Path run=Files.createTempDirectory(base,"run-");Path src=run.resolve("src/fixture"),classes=run.resolve("classes"),dir=run.resolve("index");Files.createDirectories(src);Files.createDirectories(classes);
        Path source=src.resolve("Flow.java");Files.writeString(source,fixtureSource());JavaCompiler compiler=ToolProvider.getSystemJavaCompiler();need(compiler!=null,"full JDK compiler unavailable");
        check(compiler.run(null,null,null,"--release","21","-g","-d",classes.toString(),source.toString())==0,"fixture compilation");
        Path jar=run.resolve("fixture.jar"),lambda=run.resolve("lambdas.csv");fixtureIndex(classes,jar,dir,lambda);
        Path out=run.resolve("out");Map<String,Long> stats=analyze(jar,dir,lambda,out,testCatalog());List<Map<String,String>> rows=readRows(out.resolve("registration-sites.csv"));
        for(String name:List.of("same","ordering","inherited","category2","switcher","conversions","text","serial","runnable","captured"))check(only(rows,name).get("dataflow_status").equals("PROVEN_STATIC_ARGUMENT_BINDING"),"proven "+name);
        check(only(rows,"ordering").get("class_value").equals("fixture/B")&&only(rows,"ordering").get("implementation_name").equals("second")&&only(rows,"ordering").get("priority").equals("33"),"batch argument order");
        List<Map<String,String>> multi=rows.stream().filter(r->r.get("source_method").equals("multi")).toList();check(multi.size()==2,"multiple independent sites");
        check(multi.stream().anyMatch(r->r.get("class_value").equals("fixture/A")&&r.get("implementation_name").equals("first")&&r.get("priority").equals("11")),"nonadjacent local binding A");
        check(multi.stream().anyMatch(r->r.get("class_value").equals("fixture/B")&&r.get("implementation_name").equals("second")&&r.get("priority").equals("22")),"independent binding B");
        for(String name:List.of("different","differentCallback","changingLoop","parameter","fields","external","returned"))check(!only(rows,name).get("dataflow_status").equals("PROVEN_STATIC_ARGUMENT_BINDING"),"unresolved "+name);
        check(only(rows,"different").get("callback_status").equals("EXACT_LAMBDA_PRODUCER"),"partial invariant callback retained");
        check(only(rows,"differentCallback").get("implementation_name").isEmpty(),"same handle different producers must not merge");
        check(rows.stream().filter(r->r.get("source_method").equals("loop")).allMatch(r->r.get("dataflow_status").equals("PROVEN_STATIC_ARGUMENT_BINDING")),"loop invariant fixpoint");
        check(rows.stream().filter(r->r.get("source_method").equals("caught")).allMatch(r->r.get("reason").equals("EXCEPTION_FLOW_UNANALYSED")&&r.get("class_value").isEmpty()),"try catch wholly conservative");
        check(only(rows,"inherited").get("api_status").equals("EXACT_SUPERCLASS_DECLARATION"),"inherited exact declaration");
        check(rows.stream().noneMatch(r->Set.of("overridden","staticallyNamed","contract").contains(r.get("source_method"))),"shadowing static unrelated and noncatalog interface declarations excluded");
        check(only(rows,"overloaded").get("priority").isEmpty(),"overload no default priority emitted");
        check(only(rows,"remove").get("operation").equals("UNREGISTER"),"unregister separate");
        check(only(rows,"site").get("implementation_owner").equals("fixture/Other"),"physical bootstrap index isolation");
        String shared=only(rows,"site").get("callback_bootstrap_index");check(rows.stream().anyMatch(r->r.get("entry").equals("fixture/Flow.class")&&r.get("callback_bootstrap_index").equals(shared)&&r.get("implementation_owner").equals("fixture/Flow")),"fixture actually shares physical bootstrap index across classes");
        for(var r:rows)for(String flag:FLAGS)check(r.get(flag).equals("false"),"runtime flag false");
        check(!Files.readString(out.resolve("registration-sites.csv")).contains("SECRET_FIXTURE_STRING_987")&&!Files.readString(out.resolve("registration-sites.csv")).contains("987654"),"literal redaction");
        StringWriter oracle=new StringWriter();int javap=java.util.spi.ToolProvider.findFirst("javap").orElseThrow().run(new PrintWriter(oracle),new PrintWriter(oracle),"-p","-c","-s","-classpath",classes.toString(),"fixture.Flow");check(javap==0,"independent javap oracle");
        for(var r:rows)if(r.get("entry").equals("fixture/Flow.class")&&r.get("api_status").startsWith("EXACT"))check(oracle.toString().matches("(?s).*\\b"+r.get("pc")+":\\s+"+r.get("opcode")+"\\s+#"+r.get("cp_index")+"\\b.*"),"javap invocation pc/cp oracle");
        check(oracle.toString().contains("dup2")&&oracle.toString().contains("lstore")&&oracle.toString().contains("dstore"),"javap category2 fixture oracle");
        // Repeated extraction is byte-identical and preserves all five explicit input files.
        Map<String,String> before=new TreeMap<>();for(String name:OUTPUTS)before.put(name,sha(out.resolve(name)));String jarHash=sha(jar),lambdaHash=sha(lambda);analyze(jar,dir,lambda,out,testCatalog());for(String name:OUTPUTS)check(before.get(name).equals(sha(out.resolve(name))),"determinism "+name);check(jarHash.equals(sha(jar))&&lambdaHash.equals(sha(lambda)),"input preservation");
        for(String line:Files.readAllLines(out.resolve("SHA256SUMS"))){String[] pair=line.split("  ",2);check(pair.length==2&&pair[0].equals(sha(out.resolve(pair[1]))),"artifact manifest hash");}
        byte[] raw=Files.readAllBytes(classes.resolve("fixture/Flow.class"));Parsed parsed=parse(raw,"fixture/Flow.class");for(int cut:new int[]{0,1,4,9,raw.length/2,raw.length-1})rejects(()->parse(Arrays.copyOf(raw,cut),"broken.class"),"truncation");
        rejects(()->decode(new byte[]{(byte)196,21},parsed.cp),"wide truncation");rejects(()->decode(new byte[]{(byte)170,0,0},parsed.cp),"switch truncation");rejects(()->decode(new byte[]{(byte)167,0,1,(byte)177},parsed.cp),"branch into instruction");
        modelTests(parsed,dir,lambda);mutationTests(raw,dir,lambda,run);failedClassTest(jar,dir,lambda,run);
        Path alias=run.resolve("alias");Files.createDirectories(alias);Files.createLink(alias.resolve("registration-sites.csv"),jar);rejects(()->analyze(jar,dir,lambda,alias,testCatalog()),"hardlink output input guard");check(jarHash.equals(sha(jar)),"hardlink preservation");rejects(()->guard(root,Path.of(BASE+"/../wrong"),BASE,true),"traversal guard");
        rejects(()->guard(root,Path.of(BASE+"/child"),BASE,true),"exact output guard");String symlink="UNAVAILABLE";Path link=run.resolve("redirect");boolean available=false;
        try{Files.createSymbolicLink(link,out);available=true;}catch(UnsupportedOperationException|IOException e){/* recorded creation capability boundary */}
        if(available){rejects(()->noRedirect(link.resolve("report.json")),"symlink guard");symlink="EXERCISED";}
        Files.writeString(base.resolve("self-test-result.json"),"{\"status\":\"PASS\",\"assertions\":"+assertions+",\"compiled_fixture_sites\":"+rows.size()+",\"javap_oracle\":true,\"symlink_guard\":"+json(symlink)+",\"fixture_run\":"+json(base.relativize(run).toString())+"}\n");
        System.out.println("SELF-TEST PASS assertions="+assertions+" fixture_sites="+rows.size()+" symlink="+symlink);
    }
    static void modelTests(Parsed parsed,Path dir,Path lambda) throws Exception {
        Model model=load(dir,lambda,testCatalog());
        Method m=parsed.methods.stream().filter(x->x.decl.name.equals("multi")).findFirst().orElseThrow();TreeMap<Integer,Ins> ins=decode(m.code,parsed.cp);
        Flow good=flow(parsed,m,ins,model);check(good.status.equals("FIXPOINT_COMPLETE"),"fixture complete frame");
        Ins indy=ins.values().stream().filter(i->i.op==186).findFirst().orElseThrow();V exact=lambda(parsed,m,indy,model);check(exact.fact.equals("LAMBDA"),"exact fixture lambda");
        var metadata=model.lambdas.get(key(parsed.cls.entry,parsed.cls.name,m.decl.name,m.decl.desc,indy.pc));metadata.put("bootstrap_index","999");check(lambda(parsed,m,indy,model).fact.equals("UNKNOWN"),"metadata bootstrap mismatch");metadata.put("bootstrap_index",String.valueOf(parsed.cp.pair(indy.operand)[0]));
        Method synthetic=new Method();synthetic.decl=new Decl("synthetic","()V",8,true,1);synthetic.maxLocals=0;synthetic.maxStack=0;synthetic.code=new byte[]{(byte)168,0,0};
        check(flow(parsed,synthetic,decode(synthetic.code,parsed.cp),model).reason.equals("UNSUPPORTED_JSR_RET"),"unsupported jsr invalidates method");
        synthetic.code=new byte[]{(byte)177,3,(byte)177};Flow unreachable=flow(parsed,synthetic,decode(synthetic.code,parsed.cp),model);check(!unreachable.frames.containsKey(1),"unreachable static instruction retained outside frames");
        Frame f=new Frame(4,8);f.push(unknown("J","TEST"));rejects(()->f.group(1),"category2 split rejected");
        for(int op=89;op<=94;op++) {
            Frame x=new Frame(0,10);int top=op<=91?1:2,below=switch(op){case 89,92->0;case 90,93->1;default->2;};for(int j=0;j<top+below;j++)x.push(integer(j));transfer(parsed,m,new Ins(0,op,1,0,0,new int[0]),x,model);check(x.stack.size()==2*top+below,"dup form category1 width");
        }
        for(int op:new int[]{92,93,94}) {Frame x=new Frame(0,10);if(op==93)x.push(integer(1));if(op==94)x.push(unknown("D","TEST"));x.push(unknown("J","TEST"));transfer(parsed,m,new Ins(0,op,1,0,0,new int[0]),x,model);check(x.stack.getLast().type.equals("J"),"dup2 wide form");}
        Frame slots=new Frame(4,4);slots.store(0,unknown("J","TEST"));slots.store(1,new V("R","CLASS","fixture/A",""));rejects(()->slots.load(0,"J"),"overlapping wide local invalidated");
        slots.store(0,new V("R","CLASS","fixture/B",""));slots.store(1,unknown("J","TEST"));rejects(()->slots.load(2,"R"),"wide tail not reusable");
        Frame a=new Frame(1,2),b=new Frame(1,2);a.push(new V("R","CLASS","fixture/A",""));b.push(new V("R","CLASS","fixture/B",""));a.join(b);check(a.stack.getFirst().fact.equals("UNKNOWN"),"differing frame merge");
        Frame incomplete=new Frame(1,2);incomplete.store(0,new V("R","CLASS","fixture/A",""));Frame missing=new Frame(1,2);incomplete.join(missing);rejects(()->incomplete.load(0,"R"),"incomplete frame merge does not prove local");
        Cls duplicate=new Cls();duplicate.entry="META-INF/versions/21/fixture/Bus.class";duplicate.name="fixture/Bus";duplicate.parent="java/lang/Object";duplicate.interfaces=List.of();model.add(duplicate);
        check(model.resolve("fixture/Child","register","("+C+U+"I)V","invokevirtual",null).api==null,"ambiguous physical hierarchy");
        Model clean=load(dir,lambda,testCatalog());check(clean.resolve("fixture/Bus","register","("+C+U+"I)V","invokestatic",null).api==null,"catalog API static opcode mismatch");
        Method bounded=new Method();bounded.decl=new Decl("bound","()V",8,true,1);bounded.code=new byte[]{(byte)177};bounded.maxLocals=4097;bounded.maxStack=0;check(flow(parsed,bounded,decode(bounded.code,parsed.cp),clean).reason.equals("FRAME_MEMORY_BOUND"),"frame bound explicit");
    }
    static void mutationTests(byte[] raw,Path dir,Path lambda,Path run) throws Exception {
        for(String scenario:List.of("unreachable","unsupported","truncated","incomplete")) {
            Parsed p=parse(raw,"fixture/Flow.class");Method m=p.methods.stream().filter(x->x.decl.name.equals("multi")).findFirst().orElseThrow();
            if(scenario.equals("unreachable")||scenario.equals("unsupported")){int target=m.code.length-1;m.code[0]=(byte)(scenario.equals("unreachable")?167:168);m.code[1]=(byte)(target>>>8);m.code[2]=(byte)target;}
            if(scenario.equals("truncated"))m.code[m.code.length-1]=(byte)196;
            if(scenario.equals("incomplete"))m.maxStack=0;
            Model model=load(dir,lambda,testCatalog());Path stage=run.resolve("mutation-"+scenario);Files.createDirectories(stage);
            try(Tables tables=new Tables(stage)){inventory(dir,model,tables);process(p,model,tables,new TreeMap<>());for(Site s:model.sites.values())if(s.entry.equals(p.cls.entry)&&s.method.equals("multi"))emitSite(tables,s);}
            List<Map<String,String>> rs=readRows(stage.resolve("registration-sites.csv"));check(rs.size()==2,"static sites retained "+scenario);
            check(rs.stream().noneMatch(r->r.get("dataflow_status").equals("PROVEN_STATIC_ARGUMENT_BINDING")||!r.get("class_value").isEmpty()||!r.get("implementation_name").isEmpty()),"no incomplete or unanalyzed facts "+scenario);
            if(scenario.equals("unreachable"))check(rs.stream().allMatch(r->r.get("dataflow_status").equals("UNREACHABLE_STATIC_SITE")),"unreachable normal CFG coverage");
            if(scenario.equals("unsupported"))check(rs.stream().allMatch(r->r.get("reason").equals("UNSUPPORTED_JSR_RET")),"unsupported invalidates all method site facts");
        }
        // A malformed physical class remains represented by the supplied static inventory.
        Parsed p=parse(raw,"fixture/Flow.class");Model model=load(dir,lambda,testCatalog());Path stage=run.resolve("mutation-missing-source");Files.createDirectories(stage);
        try(Tables tables=new Tables(stage)){inventory(dir,model,tables);for(Site s:model.sites.values())if(s.method.equals("multi"))emitSite(tables,s);}
        check(readRows(stage.resolve("registration-sites.csv")).size()==2,"unanalyzed static inventory retained");
        Path csv=run.resolve("bad.csv");Files.writeString(csv,"a,b\n\"unterminated");rejects(()->readRows(csv),"malformed CSV quoting");Files.writeString(csv,"a,b\r1,2");rejects(()->readRows(csv),"bare CR CSV");Files.write(csv,new byte[]{(byte)0xc3,0x28});rejects(()->readRows(csv),"invalid UTF8 CSV");
        Files.writeString(csv,"a,b\n\"one\nline\",\"two\"\n");check(readRows(csv).getFirst().get("a").equals("one\nline"),"embedded LF CSV");
    }
    static void failedClassTest(Path jar,Path dir,Path lambda,Path run) throws Exception {
        Path test=run.resolve("failed-class"),index=test.resolve("index");Files.createDirectories(index);Path broken=test.resolve("fixture.jar");String hash="";
        try(ZipFile zip=new ZipFile(jar.toFile());ZipOutputStream out=new ZipOutputStream(Files.newOutputStream(broken))) {
            for(ZipEntry e:Collections.list(zip.entries())){byte[] b=classBytes(zip,e);if(e.getName().equals("fixture/Flow.class")){b=Arrays.copyOf(b,b.length/2);hash=sha(b);}ZipEntry ze=new ZipEntry(e.getName());ze.setTime(0);out.putNextEntry(ze);out.write(b);out.closeEntry();}
        }
        for(String name:List.of("methods.csv","references.csv"))Files.copy(dir.resolve(name),index.resolve(name));
        try(Csv csv=new Csv(dir.resolve("classes.csv"));Writer out=Files.newBufferedWriter(index.resolve("classes.csv"))) {
            out.write(String.join(",",csv.header)+"\n");Map<String,String> r;while((r=csv.row())!=null){if(r.get("entry").equals("fixture/Flow.class"))r.put("sha256",hash);List<String> cells=new ArrayList<>();for(String h:csv.header)cells.add(r.get(h));row(out,cells.toArray());}
        }
        Map<String,Long> stats=analyze(broken,index,lambda,test.resolve("out"),testCatalog());check(stats.get("classes_failed")==1,"malformed class explicitly failed");
        check(stats.entrySet().stream().filter(e->e.getKey().startsWith("operation:")).mapToLong(Map.Entry::getValue).sum()==stats.get("recognized_api_sites"),"recognized operation histogram includes failed-class sites");
        List<Map<String,String>> rows=readRows(test.resolve("out/registration-sites.csv"));check(rows.stream().filter(r->r.get("source_method").equals("multi")).count()==2,"failed class static sites retained");check(rows.stream().filter(r->r.get("entry").equals("fixture/Flow.class")).allMatch(r->r.get("dataflow_status").equals("CLASS_FAILED")&&r.get("class_value").isEmpty()),"failed class never binds from CSV adjacency");
    }
}
