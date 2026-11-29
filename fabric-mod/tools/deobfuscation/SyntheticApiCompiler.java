/* JDK 8+ JSR199 worker: exact lookup hiding and hash-pinned dependency views only. */
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import javax.tools.*;

public final class SyntheticApiCompiler {
    static final int MAX_CLASS = 16 * 1024 * 1024;
    static final int MAX_SPEC = 1024 * 1024;
    static final int MAX_METHODS = 512;
    static final int MAX_OWNERS = 128;
    static final long MAX_TOTAL = 128L * 1024 * 1024;
    static final int SYNTHETIC = 0x1000, BRIDGE = 0x0040;

    public static void main(String[] args) throws Exception {
        if ((args.length != 6 && args.length != 8) || !"--arguments".equals(args[0]) || !"--source-count".equals(args[2])
                || !"--hidden-classes".equals(args[4]) || args.length == 8 && !"--visible-synthetic-methods".equals(args[6]))
            throw new IllegalArgumentException("--arguments <NUL-file> --source-count <n> --hidden-classes <comma-binary-names-or-empty> --visible-synthetic-methods <NUL-spec-file>");
        List<String> arguments = records(Paths.get(args[1]), 2 * MAX_SPEC, true);
        int count = Integer.parseInt(args[3]);
        require(count >= 1 && count <= 512 && count < arguments.size(), "invalid source count");
        List<String> options = arguments.subList(0, arguments.size() - count);
        List<String> sources = arguments.subList(arguments.size() - count, arguments.size());
        validateOptions(options);
        Set<String> hidden = hidden(args[5]);
        Requests requests = args.length == 8 ? readRequests(Paths.get(args[7])) : new Requests();
        for (String owner : requests.byOwner.keySet())
            require(!hidden.contains(owner.replace('/', '.')), "requested owner is also hidden: " + owner);
        for (List<Request> group : requests.byOwner.values()) for (Request request : group)
            System.out.println("visible_synthetic_method_requested=" + request.record());
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        require(compiler != null, "full JDK required");
        boolean success;
        ViewManager manager;
        try (StandardJavaFileManager standard = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            manager = new ViewManager(standard, hidden, requests);
            JavaCompiler.CompilationTask task = compiler.getTask(null, manager, null, options, null,
                    standard.getJavaFileObjectsFromStrings(sources));
            // getTask has applied -classpath; eagerly reject even unused invalid requests.
            manager.preflight();
            success = task.call();
        }
        System.out.println("hidden_classpath_classes_requested=" + hidden);
        System.out.println("hidden_classpath_classes_observed=" + manager.observed);
        System.out.println("visible_synthetic_methods_requested=" + requests.size);
        System.out.println("visible_synthetic_methods_observed=" + manager.readMethods.size());
        for (List<Request> group : requests.byOwner.values()) for (Request request : group)
            if (!manager.readMethods.contains(request.record())) System.out.println("visible_synthetic_method_unused=" + request.record());
        System.out.println("dependency_view_class_count=" + manager.cache.size());
        System.out.println("dependency_view_rewriting=" + !manager.cache.isEmpty());
        System.out.println("generated_class_rewriting=false");
        System.out.println("classfile_rewriting=false");
        System.out.println("original_class_or_jar_writeback=false");
        System.out.println("target_classes_loaded_or_executed=false");
        System.exit(success ? 0 : 1);
    }

    static void validateOptions(List<String> options) {
        require(options.contains("-proc:none") && options.contains("-implicit:none"),
                "annotation processing and implicit compilation must be disabled");
        Set<String> flags = new HashSet<String>(Arrays.asList("-proc:none", "-implicit:none", "-g:none"));
        Set<String> pairs = new HashSet<String>(Arrays.asList("-encoding", "--release", "-source", "-target", "-sourcepath", "-classpath", "-d"));
        Set<String> seen = new HashSet<String>();
        for (int i = 0; i < options.size(); i++) {
            String option = options.get(i);
            require(seen.add(option), "duplicate compiler option: " + option);
            if (flags.contains(option)) continue;
            require(pairs.contains(option) && ++i < options.size(), "unsupported compiler option: " + option);
            require(!options.get(i).isEmpty() && !options.get(i).startsWith("-"), "invalid option value: " + option);
        }
    }

