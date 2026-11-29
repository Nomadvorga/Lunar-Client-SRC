package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonPrimitive;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import com.mojang.serialization.Dynamic;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.util.CRIRHRHCOICCOHCOHORIRRIHRHIIHO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import java.io.File;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.SharedConstants;
import net.minecraft.client.AmbientOcclusionStatus;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.CameraType;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.GraphicsPreset;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.client.TextureFilteringMethod;
import net.minecraft.client.Options.FieldAccess;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.entity.player.PlayerModelPart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Options.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public CameraType cameraType$v1_16_5;
   @Final
   @Shadow
   public KeyMapping keyScreenshot;
   @Final
   @Shadow
   public KeyMapping keyUp;
   @Final
   @Shadow
   public KeyMapping keyLeft;
   @Final
   @Shadow
   public KeyMapping keyDown;
   @Final
   @Shadow
   public KeyMapping keyRight;
   @Final
   @Shadow
   public KeyMapping keyJump;
   @Final
   @Shadow
   public KeyMapping keyAttack;
   @Final
   @Shadow
   public KeyMapping keyUse;
   @Final
   @Shadow
   public KeyMapping keyShift;
   @Final
   @Shadow
   public KeyMapping keySprint;
   @Final
   @Shadow
   public KeyMapping keyTogglePerspective;
   @Final
   @Shadow
   public KeyMapping keyPlayerList;
   @Mutable
   @Final
   @Shadow
   public KeyMapping[] keyMappings;
   @Shadow
   public boolean hideGui$v1_16_1;
   @Shadow
   public boolean smoothCamera;
   @Shadow
   public List<String> resourcePacks;
   @Final
   @Shadow
   public File optionsFile;
   @Final
   @Shadow
   public Set<PlayerModelPart> modelParts;
   @Shadow
   public int thirdPersonView$v1_16_1;
   @Final
   @Shadow
   public Object2FloatMap<SoundSource> sourceVolumes$v1_17_0;
   @Final
   @Shadow
   public Map<SoundSource, OptionInstance<Double>> soundSourceVolumes$v1_19_3;
   @Shadow
   public int framerateLimit$v1_16_1;
   @Shadow
   public boolean renderDebug$v1_16_1;
   @Shadow
   public boolean enableVsync$v1_16_1;
   @Shadow
   public GraphicsPreset graphicsMode$v1_16_1;
   @Shadow
   public AmbientOcclusionStatus ambientOcclusion$v1_16_1;
   @Shadow
   public boolean entityShadows$v1_16_1;
   @Shadow
   public float entityDistanceScaling$v1_16_1;
   @Shadow
   public PrioritizeChunkUpdates prioritizeChunkUpdates$v1_18_1;
   @Shadow
   public CloudStatus renderClouds$v1_16_1;
   @Shadow
   public ParticleStatus particles$v1_16_1;
   @Shadow
   public int simulationDistance$v1_18_1;
   @Shadow
   public int biomeBlendRadius$v1_16_1;
   @Shadow
   public double fov$v1_16_1;
   @Shadow
   public boolean rawMouseInput$v1_16_1;
   @Shadow
   public int guiScale$v1_16_1;
   @Final
   @Shadow
   public KeyMapping keyDrop;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private boolean lunar$load$v1_17;
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   public boolean forceUnicodeFont$v1_16_1;
   @Final
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   public OptionInstance<Boolean> forceUnicodeFont$v1_19_pre;
   @Final
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public OptionInstance<Boolean> japaneseGlyphVariants$v1_20_5;
   @Final
   @Shadow
   public KeyMapping keyPickItem;
   @Shadow
   public boolean chatLinksPrompt$v1_16_1;
   @Shadow
   public boolean chatLinks$v1_16_1;
   @Shadow
   public boolean showSubtitles$v1_16_1;
   @Final
   @Shadow
   public OptionInstance<GraphicsPreset> graphicsPreset$v1_21_11;
   @Shadow
   public boolean useNativeTransport;
   @Shadow
   public boolean advancedItemTooltips;
   @Shadow
   public AttackIndicatorStatus attackIndicator$v1_16_1;
   @Shadow
   @Final
   public OptionInstance<Double> chunkSectionFadeInTime$v1_21_11;

   @Shadow
   public abstract int getBackgroundColor(float var1);

   @Shadow
   public abstract void load();

   @Shadow
   public abstract OptionInstance<Integer> framerateLimit$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Boolean> enableVsync$v1_19_pre();

   @Shadow
   public abstract OptionInstance<GraphicsPreset> graphicsMode$v1_19_pre();

   @Shadow
   public abstract OptionInstance<AmbientOcclusionStatus> ambientOcclusion$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Boolean> entityShadows$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Double> entityDistanceScaling$v1_19_pre();

   @Shadow
   public abstract OptionInstance<PrioritizeChunkUpdates> prioritizeChunkUpdates$v1_19_pre();

   @Shadow
   public abstract OptionInstance<CloudStatus> cloudStatus$v1_19_pre();

   @Shadow
   public abstract OptionInstance<ParticleStatus> particles$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Integer> simulationDistance$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Integer> biomeBlendRadius$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Integer> fov$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Boolean> rawMouseInput$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Integer> guiScale$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Boolean> ambientOcclusion$v1_19_3();

   @Shadow
   public abstract void save();

   public void bridge$loadOptions() {
      this.load();
   }

   public void bridge$saveOptions() {
      this.save();
   }

   @Shadow
   public abstract OptionInstance<Boolean> chatLinksPrompt$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Boolean> chatLinks$v1_19_pre();

   @Shadow
   public abstract OptionInstance<Double> notificationDisplayTime$v1_19_4();

   @Shadow
   public abstract OptionInstance<Boolean> showSubtitles$v1_19_pre();

   @Shadow
   public abstract float getSoundSourceVolume(SoundSource var1);

   @Shadow
   public abstract OptionInstance<AttackIndicatorStatus> attackIndicator$v1_19_pre();

   public void bridge$setThirdPersonView(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         this.bridge$setThirdPersonView$v1_16_5(var1);
      } else {
         this.thirdPersonView$v1_16_1 = var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   private void bridge$setThirdPersonView$v1_16_5(int var1) {
      CameraType[] var2 = CameraType.values();
      if (var1 >= 0 && var1 < var2.length) {
         this.cameraType$v1_16_5 = var2[var1];
      }
   }

   public int bridge$getThirdPersonView() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7 ? this.cameraType$v1_16_5.ordinal() : this.thirdPersonView$v1_16_1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getScreenshotKey() {
      return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyScreenshot)
         .bridge$getKey();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getDropKey() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyDrop;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindForward() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyUp;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindLeft() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyLeft;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindBack() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyDown;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindRight() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyRight;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindJump() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyJump;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindAttack() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyAttack;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindUseItem() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyUse;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindPickBlock() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyPickItem;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindTogglePerspective() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyTogglePerspective;
   }

   public boolean bridge$showDebugInfo() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 19) {
         return this.renderDebug$v1_16_1;
      } else {
         Minecraft var1 = Minecraft.getInstance();
         if (var1 == null) {
            return false;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            return var1.debugEntries$v1_21_9.isOverlayVisible$v1_21_11();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            return var1.debugEntries$v1_21_9.isF3Visible$v1_21_9();
         } else {
            Gui var2 = var1.gui;
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33
               ? var2.getDebugOverlay$v1_20_2().showDebugScreen$v1_20_2()
               : var1.debugEntries$v1_21_9.isF3Visible$v1_21_9()
                  && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? !var1.gui.hud$v26_2.isHidden() : !var1.options.hideGui$v1_16_1);
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindSneak() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyShift;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindSprint() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keySprint;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$keyBindPlayerList() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.keyPlayerList;
   }

   public boolean bridge$isHideGui() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? Minecraft.getInstance().gui.hud$v26_2.isHidden() : this.hideGui$v1_16_1;
   }

   public void bridge$setHideGui(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         Minecraft.getInstance().gui.hud$v26_2.isHidden = var1;
      } else {
         this.hideGui$v1_16_1 = var1;
      }
   }

   public int bridge$getGuiScale() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11 ? this.guiScale$v1_16_1 : (Integer)this.guiScale$v1_19_pre().get();
   }

   public Set<CCCRIROROCORHRRIIOCIOHRCROIOHH> bridge$getModelParts() {
      return this.modelParts;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI[] bridge$getKeyBindings() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI[])this.keyMappings;
   }

   public void bridge$setKeyBinds(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI[] var1
   ) {
      this.keyMappings = (KeyMapping[])var1;
   }

   public void bridge$unpressAllKeys() {
      KeyMapping.releaseAll();
   }

   public void bridge$setSmoothCamera(boolean var1) {
      this.smoothCamera = var1;
   }

   public boolean bridge$getSmoothCamera() {
      return this.smoothCamera;
   }

   public void bridge$setOptionFloatValue(int var1, float var2) {
   }

   public void bridge$setKeyBindState(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, boolean var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         KeyMapping.set(
            InputConstants.getKey$v1_21_9(
               KeyEvent.newInstance(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var1
                  ),
                  -1,
                  0
               )
            ),
            var2
         );
      } else {
         KeyMapping.set(
            InputConstants.getKey$v1_16_1(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                  var1
               ),
               -1
            ),
            var2
         );
      }
   }

   public void bridge$setFrameRateLimit(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         this.framerateLimit$v1_19_pre().set(var1);
      } else {
         this.framerateLimit$v1_16_1 = var1;
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.minecraft.framerateLimitTracker$v1_21_2.setFramerateLimit(var1);
      } else {
         Window var2 = this.minecraft.getWindow();
         if (var2 != null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
               var2.setFramerateLimit$v1_16_1((Integer)this.framerateLimit$v1_19_pre().get());
            } else {
               var2.setFramerateLimit$v1_16_1(this.framerateLimit$v1_16_1);
            }
         }
      }
   }

   public boolean bridge$isFancyGraphics() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return this.graphicsPreset$v1_21_11.get() == GraphicsPreset.FANCY;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
            ? this.graphicsMode$v1_19_pre().get() == GraphicsPreset.FANCY
            : this.graphicsMode$v1_16_1 == GraphicsPreset.FANCY;
      }
   }

   public boolean bridge$isFabulousGraphics() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return this.graphicsPreset$v1_21_11.get() == GraphicsPreset.FABULOUS;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
            ? this.graphicsMode$v1_19_pre().get() == GraphicsPreset.FABULOUS
            : this.graphicsMode$v1_16_1 == GraphicsPreset.FABULOUS;
      }
   }

   public boolean bridge$getVSync() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (Boolean)this.enableVsync$v1_19_pre().get() : this.enableVsync$v1_16_1;
   }

   public boolean bridge$getAmbientOcclusion() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         OptionInstance var2 = this.ambientOcclusion$v1_19_3();
         return (Boolean)var2.get();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         OptionInstance var1 = this.ambientOcclusion$v1_19_pre();
         return var1.get() != AmbientOcclusionStatus.OFF;
      } else {
         return this.ambientOcclusion$v1_16_1 != AmbientOcclusionStatus.OFF;
      }
   }

   public boolean bridge$getEntityShadows() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (Boolean)this.entityShadows$v1_19_pre().get() : this.entityShadows$v1_16_1;
   }

   public double bridge$getEntityScaling() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? (Double)this.entityDistanceScaling$v1_19_pre().get()
         : (double)this.entityDistanceScaling$v1_16_1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getPrioritizeChunkUpdates() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.values()[((PrioritizeChunkUpdates)this.prioritizeChunkUpdates$v1_19_pre()
               .get())
            .ordinal()];
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10
            ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.values()[this.prioritizeChunkUpdates$v1_18_1
               .ordinal()]
            : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.UNSPECIFIED;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getCloudStatus() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.values()[((CloudStatus)this.cloudStatus$v1_19_pre()
               .get())
            .ordinal()]
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.values()[this.renderClouds$v1_16_1
            .ordinal()];
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getParticleStatus() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.values()[((ParticleStatus)this.particles$v1_19_pre()
               .get())
            .ordinal()]
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.values()[this.particles$v1_16_1
            .ordinal()];
   }

   public int bridge$getSimulationDistance() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         return (Integer)this.simulationDistance$v1_19_pre().get();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10 ? this.simulationDistance$v1_18_1 : this.bridge$getRenderDistance();
      }
   }

   public int bridge$getBiomeBlend() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (Integer)this.biomeBlendRadius$v1_19_pre().get() : this.biomeBlendRadius$v1_16_1;
   }

   public int bridge$getFov() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? (Integer)this.fov$v1_19_pre().get()
         : (int)Math.round(
            com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RRCOCROORICHRHIIIORCIRCHHCCCHR(
               this.fov$v1_16_1
            )
         );
   }

   public boolean bridge$isChatLinks() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (Boolean)this.chatLinks$v1_19_pre().get() : this.chatLinks$v1_16_1;
   }

   public boolean bridge$isChatPromptLinks() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (Boolean)this.chatLinksPrompt$v1_19_pre().get() : this.chatLinksPrompt$v1_16_1;
   }

   public double bridge$getNotificationDisplayTime() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? (Double)this.notificationDisplayTime$v1_19_4().get() : 1.0;
   }

   public boolean bridge$isShowSubtitles() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (Boolean)this.showSubtitles$v1_19_pre().get() : this.showSubtitles$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 5
   )
   public boolean bridge$isAttackIndicatorEnabled() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? this.attackIndicator$v1_19_pre().get() != AttackIndicatorStatus.OFF
         : this.attackIndicator$v1_16_1 != AttackIndicatorStatus.OFF;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 5
   )
   public boolean bridge$isAttackIndicatorHotbar() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? this.attackIndicator$v1_19_pre().get() == AttackIndicatorStatus.HOTBAR
         : this.attackIndicator$v1_16_1 == AttackIndicatorStatus.HOTBAR;
   }

   public void bridge$setShowSubtitles(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         this.showSubtitles$v1_19_pre().set(var1);
      } else {
         this.showSubtitles$v1_16_1 = var1;
      }
   }

   public int bridge$getTextBackgroundColor(float var1) {
      return this.getBackgroundColor(var1);
   }

   public boolean bridge$isAdvancedItemTooltips() {
      return this.advancedItemTooltips;
   }

   public float bridge$getMasterVolume() {
      return this.getSoundSourceVolume(SoundSource.MASTER);
   }

   public void bridge$setVBO(boolean var1) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public void bridge$setChunkSectionFadeInTime$v1_21_11(double var1) {
      this.chunkSectionFadeInTime$v1_21_11.set(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public double bridge$getChunkSectionFadeInTime$v1_21_11() {
      return (Double)this.chunkSectionFadeInTime$v1_21_11.get();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getTextureFiltering() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         TextureFilteringMethod var1 = (TextureFilteringMethod)this.minecraft.options.textureFiltering$v1_21_11().get();

         return switch (var1) {
            case NONE -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.NONE;
            case RGSS -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGSS;
            case ANISOTROPIC -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ANISOTROPIC;
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.NONE;
      }
   }

   @Overwrite
   public CompoundTag dataFix(CompoundTag var1) {
      int var2 = 0;

      try {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            var2 = Integer.parseInt(var1.getStringOr$v1_21_5("version", "1"));
         } else {
            var2 = Integer.parseInt(var1.getString$v1_16_1("version"));
         }
      } catch (RuntimeException var6) {
      }

      CompoundTag var3 = new CompoundTag();

      try {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            int var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
               ? SharedConstants.getCurrentVersion$v1_18_1().dataVersion$v1_21_6().version$v1_21_6()
               : SharedConstants.getCurrentVersion$v1_18_1().getDataVersion$v1_18_1().getVersion$v1_18_1();
            var3 = (CompoundTag)this.minecraft.getFixerUpper().update(DataFixTypes.OPTIONS.type, new Dynamic(NbtOps.INSTANCE, var1), var2, var4).getValue();
         } else {
            var3 = NbtUtils.update$v1_16_1(this.minecraft.getFixerUpper(), DataFixTypes.OPTIONS, var1, var2);
         }
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      return var3;
   }

   @Inject(
      method = {"load"},
      at = {@At("HEAD")}
   )
   private void lunar$loadOptionsOverwrite(CallbackInfo var1) {
      this.keyMappings = Arrays.stream(
            CRIRHRHCOICCOHCOHORIRRIHRHIIHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               Arrays.stream(this.keyMappings)
                  .map(
                     var0 -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var0
                  )
                  .toList()
                  .toArray(
                     new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI[0]
                  )
            )
         )
         .map(var0 -> (KeyMapping)var0)
         .toList()
         .toArray(new KeyMapping[0]);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.lunar$load$v1_17 = true;
      }

      com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHHIHHCRHRRICOORHOOHRIHRHICRRH(
         this.optionsFile.getParentFile()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 11
   )
   @WrapOperation(
      method = {"load"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;processOptions$v1_17_0(Lnet/minecraft/client/Options$FieldAccess;)V"
      )}
   )
   private void lunar$load$processOptions$v1_17(Options var1, FieldAccess var2, Operation<Void> var3, @Share("fieldAccess") LocalRef<FieldAccess> var4) {
      this.lunar$processOptions(null, var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @WrapOperation(
      method = {"load"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;processOptions$v1_17_0(Lnet/minecraft/client/Options$FieldAccess;)V"
      )}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$load$processOptions$v1_19$vanilla(Options var1, FieldAccess var2, Operation<Void> var3, @Share("fieldAccess") LocalRef<FieldAccess> var4) {
      this.lunar$processOptions(null, var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @WrapOperation(
      method = {"load(Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/function/Consumer;accept(Ljava/lang/Object;)V"
      )}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      present = {"optifine"}
   )
   private void lunar$load$processOptions$v1_19$optifine(Consumer var1, Object var2, Operation<Void> var3, @Share("fieldAccess") LocalRef<FieldAccess> var4) {
      this.lunar$processOptions(var1, (Options)this, (FieldAccess)var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @WrapOperation(
      method = {"save"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;processOptions$v1_17_0(Lnet/minecraft/client/Options$FieldAccess;)V"
      )}
   )
   private void lunar$save$processOptions(Options var1, FieldAccess var2, Operation<Void> var3, @Share("fieldAccess") LocalRef<FieldAccess> var4) {
      this.lunar$processOptions(null, var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private void lunar$processOptions(
      @Nullable Consumer var1, Options var2, FieldAccess var3, Operation<Void> var4, @Share("fieldAccess") LocalRef<FieldAccess> var5
   ) {
      Object var6 = var1 == null ? var2 : var1;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var7 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3, this.lunar$load$v1_17
         );
      if (!com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.isInitialized()
         && this.lunar$load$v1_17) {
         var4.call(new Object[]{var6, var3});
      } else {
         var5.set((FieldAccess)var7);
         var4.call(new Object[]{var6, var7});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"load"},
      at = {@At("TAIL")}
   )
   private void lunar$loadOptionsOverwrite$tail(CallbackInfo var1, @Share("fieldAccess") LocalRef<FieldAccess> var2) {
      FieldAccess var3 = (FieldAccess)var2.get();
      if (var3 != null) {
         for (SoundSource var7 : SoundSource.values()) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               OptionInstance var8 = this.soundSourceVolumes$v1_19_3.get(var7);
               Double var9 = (Double)var8.get();
               if (var9 == null) {
                  var9 = 1.0;
               }

               var9 = (double)var3.process("soundCategory_" + var7.getName(), var9.floatValue());
               var8.set(var9);
            } else {
               float var10 = this.sourceVolumes$v1_17_0.getOrDefault(var7, 1.0F);
               var10 = var3.process("soundCategory_" + var7.getName(), var10);
               this.sourceVolumes$v1_17_0.put(var7, var10);
            }
         }
      }

      this.lunar$load$v1_17 = false;
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (Options)this
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Redirect(
      method = {"load"},
      require = 0,
      at = {@At(
         target = "Lnet/minecraft/nbt/CompoundTag;getString(Ljava/lang/String;)Ljava/lang/String;",
         value = "INVOKE"
      )}
   )
   private String lunar$getString$v1_16_1(CompoundTag var1, String var2) {
      return com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2, new JsonPrimitive(var1.getString$v1_16_1(var2))
         )
         .getAsString();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Redirect(
      method = {"load"},
      require = 0,
      at = {@At(
         target = "Lnet/minecraft/nbt/CompoundTag;getString$v1_21_5(Ljava/lang/String;)Ljava/util/Optional;",
         value = "INVOKE"
      )}
   )
   private Optional<String> lunar$getString$v1_21_5(CompoundTag var1, String var2) {
      return var1.getString$v1_21_5(var2)
         .map(
            var1x -> com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var2, new JsonPrimitive(var1x)
                  )
                  .getAsString()
         );
   }

   @Redirect(
      method = {"save"},
      at = {@At(
         target = "Ljava/io/PrintWriter;println(Ljava/lang/String;)V",
         value = "INVOKE"
      )}
   )
   private void lunar$saveSetting(PrintWriter var1, String var2) {
      if (!var2.startsWith("version")) {
         com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
            var2
         );
      }

      var1.println(var2);
   }

   @Inject(
      method = {"save"},
      at = {@At("HEAD")}
   )
   private void lunar$preSaveOptions(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         (Options)this
      );
   }

   @Inject(
      method = {"save"},
      at = {@At("TAIL")}
   )
   private void lunar$saveOptionsOverwrite(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.class, IIRRCOIICHHCIOHHOOIOHIHIHHCHCR::new);
      com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIORHOIHRHICOHHCCCRHHICRORRII(
         this.optionsFile.getParentFile()
      );
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (Options)this
      );
   }

   public boolean bridge$getRawMouseInput() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            "raw mouse input is not supported anymore"
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (Boolean)this.rawMouseInput$v1_19_pre().get() : this.rawMouseInput$v1_16_1;
      }
   }

   public void bridge$setRawMouseInput(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            "raw mouse input is not supported anymore"
         );
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
            this.rawMouseInput$v1_19_pre().set(var1);
         } else {
            this.rawMouseInput$v1_16_1 = var1;
         }
      }
   }

   public boolean bridge$isNativeTransport() {
      return this.useNativeTransport;
   }

   public void bridge$setForceUnicode(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 12) {
         this.forceUnicodeFont$v1_16_1 = var1;
         this.minecraft.options.save();
         this.minecraft.fontManager.setRenames$v1_16_1(var1 ? ImmutableMap.of(Minecraft.DEFAULT_FONT, Minecraft.UNIFORM_FONT$v1_16_1) : ImmutableMap.of());
         this.minecraft.resizeDisplay$v1_16_1();
      } else {
         this.forceUnicodeFont$v1_19_pre.set(var1);
         this.minecraft.options.save();
      }
   }

   public boolean bridge$isForceUnicode() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 12 ? this.forceUnicodeFont$v1_16_1 : (Boolean)this.forceUnicodeFont$v1_19_pre.value;
   }

   public void bridge$setJapaneseGlyphVariants(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.japaneseGlyphVariants$v1_20_5.set(var1);
         this.minecraft.options.save();
      }
   }

   public boolean bridge$isJapaneseGlyphVariants() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 && (Boolean)this.japaneseGlyphVariants$v1_20_5.value;
   }
}
