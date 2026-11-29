/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMaps
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC;

import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
    static final public COOCOOOHIOOOOCHRIRIRORHOHIOCHR CCRRICHCOHIIIIHCOIIHCOICCROCIH = new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Reference2ObjectMaps.emptyMap());
    final Reference2ObjectMap<RHRIIIOICIOOICOHOIHHIIRORHORIR<?>, Optional<?>> RHCRHHIIOIROOCHCRIRIHICHOOOIOI;

    COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Reference2ObjectMap<RHRIIIOICIOOICOHOIHHIIRORHORIR<?>, Optional<?>> reference2ObjectMap) {
        super();
        this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI = reference2ObjectMap;
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIIOHRIIRIIOOOROIIHCHHIIROHHHH() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @Nullable
    public <T> Optional<T> ORROHCOIIRHIHRRRICICIHOOCIOIRO(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        return (Optional)this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI.get(rHRIIIOICIOOICOHOIHHIIRORHORIR);
    }

    public Set<Map.Entry<RHRIIIOICIOOICOHOIHHIIRORHORIR<?>, Optional<?>>> entrySet() {
        return this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI.entrySet();
    }

    public int size() {
        return this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI.size();
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR RRHICHRIRRRCORIIIOICHIOIROCCRO(Predicate<RHRIIIOICIOOICOHOIHHIIRORHORIR<?>> predicate) {
        if (this.isEmpty()) {
            return CCRRICHCOHIIIIHCOIIHCOICCROCIH;
        }
        Reference2ObjectArrayMap reference2ObjectArrayMap = new Reference2ObjectArrayMap(this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI);
        reference2ObjectArrayMap.keySet().removeIf(predicate);
        return reference2ObjectArrayMap.isEmpty() ? CCRRICHCOHIIIIHCOIIHCOICCROCIH : new COOCOOOHIOOOOCHRIRIRORHOHIOCHR((Reference2ObjectMap<RHRIIIOICIOOICOHOIHHIIRORHORIR<?>, Optional<?>>)reference2ObjectArrayMap);
    }

    public boolean isEmpty() {
        return this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI.isEmpty();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof COOCOOOHIOOOOCHRIRIRORHOHIOCHR)) return false;
        COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)object;
        if (!this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI.equals(cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHCRHHIIOIROOCHCRIRIHICHOOOIOI)) return false;
        return true;
    }

    public int hashCode() {
        return this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI.hashCode();
    }

    public String toString() {
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RHCRHHIIOIROOCHCRIRIHICHOOOIOI);
    }

    static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Reference2ObjectMap<RHRIIIOICIOOICOHOIHHIIRORHORIR<?>, Optional<?>> reference2ObjectMap) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('{');
        boolean bl = true;
        for (Map.Entry entry : Reference2ObjectMaps.fastIterable(reference2ObjectMap)) {
            if (bl) {
                bl = false;
            } else {
                stringBuilder.append(", ");
            }
            Optional optional = (Optional)entry.getValue();
            if (optional.isPresent()) {
                stringBuilder.append(entry.getKey());
                stringBuilder.append(">");
                stringBuilder.append(optional.get());
                continue;
            }
            stringBuilder.append("!");
            stringBuilder.append(entry.getKey());
        }
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final Reference2ObjectMap<RHRIIIOICIOOICOHOIHHIIRORHORIR<?>, Optional<?>> RRIHHICICHHOIOIORHOIRCRIOCCRIO = new Reference2ObjectArrayMap();

        public <T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR, T t2) {
            this.RRIHHICICHHOIOIORHOIRCRIOCCRIO.put(rHRIIIOICIOOICOHOIHHIIRORHORIR, Optional.of(t2));
            return this;
        }

        public <T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CICIOCIOOCROCIORCRHOHHRRIOOHHI(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
            this.RRIHHICICHHOIOIORHOIRCRIOCCRIO.put(rHRIIIOICIOOICOHOIHHIIRORHORIR, Optional.empty());
            return this;
        }

        public COOCOOOHIOOOOCHRIRIRORHOHIOCHR CCOCOHRCOHRIIOCHOOHHOOCRRIRCRO() {
            return this.RRIHHICICHHOIOIORHOIRCRIOCCRIO.isEmpty() ? CCRRICHCOHIIIIHCOIIHCOICCROCIH : new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(this.RRIHHICICHHOIOIORHOIRCRIOCCRIO);
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }
    }
}

