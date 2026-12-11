package dev.renderhud.cosmetics.cloth;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Locale;
import java.util.jar.JarFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

/** Read-only provenance scan of the actual JAR, including missing-setting evidence. */
public final class OriginalClothEvidence {
    private static final String ROOT = "com/moonsworth/lunar/client/";
    private static final String CLOTH = ROOT + "CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/";
    private static final String GLOBAL = ROOT + "OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";

    public static void main(String[] args) throws Exception {
        JsonObject report = new JsonObject();
        JsonObject hashes = new JsonObject();
        JsonArray scaleCalls = new JsonArray(), elytraCalls = new JsonArray(), scaleFieldCalls = new JsonArray();
        JsonArray flipCloakConstants = new JsonArray(), flipCapeConstants = new JsonArray();
        int count = 0;
        try (JarFile jar = new JarFile(args[0])) {
            var entries = jar.entries();
            while (entries.hasMoreElements()) {
                var entry = entries.nextElement();
                if (!entry.getName().endsWith(".class")) continue;
                count++;
                byte[] bytes;
                try (var input = jar.getInputStream(entry)) { bytes = input.readAllBytes(); }
                String text = new String(bytes, StandardCharsets.ISO_8859_1).toLowerCase(Locale.ROOT);
                if (text.contains("flipcloak")) flipCloakConstants.add(entry.getName());
                if (text.contains("flipcape")) flipCapeConstants.add(entry.getName());
                if (entry.getName().startsWith(CLOTH) || entry.getName().equals(GLOBAL + ".class")
                        || entry.getName().equals(ROOT + "ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class")) {
                    hashes.addProperty(entry.getName(), HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)));
                }
                if (!text.contains(GLOBAL.toLowerCase(Locale.ROOT))) continue;
                new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM9) {
                    @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                        String callsite = entry.getName() + "#" + name + descriptor;
                        return new MethodVisitor(Opcodes.ASM9) {
                            @Override public void visitMethodInsn(int opcode, String owner, String method, String desc, boolean itf) {
                                if (!owner.equals(GLOBAL)) return;
                                if (method.equals("OCOHHHHOHHHHHHCHHORCHOHRHRIIIH")) scaleCalls.add(callsite);
                                if (method.equals("HRHROIIRHHRORCOIROOIRCHIHRHHOC")) elytraCalls.add(callsite);
                            }
                            @Override public void visitFieldInsn(int opcode, String owner, String field, String desc) {
                                if (owner.equals(GLOBAL) && field.equals("COICROOHHHIICHIHHOHOIIHHHRHHCH")
                                        && !entry.getName().equals(GLOBAL + ".class")) scaleFieldCalls.add(callsite);
                            }
                        };
                    }
                }, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
            }
        }
        report.addProperty("source", Path.of(args[0]).toAbsolutePath().toString());
        report.addProperty("classesScanned", count);
        report.add("classSha256", hashes);
        report.add("scaleHatWithSkinLayerGetterCalls", scaleCalls);
        report.add("scaleHatWithSkinLayerExternalFieldAccess", scaleFieldCalls);
        report.add("showCloakOnElytraGetterCalls", elytraCalls);
        report.add("caseInsensitiveFlipCloakClassConstants", flipCloakConstants);
        report.add("caseInsensitiveFlipCapeClassConstants", flipCapeConstants);
        Files.writeString(Path.of(args[1]), new GsonBuilder().setPrettyPrinting().create().toJson(report) + "\n");
        System.out.println("OriginalClothEvidence: " + count + " classes; scale getter callers=" + scaleCalls.size()
                + "; elytra getter callers=" + elytraCalls.size() + "; flipCloak/flipCape constants="
                + flipCloakConstants.size() + "/" + flipCapeConstants.size());
    }
}
