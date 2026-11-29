/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.viewer;

import java.util.Objects;
import lombok.Generated;
import net.kyori.adventure.internal.Internals;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public class ComponentCarry {
    private final int id;
    private final Component delegate;

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ComponentCarry)) {
            return false;
        }
        ComponentCarry componentCarry = (ComponentCarry)object;
        if (!super.equals(object)) {
            return false;
        }
        return this.id == componentCarry.id && Objects.equals(this.delegate, componentCarry.delegate);
    }

    public int hashCode() {
        return this.id;
    }

    public String toString() {
        return this.id + ") " + Internals.toString(this.delegate);
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    public Component getDelegate() {
        return this.delegate;
    }

    @Generated
    public ComponentCarry(int n, Component component) {
        super();
        this.id = n;
        this.delegate = component;
    }
}

