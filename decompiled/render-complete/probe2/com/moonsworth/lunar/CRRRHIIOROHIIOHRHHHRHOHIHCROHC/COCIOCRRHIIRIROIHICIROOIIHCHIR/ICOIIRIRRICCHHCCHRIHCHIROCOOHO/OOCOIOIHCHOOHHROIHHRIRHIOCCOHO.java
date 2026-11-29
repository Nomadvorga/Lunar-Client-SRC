/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.ichor.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record {
    private final CRIHCRIRROOHHOHCCHOCIICHHIRRHR HCHOCOCCCICHICOCHCCCORIOOHCIRI;
    private final int RCORCIHOIIRIHOIROIOCCCCHHOCHHC;
    private final Map<String, AnnotationNode> annotations;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, int n, List<AnnotationNode> list) {
        this(cRIHCRIRROOHHOHCCHOCIICHHIRRHR, n, new HashMap<String, AnnotationNode>());
        if (list != null) {
            for (AnnotationNode annotationNode : list) {
                this.annotations.put(annotationNode.desc, annotationNode);
            }
        }
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, int n, Map<String, AnnotationNode> map) {
        super();
        this.HCHOCOCCCICHICOCHCCCORIOOHCIRI = cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
        this.RCORCIHOIIRIHOIROIOCCCCHHOCHHC = n;
        this.annotations = map;
    }

    public AbstractInsnNode load() {
        return new VarInsnNode(this.HCHOCOCCCICHICOCHCCCORIOOHCIRI.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH().getOpcode(21), this.RCORCIHOIIRIHOIROIOCCCCHHOCHHC);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "type;index;annotations", "HCHOCOCCCICHICOCHCCCORIOOHCIRI", "RCORCIHOIIRIHOIROIOCCCCHHOCHHC", "annotations"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "type;index;annotations", "HCHOCOCCCICHICOCHCCCORIOOHCIRI", "RCORCIHOIIRIHOIROIOCCCCHHOCHHC", "annotations"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "type;index;annotations", "HCHOCOCCCICHICOCHCCCORIOOHCIRI", "RCORCIHOIIRIHOIROIOCCCCHHOCHHC", "annotations"}, this, object);
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR COIHICCCHICIOOOOICOOIIRRHIRRIR() {
        return this.HCHOCOCCCICHICOCHCCCORIOOHCIRI;
    }

    public int index() {
        return this.RCORCIHOIIRIHOIROIOCCCCHHOCHHC;
    }

    public Map<String, AnnotationNode> CCIRIHCCICIIOHOOOCCHHORRCCROCH() {
        return this.annotations;
    }
}

