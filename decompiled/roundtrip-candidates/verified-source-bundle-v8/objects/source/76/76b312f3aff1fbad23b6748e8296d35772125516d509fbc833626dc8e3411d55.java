/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.OptionsImpl;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OptionsImpl {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Collection<Option<?, ?, ?>> collection) {
        super(null, collection);
    }

    public Optional<Option<?, ?, ?>> HRHOCCCIROCHRHCICOCRRROOCIIRHH(String string) {
        return Optional.ofNullable((Option)this.registry.get(string));
    }

    @Override
    public <T, C extends Option<T, ?, ?>> T get(@NonNull C c) {
        if (c == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        Object v = this.options.get((c = this.registry.getOrDefault(c.getKey(), c)).getKey());
        return (T)(v == null ? c.getDefaultValue() : v);
    }

    @Override
    @Nullable
    public <T, C extends Option<T, ?, ?>> T get(@NonNull ApolloPlayer apolloPlayer, @NonNull C c) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (c == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        c = this.registry.getOrDefault(c.getKey(), c);
        Object v = this.playerOptions.getOrDefault(apolloPlayer.getUniqueId(), Collections.emptyMap()).get(c.getKey());
        return (T)(v == null ? this.get(c) : v);
    }

    @Override
    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(@NonNull C c) {
        if (c == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        Object v = this.options.get((c = this.registry.getOrDefault(c.getKey(), c)).getKey());
        return v == null ? Optional.empty() : Optional.of(v);
    }

    @Override
    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(@NonNull ApolloPlayer apolloPlayer, @NonNull C c) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (c == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        c = this.registry.getOrDefault(c.getKey(), c);
        Object v = this.playerOptions.getOrDefault(apolloPlayer.getUniqueId(), Collections.emptyMap()).get(c.getKey());
        return v == null ? this.getDirect(c) : Optional.of(v);
    }

    @Override
    protected boolean postEvent(Option<?, ?, ?> option, @Nullable ApolloPlayer apolloPlayer, @Nullable Object object) {
        com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, () -> new com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, option, object));
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isCancelled();
    }

    @Override
    protected void postPacket(Option<?, ?, ?> option, @Nullable ApolloPlayer apolloPlayer, @Nullable Object object) {
    }
}

