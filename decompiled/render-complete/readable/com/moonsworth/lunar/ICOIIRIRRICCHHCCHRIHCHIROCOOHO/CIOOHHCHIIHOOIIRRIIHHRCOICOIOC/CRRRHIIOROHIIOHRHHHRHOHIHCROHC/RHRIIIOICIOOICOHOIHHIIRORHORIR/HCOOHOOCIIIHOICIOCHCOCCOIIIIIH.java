/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.io.IOException;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    private HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    public static void OCOIRIOIHHHOOIRICRIOCRORIIOROI(Throwable throwable) {
        if (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CCIHRCIHIIRIRCCRORROORHRRRICCC(throwable)) {
            if (throwable instanceof Error) {
                throw (Error)throwable;
            }
            if (throwable instanceof RuntimeException) {
                throw (RuntimeException)throwable;
            }
            throw new RuntimeException(throwable);
        }
    }

    private static boolean CCIHRCIHIIRIRCCRORROORHRRRICCC(Throwable throwable) {
        return throwable instanceof VirtualMachineError || throwable instanceof ThreadDeath || throwable instanceof InterruptedException || throwable instanceof ClassCircularityError || throwable instanceof ClassFormatError || throwable instanceof IncompatibleClassChangeError || throwable instanceof BootstrapMethodError || throwable instanceof VerifyError;
    }

    public static <T> T CRRRHIIOROHIIOHRHHHRHOHIHCROHC(IOException iOException) {
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HHIICHROIRHHCIRCIIOCOOHICCRIOC(iOException);
        return null;
    }

    private static <E extends Throwable> void HHIICHROIRHHCIRCIIOCOOHICCRIOC(Throwable throwable) {
        throw throwable;
    }
}

