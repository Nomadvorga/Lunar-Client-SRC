package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import it.unimi.dsi.fastutil.Pair;
import java.util.function.Supplier;
import lombok.Generated;

/* Complete original binary enum identity, isolated from its unrepresentable sibling.
 * Top-level source spelling intentionally leaves NestHost/InnerClasses unmatched.
 * No synthetic outer class or pending-change stub is supplied.
 */
public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    PRE(true, false),
    POST(false, true),
    BOTH(true, true);

    private final boolean pre;
    private final boolean post;

    public <PRE extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, POST extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> Pair<PRE, POST> wrapEvents(Supplier<PRE> supplier, Supplier<POST> supplier2) {
        if (this == BOTH) {
            return Pair.of(supplier.get(), supplier2.get());
        }
        return this == PRE ? Pair.of(supplier.get(), null) : Pair.of(null, supplier2.get());
    }

    @Generated
    public boolean isPre() {
        return this.pre;
    }

    @Generated
    public boolean isPost() {
        return this.post;
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean pre, boolean post) {
        this.pre = pre;
        this.post = post;
    }
}
