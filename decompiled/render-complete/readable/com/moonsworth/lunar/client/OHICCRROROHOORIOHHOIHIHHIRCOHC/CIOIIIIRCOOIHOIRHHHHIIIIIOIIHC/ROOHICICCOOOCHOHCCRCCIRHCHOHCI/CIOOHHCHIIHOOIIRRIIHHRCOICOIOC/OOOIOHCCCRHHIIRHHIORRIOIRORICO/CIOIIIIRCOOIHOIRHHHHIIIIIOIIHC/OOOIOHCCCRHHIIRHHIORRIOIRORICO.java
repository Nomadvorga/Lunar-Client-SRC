/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import lombok.Generated;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private Stack<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCOORIOCROIHIIHHCOORHOIIROHORR = new Stack();
    final private Stack<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IICHOOROIHRCIIRROORHCHOOCHHRII = new Stack();
    private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RCHIRIIRCCIROCRIOOIRRIHCRCRHII = null;
    private boolean running = false;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    public void OHORRCCHOIICCOOOCIICCRIRIOROCR() {
        if (this.running) {
            return;
        }
        this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    }

    public void endBatch() {
        if (this.running) {
            return;
        }
        if (this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII != null) {
            if (!this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII.isEmpty()) {
                this.HCOORIOCROIHIIHHCOORHOIIROHORR.push(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII));
                this.IICHOOROIHRCIIRROORHCHOOCHHRII.clear();
            }
            this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII = null;
        }
    }

    public void CRCCORIHHOHHCOHCCROHHOIIIHHICO() {
        if (this.running) {
            return;
        }
        this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII = null;
    }

    public boolean CIIROHHOROOIRICOCRCOROORHCIRRR() {
        return this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII != null;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Runnable runnable, Runnable runnable2) {
        if (this.running) {
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(runnable, runnable2);
        if (this.CIIROHHOROOIRICOCRCOROORHCIRRR()) {
            this.RCHIRIIRCCIROCRIOOIRRIHCRCRHII.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        } else {
            this.HCOORIOCROIHIIHHCOORHOIIROHORR.push(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            this.IICHOOROIHRCIIRROORHCHOOCHHRII.clear();
        }
        if (this.HCOORIOCROIHIIHHCOORHOIIROHORR.size() > 50) {
            this.HCOORIOCROIHIIHHCOORHOIIROHORR.remove(0);
        }
    }

    public void undo() {
        if (this.HCOORIOCROIHIIHHCOORHOIIROHORR.isEmpty()) {
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HCOORIOCROIHIIHHCOORHOIIROHORR.pop();
        this.running = true;
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIORCRROOHOOICIHCIHIIRCIOCICCC.run();
        this.running = false;
        this.IICHOOROIHRCIIRROORHCHOOCHHRII.push(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public void redo() {
        if (this.IICHOOROIHRCIIRROORHCHOOCHHRII.isEmpty()) {
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.IICHOOROIHRCIIRROORHCHOOCHHRII.pop();
        this.running = true;
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCRRHCIHHCCCOOCOOORCCCORRCIHO.run();
        this.running = false;
        this.HCOORIOCROIHIIHHCOORHOIIROHORR.push(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public void clear() {
        this.HCOORIOCROIHIIHHCOORHOIIROHORR.clear();
        this.IICHOOROIHRCIIRROORHCHOOCHHRII.clear();
    }

    public boolean canUndo() {
        return !this.HCOORIOCROIHIIHHCOORHOIIROHORR.isEmpty();
    }

    public boolean canRedo() {
        return !this.IICHOOROIHRCIIRROORHCHOOCHHRII.isEmpty();
    }

    @Generated
    public void setRunning(boolean bl) {
        this.running = bl;
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list) {
            super(() -> {
                for (int i = list.size() - 1; i >= 0; --i) {
                    ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)list.get((int)i)).RIORCRROOHOOICIHCIHIIRCIOCICCC.run();
                }
            }, () -> {
                for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : list) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCRRHCIHHCCCOOCOOORCCCORRCIHO.run();
                }
            });
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        final private Runnable RIORCRROOHOOICIHCIHIIRCIOCICCC;
        final private Runnable OOCRRHCIHHCCCOOCOOORCCCORRCIHO;

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Runnable runnable, Runnable runnable2) {
            super();
            this.RIORCRROOHOOICIHCIHIIRCIOCICCC = runnable;
            this.OOCRRHCIHHCCCOOCOOORCCCORRCIHO = runnable2;
        }
    }
}

