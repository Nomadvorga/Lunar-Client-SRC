/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.coloredfire;

import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import com.lunarclient.apollo.recipients.Recipients;
import java.awt.Color;
import java.util.UUID;
import org.jetbrains.annotations.ApiStatus;

@ModuleDefinition(id="colored_fire", name="Colored Fire")
@ApiStatus.NonExtendable
public abstract class ColoredFireModule
extends ApolloModule {
    public ColoredFireModule() {
        super();
    }

    @Override
    public boolean isClientNotify() {
        return true;
    }

    public abstract void overrideColoredFire(Recipients var1, UUID var2, Color var3);

    public abstract void resetColoredFire(Recipients var1, UUID var2);

    public abstract void resetColoredFires(Recipients var1);
}

