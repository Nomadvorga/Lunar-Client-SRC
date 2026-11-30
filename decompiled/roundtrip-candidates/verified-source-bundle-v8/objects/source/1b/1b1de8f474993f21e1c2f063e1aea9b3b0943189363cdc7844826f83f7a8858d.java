/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO
 *  com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CRRRHIIOROHIIOHRHHHRHOHIHCROHC
 *  com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  org.objectweb.asm.Handle
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.InvokeDynamicInsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 */
package com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ichor.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import javax.annotation.Nullable;
import org.objectweb.asm.Handle;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
implements com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final Set<String> IHICIHCICHOOICOOOROHOOOICIHOCO = new LinkedHashSet<String>();
    private final com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ROICIHIRRHRHCOROHHIIIIRCCOIIOO;
    private final String HCOCIIOIORHICRICOIIROHHOCOIROR;
    private final List<String> HIOHCOHCHIOHIHHOHIOOHOICHIOHOR;

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, @Nullable String string, List<String> list) {
        super();
        this.ROICIHIRRHRHCOROHHIIIIRCCOIIOO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.HCOCIIOIORHICRICOIIROHHOCOIROR = Objects.requireNonNullElse(string, "com/moonsworth/");
        this.HIOHCOHCHIOHIHHOHIOOHOICHIOHOR = list;
        OOOIOHCCCRHHIIRHHIORRIOIRORICO.CROHIIIHCIROOIIIRHORHOIIHOICHO(RRHICHRIRRRCORIIIOICHIOIROCCRO::RRICCOCCIIIOCCCCOORIHHRHCCCIOH);
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHRROCOOICROOROOCROCRIRHRRCROI.info("[OmniMixin] Setting up OmniMixin checker", new Object[0]);
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        String string = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.className();
        if (string.startsWith("com/moonsworth/lunar/client")) {
            return false;
        }
        for (String string2 : this.HIOHCOHCHIOHIHHOHIOOHOICHIOHOR) {
            if (!string.startsWith(string2)) continue;
            return false;
        }
        return this.HCOCIIOIORHICRICOIIROHHOCOIROR == null || string.startsWith(this.HCOCIIOIORHICRICOIIROHHOCOIROR);
    }

    public com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO[] ORROHCOIIRHIHRRRICICIHOOCIOIRO() {
        return new com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO[]{com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PRE_META_MIXIN};
    }

    @CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(ClassNode classNode, com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        AnnotationNode annotationNode = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Object)classNode, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class);
        if (annotationNode != null && !com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((AnnotationNode)annotationNode, (com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)this.ROICIHIRRHRHCOROHHIIIIRCCOIIOO)) {
            return;
        }
        boolean bl = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOIRIOIHHHOOIRICRIOCRORIIOROI((ClassNode)classNode);
        LinkedList<MethodNode> linkedList = new LinkedList<MethodNode>();
        Set<MethodNode> set = Collections.newSetFromMap(new IdentityHashMap());
        for (MethodNode methodNode : classNode.methods) {
            if (methodNode.name.startsWith("lambda$") || (methodNode.access & 0x1000) != 0 || methodNode.name.equals("<clinit>") || CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((MethodNode)methodNode, (String)"Lorg/spongepowered/asm/mixin/Shadow;") || CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((MethodNode)methodNode, (String)"Llombok/Generated;")) continue;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode, methodNode, bl, linkedList, set);
        }
        while (!linkedList.isEmpty()) {
            MethodNode methodNode = (MethodNode)linkedList.poll();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode, methodNode, bl, linkedList, set);
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ClassNode classNode, MethodNode methodNode, boolean bl, Queue<MethodNode> queue, Set<MethodNode> set) {
        for (AbstractInsnNode abstractInsnNode : methodNode.instructions) {
            if (abstractInsnNode instanceof MethodInsnNode) {
                MethodInsnNode methodInsnNode = (MethodInsnNode)abstractInsnNode;
                if (this.HRRICHICCHHIRIOROOOHCHCIRHORIO(methodInsnNode.name)) {
                    boolean bl2 = this.IHRRCCRHHHICRRHCRRHOHCRRHRCICC(methodInsnNode.owner);
                    if (!bl2 && bl && methodInsnNode.owner.equals(classNode.name)) {
                        for (MethodNode methodNode2 : classNode.methods) {
                            if (!methodNode2.name.equals(methodInsnNode.name) || !methodNode2.desc.equals(methodInsnNode.desc) || !CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((MethodNode)methodNode2, (String)"Lorg/spongepowered/asm/mixin/Shadow;")) continue;
                            bl2 = true;
                            break;
                        }
                    }
                    if (!bl2) continue;
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode, "Method", methodNode.name, methodNode.desc, methodInsnNode.owner + "." + methodInsnNode.name + methodInsnNode.desc);
                    continue;
                }
            }
            if (abstractInsnNode instanceof FieldInsnNode) {
                FieldInsnNode fieldInsnNode = (FieldInsnNode)abstractInsnNode;
                if (this.HRRICHICCHHIRIOROOOHCHCIRHORIO(fieldInsnNode.name)) {
                    boolean bl3 = this.IHRRCCRHHHICRRHCRRHOHCRRHRCICC(fieldInsnNode.owner);
                    if (!bl3 && bl && fieldInsnNode.owner.equals(classNode.name)) {
                        for (FieldNode fieldNode : classNode.fields) {
                            if (!fieldNode.name.equals(fieldInsnNode.name) || !fieldNode.desc.equals(fieldInsnNode.desc) || !CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((FieldNode)fieldNode, (String)"Lorg/spongepowered/asm/mixin/Shadow;")) continue;
                            bl3 = true;
                            break;
                        }
                    }
                    if (!bl3) continue;
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode, "Field", methodNode.name, methodNode.desc, fieldInsnNode.owner + "." + fieldInsnNode.name + fieldInsnNode.desc);
                    continue;
                }
            }
            if (!(abstractInsnNode instanceof InvokeDynamicInsnNode)) continue;
            InvokeDynamicInsnNode invokeDynamicInsnNode = (InvokeDynamicInsnNode)abstractInsnNode;
            for (Object object : invokeDynamicInsnNode.bsmArgs) {
                boolean bl4;
                boolean bl5;
                if (!(object instanceof Handle)) continue;
                Handle handle = (Handle)object;
                if (handle.getTag() >= 1 && handle.getTag() <= 4 && this.HRRICHICCHHIRIOROOOHCHCIRHORIO(handle.getName())) {
                    bl5 = this.IHRRCCRHHHICRRHCRRHOHCRRHRCICC(handle.getOwner());
                    if (!bl5 && bl && handle.getOwner().equals(classNode.name)) {
                        for (FieldNode fieldNode : classNode.fields) {
                            if (!fieldNode.name.equals(handle.getName()) || !fieldNode.desc.equals(handle.getDesc()) || !CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((FieldNode)fieldNode, (String)"Lorg/spongepowered/asm/mixin/Shadow;")) continue;
                            bl5 = true;
                            break;
                        }
                    }
                    if (!bl5) continue;
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode, "FieldRef", methodNode.name, methodNode.desc, handle);
                    continue;
                }
                if (handle.getTag() < 5 || handle.getTag() > 9) continue;
                bl5 = this.HRRICHICCHHIRIOROOOHCHCIRHORIO(handle.getName());
                boolean bl6 = bl4 = bl5 && this.IHRRCCRHHHICRRHCRRHOHCRRHRCICC(handle.getOwner());
                if (!bl4 && handle.getOwner().equals(classNode.name)) {
                    FieldNode fieldNode;
                    fieldNode = classNode.methods.iterator();
                    while (fieldNode.hasNext()) {
                        MethodNode methodNode3 = (MethodNode)fieldNode.next();
                        if (!methodNode3.name.equals(handle.getName()) || !methodNode3.desc.equals(handle.getDesc())) continue;
                        if (bl && bl5 && CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((MethodNode)methodNode3, (String)"Lorg/spongepowered/asm/mixin/Shadow;")) {
                            bl4 = true;
                            break;
                        }
                        if (!methodNode3.name.startsWith("lambda$")) continue;
                        if (!set.add(methodNode3)) break;
                        queue.add(methodNode3);
                        break;
                    }
                }
                if (!bl4) continue;
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode, "MethodRef", methodNode.name, methodNode.desc, handle);
            }
        }
    }

    private boolean IHRRCCRHHHICRRHCRRHOHCRRHRCICC(String string) {
        return !string.contains("/") || string.startsWith("net/minecraft/") || string.startsWith("com/mojang/");
    }

    private boolean HRRICHICCHHIRIOROOOHCHCIRHORIO(String string) {
        int n = string.lastIndexOf("$v");
        if (n == -1 || n == string.length() - 1) {
            return false;
        }
        return Character.isDigit(string.charAt(n + 2)) && !string.startsWith("bridge$") && !string.startsWith("lunar$") && !string.startsWith("ichor$");
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ClassNode classNode, String string, String string2, String string3, Handle handle) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classNode, string, string2, string3, handle.getOwner() + "." + handle.getName() + handle.getDesc());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ClassNode classNode, String string, String string2, String string3, String string4) {
        String string5 = " - " + string + ": " + classNode.name + "." + string2 + string3 + " -> " + string4;
        IHICIHCICHOOICOOOROHOOOICIHOCO.add(string5);
    }

    public static void RRICCOCCIIIOCCCCOORIHHRHCCCIOH() {
        if (IHICIHCICHOOICOOOROHOOOICIHOCO.isEmpty()) {
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHRROCOOICROOROOCROCRIRHRRCROI.info("[OmniMixin] All OmniMixins are ok!", new Object[0]);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        IHICIHCICHOOICOOOROHOOOICIHOCO.forEach(string -> stringBuilder.append((String)string).append("\n"));
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHRROCOOICROOROOCROCRIRHRRCROI.fatal("[OmniMixin] %d broken OmniMixins were detected: \n%s", new Object[]{IHICIHCICHOOICOOOROHOOOICIHOCO.size(), stringBuilder.toString()});
        System.exit(1);
    }

    static {
    }
}

