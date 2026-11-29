/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.List;
import java.util.Optional;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.TranslationArgument;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Override
    public Optional<String> parseTargetName(String string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        Component component = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICRCRHCRIICORHHIRICCRCOOCOOOH();
        if (component instanceof TranslatableComponent) {
            Object object;
            TranslatableComponent translatableComponent = (TranslatableComponent)component;
            String string2 = translatableComponent.key();
            List<TranslationArgument> list = translatableComponent.arguments();
            if (string2.startsWith("death.") && list.size() >= 2 && (object = translatableComponent.arguments().get(0).value()) instanceof Component) {
                Component component2 = (Component)object;
                object = translatableComponent.arguments().get(1).value();
                if (object instanceof Component) {
                    Component component3 = (Component)object;
                    object = PlainTextComponentSerializer.plainText().serialize(component3);
                    if (string.equals(object)) {
                        String string3 = PlainTextComponentSerializer.plainText().serialize(component2);
                        return Optional.of(string3);
                    }
                }
            }
        }
        return Optional.empty();
    }
}

