/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashBasedTable
 *  com.google.common.collect.Table
 *  com.google.common.collect.Table$Cell
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.lunarclient.dfu.datafixers.kinds.Applicative;
import com.lunarclient.dfu.serialization.Codec;
import com.lunarclient.dfu.serialization.MapCodec;
import com.lunarclient.dfu.serialization.codecs.RecordCodecBuilder;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.List;
import java.util.Optional;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<Table<Integer, Long, Float>> {
    static final private Codec<Table<Integer, Long, Float>> RHORRRIHOIHIROCCORROCHOIIIOHCI = RecordCodecBuilder.create(instance -> instance.group(((MapCodec)Codec.INT.fieldOf("row")).forGetter(object -> (Integer)((Table.Cell)object).getRowKey()), ((MapCodec)Codec.LONG.fieldOf("column")).forGetter(object -> (Long)((Table.Cell)object).getColumnKey()), ((MapCodec)Codec.FLOAT.fieldOf("value")).forGetter(object -> (Float)((Table.Cell)object).getValue())).apply((Applicative<Object, ?>)instance, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::new)).listOf().xmap(list -> {
        HashBasedTable hashBasedTable = HashBasedTable.create();
        for (Table.Cell cell : list) {
            hashBasedTable.put((Object)((Integer)cell.getRowKey()), (Object)((Long)cell.getColumnKey()), (Object)((Float)cell.getValue()));
        }
        return hashBasedTable;
    }, table -> List.of(table.cellSet().toArray()));

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Table<Integer, Long, Float> table) {
        super(string, RHORRRIHOIHIROCCORROCHOIIIOHCI, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.UNKNOWN, table);
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
    }

    @Override
    public Optional<Table<Integer, Long, Float>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.empty();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, long l, float f) {
        ((Table)this.getValue()).put((Object)n, (Object)l, (Object)Float.valueOf(f));
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((Table)this.getValue());
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, long l) {
        Float f = (Float)((Table)this.getValue()).remove((Object)n, (Object)l);
        if (f != null) {
            this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((Table)this.getValue());
        }
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return null;
    }

    static {
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Table.Cell<Integer, Long, Float> {
        final private int first;
        final private long CCIIOCOCIOCHIOICOOROHCOCCIRRRC;
        final private float CCOIIORCHIRRIIICCRCHHORROIRIHC;

        public Integer HICRHROHCRIIRICIHROIIICCIHHOCH() {
            return this.first;
        }

        public Long HHRRRIHROHOOHIRCHORIHHRROIRIHO() {
            return this.CCIIOCOCIOCHIOICOOROHCOCCIRRRC;
        }

        public Float java_lang_Float_getValue() {
            return Float.valueOf(this.CCOIIORCHIRRIIICCRCHHORROIRIHC);
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, long l, float f) {
            super();
            this.first = n;
            this.CCIIOCOCIOCHIOICOOROHCOCCIRRRC = l;
            this.CCOIIORCHIRRIIICCRCHHORROIRIHC = f;
        }

        public Object java_lang_Object_getValue() {
            return this.java_lang_Float_getValue();
        }

        public Object getColumnKey() {
            return this.HHRRRIHROHOOHIRCHORIHHRROIRIHO();
        }

        public Object getRowKey() {
            return this.HICRHROHCRIIRICIHROIIICCIHHOCH();
        }
    }
}