    static Set<String> hidden(String text) {
        Set<String> result = new LinkedHashSet<String>();
        if (!text.isEmpty()) for (String name : text.split(",", -1)) {
            require(name.matches("[A-Za-z_$][A-Za-z0-9_$]*(\\.[A-Za-z_$][A-Za-z0-9_$]*)*"), "invalid excluded binary name: " + name);
            require(result.add(name), "duplicate excluded binary name: " + name);
        }
        require(result.size() <= 128, "too many exclusions");
        return result;
    }

    static List<String> records(Path path, int maximum, boolean nonempty) throws IOException {
        require(Files.isRegularFile(path), "not a regular request/argument file: " + path);
        byte[] bytes;
        try (InputStream in = Files.newInputStream(path)) { bytes = bounded(in, maximum); }
        String text;
        try { text = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT)
                .onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bytes)).toString(); }
        catch (CharacterCodingException e) { throw new IOException("invalid UTF-8 request/argument file", e); }
        List<String> result = new ArrayList<String>();
        if (!text.isEmpty()) for (String item : text.split("\\x00", -1)) {
            require(!item.isEmpty(), "empty record (trailing NUL is forbidden)");
            require(item.indexOf('\n') < 0 && item.indexOf('\r') < 0, "newline in record");
            result.add(item);
        }
        require(!nonempty || !result.isEmpty(), "empty argument file");
        return result;
    }

    static final class Request {
        final String owner, name, descriptor, hash;
        Request(String o, String n, String d, String h) { owner=o; name=n; descriptor=d; hash=h; }
        String key() { return name + "#" + descriptor; }
        String record() { return owner.replace('/', '.') + "#" + name + "#" + descriptor + "#" + hash; }
    }
    static final class Requests {
        final Map<String, List<Request>> byOwner = new LinkedHashMap<String, List<Request>>();
        int size;
        void add(Request r) {
            require(validOwner(r.owner), "invalid owner / escaping path: " + r.owner);
            require(r.name.matches("[A-Za-z_$][A-Za-z0-9_$]*"), "invalid method name (constructors are unsupported)");
            descriptor(r.descriptor, true);
            require(r.hash.matches("[0-9a-f]{64}"), "expected SHA-256 must be 64 lowercase hex digits");
            List<Request> list = byOwner.get(r.owner);
            if (list == null) { list = new ArrayList<Request>(); byOwner.put(r.owner, list); }
            for (Request previous : list) {
                require(!previous.key().equals(r.key()), "duplicate requested method: " + r.owner + "#" + r.key());
                require(previous.hash.equals(r.hash), "conflicting hashes for owner: " + r.owner);
            }
            list.add(r); size++;
            require(size <= MAX_METHODS && byOwner.size() <= MAX_OWNERS, "too many requested owners/methods");
        }
    }
    static Requests readRequests(Path path) throws IOException {
        Requests result = new Requests();
        for (String record : records(path, MAX_SPEC, false)) {
            String[] fields = record.split("#", -1);
            require(fields.length == 4, "request must have exactly four # separated fields");
            require(fields[0].matches("[A-Za-z_$][A-Za-z0-9_$]*(\\.[A-Za-z_$][A-Za-z0-9_$]*)*"), "invalid binary owner / escaping path: " + fields[0]);
            result.add(new Request(fields[0].replace('.', '/'), fields[1], fields[2], fields[3]));
        }
        return result;
    }

    static final class View extends ForwardingJavaFileObject<JavaFileObject> {
        final String binaryName;
        final byte[] bytes;
        final ViewManager manager;
        View(JavaFileObject original, String name, byte[] value, ViewManager m) { super(original); binaryName=name; bytes=value; manager=m; }
        @Override public InputStream openInputStream() { manager.observeRead(binaryName); return new ByteArrayInputStream(bytes); }
        @Override public OutputStream openOutputStream() throws IOException { throw new IOException("read-only dependency view"); }
        @Override public Writer openWriter() throws IOException { throw new IOException("read-only dependency view"); }
        @Override public java.io.Reader openReader(boolean ignore) throws IOException { throw new IOException("binary dependency view"); }
        @Override public CharSequence getCharContent(boolean ignore) throws IOException { throw new IOException("binary dependency view"); }
        @Override public boolean delete() { return false; }
        JavaFileObject original() { return fileObject; }
    }

    static final class ViewManager extends ForwardingJavaFileManager<StandardJavaFileManager> {
        final Set<String> hidden, observed = new TreeSet<String>();
        final Requests requests;
        final Set<String> readMethods = new LinkedHashSet<String>();
        final Map<String, Transform> cache = new LinkedHashMap<String, Transform>();
        long total;
        ViewManager(StandardJavaFileManager standard, Set<String> h, Requests r) { super(standard); hidden=h; requests=r; }
        void observeRead(String binaryName) {
            for (Request request : requests.byOwner.get(binaryName.replace('.', '/')))
                if (readMethods.add(request.record())) System.out.println("visible_synthetic_method_observed=" + request.record());
        }
        void preflight() throws IOException {
            for (String owner : requests.byOwner.keySet()) {
                JavaFileObject file = super.getJavaFileForInput(StandardLocation.CLASS_PATH, owner.replace('/', '.'), JavaFileObject.Kind.CLASS);
                require(file != null, "requested dependency owner missing: " + owner);
                wrap(StandardLocation.CLASS_PATH, owner.replace('/', '.'), file);
            }
        }
        boolean hide(Location location, String name, JavaFileObject.Kind kind) {
            if (location == StandardLocation.CLASS_PATH && kind == JavaFileObject.Kind.CLASS && hidden.contains(name)) {
                observed.add(name); return true;
            }
            return false;
        }
        JavaFileObject wrap(Location location, String binaryName, JavaFileObject file) throws IOException {
            if (file == null || location != StandardLocation.CLASS_PATH || file.getKind() != JavaFileObject.Kind.CLASS) return file;
            String owner = binaryName.replace('.', '/');
            List<Request> selected = requests.byOwner.get(owner);
            if (selected == null) return file;
            byte[] original;
            try (InputStream in = file.openInputStream()) { original = bounded(in, MAX_CLASS); }
            // Pin each resolution, including repeated/duplicate classpath candidates.
            require(sha(original).equals(selected.get(0).hash), "original SHA-256 mismatch: " + owner);
            Transform view = cache.get(owner);
            if (view == null) {
                total += original.length;
                require(total <= MAX_TOTAL, "dependency view byte budget exceeded");
                view = transform(original, owner, selected);
                cache.put(owner, view);
                System.out.println("synthetic_api_view=" + view.json());
            }
            return new View(file, binaryName, view.bytes, this);
        }
        @Override public String inferBinaryName(Location location, JavaFileObject file) {
            return file instanceof View ? ((View)file).binaryName : super.inferBinaryName(location, file);
        }
        @Override public boolean isSameFile(FileObject a, FileObject b) {
            return super.isSameFile(a instanceof View ? ((View)a).original() : a, b instanceof View ? ((View)b).original() : b);
        }
        @Override public Iterable<JavaFileObject> list(Location location, String packageName, Set<JavaFileObject.Kind> kinds, boolean recurse) throws IOException {
            List<JavaFileObject> result = new ArrayList<JavaFileObject>();
            for (JavaFileObject file : super.list(location, packageName, kinds, recurse)) {
                String name = location == StandardLocation.CLASS_PATH && file.getKind() == JavaFileObject.Kind.CLASS ? super.inferBinaryName(location, file) : null;
                if (!hide(location, name, file.getKind())) result.add(name == null ? file : wrap(location, name, file));
            }
            return result;
        }
        @Override public JavaFileObject getJavaFileForInput(Location location, String className, JavaFileObject.Kind kind) throws IOException {
            if (hide(location, className, kind)) return null;
            return wrap(location, className, super.getJavaFileForInput(location, className, kind));
        }
        @Override public FileObject getFileForInput(Location location, String packageName, String relativeName) throws IOException {
            String name = packageName.isEmpty() ? relativeName : packageName + "." + relativeName;
            if (location == StandardLocation.CLASS_PATH && name.endsWith(".class")) {
                name = name.substring(0, name.length() - 6).replace('/', '.').replace('\\', '.');
                if (hide(location, name, JavaFileObject.Kind.CLASS)) return null;
                FileObject file = super.getFileForInput(location, packageName, relativeName);
                if (requests.byOwner.containsKey(name.replace('.', '/'))) {
                    require(file instanceof JavaFileObject, "non-Java classpath file for requested owner: " + name);
                    return wrap(location, name, (JavaFileObject)file);
                }
                return file;
            }
            return super.getFileForInput(location, packageName, relativeName);
        }
    }

    static final class Method {
        final String name, descriptor;
        final int flags, offset;
        Method(String n, String d, int f, int o) { name=n; descriptor=d; flags=f; offset=o; }
        String key() { return name + "#" + descriptor; }
    }
    static final class Transform {
        final byte[] bytes;
        final String owner, originalSha, viewSha;
        final List<Method> methods;
        Transform(byte[] b, String o, String original, List<Method> m) { bytes=b; owner=o; originalSha=original; viewSha=sha(b); methods=m; }
        String json() {
            StringBuilder b = new StringBuilder("{\"owner\":").append(quote(owner.replace('/', '.'))).append(",\"originalSha256\":").append(quote(originalSha))
                    .append(",\"viewSha256\":").append(quote(viewSha)).append(",\"classLength\":").append(bytes.length).append(",\"methods\":[");
            for (int i=0; i<methods.size(); i++) {
                Method m=methods.get(i);
                if (i>0) b.append(',');
                b.append("{\"name\":").append(quote(m.name)).append(",\"descriptor\":").append(quote(m.descriptor))
                        .append(",\"accessFlagsOffset\":").append(m.offset).append(",\"changedByteOffset\":").append(m.offset)
                        .append(",\"oldFlags\":").append(m.flags).append(",\"newFlags\":").append(m.flags & ~SYNTHETIC).append('}');
            }
            return b.append("]}").toString();
        }
    }
    static Transform transform(byte[] original, String expectedOwner, List<Request> selected) throws IOException {
        require(selected != null && !selected.isEmpty(), "no explicit requests for transformation");
        require(selected.size() <= MAX_METHODS, "too many requested methods");
        String hash = sha(original);
        Set<String> keys = new HashSet<String>();
        for (Request r : selected) {
            require(r.owner.equals(expectedOwner), "request owner mismatch");
            require(r.hash.equals(hash), "original SHA-256 mismatch: " + expectedOwner);
            require(keys.add(r.key()), "duplicate requested method");
        }
        Parsed parsed = parse(original);
        require(parsed.owner.equals(expectedOwner), "class owner mismatch: " + parsed.owner + " != " + expectedOwner);
        byte[] result = original.clone();
        List<Method> changed = new ArrayList<Method>();
        Set<Integer> offsets = new HashSet<Integer>();
        for (Request r : selected) {
            Method m = parsed.methods.get(r.key());
            require(m != null, "requested method absent: " + expectedOwner + "#" + r.key());
            require((m.flags & SYNTHETIC) != 0, "requested method is not ACC_SYNTHETIC: " + r.key());
            require((m.flags & BRIDGE) == 0, "ACC_BRIDGE visibility unsupported: clearing only ACC_SYNTHETIC cannot promise javac visibility; no other flags changed");
            require(offsets.add(m.offset), "duplicate access-flags offset");
            result[m.offset] = (byte)(result[m.offset] & ~0x10);
            changed.add(m);
        }
        require(result.length == original.length, "class length changed");
        for (int i=0; i<original.length; i++) {
            if (offsets.contains(i)) require((original[i] & 0xff) == ((result[i] & 0xff) | 0x10)
                    && (original[i] ^ result[i]) == 0x10, "unexpected flags delta");
            else require(original[i] == result[i], "non-flags byte changed at " + i);
        }
        Parsed checked = parse(result);
        require(checked.owner.equals(parsed.owner) && checked.methods.size() == parsed.methods.size(), "view structure changed");
        for (Method m : changed) require(checked.methods.get(m.key()).flags == (m.flags & ~SYNTHETIC), "view flags mismatch");
        return new Transform(result, parsed.owner, hash, changed);
    }

    static final class Reader {
        final byte[] bytes; final int end; int pos;
        Reader(byte[] b) { this(b, 0, b.length); }
        Reader(byte[] b, int start, int limit) { bytes=b; pos=start; end=limit; }
        void need(int n) throws IOException { if (n<0 || n>end-pos) throw new IOException("malformed class: truncated/oversized at " + pos); }
        int u1() throws IOException { need(1); return bytes[pos++] & 255; }
        int u2() throws IOException { return (u1()<<8)|u1(); }
        long u4() throws IOException { return ((long)u2()<<16)|u2(); }
        void skip(long n) throws IOException { if (n>Integer.MAX_VALUE || n<0) throw new IOException("malformed class: oversized length"); need((int)n); pos+=(int)n; }
        Reader slice(long n) throws IOException { int start=pos; skip(n); return new Reader(bytes,start,pos); }
        void done() throws IOException { require(pos==end, "malformed class: trailing or unconsumed bytes at " + pos); }
    }
    static final class Pool {
        final int[] tags, a, b; final String[] utf;
        Pool(int count) { tags=new int[count]; a=new int[count]; b=new int[count]; utf=new String[count]; }
        void tag(int i, int... acceptable) {
            require(i>0 && i<tags.length, "malformed class: bad constant-pool index");
            for (int value : acceptable) if (tags[i]==value) return;
            throw new IllegalArgumentException("malformed class: constant-pool tag mismatch");
        }
        String utf(int i) { tag(i,1); return utf[i]; }
        String cls(int i) { tag(i,7); return utf(a[i]); }
    }
    static final class Parsed {
        final String owner; final Map<String,Method> methods;
        Parsed(String o, Map<String,Method> m) { owner=o; methods=m; }
    }
    static Parsed parse(byte[] bytes) throws IOException {
        require(bytes.length>=24 && bytes.length<=MAX_CLASS, "malformed class: class size outside bound");
        Reader r = new Reader(bytes);
        require(r.u4()==0xcafebabeL, "malformed class: bad magic");
        r.u2(); int major=r.u2(); require(major>=45 && major<=70, "malformed/unsupported class version");
        int count=r.u2(); require(count>1, "malformed class: empty constant pool");
        Pool cp=new Pool(count);
        for (int i=1;i<count;i++) {
            int tag=r.u1(); cp.tags[i]=tag;
            switch(tag) {
                case 1: {
                    int n=r.u2(); r.need(n);
                    // DataInputStream implements the classfile's modified UTF-8 encoding.
                    byte[] encoded=new byte[n+2]; encoded[0]=(byte)(n>>>8); encoded[1]=(byte)n;
                    System.arraycopy(bytes,r.pos,encoded,2,n); r.skip(n);
                    cp.utf[i]=new DataInputStream(new ByteArrayInputStream(encoded)).readUTF(); break;
                }
                case 3: case 4: r.skip(4); break;
                case 5: case 6: r.skip(8); require(++i<count,"malformed class: double-slot constant at end"); break;
                case 7: case 8: case 16: case 19: case 20: cp.a[i]=r.u2(); break;
                case 9: case 10: case 11: case 12: case 17: case 18: cp.a[i]=r.u2(); cp.b[i]=r.u2(); break;
                case 15: cp.a[i]=r.u1(); cp.b[i]=r.u2(); break;
                default: throw new IOException("malformed class: unknown constant-pool tag " + tag);
            }
        }
        for (int i=1;i<count;i++) switch(cp.tags[i]) {
            case 7: case 8: case 16: case 19: case 20: cp.tag(cp.a[i],1); break;
            case 9: case 10: case 11: cp.tag(cp.a[i],7); cp.tag(cp.b[i],12); break;
            case 12: cp.tag(cp.a[i],1); cp.tag(cp.b[i],1); break;
            case 17: case 18: cp.tag(cp.b[i],12); break;
            case 15:
                int k=cp.a[i]; require(k>=1&&k<=9,"malformed class: method handle kind");
                if(k<=4) cp.tag(cp.b[i],9);
                else if(k==9) cp.tag(cp.b[i],11);
                else if(k==5||k==8||major<52) cp.tag(cp.b[i],10);
                else cp.tag(cp.b[i],10,11);
                break;
            default: break;
        }
        r.u2(); String owner=cp.cls(r.u2()); require(validOwner(owner),"malformed class: owner");
        int parent=r.u2(); if(parent!=0) cp.tag(parent,7);
        for(int n=r.u2();n>0;n--) cp.tag(r.u2(),7);
        Map<String,Method> methods=new LinkedHashMap<String,Method>();
        for(int kind=0;kind<2;kind++) {
            Set<String> unique=new HashSet<String>();
            for(int n=r.u2();n>0;n--) {
                int offset=r.pos, flags=r.u2(); String name=cp.utf(r.u2()), desc=cp.utf(r.u2());
                require(!name.isEmpty() && name.indexOf('/')<0 && name.indexOf('.')<0 && name.indexOf(';')<0 && name.indexOf('[')<0,
                        "malformed class: member name");
                descriptor(desc,kind==1);
                require(unique.add(name+"#"+desc),"malformed class: duplicate member name/descriptor");
                if(kind==1) methods.put(name+"#"+desc,new Method(name,desc,flags,offset));
                attributes(r,cp,0);
            }
        }
        attributes(r,cp,0); r.done();
        return new Parsed(owner,methods);
    }
    static void attributes(Reader r, Pool cp, int depth) throws IOException {
        require(depth<=4,"malformed class: attribute nesting");
        Set<String> singleton=new HashSet<String>();
        for(int n=r.u2();n>0;n--) {
            String name=cp.utf(r.u2()); Reader value=r.slice(r.u4());
            if("Code".equals(name)) {
                require(singleton.add(name),"malformed class: duplicate Code");
                value.u2(); value.u2(); long length=value.u4();
                require(length>0&&length<=65535,"malformed class: code length"); value.skip(length);
                for(int k=value.u2();k>0;k--) {
                    int start=value.u2(),end=value.u2(),handler=value.u2(),type=value.u2();
                    require(start<end&&end<=length&&handler<length,"malformed class: exception-table bounds");
                    if(type!=0) cp.tag(type,7);
                }
                attributes(value,cp,depth+1); value.done();
            } else if("Synthetic".equals(name)||"Deprecated".equals(name)) {
                require(singleton.add(name),"malformed class: duplicate marker attribute"); value.done();
            } else if("Signature".equals(name)||"SourceFile".equals(name)) {
                require(singleton.add(name),"malformed class: duplicate attribute"); cp.tag(value.u2(),1); value.done();
            } else if("Exceptions".equals(name)) {
                for(int k=value.u2();k>0;k--) cp.tag(value.u2(),7); value.done();
            }
            // Unknown attributes remain opaque, length-bounded, and byte-identical.
        }
    }
    static boolean validOwner(String owner) {
        return owner.matches("[A-Za-z_$][A-Za-z0-9_$]*(/[A-Za-z_$][A-Za-z0-9_$]*)*");
    }
    static void descriptor(String s, boolean method) {
        require(s!=null&&!s.isEmpty()&&s.length()<=65535,"invalid descriptor");
        int p=0;
        if(method) {
            require(s.charAt(p++)=='(',"invalid method descriptor (explicit JVM descriptor required)");
            int slots=0;
            while(p<s.length()&&s.charAt(p)!=')') {
                char first=s.charAt(p); p=type(s,p,false); slots+=first=='J'||first=='D'?2:1;
                require(slots<=255,"invalid descriptor: parameter slot limit");
            }
            require(p<s.length()&&s.charAt(p++)==')',"invalid method descriptor: missing )");
        }
        p=type(s,p,method);
        require(p==s.length(),"invalid descriptor: trailing characters");
    }
    static int type(String s,int p,boolean allowVoid) {
        require(p<s.length(),"invalid descriptor: missing type");
        int arrays=0; while(p<s.length()&&s.charAt(p)=='[') { arrays++;p++; }
        require(arrays<=255&&p<s.length(),"invalid descriptor: array");
        char c=s.charAt(p++);
        if("BCDFIJSZ".indexOf(c)>=0 || c=='V'&&allowVoid&&arrays==0) return p;
        require(c=='L',"invalid descriptor: type"); int end=s.indexOf(';',p);
        require(end>p&&validOwner(s.substring(p,end)),"invalid descriptor: object owner / escaping path");
        return end+1;
    }
    static byte[] bounded(InputStream in,int maximum) throws IOException {
        ByteArrayOutputStream out=new ByteArrayOutputStream(); byte[] buffer=new byte[8192]; int n;
        while((n=in.read(buffer))!=-1) { require(n<=maximum-out.size(),"input exceeds byte bound"); out.write(buffer,0,n); }
        return out.toByteArray();
    }
    static String sha(byte[] bytes) {
        try {
            byte[] digest=MessageDigest.getInstance("SHA-256").digest(bytes); StringBuilder b=new StringBuilder(64);
            for(byte value:digest) b.append(String.format(Locale.ROOT,"%02x",value&255)); return b.toString();
        } catch(NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    static String quote(String s) {
        StringBuilder b=new StringBuilder("\"");
        for(int i=0;i<s.length();i++) { char c=s.charAt(i); if(c=='"'||c=='\\') b.append('\\').append(c);
            else if(c<32) b.append(String.format(Locale.ROOT,"\\u%04x",(int)c)); else b.append(c); }
        return b.append('"').toString();
    }
    static void require(boolean condition,String message) { if(!condition) throw new IllegalArgumentException(message); }
}
