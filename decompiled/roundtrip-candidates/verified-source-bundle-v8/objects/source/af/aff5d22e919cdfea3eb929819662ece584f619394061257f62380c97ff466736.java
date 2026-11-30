/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
 *  com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 *  com.moonsworth.lunar.ichor.util.HHIICHROIRHHCIRCIIOCOOHICCRIOC
 *  org.objectweb.asm.Type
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

import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.ichor.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ichor.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ichor.util.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import java.util.ArrayList;
import java.util.HashSet;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super("net.minecraft.*|com.mojang.*|[^\\/]+");
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO[] ORROHCOIIRHIHRRRICICIHOOCIOIRO() {
        return new RRHICHRIRRRCORIIIOICHIOIROCCRO[]{com.moonsworth.lunar.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PRE_META_MIXIN};
    }

    @CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(ClassNode classNode, com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIHRCIHIIRIRCCRORROORHRRRICCC((ClassNode)classNode) || (classNode.access & 0x400) != 0 || CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOIRIOIHHHOOIRICRIOCRORIIOROI((ClassNode)classNode)) {
            return;
        }
        HashSet<String> hashSet = new HashSet<String>();
        ArrayList<MethodNode> arrayList = new ArrayList<MethodNode>();
        for (MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals("newInstance")) {
                hashSet.add(this.HHRRRCHORCHHOIHOOOHOCCHIOIOHCR(methodNode.desc));
                continue;
            }
            if (!methodNode.name.equals("<init>")) continue;
            arrayList.add(methodNode);
        }
        for (MethodNode methodNode : arrayList) {
            if (hashSet.contains(this.HHRRRCHORCHHOIHOOOHOCCHIOIOHCR(methodNode.desc))) continue;
            classNode.methods.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(methodNode, classNode));
        }
    }

    private MethodNode CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final MethodNode methodNode, final ClassNode classNode) {
        final Type[] typeArray = Type.getArgumentTypes((String)methodNode.desc);
        MethodNode methodNode2 = new MethodNode(9, "newInstance", Type.getMethodDescriptor((Type)Type.getObjectType((String)classNode.name), (Type[])typeArray), null, null);
        methodNode2.instructions = new InsnList(){
            {
                super();
                this.add((AbstractInsnNode)new TypeInsnNode(187, classNode.name));
                this.add((AbstractInsnNode)new InsnNode(89));
                int n = 0;
                for (Type type : typeArray) {
                    this.add((AbstractInsnNode)new VarInsnNode(type.getOpcode(21), n));
                    n += type.getSize();
                }
                this.add((AbstractInsnNode)new MethodInsnNode(183, classNode.name, "<init>", methodNode.desc, false));
                this.add((AbstractInsnNode)new InsnNode(176));
            }
        };
        return methodNode2;
    }

    private String HHRRRCHORCHHOIHOOOHOCCHIOIOHCR(String string) {
        return string.substring(0, string.lastIndexOf(41) + 1);
    }
}

