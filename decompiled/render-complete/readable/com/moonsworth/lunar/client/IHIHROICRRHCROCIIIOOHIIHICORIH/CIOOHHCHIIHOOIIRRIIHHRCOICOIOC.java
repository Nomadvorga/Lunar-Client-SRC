/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IHIHROICRRHCROCIIIOOHIIHICORIH;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.lang.management.ManagementFactory;
import java.lang.management.MonitorInfo;
import java.lang.management.ThreadInfo;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Thread
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public final static long HHOOCOIHCRRRRIICOOCIRHRRICHRRH = 10000L;
    public final static int OOHROOHOOIOHRIIHOHHCCIHIRRROHI = 87;
    private long IIHOIIRIICRROHCRRCRIRIORCIRRIR = 0L;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        this.handle(CCIHRCIHIIRIRCCRORROORHRRRICCC.class, cCIHRCIHIIRIRCCRORROORHRRRICCC -> {
            this.IIHOIIRIICRROHCRRCRIRIORCIRRIR = System.currentTimeMillis();
        });
    }

    @Override
    public void run() {
        while (true) {
            if (this.IIHOIIRIICRROHCRRCRIRIORCIRRIR != 0L && System.currentTimeMillis() > this.IIHOIIRIICRROHCRRCRIRIORCIRRIR + 10000L) {
                ThreadInfo[] threadInfoArray;
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("DEADLOCK", (Object)"Forcefully crashed Minecraft.", new Object[0]);
                for (ThreadInfo threadInfo : threadInfoArray = ManagementFactory.getThreadMXBean().dumpAllThreads(true, true)) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(threadInfo);
                }
                break;
            }
            try {
                Thread.sleep(10000L);
            }
            catch (InterruptedException interruptedException) {}
        }
        System.exit(87);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ThreadInfo threadInfo) {
        System.out.println("---------------------------------");
        System.out.println("\tName: " + threadInfo.getThreadName());
        System.out.println("\tID: " + threadInfo.getThreadId());
        System.out.println("\tSuspended: " + threadInfo.isSuspended());
        System.out.println("\tNative: " + threadInfo.isInNative());
        System.out.println("\tState: " + String.valueOf((Object)threadInfo.getThreadState()));
        System.out.println("\tBlocked Time: " + threadInfo.getBlockedTime());
        System.out.println("\tBlocked Count: " + threadInfo.getBlockedCount());
        if (threadInfo.getLockedMonitors().length != 0) {
            System.out.println("\tLocked monitors:");
            for (MonitorInfo object : threadInfo.getLockedMonitors()) {
                System.out.println("\t\tMonitor: " + String.valueOf(object.getLockedStackFrame()));
            }
        }
        if (threadInfo.getLockOwnerId() != -1L) {
            System.out.println("\tLock Owner Id: " + threadInfo.getLockOwnerId());
        }
        System.out.println("\tStack Trace:");
        for (StackTraceElement stackTraceElement : threadInfo.getStackTrace()) {
            System.out.println("\t\t" + String.valueOf(stackTraceElement));
        }
        System.out.println("---------------------------------");
    }
}

