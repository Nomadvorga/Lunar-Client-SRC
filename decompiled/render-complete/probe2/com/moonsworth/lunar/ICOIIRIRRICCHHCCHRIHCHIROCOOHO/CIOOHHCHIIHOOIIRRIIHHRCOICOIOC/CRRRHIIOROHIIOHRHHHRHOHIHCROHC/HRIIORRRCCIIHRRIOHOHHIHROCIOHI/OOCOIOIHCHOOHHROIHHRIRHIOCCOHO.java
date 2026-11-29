/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Modifier;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public abstract <A extends Annotation> A getAnnotation(Class<A> var1);

    public abstract boolean hasAnnotation(Class<?> var1);

    public abstract boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<? extends Annotation>[] var1);

    public abstract AnnotatedElement IIRIIOIIOIHIHOHRIOHHCHOCCRCOHR();

    protected abstract int getModifiers();

    public boolean isPublic() {
        return Modifier.isPublic(this.getModifiers());
    }

    public abstract String getName();

    public abstract HCOOHOOCIIIHOICIOCHCOCCOIIIIIH getType();

    public abstract Class<?> getRawType();

    @Deprecated
    public abstract Iterable<Annotation> CCROIIIRHIRORRCOCRORIOCHIOIRHC();

    public abstract boolean equals(Object var1);

    public abstract int hashCode();

    public abstract String toString();
}

