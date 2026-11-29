// Standalone JDK 21 source launcher; see ALT-METAFACTORY.md. Never loads input classes.
import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.charset.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;

public final class AltMetafactoryDetails {
    static final String LM = "java/lang/invoke/LambdaMetafactory";
    static final String ALT = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;"
            + "Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;";
    static final int MAX_CLASS = 64 << 20, MAX_TEXT = 4096, MAX_SITES = 4096;
    static final int MAX_OUTPUT = 16 << 20, MAX_ENTRIES = 100_000, MAX_ROWS = 500_000;
    static final String FIXTURES = "build/deobfuscation/alt-metafactory-self-test";

    /** Physical entry identity and exact upstream Code/CP linkage; no runtime overlay. */
    public record Site(String entry, String owner, String method, String descriptor,
                       int offset, int cpIndex, int bootstrapIndex, String invokedName,
                       String invokedDescriptor) {}
    static final class Problem extends RuntimeException {
        Problem(String code) { super(code); }
    }
    static void need(boolean ok, String code) { if (!ok) throw new Problem(code); }
    static LinkedHashMap<String, Object> obj(Object... pairs) {
        var result = new LinkedHashMap<String, Object>();
        for (int i = 0; i < pairs.length; i += 2) result.put((String)pairs[i], pairs[i + 1]);
        return result;
    }
    static boolean text(String s) {
        if (s == null || s.isEmpty() || s.length() > MAX_TEXT) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isISOControl(c)) return false;
            if (Character.isHighSurrogate(c)) {
                if (++i == s.length() || !Character.isLowSurrogate(s.charAt(i))) return false;
            } else if (Character.isLowSurrogate(c)) return false;
        }
        return true;
    }
    static boolean owner(String s) {
        return text(s) && !s.startsWith("/") && !s.endsWith("/") && !s.contains("//")
                && s.chars().noneMatch(c -> ".;[\\:".indexOf(c) >= 0);
    }
    static boolean name(String s) {
        return text(s) && s.chars().noneMatch(c -> ".;[/<>".indexOf(c) >= 0);
    }
    static boolean entry(String s) {
        if (!text(s) || !s.endsWith(".class") || s.startsWith("/") || s.contains("\\") || s.contains(":")) return false;
        for (String part : s.split("/", -1)) if (part.isEmpty() || part.equals(".") || part.equals("..")) return false;
        return true;
    }
    static int type(String s, int at, boolean voidAllowed) {
        if (at >= s.length()) return -1;
        char c = s.charAt(at++);
        if ("BCDFIJSZ".indexOf(c) >= 0 || c == 'V' && voidAllowed) return at;
        if (c == 'L') {
            int end = s.indexOf(';', at);
            return end > at && owner(s.substring(at, end)) ? end + 1 : -1;
        }
        if (c == '[') {
            int start = at - 1;
            while (at < s.length() && s.charAt(at) == '[') at++;
            return at - start <= 255 ? type(s, at, false) : -1;
        }
        return -1;
    }
    static boolean descriptor(String s) {
        if (!text(s) || s.charAt(0) != '(') return false;
        int at = 1, slots = 0;
        while (at < s.length() && s.charAt(at) != ')') {
            char c = s.charAt(at); slots += c == 'J' || c == 'D' ? 2 : 1;
            at = type(s, at, false); if (at < 0) return false;
        }
        return slots <= 255 && at < s.length() && type(s, at + 1, true) == s.length();
    }
    static void validSite(Site s) {
        need(entry(s.entry) && owner(s.owner) && (name(s.method) || Set.of("<init>", "<clinit>").contains(s.method))
                && descriptor(s.descriptor) && name(s.invokedName) && descriptor(s.invokedDescriptor)
                && s.offset >= 0 && s.offset < 65535 && s.cpIndex > 0 && s.cpIndex < 65535
                && s.bootstrapIndex >= 0 && s.bootstrapIndex < 65535, "INVALID_SITE_IDENTITY");
    }
    static String sha(byte[] bytes) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
        catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    static String sha(Path path, long limit) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256"); long total = 0;
        try (InputStream in = Files.newInputStream(path)) {
            byte[] buffer = new byte[65536];
            for (int n; (n = in.read(buffer)) != -1;) {
                total += n; need(total <= limit, "INPUT_SIZE_BOUND"); digest.update(buffer, 0, n);
            }
        }
        return HexFormat.of().formatHex(digest.digest());
    }
    static final class R {
        final byte[] b; final int end; int p;
        R(byte[] b) { this(b, 0, b.length); }
        R(byte[] b, int p, int end) { this.b = b; this.p = p; this.end = end; }
        void available(long n) { need(n >= 0 && n <= end - p, "TRUNCATED_CLASS_STRUCTURE"); }
        int u1() { available(1); return b[p++] & 255; }
        int u2() { return u1() << 8 | u1(); }
        long u4() { return (long)u2() << 16 | u2(); }
        void skip(long n) { available(n); p += (int)n; }
        R slice(long n) { available(n); R r = new R(b, p, p + (int)n); p += (int)n; return r; }
        void done() { need(p == end, "TRAILING_STRUCTURE_BYTES"); }
    }
    static final class Pool {
        final int[] tag, a, b; final String[] strings; final int major;
        Pool(R in, int major) {
            this.major = major; int n = in.u2(); need(n > 0, "EMPTY_CONSTANT_POOL");
            tag = new int[n]; a = new int[n]; b = new int[n]; strings = new String[n];
            for (int i = 1; i < n; i++) {
                int t = tag[i] = in.u1();
                switch (t) {
                    case 1 -> strings[i] = mutf(in);
                    case 3 -> a[i] = (int)in.u4();
                    case 4 -> in.skip(4);
                    case 5, 6 -> { in.skip(8); need(++i < n, "INVALID_WIDE_CP_SLOT"); }
                    case 7, 8, 16, 19, 20 -> a[i] = in.u2();
                    case 9, 10, 11, 12, 17, 18 -> { a[i] = in.u2(); b[i] = in.u2(); }
                    case 15 -> { a[i] = in.u1(); b[i] = in.u2(); }
                    default -> throw new Problem("UNKNOWN_CP_TAG");
                }
                need((t != 15 && t != 16 && t != 18 || major >= 51)
                        && (t != 17 || major >= 55) && (t != 19 && t != 20 || major >= 53), "CP_VERSION_GATE");
            }
        }
        int kind(int i) { need(i > 0 && i < tag.length && tag[i] != 0, "INVALID_CP_INDEX"); return tag[i]; }
        void expect(int i, int t) { need(kind(i) == t, "WRONG_CP_KIND"); }
        String utf(int i) { expect(i, 1); return strings[i]; }
        String cls(int i) { expect(i, 7); String s = utf(a[i]); need(owner(s), "INVALID_CLASS_OWNER"); return s; }
    }
    // Strict classfile modified UTF-8, not standard UTF-8. Redacted literals may have lone surrogates.
    static String mutf(R in) {
        R r = in.slice(in.u2()); StringBuilder s = new StringBuilder();
        while (r.p < r.end) {
            int c = r.u1(), value;
            if (c >= 1 && c <= 127) value = c;
            else if (c >= 192 && c <= 223) {
                int d = r.u1(); need((d & 192) == 128, "INVALID_MODIFIED_UTF8");
                value = (c & 31) << 6 | d & 63;
                need(value == 0 && c == 192 && d == 128 || value >= 128, "INVALID_MODIFIED_UTF8");
            } else if (c >= 224 && c <= 239) {
                int d = r.u1(), e = r.u1(); need((d & 192) == 128 && (e & 192) == 128, "INVALID_MODIFIED_UTF8");
                value = (c & 15) << 12 | (d & 63) << 6 | e & 63;
                need(value >= 2048, "INVALID_MODIFIED_UTF8");
            } else throw new Problem("INVALID_MODIFIED_UTF8");
            s.append((char)value);
        }
        return s.toString();
    }
}
