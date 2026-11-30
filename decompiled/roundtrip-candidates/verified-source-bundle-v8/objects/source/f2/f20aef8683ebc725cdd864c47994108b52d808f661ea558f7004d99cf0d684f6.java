/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC
 *  com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  com.moonsworth.lunar.ichor.util.OICHIRCRICRRCCOCCIRIIOCOOHOHCR
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 */
package com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

import com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ichor.util.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OICHIRCRICRRCCOCCIRIIOCOOHOHCR {
    private static final String OIHHHIROICCOIOCCRHRCHIIICOHICH = Type.getInternalName(ORRHOCCIOCCOHRHRRCRHRCROROCIOI.class);

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super(new String[]{"net/minecraft/client/"});
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO[] ORROHCOIIRHIHRRRICICIHOOCIOIRO() {
        return new RRHICHRIRRRCORIIIOICHIOIROCCRO[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FINAL};
    }

    @OHICCRROROHOORIOHHOIHIHHIRCOHC
    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(ClassNode classNode, MethodNode methodNode) {
        InsnList insnList = methodNode.instructions;
        for (AbstractInsnNode abstractInsnNode : insnList) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(insnList, abstractInsnNode);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(insnList, abstractInsnNode);
        }
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InsnList insnList, AbstractInsnNode abstractInsnNode) {
        if (abstractInsnNode instanceof MethodInsnNode) {
            MethodInsnNode methodInsnNode = (MethodInsnNode)abstractInsnNode;
            if (methodInsnNode.owner.equals("java/lang/Math") && methodInsnNode.name.equals("random") && methodInsnNode.desc.equals("()D")) {
                MethodInsnNode methodInsnNode2 = new MethodInsnNode(184, "java/util/concurrent/ThreadLocalRandom", "current", "()Ljava/util/concurrent/ThreadLocalRandom;");
                insnList.insertBefore((AbstractInsnNode)methodInsnNode, (AbstractInsnNode)methodInsnNode2);
                methodInsnNode.setOpcode(182);
                methodInsnNode.owner = "java/util/concurrent/ThreadLocalRandom";
                methodInsnNode.name = "nextDouble";
            }
        }
    }

    private static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(InsnList insnList, AbstractInsnNode abstractInsnNode) {
        MethodInsnNode methodInsnNode;
        AbstractInsnNode abstractInsnNode2;
        TypeInsnNode typeInsnNode;
        if (abstractInsnNode instanceof TypeInsnNode && (typeInsnNode = (TypeInsnNode)abstractInsnNode).getOpcode() == 187 && typeInsnNode.desc.equals("java/util/Random") && (abstractInsnNode2 = insnList.get(insnList.indexOf(abstractInsnNode) + 2)) instanceof MethodInsnNode && CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(methodInsnNode = (MethodInsnNode)abstractInsnNode2)) {
            typeInsnNode.desc = OIHHHIROICCOIOCCRHRCHIIICOHICH;
            methodInsnNode.owner = OIHHHIROICCOIOCCRHRCHIIICOHICH;
        }
    }

    private static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(MethodInsnNode methodInsnNode) {
        return methodInsnNode.getOpcode() == 183 && methodInsnNode.owner.equals("java/util/Random") && methodInsnNode.name.equals("<init>") && methodInsnNode.desc.equals("()V");
    }

    static {
    }
}

