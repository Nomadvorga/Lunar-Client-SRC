/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.Generated;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public int RHHRRHHRIHICIIIORIHORHIRIHIIIO();

    public String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object ... var1);

    public <T> String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Function<T, String> var1, T ... var2);

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOCORHHHHOHCRHOCRRIRCCHHRCIIRO(String string) {
        return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HICHIHIICIHICIRICHCIOHRCHICICI() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        final private List<Object> RRCCCHICOOCCHOHOROCOHOIRHHOCHI = new ArrayList<Object>();
        private List<Object> OOOICOOOIRCCHOIIOIOORCHIOCOOHO = null;
        private String HIHRIRICOOCOHIHHIRICCRRCRHIHHO = "";
        private boolean IOIRIRHIRIOOIOOHIHHCHIIHCCICHC = false;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCIRIHCCICIIOHOOOCCHHORRCCROCH(String string) {
            this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO = this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO + string;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RROCCHHCCCHHOOHOIIHHHRRICIROHO(Supplier<?> supplier) {
            if (supplier == null) {
                return this;
            }
            if (this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO == null) {
                this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO = new ArrayList<Object>();
            }
            if (!this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO.isEmpty()) {
                this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO.add(this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO);
                this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO = "";
            }
            this.IOIRIRHIRIOOIOOHIHHCHIIHCCICHC = true;
            this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO.add(supplier);
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COROORHCRICCRORHRICIIHIROICHOC() {
            if (this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO != null) {
                this.OIHRRCRICIRCHHIHOOIHCICOIROHOR();
            } else {
                this.RRCCCHICOOCCHOHOROCOHOIRHHOCHI.add(this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO);
            }
            this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO = "";
            return this;
        }

        private void OIHRRCRICIRCHHIHOOIHCICOIROHOR() {
            if (!this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO.isEmpty()) {
                this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO.add(this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO);
            }
            Object[] objectArray = this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO.toArray();
            this.RRCCCHICOOCCHOHOROCOHOIRHHOCHI.add(() -> {
                StringBuilder stringBuilder = new StringBuilder();
                for (Object object : objectArray) {
                    if (object instanceof Supplier) {
                        Supplier supplier = (Supplier)object;
                        stringBuilder.append(supplier.get().toString());
                        continue;
                    }
                    stringBuilder.append(object.toString());
                }
                return stringBuilder.toString();
            });
            this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO = null;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HORIIOHCHHOHHIIOHHCHCOCCCHIRHR() {
            if (this.RRCCCHICOOCCHOHOROCOHOIRHHOCHI.isEmpty() && (this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO == null || this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO.isEmpty())) {
                if (this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO.isEmpty()) {
                    throw new RuntimeException("CachedReplacement.Builder created with nothing set!");
                }
                return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO);
            }
            if (this.OOOICOOOIRCCHOIIOIOORCHIOCOOHO != null) {
                this.OIHRRCRICIRCHHIHOOIHCICOIROHOR();
            } else if (!this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO.isEmpty()) {
                this.RRCCCHICOOCCHOHOROCOHOIRHHOCHI.add(this.HIHRIRICOOCOHIHHIRICCRRCRHIHHO);
            }
            if (this.IOIRIRHIRIOOIOOHIHHCHIIHCCICHC) {
                return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.RRCCCHICOOCCHOHOROCOHOIRHHOCHI.toArray());
            }
            return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.RRCCCHICOOCCHOHOROCOHOIRHHOCHI.toArray(new String[0]));
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }
    }
}

