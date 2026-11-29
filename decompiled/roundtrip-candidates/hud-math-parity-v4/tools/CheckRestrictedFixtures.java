import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Supplemental synthetic-only checks; never reads or loads a target class. */
public final class CheckRestrictedFixtures {
    static PureHudMathParity.Model model(int tag, String owner, String name, String desc) {
        var cp = new PureHudMathParity.Pool(7);
        cp.tags[1] = 1; cp.vals[1] = owner;
        cp.tags[2] = 7; cp.vals[2] = 1;
        cp.tags[3] = 1; cp.vals[3] = name;
        cp.tags[4] = 1; cp.vals[4] = desc;
        cp.tags[5] = 12; cp.vals[5] = new int[]{3,4};
        cp.tags[6] = tag; cp.vals[6] = new int[]{2,5};
        return new PureHudMathParity.Model(PureHudMathParity.V, "java/lang/Object", 0x21, 0, cp,
            Map.of("x", new PureHudMathParity.Field("x", "F", 1)), Map.of());
    }
    static Map<String,Object> reject(String id, int tag, String owner, String name, String desc,
                                     String methodName, byte[] code, String expected) {
        var m = model(tag,owner,name,desc);
        var method = new PureHudMathParity.Method(methodName,"()V",1,4,1,code,0);
        String reason = null;
        try { PureHudMathParity.preflight(m,method,Set.of(method.key())); }
        catch (PureHudMathParity.Refused e) { reason = e.getMessage(); }
        PureHudMathParity.need(reason != null && reason.contains(expected), "supplemental fixture failed: " + id);
        return PureHudMathParity.map("id",id,"passed",true,"synthetic_only",true,
            "ref",owner+"."+name+desc,"ref_tag",tag,"method",method.key(),
            "code",HexFormat.of().formatHex(code),"rejected",reason,"evaluated_instructions",0);
    }
    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("fresh output file required");
        Path out = Path.of(args[0]);
        List<Object> checks = new ArrayList<>();
        for (String[] r : List.of(
            new String[]{"clock-nanos", "java/lang/System", "nanoTime", "()J"},
            new String[]{"clock-millis", "java/lang/System", "currentTimeMillis", "()J"},
            new String[]{"math-random", "java/lang/Math", "random", "()D"},
            new String[]{"entropy-source", "java/util/concurrent/ThreadLocalRandom", "current", "()Ljava/util/concurrent/ThreadLocalRandom;"},
            new String[]{"native-call-owner", "java/lang/System", "gc", "()V"},
            new String[]{"client-call-owner", PureHudMathParity.V, "unlistedClientMethod", "()V"}
        )) checks.add(reject(r[0],10,r[1],r[2],r[3],"fixture",PureHudMathParity.bytes(0xb8,0,6,0xb1),"external/static"));
        checks.add(reject("network-owner",10,"java/net/Socket","connect","(Ljava/net/SocketAddress;)V",
            "fixture",PureHudMathParity.bytes(0x2a,0xb6,0,6,0xb1),"only explicitly selected"));
        checks.add(reject("foreign-field-read",9,"foreign/Owner","x","F",
            "fixture",PureHudMathParity.bytes(0x2a,0xb4,0,6,0xb1),"field owner/type"));
        checks.add(reject("foreign-field-write",9,"foreign/Owner","x","F",
            "fixture",PureHudMathParity.bytes(0x2a,0x0c,0xb5,0,6,0xb1),"field owner/type"));
        checks.add(reject("constructor-foreign-owner",10,"foreign/Owner","<init>","()V",
            "<init>",PureHudMathParity.bytes(0x2a,0xb7,0,6,0xb1),"constructor-prefix"));
        checks.add(reject("constructor-object-wrong-descriptor",10,"java/lang/Object","<init>","(I)V",
            "<init>",PureHudMathParity.bytes(0x2a,0xb7,0,6,0xb1),"constructor-prefix"));
        checks.add(reject("constructor-object-wrong-name",10,"java/lang/Object","unlisted","()V",
            "<init>",PureHudMathParity.bytes(0x2a,0xb7,0,6,0xb1),"constructor-prefix"));

        byte[] code = PureHudMathParity.bytes(0x23,0x1c,0x86,0x62,0xae); // (F,I) -> F + (float)I
        var p = PureHudMathParity.fixturePlan("(FI)F",code,2,3);
        Random random = new Random(0x46495854555245L);
        List<Object> samples = new ArrayList<>();
        for (int i=0;i<128;i++) {
            var a = PureHudMathParity.Val.fbits(PureHudMathParity.quiet(random.nextInt()));
            var b = PureHudMathParity.Val.i(random.nextInt());
            var argsList = List.of(a,b);
            var first = PureHudMathParity.run(p,"fixture(FI)F",new PureHudMathParity.State(p.model),argsList);
            var second = PureHudMathParity.run(p,"fixture(FI)F",new PureHudMathParity.State(p.model),argsList);
            PureHudMathParity.need(first.equals(second),"synthetic determinism failure");
            samples.add(PureHudMathParity.map("float",a.encoded(),"int",b.encoded(),"result",first.json(),"repeat_equal",true));
        }
        checks.add(PureHudMathParity.map("id","synthetic-repeat-determinism","passed",true,"synthetic_only",true,
            "descriptor","(FI)F","code",HexFormat.of().formatHex(code),"seed_hex","46495854555245",
            "paired_samples",samples.size(),"samples",samples,"extra_real_class_trials",0));
        var report = PureHudMathParity.map("schema","hud-math-supplemental-fixtures-v4","status","PASS",
            "target_class_reads",0,"target_class_loads",0,"extra_real_class_trials",0,
            "count",checks.size(),"checks",checks);
        Files.writeString(out,PureHudMathParity.json(report)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println(PureHudMathParity.json(PureHudMathParity.map("status","PASS","checks",checks.size(),
            "report_sha256",PureHudMathParity.hashFile(out))));
    }
}
