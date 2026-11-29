/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.function.Supplier;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> {
    final private boolean RRRHORIROIHCHCRICOICIICICCRCOI;
    final private boolean IICHCHRRHCHOHIROCOOOIRCRCRHROO;
    private boolean IROHRRRIOIHRRHICIRIHRCRCICRIHO = false;
    private T ORIIHCCIOCRCOCOCRCRIIOHCCRROCR;
    private Supplier<T> supplier = null;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(T t2, boolean bl) {
        this(t2, bl, false);
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(T t2, boolean bl, boolean bl2) {
        super();
        this.RRRHORIROIHCHCRICOICIICICCRCOI = bl;
        this.ORIIHCCIOCRCOCOCRCRIIOHCCRROCR = t2;
        this.IICHCHRRHCHOHIROCOOOIRCRCRHROO = bl2;
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> OCOIRIOIHHHOOIRICRIOCRORIIOROI(T t2) {
        if (!this.RRRHORIROIHCHCRICOICIICICCRCOI && t2 == null) {
            throw new NullPointerException();
        }
        this.supplier = null;
        this.ORIIHCCIOCRCOCOCRCRIIOHCCRROCR = t2;
        return this;
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Supplier<T> supplier) {
        if (!this.RRRHORIROIHCHCRICOICIICICCRCOI && supplier == null) {
            throw new NullPointerException();
        }
        this.supplier = supplier;
        return this;
    }

    public T get() {
        if (this.supplier != null) {
            if (this.IICHCHRRHCHOHIROCOOOIRCRCRHROO && this.IROHRRRIOIHRRHICIRIHRCRCICRIHO) {
                return this.ORIIHCCIOCRCOCOCRCRIIOHCCRROCR;
            }
            T t2 = this.supplier.get();
            if (t2 == null && !this.RRRHORIROIHCHCRICOICIICICCRCOI) {
                throw new NullPointerException();
            }
            if (this.IICHCHRRHCHOHIROCOOOIRCRCRHROO) {
                this.ORIIHCCIOCRCOCOCRCRIIOHCCRROCR = t2;
                this.IROHRRRIOIHRRHICIRIHRCRCICRIHO = true;
            }
            return t2;
        }
        return this.ORIIHCCIOCRCOCOCRCRIIOHCCRROCR;
    }

    public void clearCache() {
        if (!this.IICHCHRRHCHOHIROCOOOIRCRCRHROO) {
            throw new IllegalStateException("Not a caching HudComponentValue!");
        }
        if (this.supplier == null) {
            return;
        }
        this.IROHRRRIOIHRRHICIRIHRCRCICRIHO = false;
        this.ORIIHCCIOCRCOCOCRCRIIOHCCRROCR = null;
    }
}

