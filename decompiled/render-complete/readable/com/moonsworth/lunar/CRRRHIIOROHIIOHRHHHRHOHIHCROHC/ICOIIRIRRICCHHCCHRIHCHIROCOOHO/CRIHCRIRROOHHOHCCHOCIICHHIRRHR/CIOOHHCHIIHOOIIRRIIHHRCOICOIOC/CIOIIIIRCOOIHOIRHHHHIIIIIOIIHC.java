/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.ImmutableSet$Builder
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.Generated;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=25)
public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends Record
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    @NotNull
    final private Map<String, String> values;
    @NotNull
    final private Set<String> flags;
    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CCOHORHRRORCRICRRHCOOCIOCORCCC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Map.of(), Set.of());

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@NotNull Map<String, String> map, @NotNull Set<String> set) {
        super();
        this.values = map;
        this.flags = set;
    }

    @Contract(value="->new")
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OIHOOOIHOOHCHHIRICIHOHOCCHHRIH() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @Contract(value="_->this")
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        if (this.isEmpty()) {
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isEmpty()) {
            return this;
        }
        HashMap<String, String> hashMap = new HashMap<String, String>(this.values);
        hashMap.putAll(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values);
        ImmutableSet.Builder builder = ImmutableSet.builder();
        builder.addAll(this.flags);
        builder.addAll(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.flags);
        return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Map<String, String>)ImmutableMap.copyOf(hashMap), (Set<String>)builder.build());
    }

    public String OIHCROIORORIHROIRIICCIHHHCRICR() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry<String, String> object : this.values.entrySet()) {
            String string = object.getKey();
            String string2 = object.getValue();
            stringBuilder.append("#define ").append(string).append(" ").append(string2).append('\n');
        }
        for (String string : this.flags) {
            stringBuilder.append("#define ").append(string).append('\n');
        }
        return stringBuilder.toString();
    }

    public boolean isEmpty() {
        return this.values.isEmpty() && this.flags.isEmpty();
    }

    @Override
    public Map<String, String> bridge$values() {
        return this.values;
    }

    @Override
    public Collection<String> bridge$flags() {
        return this.flags;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "values;flags", "values", "flags"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "values;flags", "values", "flags"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "values;flags", "values", "flags"}, this, object);
    }

    @NotNull
    public Map<String, String> CCHIOIRCCOCICOORORICOCHROOHROH() {
        return this.values;
    }

    @NotNull
    public Set<String> flags() {
        return this.flags;
    }

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private ImmutableMap.Builder<String, String> values;
        private ImmutableSet.Builder<String> flags;

        @Override
        public void bridge$copyFrom(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            this.values.putAll(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$values());
            this.flags.addAll(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$flags());
        }

        @Override
        public void bridge$copyFrom(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            this.values.putAll(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$values());
            this.flags.addAll(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$flags());
        }

        @Override
        public void bridge$define(@NotNull String string, String string2) {
            if (this.values == null) {
                this.values = ImmutableMap.builder();
            }
            this.values.put((Object)string, (Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RORCHHORCIHICIIHOIIROIHROICHRI(string2));
        }

        @Override
        public void bridge$define(@NotNull String string) {
            if (this.flags == null) {
                this.flags = ImmutableSet.builder();
            }
            this.flags.add((Object)string);
        }

        @Override
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$build() {
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Map<String, String>)(this.values == null ? ImmutableMap.of() : this.values.build()), (Set<String>)(this.flags == null ? ImmutableSet.of() : this.flags.build()));
        }

        private static String RORCHHORCIHICIIHOIIROIHROICHRI(String string) {
            return string.replaceAll("\n", "\\\\\n");
        }

        @Override
        public Map<String, String> bridge$values() {
            return Map.of();
        }

        @Override
        public Collection<String> bridge$flags() {
            return List.of();
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }
    }
}

