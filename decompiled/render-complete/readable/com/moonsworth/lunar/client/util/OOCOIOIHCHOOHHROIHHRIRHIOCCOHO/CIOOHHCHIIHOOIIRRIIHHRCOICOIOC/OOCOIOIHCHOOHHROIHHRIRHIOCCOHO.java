/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import lombok.Generated;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, L extends List<T>>
implements com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> {
    L IIHCIOHRHORRRIHHHCRCROCOROHCCC;

    @Override
    public <B> B ROHRORIOICHORHHHCRCIIRRHCCCOIR(Collection<T> collection) {
        this.IIHCIOHRHORRRIHHHCRCROCOROHCCC.removeAll(collection);
        return (B)this;
    }

    @Override
    public <B> B COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Collection<T> collection) {
        this.IIHCIOHRHORRRIHHHCRCROCOROHCCC.addAll(collection);
        return (B)this;
    }

    @Contract(value="_->this")
    public <B> B OHICCRROROHOORIOHHOIHIHHIRCOHC(Predicate<? super T> predicate) {
        this.IIHCIOHRHORRRIHHHCRCROCOROHCCC.removeIf(predicate);
        return (B)this;
    }

    public L build() {
        return this.IIHCIOHRHORRRIHHHCRCROCOROHCCC;
    }

    public List<T> RIIICOIRRIIORIRIIORORCHORHIHHH() {
        return Collections.unmodifiableList(this.IIHCIOHRHORRRIHHHCRCROCOROHCCC);
    }

    public static <T> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, List<T>> OICRRRICHCRRHHOCRCHIOOCORCCHRC() {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(new ArrayList());
    }

    public static <T, L extends List<T>> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, List<T>> HIOOCCRHRHROOOCIIRHHORORHOOIIH(L l) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, L>(l);
    }

    public static <T, L extends List<T>> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, List<T>> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(L l, Class<T> clazz) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, L>(l);
    }

    public static <T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T, List<T>> ICOCIRIIHCCICIICHIIOOHCOHHOROR() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ArrayList::new);
    }

    public static <T, L extends List<T>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T, L> RCOROIRCCIOOIOHIOICHOHIHCRIRRO(Supplier<L> supplier) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(supplier);
    }

    public static <T, L extends List<T>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T, L> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Supplier<L> supplier, Class<T> clazz) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(supplier);
    }

    @Generated
    protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(L l) {
        super();
        this.IIHCIOHRHORRRIHHHCRCROCOROHCCC = l;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T, L extends List<T>>
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T, L> {
        private final Supplier<L> CORCIRHOOHORORHRRCOCICROOHRROO;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Supplier<L> supplier) {
            super(null);
            this.CORCIRHOOHORORHRRCOCICROOHRROO = supplier;
        }

        @Override
        public <B> B ROHRORIOICHORHHHCRCIIRRHCCCOIR(Collection<T> collection) {
            if (this.IIHCIOHRHORRRIHHHCRCROCOROHCCC != null) {
                this.IIHCIOHRHORRRIHHHCRCROCOROHCCC.removeAll(collection);
            }
            return (B)this;
        }

        @Override
        public <B> B COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Collection<T> collection) {
            if (this.IIHCIOHRHORRRIHHHCRCROCOROHCCC == null) {
                this.IIHCIOHRHORRRIHHHCRCROCOROHCCC = (List)this.CORCIRHOOHORORHRRCOCICROOHRROO.get();
            }
            this.IIHCIOHRHORRRIHHHCRCROCOROHCCC.addAll(collection);
            return (B)this;
        }

        @Override
        public <B> B OHICCRROROHOORIOHHOIHIHHIRCOHC(Predicate<? super T> predicate) {
            if (this.IIHCIOHRHORRRIHHHCRCROCOROHCCC != null) {
                this.IIHCIOHRHORRRIHHHCRCROCOROHCCC.removeIf(predicate);
            }
            return (B)this;
        }

        @Override
        @Nullable
        public L build() {
            return (L)this.IIHCIOHRHORRRIHHHCRCROCOROHCCC;
        }

        @Override
        @Nullable
        public List<T> RIIICOIRRIIORIRIIORORCHORHIHHH() {
            return this.IIHCIOHRHORRRIHHHCRCROCOROHCCC == null ? null : super.RIIICOIRRIIORIRIIORORCHORHIHHH();
        }
    }
}

