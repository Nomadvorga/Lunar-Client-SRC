/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Any;
import com.google.protobuf.Message;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Optional;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private Any HCRRHHHRIOROIHCIHHRCOIIIICCRRR;

    public <T extends Message> Optional<T> unpack(Class<T> clazz) {
        if (!this.HCRRHHHRIOROIHCIHHRCOIIIICCRRR.is(clazz)) {
            return Optional.empty();
        }
        try {
            T t2 = this.HCRRHHHRIOROIHCIHHRCOIIIICCRRR.unpack(clazz);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCIOHICRRROIHRRIIRCIHCRCHCOIRI().OOOIOHCCCRHHIIRHHIORRIOIRORICO(t2.getClass());
            return Optional.of(t2);
        }
        catch (Exception exception) {
            return Optional.empty();
        }
    }

    @Generated
    public Any getPacket() {
        return this.HCRRHHHRIOROIHCIHHRCOIIIICCRRR;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Any any) {
        super();
        this.HCRRHHHRIOROIHCIHHRCOIIIICCRRR = any;
    }
}

