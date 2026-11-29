/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.collect.Sets;
import com.google.protobuf.Message;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import lombok.Generated;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CHCCRRRHOICCCORHHHROHCICOROOII = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private boolean enabled;
    private Options options = Options.empty();
    private final String RCIRHROHICHOCRRHOIICCIOIHCCOHI;
    private final String HICRCRHCRIICORHHIRICCRCOOCOOOH;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<? extends ApolloModule> clazz) {
        super();
        ModuleDefinition moduleDefinition = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(clazz);
        this.RCIRHROHICHOCRRHOIICCIOIHCCOHI = moduleDefinition.id();
        this.HICRCRHCRIICORHHIRICCRCOOCOOOH = moduleDefinition.name();
    }

    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2) {
        super();
        this.RCIRHROHICHOCRRHOIICCIOIHCCOHI = string;
        this.HICRCRHCRIICORHHIRICCRCOOCOOOH = string2;
    }

    public Collection<Option<?, ?, ?>> RCCICCOIIHRHROCOOCHCRIIHHORIRC() {
        return Collections.emptyList();
    }

    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Sets.newHashSet();
    }

    public void enable() {
        if (this.enabled) {
            return;
        }
        this.enabled = true;
        Collection<Option<?, ?, ?>> collection = this.RCCICCOIIHRHROCOOCHCRIIHHORIRC();
        if (!collection.isEmpty()) {
            this.options = new com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(collection);
        }
        this.onEnable();
        this.OOICHOCHRCRCHIOROIHIHOCRCOOCCC();
    }

    protected void onEnable() {
    }

    public void disable() {
        if (!this.enabled) {
            return;
        }
        this.enabled = false;
        this.options = new com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Collections.emptyList());
        this.onDisable();
        this.IOICCIOCICCOHOIIOIHOOIIIRIHROO();
    }

    protected void onDisable() {
    }

    public abstract void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    @Override
    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void handle(Class<T> clazz, Consumer<T> consumer) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, consumer, -1);
    }

    @Override
    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Consumer<T> consumer, int n) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>(clazz, consumer, n);
        this.CHCCRRRHOICCCORHHHROHCICOROOII.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        if (this.enabled) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    protected void sendPacket(Message message) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCIOHICRRROIHRRIIRCIHCRCHCOIRI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(message, this.RCIRHROHICHOCRRHOIICCIOIHCCOHI);
    }

    private void OOICHOCHRCRCHIOROIHIHOCRCOOCCC() {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.CHCCRRRHOICCCORHHHROHCICOROOII) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.priority() == -1) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHIOCCIIIHRRCOCHCIIRRRCIIIORRI(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCOHOHHOORIICIHOICHORCHOHORHOR());
        } else {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHIOCCIIIHRRCOCHCIIRRRCIIIORRI(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCOHOHHOORIICIHOICHORCHOHORHOR(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.priority());
        }
    }

    private void IOICCIOCICCOHOIIOIHOOIIIRIHROO() {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.CHCCRRRHOICCCORHHHROHCICOROOII) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHIOCCIIIHRRCOCHCIIRRRCIIIORRI(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCOHOHHOORIICIHOICHORCHOHORHOR());
        }
    }

    @Generated
    public boolean isEnabled() {
        return this.enabled;
    }

    @Generated
    public Options getOptions() {
        return this.options;
    }

    @Generated
    public void setOptions(Options options) {
        this.options = options;
    }

    @Generated
    public String getId() {
        return this.RCIRHROHICHOCRRHOIICCIOIHCCOHI;
    }

    @Generated
    public String getName() {
        return this.HICRCRHCRIICORHHIRICCRCOOCOOOH;
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
    extends Record {
        private final Class<T> ROHICHHCICRCHCCCOORCOORRICHORC;
        private final Consumer<T> consumer;
        private final int OOOCRCORIHOHOHIROORHRCHHIIIHIH;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Consumer<T> consumer, int n) {
            super();
            this.ROHICHHCICRCHCCCOORCOORRICHORC = clazz;
            this.consumer = consumer;
            this.OOOCRCORIHOHOHIROORHRCHHIIIHIH = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "clazz;consumer;priority", "ROHICHHCICRCHCCCOORCOORRICHORC", "consumer", "OOOCRCORIHOHOHIROORHRCHHIIIHIH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "clazz;consumer;priority", "ROHICHHCICRCHCCCOORCOORRICHORC", "consumer", "OOOCRCORIHOHOHIROORHRCHHIIIHIH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "clazz;consumer;priority", "ROHICHHCICRCHCCCOORCOORRICHORC", "consumer", "OOOCRCORIHOHOHIROORHRCHHIIIHIH"}, this, object);
        }

        public Class<T> RHIOCCIIIHRRCOCHCIIRRRCIIIORRI() {
            return this.ROHICHHCICRCHCCCOORCOORRICHORC;
        }

        public Consumer<T> CCOHOHHOORIICIHOICHORCHOHORHOR() {
            return this.consumer;
        }

        public int priority() {
            return this.OOOCRCORIHOHOHIROORHRCHHIIIHIH;
        }
    }
}

