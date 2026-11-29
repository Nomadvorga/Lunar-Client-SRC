/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.objectweb.asm.MethodVisitor
 *  org.objectweb.asm.Type
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import lombok.Generated;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final List<Consumer<MethodVisitor>> COCRCCIHHHHRRORCCRIIOHCIROOCHI = new ArrayList<Consumer<MethodVisitor>>();
    private final List<Type> OCCCROCHCROIRRCCICCCCRHICOCIIR = new ArrayList<Type>();
    private final List<Object> RHHRRHHRRHRCROHHOHIOOOHROICHRR = new ArrayList<Object>();
    private int OIOORCOOHHHHRRCIIOCCOOHHOHRHCO = 0;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    public String COCOIIIHIRCIHIRRROHHRIRIHHOOCR(Object object) {
        for (int i = 0; i < this.OCCCROCHCROIRRCCICCCCRHICOCIIR.size(); ++i) {
            if (this.RHHRRHHRRHRCROHHOHIOOOHROICHRR.get(i) != object) continue;
            return "_" + i;
        }
        this.OCCCROCHCROIRRCCICCCCRHICOCIIR.add(Type.getType(object.getClass()));
        this.RHHRRHHRRHRCROHHOHIOOOHROICHRR.add(object);
        return "_" + this.OIOORCOOHHHHRRCIIOCCOOHHOHRHCO++;
    }

    public void IHIHROICRRHCROCIIIOOHIIHICORIH(Consumer<MethodVisitor> consumer) {
        this.COCRCCIHHHHRRORCCRIIOHCIROOCHI.add(consumer);
    }

    @Generated
    public List<Consumer<MethodVisitor>> CROIRROORIHHCOHHCOCOIRIOCRCOHI() {
        return this.COCRCCIHHHHRRORCCRIIOHCIROOCHI;
    }

    @Generated
    public List<Type> HHOORRICHOOOIRHOHOROOHHICIOROI() {
        return this.OCCCROCHCROIRRCCICCCCRHICOCIIR;
    }

    @Generated
    public List<Object> IRHRHRHHCICHRCHIIRCHCIOHHROCCO() {
        return this.RHHRRHHRRHRCROHHOHIOOOHROICHRR;
    }
}

