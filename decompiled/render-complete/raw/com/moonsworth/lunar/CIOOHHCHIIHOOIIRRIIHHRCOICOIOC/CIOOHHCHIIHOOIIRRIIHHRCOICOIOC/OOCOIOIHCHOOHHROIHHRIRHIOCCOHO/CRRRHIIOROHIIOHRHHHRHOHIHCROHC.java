/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.net.URI;
import java.util.List;
import java.util.Map;
import okhttp3.Credentials;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private String username;
    private String password;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String string) {
        this.username = string;
    }

    public String getPassword() {
        return this.password;
    }

    public void RRHICHRIRRRCORIIIOICHIOIROCCRO(String string) {
        this.password = string;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list, Map<String, String> map, Map<String, String> map2, String string, String string2, URI uRI) {
        if (this.username == null && this.password == null) {
            return;
        }
        map.put("Authorization", Credentials.basic(this.username == null ? "" : this.username, this.password == null ? "" : this.password));
    }
}

