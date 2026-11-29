/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC
 *  com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  com.moonsworth.lunar.ichor.util.OICHIRCRICRRCCOCCIRIIOCOOHOHCR
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.commons.Remapper
 *  org.objectweb.asm.commons.SimpleRemapper
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

import com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ichor.util.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.commons.SimpleRemapper;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends OICHIRCRICRRCCOCCIRIIOCOOHOHCR {
    private static final String ROORRRHHHOHOOHOCHRHOHCOOCRCCOC = Type.getInternalName(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class);
    private final Map<String, String> RORHRIHORICHROHRICICIHICOORROH = new HashMap<String, String>();
    private final Remapper OOROOCRHRRIICIIIHOCRHCRCICOORI;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super(new String[]{"org/lwjgl/nanovg/", "org/lwjgl/util/tinyfd/", "org/lwjgl/stb/", "org/lwjgl/system/", "org/lwjgl/util/opus/"});
        this.RORHRIHORICHROHRICICIHICOORROH.put("org/lwjgl/BufferUtils", "org/lwjgl/actually3/BufferUtils");
        this.RORHRIHORICHROHRICICIHICOORROH.put("org/lwjgl/PointerBuffer", "org/lwjgl/actually3/PointerBuffer");
        this.RORHRIHORICHROHRICICIHICOORROH.put("org/lwjgl/CLongBuffer", "org/lwjgl/actually3/CLongBuffer");
        this.OOROOCRHRRIICIIIHOCRHCRCICOORI = new SimpleRemapper(this.RORHRIHORICHROHRICICIHICOORROH);
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO[] ORROHCOIIRHIHRRRICICIHOOCIOIRO() {
        return new RRHICHRIRRRCORIIIOICHIOIROCCRO[]{com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.POST_MIXIN};
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(ClassNode classNode, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (!this.RORHRIHORICHROHRICICIHICOORROH.containsKey(classNode.name)) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CRIHCRIRROOHHOHCCHOCIICHHIRRHR)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC(), (ClassNode)classNode, (Remapper)this.OOROOCRHRRIICIIIHOCRHCRCICOORI);
        }
    }

    @OHICCRROROHOORIOHHOIHIHHIRCOHC
    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(ClassNode classNode, MethodNode methodNode) {
        if (classNode.name.equals("org/lwjgl/nanovg/NanoVGGLConfig") && methodNode.name.equals("configGL")) {
            InsnList insnList = new InsnList();
            insnList.add((AbstractInsnNode)new VarInsnNode(22, 0));
            insnList.add((AbstractInsnNode)new MethodInsnNode(184, ROORRRHHHOHOOHOCHRHOHCOOCRCCOC, "newFunctionProvider", "()Ljava/lang/Object;", false));
            insnList.add((AbstractInsnNode)new TypeInsnNode(192, "org/lwjgl/system/FunctionProvider"));
            insnList.add((AbstractInsnNode)new MethodInsnNode(184, "org/lwjgl/nanovg/NanoVGGLConfig", "config", "(JLorg/lwjgl/system/FunctionProvider;)V", false));
            insnList.add((AbstractInsnNode)new InsnNode(177));
            methodNode.instructions.clear();
            methodNode.instructions.insert(insnList);
        }
    }

    static {
    }
}

