/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Optional;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public interface CCIHRCIHIIRIRCCRORROORHRRRICCC
extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
    public void bridge$addMessage(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public void bridge$addMessageWithLunarId(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, int var2, boolean var3);

    public int bridge$addMessageWithLunarId(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public void bridge$deleteMessageByLunarId(int var1, boolean var2);

    default public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n) {
        this.bridge$deleteMessageByLunarId(n, false);
    }

    @Nullable
    public Component bridge$getMessageContentByLunarId(int var1);

    public boolean bridge$getChatOpen();

    public int bridge$getLunarId();

    public void bridge$clearChatMessages();

    public boolean bridge$messageAddedByApollo();

    @Override
    default public Optional<String> IOCCCCHCCRCROCHROIRCHCHHHRIOHC() {
        return Optional.of("New Chat");
    }
}

