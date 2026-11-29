/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public class RCORHCHCCORHIOICHIHCOOHHHOOHHH<K, V> {
    private final Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> HIIIIIRCIIRICCCICRCOORCORCHOHI = new LinkedHashMap<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>>();
    private final Function<V, Long> COIORIHRIRRORCIOCCHRCIOCHRIRCH;
    private final BiConsumer<K, V> COOICRHRORCRHRHHRRIIORRHIHHCIC;
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> COCCOROCIRHROHHORCCICRIIHRHROC;
    private final long CRCHRCHHCORRHRIRIHHRRRRHOCOIHC;
    private final long RICIHOHIOOOCRHOHHRCICOHOCCIIHI;
    private long HRCRIORHRHOHHHHRIHCOCHICRRCIIH;
    private final long HOCHCRIROHCOIOIOHOIHIHCOOCRIRO;

    public RCORHCHCCORHIOICHIHCOOHHHOOHHH(Function<V, Long> function, BiConsumer<K, V> biConsumer, long l, long l2, long l3) {
        super();
        this.COIORIHRIRRORCIOCCHRCIOCHRIRCH = function;
        this.COOICRHRORCRHRHHRRIIORRHIHHCIC = biConsumer;
        this.CRCHRCHHCORRHRIRIHHRRRRHOCOIHC = l;
        this.RICIHOHIOOOCRHOHHRCICOHOCCIIHI = l2;
        this.HOCHCRIROHCOIOIOHOIHIHCOOCRIRO = l3;
        this.OIOIHHIOCCHCHRICOCIRIHRHOHICCH();
    }

    public void OIOIHHIOCCHCHRICOCIRIHRHOHICCH() {
        IOOIRIRICCIHRCHRIRIROHIRHICROH.HRCICHRCOCCRCOIHIHHCRHRRIOCRHH().schedule(this::OIOIHHIOCCHCHRICOCIRIHRHOHICCH, 1L, TimeUnit.SECONDS);
        IOOIRIRICCIHRCHRIRIROHIRHICROH.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(() -> {
            long l = System.nanoTime();
            this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(l);
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public V put(K k, V v) {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            long l = System.nanoTime();
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>(l, this.COIORIHRIRRORCIOCCHRCIOCHRIRCH.apply(v), v);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = this.HIIIIIRCIIRICCCICRCOORCORCHOHI.remove(k);
            this.HIIIIIRCIIRICCCICRCOORCORCHOHI.put(k, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            if (this.HIIIIIRCIIRICCCICRCOORCORCHOHI.size() == 1) {
                this.COCCOROCIRHROHHORCCICRIIHRHROC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            }
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == null) {
                this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(l);
                return null;
            }
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH -= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == this.COCCOROCIRHROHHORCCICRIIHRHROC) {
                this.COCCOROCIRHROHHORCCICRIIHRHROC = this.HIIIIIRCIIRICCCICRCOORCORCHOHI.values().iterator().next();
            }
            this.COOICRHRORCRHRHHRRIIORRHIHHCIC.accept(k, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.value);
            this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(l);
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.value;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public V get(K k) {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HIIIIIRCIIRICCCICRCOORCORCHOHI.remove(k);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                return null;
            }
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH -= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH = this.COIORIHRIRRORCIOCCHRCIOCHRIRCH.apply(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value);
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
            this.HIIIIIRCIIRICCCICRCOORCORCHOHI.put(k, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            if (this.HIIIIIRCIIRICCCICRCOORCORCHOHI.size() > 1 && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == this.COCCOROCIRHROHHORCCICRIIHRHROC) {
                this.COCCOROCIRHROHHORCCICRIIHRHROC = this.HIIIIIRCIIRICCCICRCOORCORCHOHI.values().iterator().next();
            }
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRRRHRRHHIHCCICOIRCHCRIICRHIHH = System.nanoTime();
            this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRRRHRRHHIHCCICOIRCHCRIICRHIHH);
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public V remove(K k) {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HIIIIIRCIIRICCCICRCOORCORCHOHI.remove(k);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                return null;
            }
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH -= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
            this.COOICRHRORCRHRHHRRIIORRHIHHCIC.accept(k, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value);
            this.COCCOROCIRHROHHORCCICRIIHRHROC = !this.HIIIIIRCIIRICCCICRCOORCORCHOHI.isEmpty() ? this.HIIIIIRCIIRICCCICRCOORCORCHOHI.values().iterator().next() : null;
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(long l) {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            boolean bl;
            if (this.HIIIIIRCIIRICCCICRCOORCORCHOHI.isEmpty()) {
                return;
            }
            if (l - this.COCCOROCIRHROHHORCCICRIIHRHROC.IRRRHRRHHIHCCICOIRCHCRIICRHIHH < this.CRCHRCHHCORRHRIRIHHRRRRHOCOIHC) {
                return;
            }
            long l2 = this.CRHORRHHCIRHRRCHOOHCOROCICOIRO();
            boolean bl2 = bl = l - this.COCCOROCIRHROHHORCCICRIIHRHROC.IRRRHRRHHIHCCICOIRCHCRIICRHIHH > this.RICIHOHIOOOCRHOHHRCICOHOCCIIHI || l2 > this.HOCHCRIROHCOIOIOHOIHIHCOOCRIRO;
            if (!bl) {
                return;
            }
            this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC(l);
            l2 = this.CRHORRHHCIRHRRCHOOHCOROCICOIRO();
            if (l2 > this.HOCHCRIROHCOIOIOHOIHIHCOOCRIRO) {
                this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(l);
            }
            this.COCCOROCIRHROHHORCCICRIIHRHROC = !this.HIIIIIRCIIRICCCICRCOORCORCHOHI.isEmpty() ? this.HIIIIIRCIIRICCCICRCOORCORCHOHI.values().iterator().next() : null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public long CRHORRHHCIRHRRCHOOHCOROCICOIRO() {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            return this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH;
        }
    }

    private void OCHHHHHRIHRHHOORORCIHOOOIOHIRC(long l) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        LinkedList<K> linkedList = new LinkedList<K>();
        for (Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> entry : this.HIIIIIRCIIRICCCICRCOORCORCHOHI.entrySet()) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = entry.getValue();
            if (l - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRRRHRRHHIHCCICOIRCHCRIICRHIHH <= this.RICIHOHIOOOCRHOHHRCICOHOCCIIHI) break;
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH -= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
            linkedList.add(entry.getKey());
        }
        for (Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> entry : linkedList) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HIIIIIRCIIRICCCICRCOORCORCHOHI.remove(entry);
            this.COOICRHRORCRHRHHRRIIORRHIHHCIC.accept(entry, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value);
        }
    }

    private void HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(long l) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        LinkedList<K> linkedList = new LinkedList<K>();
        for (Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> entry : this.HIIIIIRCIIRICCCICRCOORCORCHOHI.entrySet()) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = entry.getValue();
            if (l - cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRRRHRRHHIHCCICOIRCHCRIICRHIHH <= this.CRCHRCHHCORRHRIRIHHRRRRHOCOIHC) break;
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH -= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
            linkedList.add(entry.getKey());
            if (this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH > this.HOCHCRIROHCOIOIOHOIHIHCOOCRIRO) continue;
            break;
        }
        for (Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> entry : linkedList) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HIIIIIRCIIRICCCICRCOORCORCHOHI.remove(entry);
            this.COOICRHRORCRHRHHRRIIORRHIHHCIC.accept(entry, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void RRIIHIRHRCOROIRHHIRRIROHCOCRRH(Consumer<V> consumer) {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.HIIIIIRCIIRICCCICRCOORCORCHOHI.values()) {
                consumer.accept(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.value);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void clear() {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            for (Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> entry : new ArrayList<Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>>>(this.HIIIIIRCIIRICCCICRCOORCORCHOHI.entrySet())) {
                this.COOICRHRORCRHRHHRRIIORRHIHHCIC.accept(entry.getKey(), entry.getValue().value);
            }
            this.HRCRIORHRHOHHHHRIHCOCHICRRCIIH = 0L;
            this.HIIIIIRCIIRICCCICRCOORCORCHOHI.clear();
            this.COCCOROCIRHROHHORCCICRIIHRHROC = null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int IIORICROHHHRRCCRRHOIHOHIIOOCIC() {
        Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V>> map = this.HIIIIIRCIIRICCCICRCOORCORCHOHI;
        synchronized (map) {
            return this.HIIIIIRCIIRICCCICRCOORCORCHOHI.size();
        }
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<V> {
        long IRRRHRRHHIHCCICOIRCHCRIICRHIHH;
        long RIIOOOOCRCRHIOIHHCCHCRORIRRCIH;
        V value;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, long l2, V v) {
            super();
            this.IRRRHRRHHIHCCICOIRCHCRIICRHIHH = l;
            this.RIIOOOOCRCRHIOIHHCCHCRORIRRCIH = l2;
            this.value = v;
        }
    }
}

