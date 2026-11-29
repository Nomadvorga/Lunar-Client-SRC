/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.inventory;

import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import org.jetbrains.annotations.ApiStatus;

@ModuleDefinition(id="inventory", name="Inventory")
@ApiStatus.NonExtendable
public class InventoryModule
extends ApolloModule {
    protected InventoryModule() {
        super();
        this.registerOptions(ApolloModule.ENABLE_OPTION_OFF);
    }

    @Override
    public boolean isClientNotify() {
        return true;
    }
}

