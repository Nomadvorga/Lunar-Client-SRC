/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC
 *  com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CRRRHIIOROHIIOHRHHHRHOHIHCROHC
 *  com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.LdcInsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 */
package com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

import com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ichor.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
implements com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO[] ORROHCOIIRHIHRRRICICIHOOCIOIRO() {
        return new RRHICHRIRRRCORIIIOICHIOIROCCRO[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.INIT};
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.className().startsWith("com/moonsworth/");
    }

    @OHICCRROROHOORIOHHOIHIHHIRCOHC
    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(ClassNode classNode, MethodNode methodNode) {
        for (AbstractInsnNode abstractInsnNode : methodNode.instructions.toArray()) {
            TypeInsnNode typeInsnNode;
            if (!(abstractInsnNode instanceof MethodInsnNode)) continue;
            MethodInsnNode methodInsnNode = (MethodInsnNode)abstractInsnNode;
            if (!methodInsnNode.owner.startsWith("org/lwjgl/opengl/GL")) continue;
            InsnList insnList = new InsnList();
            for (Type type : typeInsnNode = Type.getArgumentTypes((String)methodInsnNode.desc)) {
                if (type == Type.LONG_TYPE || type == Type.DOUBLE_TYPE) {
                    insnList.add((AbstractInsnNode)new InsnNode(88));
                    continue;
                }
                insnList.add((AbstractInsnNode)new InsnNode(87));
            }
            TypeInsnNode typeInsnNode2 = new TypeInsnNode(187, "java/lang/RuntimeException");
            insnList.add((AbstractInsnNode)typeInsnNode2);
            insnList.add((AbstractInsnNode)new InsnNode(89));
            insnList.add((AbstractInsnNode)new LdcInsnNode((Object)"Tried to use an opengl function despite no opengl context present!"));
            insnList.add((AbstractInsnNode)new MethodInsnNode(183, "java/lang/RuntimeException", "<init>", "(Ljava/lang/String;)V", false));
            insnList.add((AbstractInsnNode)new InsnNode(191));
            methodNode.instructions.insert(abstractInsnNode, insnList);
            methodNode.instructions.remove(abstractInsnNode);
        }
    }
}

