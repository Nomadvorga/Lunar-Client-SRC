/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CICIOCIOOCROCIORCRHOHHRRIOOHHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    ADVENT("Advent", false),
    ANNIVERSARY_PARTICLES("anniversaryParticles", true, bl -> {
        CICIOCIOOCROCIORCRHOHHRRIOOHHI cICIOCIOOCROCIORCRHOHHRRIOOHHI = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OOHRICHIROCRRCOHIHIICOCCRRORCR();
        if (cICIOCIOOCROCIORCRHOHHRRIOOHHI != null) {
            cICIOCIOOCROCIORCRHOHHRRIOOHHI.OOOOHHORHCHCIROCHORIRRHHRRHCOR();
        }
    }),
    APRIL_FOOLS_ENTITIES("aprilFoolsEntities", true, bl -> {
        CICIOCIOOCROCIORCRHOHHRRIOOHHI cICIOCIOOCROCIORCRHOHHRRIOOHHI = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OOHRICHIROCRRCOHIHIICOCCRRORCR();
        if (cICIOCIOOCROCIORCRHOHHRRIOOHHI != null) {
            cICIOCIOOCROCIORCRHOHHRRIOOHHI.OOOOHHORHCHCIROCHORIRRHHRRHCOR();
        }
    }),
    APRIL_FOOLS_MAIN_MENU("aprilFoolsMainMenu", true),
    DEV_TOOLS("devTools", false),
    DISCORD_CTA("DiscordCTA", false),
    GAME_PROMOTION_CTA("GamePromotionCTA", false, bl -> {
        if (bl) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().ifPresent(com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::HHHRHOIHHOIRICHROHOICOIIHHHHCR);
        }
    }),
    IGNORE_EXTERNAL_THREAD_BETA("ignoreExternalThreadBeta", true),
    LIVE_EXPERIENCE("LiveExperience", true),
    MOD_METADATA("ModMetadata", false),
    PENDING_REWARDS("PendingRewards", false),
    SENTRY_ACCOUNT_LOGIN_TRACING("SentryAccountLoginTracing", false),
    SENTRY_OPTION_PARSING("SentryOptionParsing", false),
    SENTRY_TRACE_SAMPLING("SentryTraceSampling", false),
    SHOW_OPTIFINE_CAPES("showOptifineCapes", true),
    THROW_ON_WRONG_THREAD_BETA("throwOnWrongThreadBeta", true),
    THROW_ON_WRONG_THREAD_DEV("throwOnWrongThreadDev", false),
    TRAILER("Trailer", false),
    TURBO_ENGINE("TurboEngine", false, bl -> {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 8 && (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RHHRCROHORHHOCHCIIOOOHRRHHCIIR()) != null) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setEnabled(bl);
        }
    }),
    REWIND("Rewind", false),
    WRAPPED("Wrapped", false),
    YOUTOOZ("YouTooz", false);

    private final String identifier;
    @Nullable
    private final BooleanConsumer dynamicReset;
    private boolean value;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, boolean bl) {
        this(string2, bl, null);
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable String string2, boolean bl, BooleanConsumer booleanConsumer) {
        this.identifier = string2;
        this.dynamicReset = booleanConsumer;
        this.value = bl;
    }

    public boolean isEnabled() {
        return this.value;
    }

    @Generated
    public String getIdentifier() {
        return this.identifier;
    }

    @Nullable
    @Generated
    public BooleanConsumer getDynamicReset() {
        return this.dynamicReset;
    }

    @Generated
    public void setValue(boolean bl) {
        this.value = bl;
    }

    static {
    }
}

