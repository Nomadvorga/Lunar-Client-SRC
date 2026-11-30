/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements Comparable<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    private final String OIRRCIHICHRHCHHICIORRCOROCHCHI;
    private final Component ICCCHHCRRCHOHOCHIOHHOCCOOOOCCI;
    private final int CICOCRRHIHOOORIIHCIHIORHHHOHRO;
    private final long OOCORICHRHHRRIRHORHICOOICCHOHR;

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return this.CICOCRRHIHOOORIIHCIHIORHHHOHRO - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CICOCRRHIHOOORIIHCIHIORHHHOHRO;
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOIRCROOCIORHIIHHOCOHHICCIHHCI() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @Generated
    public String RIIOHOORHRCCICHHRHOROCRHIRROIC() {
        return this.OIRRCIHICHRHCHHICIORRCOROCHCHI;
    }

    @Generated
    public Component OORCROIHCOHOIHIRORCCRHHRIIRCCR() {
        return this.ICCCHHCRRCHOHOCHIOHHOCCOOOOCCI;
    }

    @Generated
    public int getPriority() {
        return this.CICOCRRHIHOOORIIHCIHIORHHHOHRO;
    }

    @Generated
    public long ICCORRIRHHORRICCHCIORCRRRORIOH() {
        return this.OOCORICHRHHRRIRHORHICOOICCHOHR;
    }

    @Generated
    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Component component, int n, long l) {
        super();
        this.OIRRCIHICHRHCHHICIORRCOROCHCHI = string;
        this.ICCCHHCRRCHOHOCHIOHHOCCOOOOCCI = component;
        this.CICOCRRHIHOOORIIHCIHIORHHHOHRO = n;
        this.OOCORICHRHHRRIRHORHICOOICCHOHR = l;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.canEqual(this)) {
            return false;
        }
        String string = this.RIIOHOORHRCCICHHRHOROCRHIRROIC();
        String string2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOHOORHRCCICHHRHOROCRHIRROIC();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        String string = this.RIIOHOORHRCCICHHRHOROCRHIRROIC();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        return n2;
    }

    @Override
    public /* synthetic */ int compareTo(@NotNull Object object) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object);
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private String channel;
        private Component component;
        private long duration = 1000L;
        private int priority;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCRCRCOCCHRRHIHIIIHHRIHIRRRHHH(String string) {
            this.channel = string;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHRRIHORRHOCOIOROOCIHROHHCOIRH(Component component) {
            this.component = component;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COCRHOOHOCCIIRORRHHCRCHOHHCHCI(long l) {
            this.duration = l;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            this.priority = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getPriority();
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHCICROCIOHICHCIIRRHCIOIHHCIOR(int n) {
            this.priority = n;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHOIHCHRICRIIIOHRIIHIIIRICCHRI() {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.channel, this.component, this.priority, OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime() + this.duration);
        }
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        LOW(0),
        HIGH(10),
        CRITICAL(20);

        private final int priority;

        @Generated
        public int getPriority() {
            return this.priority;
        }

        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2) {
            this.priority = n2;
        }

        static {
        }
    }
}

