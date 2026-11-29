/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.BodyOptions;
import com.lunarclient.apollo.cosmetic.v1.BodyOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.CloakOptions;
import com.lunarclient.apollo.cosmetic.v1.CloakOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.Cosmetic;
import com.lunarclient.apollo.cosmetic.v1.HatOptions;
import com.lunarclient.apollo.cosmetic.v1.HatOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.PetOptions;
import com.lunarclient.apollo.cosmetic.v1.PetOptionsOrBuilder;

public interface CosmeticOrBuilder
extends MessageOrBuilder {
    public int getId();

    public boolean hasHatOptions();

    public HatOptions getHatOptions();

    public HatOptionsOrBuilder getHatOptionsOrBuilder();

    public boolean hasCloakOptions();

    public CloakOptions getCloakOptions();

    public CloakOptionsOrBuilder getCloakOptionsOrBuilder();

    public boolean hasPetOptions();

    public PetOptions getPetOptions();

    public PetOptionsOrBuilder getPetOptionsOrBuilder();

    public boolean hasBodyOptions();

    public BodyOptions getBodyOptions();

    public BodyOptionsOrBuilder getBodyOptionsOrBuilder();

    public Cosmetic.OptionsCase getOptionsCase();
}

