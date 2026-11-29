/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.cosmetic;

import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import com.lunarclient.apollo.module.cosmetic.Cosmetic;
import com.lunarclient.apollo.module.cosmetic.Spray;
import com.lunarclient.apollo.recipients.Recipients;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

@ModuleDefinition(id="cosmetic", name="Cosmetic")
@ApiStatus.NonExtendable
public abstract class CosmeticModule
extends ApolloModule {
    public CosmeticModule() {
        super();
    }

    public abstract void equipNpcCosmetics(Recipients var1, UUID var2, List<Cosmetic> var3);

    public abstract void unequipNpcCosmetics(Recipients var1, UUID var2, List<Integer> var3);

    public abstract void resetNpcCosmetics(Recipients var1, UUID var2);

    public abstract void displaySpray(Recipients var1, Spray var2);

    public abstract void removeSpray(Recipients var1, @Range(from=1L, to=0x7FFFFFFFL) int var2);

    public abstract void removeSpray(Recipients var1, @Range(from=1L, to=0x7FFFFFFFL) int var2, @Nullable ApolloBlockLocation var3);

    public abstract void resetSprays(Recipients var1);
}

