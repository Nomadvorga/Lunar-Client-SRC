/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

public class CCIHRCIHIIRIRCCRORROORHRRRICCC
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public CCIHRCIHIIRIRCCRORROORHRRRICCC() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        JsonObject jsonObject2;
        if (!(object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
            return;
        }
        JsonObject jsonObject3 = jsonObject2 = jsonObject.has("options") ? jsonObject.getAsJsonObject("options") : null;
        if (jsonObject2 == null) {
            return;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "slayerBossTimer", false, "SKYBLOCK_BOSS_TIMER");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "slayerMiniBossAlert", false, "SKYBLOCK_MINI_BOSS_ALERT");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "inactiveEffigyWaypoints", false, "SKYBLOCK_INACTIVE_EFFIGY_DISPLAY");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "gravityWellWaypoints", false, "SKYBLOCK_GRAVITY_WELL_WAYPOINTS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockHideHunger", true, "SKYBLOCK_HIDE_FOOD");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockHideArmor", true, "SKYBLOCK_HIDE_ARMOR");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "autoCopyRareDrops", false, "SKYBLOCK_AUTO_COPY_RARE_DROPS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "showGiantHPAtFeet", false, "SKYBLOCK_GIANT_HP_AT_FEET");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "showProfessorGuardianHP", false, "SKYBLOCK_PROFESSOR_GUARDIAN_HP");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "showKuudraHealth", false, "SKYBLOCK_KUUDRA_HEALTH");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyBlockWishingCompass", false, "SKYBLOCK_WISHING_COMPASS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyBlockMetalDetector", false, "SKYBLOCK_METAL_DETECTOR");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyBlockFinishedCommissions", false, "SKYBLOCK_COMPLETED_COMMISSIONS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyBlockMiddleClickItems", false, "SKYBLOCK_MIDDLE_CLICK_GUI");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyBlockCreationDate", false, "SKYBLOCK_CREATION_DATE");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyBlockItemId", false, "SKYBLOCK_ITEM_ID_LORE");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockSecretsCollected", true, "SKYBLOCK_DUNGEON_FEEDBACK");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockFishingHidePlayers", false, "SKYBLOCK_FISHING_HIDE_PLAYERS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockFishingHotspotLocator", false, "SKYBLOCK_FISHING_HOTSPOT_LOCATOR");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "highlightEndNodes", false, "SKYBLOCK_END_NODE_HIGHLIGHT");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "highlightGlowingMushrooms", false, "SKYBLOCK_GLOWING_MUSHROOM_HIGHLIGHT");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "sbMenuClickToCommand", true, "SKYBLOCK_CUSTOM_MENU_CLICK");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockDungeonQuality", false, "SKYBLOCK_DUNGEON_QUALITY");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockHideNonStarred", true, "SKYBLOCK_DUNGEON_NAMETAGS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockTerminalSplitTimers", true, "SKYBLOCK_TERMINAL_SPLITS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockHideExCoops", false, "SKYBLOCK_HIDE_EX_COOPS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockHideMagicSoupMessages", false, "SKYBLOCK_HIDE_MAGIC_SOUP_MESSAGES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockHidePlayersNearNPCs", false, "SKYBLOCK_HIDE_PLAYERS_NEAR_NPC");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockHideOthersGifts", true, "SKYBLOCK_HIDE_OTHERS_GIFTS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyblockAdblock", true, "SKYBLOCK_WEBSITE_ADBLOCK");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "enableDungeonRoutes", false, "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "griffinBurrowEstimates", false, "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "hideFallingBlocks", false, "SKYBLOCK_HIDE_FALLING_BLOCKS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "hideMidasStaff", false, "SKYBLOCK_HIDE_MIDAS_BLOCKS");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "defaultSecretRoutesEnabled", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesNamesAtStart", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesNameColor", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesAllowPearling", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisableHelpText", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesPathType", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisableSuperboom", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisableBlock", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisableLever", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisableEtherwarp", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisableSecret", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisableMisc", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "secretRoutesDisablePearls", "SKYBLOCK_DUNGEON_ROUTES");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowEstimateColor", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowEstimateLine", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowEstimateBeam", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "ritualClosestWarpKeybind", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowEstimatesPrioritizePlayerWaypoints", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowWarpToNearestAlert", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "ritualClosestWarpAllowed", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowMobColor", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowTreasureColor", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowStartColor", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowUnknownColor", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "burrowBeam", "SKYBLOCK_BURROW_LOCATING");
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, jsonObject2, "skyBlockMetalDetectorLine", "SKYBLOCK_METAL_DETECTOR");
        jsonObject2.remove("skyBlockMetalDetectorChime");
        boolean bl = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject2, "replaceLavaWithWaterCrimson", false);
        boolean bl2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject2, "replaceLavaWithWaterEverywhere", false);
        JsonObject jsonObject4 = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonObject, "SKYBLOCK_REPLACE_LAVA_TEXTURE");
        jsonObject4.addProperty("enabled", bl || bl2);
        JsonObject jsonObject5 = this.HCIOHOHIHCHRRCORCCHRICCRRHICII(jsonObject4);
        jsonObject5.addProperty("replaceLavaWithWaterEverywhere", bl2);
        jsonObject2.remove("replaceLavaWithWaterCrimson");
        jsonObject2.remove("replaceLavaWithWaterEverywhere");
        boolean bl3 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject2, "vampireSteakDisplay", false);
        boolean bl4 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject2, "vampireIchorDisplay", false);
        JsonObject jsonObject6 = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonObject, "SKYBLOCK_VAMPIRE_SLAYER");
        jsonObject6.addProperty("enabled", bl3 || bl4);
        JsonObject jsonObject7 = this.HCIOHOHIHCHRRCORCCHRICCRRHICII(jsonObject6);
        jsonObject7.addProperty("vampireSteakDisplay", bl3);
        jsonObject7.addProperty("vampireIchorDisplay", bl4);
        jsonObject2.remove("vampireSteakDisplay");
        jsonObject2.remove("vampireIchorDisplay");
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, JsonObject jsonObject2, String string, boolean bl, String string2) {
        boolean bl2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject2, string, bl);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, string2, bl2);
        jsonObject2.remove(string);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, JsonObject jsonObject2, String string, String string2) {
        if (!jsonObject2.has(string)) {
            return;
        }
        this.HCIOHOHIHCHRRCORCCHRICCRRHICII(this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonObject, string2)).add(string, jsonObject2.get(string));
        jsonObject2.remove(string);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, boolean bl) {
        this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonObject, string).addProperty("enabled", bl);
    }

    private JsonObject COOCOOOHIOOOOCHRIRIRORHOHIOCHR(JsonObject jsonObject, String string) {
        if (jsonObject.has(string) && jsonObject.get(string).isJsonObject()) {
            return jsonObject.getAsJsonObject(string);
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject.add(string, jsonObject2);
        return jsonObject2;
    }

    private JsonObject HCIOHOHIHCHRRCORCCHRICCRRHICII(JsonObject jsonObject) {
        if (jsonObject.has("options") && jsonObject.get("options").isJsonObject()) {
            return jsonObject.getAsJsonObject("options");
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject.add("options", jsonObject2);
        return jsonObject2;
    }

    private boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, boolean bl) {
        if (!jsonObject.has(string) || jsonObject.get(string).isJsonNull()) {
            return bl;
        }
        return jsonObject.get(string).getAsBoolean();
    }
}

