/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.lwjgl.system.FunctionProvider
 */
package com.moonsworth.lunar.client.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

import com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import org.lwjgl.system.FunctionProvider;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements FunctionProvider {
    static private Class<?> ROCHIOICRRORCCHROHOHRRRHIIIIIR;
    final private Method ORHCIHOIOIHOHHRHCORCICOHIOCIHO;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
        try {
            this.ORHCIHOIOIHOHHRHCORCICOHIOCIHO = ROCHIOICRRORCCHROHOHRRRHIIIIIR.getDeclaredMethod("getFunctionAddress", String.class);
            this.ORHCIHOIOIHOHHRHCORCICOHIOCIHO.setAccessible(true);
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public long getFunctionAddress(CharSequence charSequence) {
        try {
            return (Long)this.ORHCIHOIOIHOHHRHCORCICOHIOCIHO.invoke(null, charSequence.toString());
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public long getFunctionAddress(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    static {
        if (!(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class.getClassLoader() instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) {
            try {
                ROCHIOICRRORCCHROHOHRRRHIIIIIR = Class.forName("org.lwjgl.opengl.GLContext", true, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class.getClassLoader());
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                throw new RuntimeException(reflectiveOperationException);
            }
        }
    }
}

