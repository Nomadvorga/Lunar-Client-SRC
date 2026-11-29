import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;

/** Targeted follow-up only. The original 50-case suite is not repeated. */
public final class TestStaticSyntheticFieldRegressionV5 {
    public static void main(String[] args) throws Exception {
        if(args.length!=3)throw new IllegalArgumentException("NEW-fixture-root NEW-report tool-source");
        Path root=Path.of(args[0]),report=Path.of(args[1]);
        if(Files.exists(root)||Files.exists(report))throw new IllegalArgumentException("regression run exists; no replay");
        Files.createDirectories(root);TestStaticSyntheticIntArrayFieldNamesV5.root=root;
        String owner=TestStaticSyntheticIntArrayFieldNamesV5.O;
        byte[] base=TestStaticSyntheticIntArrayFieldNamesV5.basic().get(owner);
        TestStaticSyntheticIntArrayFieldNamesV5.negative("truncated-two-bytes-correct-length-guard","attribute length",Map.of(owner,Arrays.copyOf(base,base.length-2)),null);
        Map<String,byte[]> data=new TreeMap<>(TestStaticSyntheticIntArrayFieldNamesV5.basic());
        data.put("fixture/UnpinnedCompanion",TestStaticSyntheticIntArrayFieldNamesV5.fixture("fixture/UnpinnedCompanion","java/lang/Object",0x1018,"[I","basic"));
        TestStaticSyntheticIntArrayFieldNamesV5.negative("omitted-unmapped-companion-pin","complete candidate inventory",data,c->c.spec=c.spec.lines().filter(l->!l.startsWith("class\tfixture/UnpinnedCompanion\t")).reduce("",(a,b)->a+b+"\n"));
        TestStaticSyntheticIntArrayFieldNamesV5.negative("actual-nonsynthetic-static-final","shape/flags mismatch",Map.of(owner,TestStaticSyntheticIntArrayFieldNamesV5.fixture(owner,"java/lang/Object",Opcodes.ACC_STATIC|Opcodes.ACC_FINAL,"[I","basic")),null);
        int failed=TestStaticSyntheticIntArrayFieldNamesV5.failed;
        Object result=RestoreStaticSyntheticIntArrayFieldNamesV5.map("schema","new-static-field-v5-targeted-regression-v1","status",failed==0?"PASS":"FAIL","total",TestStaticSyntheticIntArrayFieldNamesV5.results.size(),"failed",failed,"toolSourceSha256",RestoreStaticSyntheticIntArrayFieldNamesV5.sha(Files.readAllBytes(Path.of(args[2]))),"originalSuiteReplayed",false,"cases",TestStaticSyntheticIntArrayFieldNamesV5.results);
        Files.createDirectories(report.getParent());Files.writeString(report,RestoreStaticSyntheticIntArrayFieldNamesV5.json(result)+"\n",StandardOpenOption.CREATE_NEW);
        if(failed!=0)throw new AssertionError("targeted regression failed");System.out.println("All three targeted follow-up cases passed; original suite not replayed.");
    }
}
