package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.lunarclient.apollo.module.combat.CombatModule;
import com.lunarclient.apollo.module.packetenrichment.PacketEnrichmentModule;
import com.lunarclient.apollo.option.SimpleOption;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.BackendCreationException;
import com.mojang.blaze3d.systems.CommandEncoder_v1_21_5;
import com.mojang.blaze3d.systems.CommandEncoder_v26_1;
import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.frontend.FrontendGpuDevice;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.CIICOCHROOOORCCICIOIOHIOCCROHR.HICIOHHOROCHOCRHOHCCHHOCCIHOHO;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIICOCHROOOORCCICIOIOHIOCCROHR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import net.minecraft.CrashReport;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.Timer;
import net.minecraft.client.Minecraft.GameLoadCookie;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen.Reason;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.core.RegistryAccess_v1_16_1;
import net.minecraft.core.RegistryAccess_v1_16_5;
import net.minecraft.core.RegistryAccess_v1_18_2;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.FolderPackResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import net.minecraft.server.packs.repository.PackRepository_v1_16_1;
import net.minecraft.server.packs.repository.PackRepository_v1_16_5;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.ReloadableResourceManager_v1_16_1;
import net.minecraft.server.packs.resources.ReloadableResourceManager_v1_18_2;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.util.profiling.ProfileResults;
import net.minecraft.util.profiling.metrics.profiling.MetricsRecorder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult_v1_16_1;
import net.minecraft.world.InteractionResult_v1_21_2;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.WorldData;
import net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess;
import net.minecraft.world.level.validation.DirectoryValidator;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL45;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Minecraft.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @Shadow
   public int missTime;
   @Shadow
   @Nullable
   public HitResult hitResult;
   @Shadow
   public static Minecraft instance;
   @Final
   @Shadow
   public ReloadableResourceManager_v1_18_2 resourceManager$v1_18_2;
   @Final
   @Shadow
   public ReloadableResourceManager_v1_16_1 resourceManager$v1_16_1;
   @Final
   @Shadow
   public Timer timer$v1_16_1;
   @Shadow
   public boolean pause;
   @Shadow
   public float pausePartialTick$v1_16_1;
   @Final
   @Shadow
   public net.minecraft.client.DeltaTracker.Timer timer$v1_21_0;
   @Final
   @Shadow
   public net.minecraft.client.DeltaTracker.Timer deltaTracker$v1_21_2;
   @Shadow
   public LocalPlayer player;
   @Shadow
   @Nullable
   public Screen screen$v1_16_1;
   @Final
   @Shadow
   public Window window;
   @Final
   @Shadow
   public Options options;
   @Shadow
   public boolean noRender$v1_16_1;
   @Shadow
   public Overlay overlay$v1_16_1;
   @Final
   @Shadow
   public RenderBuffers renderBuffers$v1_16_1;
   @Final
   @Shadow
   public Gui gui;
   @Final
   @Shadow
   public GameRenderer gameRenderer;

   @Shadow
   public abstract boolean isEnforceUnicode();

   @Shadow
   public abstract boolean isLevelRunningNormally$v1_21_0();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"getFramerateLimit$v1_16_1()I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$applyMenuFPSLimit(CallbackInfoReturnable<Integer> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IROICCOIROCIRHRROCCRHHOIOROIIO()) {
         int var2 = (Integer)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .CHOHCORRIHHIIIICICROHIORCHCROC()
            .get();
         if (var2 == 0) {
            throw new IllegalStateException("menu FPS limit must not be zero");
         }

         var1.setReturnValue(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @ModifyExpressionValue(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;getFramerateLimit$v1_16_1()I"
      )}
   )
   private int lunar$capMinimizedFramerate$v1_16_1(int var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CORIHOICIHRRCRRHHRROHCICCHRRCC(
            this.window.getWindow$v1_16_1()
         )
         ? Math.min(var1, 10)
         : var1;
   }

   @Inject(
      method = {"<init>(Lnet/minecraft/client/main/GameConfig;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$onInit(GameConfig var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 11) {
         this.resourceManager$v1_16_1
            .registerReloadListener(
               (ResourceManagerReloadListener)var0 -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(HRHRHOIHHCROROIOIRHOCRRIROCIRH.class, HRHRHOIHHCROROIOIRHOCRRIROCIRH::new)
            );
      } else {
         this.resourceManager$v1_18_2
            .registerReloadListener(
               (ResourceManagerReloadListener)var0 -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(HRHRHOIHHCROROIOIRHOCRRIROCIRH.class, HRHRHOIHHCROROIOIRHOCRRIROCIRH::new)
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Redirect(
      method = {"doLoadLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelStorageSource$LevelStorageAccess;saveDataTag$v1_16_1(Lnet/minecraft/core/RegistryAccess_v1_16_1;Lnet/minecraft/world/level/storage/WorldData;)V"
      )}
   )
   public void lunar$launchIntegratedServer$v1_16_1(LevelStorageAccess var1, RegistryAccess_v1_16_1 var2, WorldData var3) {
      var1.saveDataTag$v1_16_1(var2, var3);
      File var4 = var1.levelPath$v1_16_1.toFile();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
                  var3.getLevelName(), var4
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 10
   )
   @Redirect(
      method = {"doLoadLevel$v1_16_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelStorageSource$LevelStorageAccess;saveDataTag$v1_16_5(Lnet/minecraft/core/RegistryAccess_v1_16_5;Lnet/minecraft/world/level/storage/WorldData;)V"
      )}
   )
   public void lunar$launchIntegratedServer$v1_16_5(LevelStorageAccess var1, RegistryAccess_v1_16_5 var2, WorldData var3) {
      var1.saveDataTag$v1_16_5(var2, var3);
      File var4 = var1.levelPath$v1_16_1.toFile();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
                  var3.getLevelName(), var4
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({11})
   @Redirect(
      method = {"doLoadLevel$v1_18_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelStorageSource$LevelStorageAccess;saveDataTag$v1_18_2(Lnet/minecraft/core/RegistryAccess_v1_18_2;Lnet/minecraft/world/level/storage/WorldData;)V"
      )}
   )
   public void lunar$launchIntegratedServer$v1_18_2(LevelStorageAccess var1, RegistryAccess_v1_18_2 var2, WorldData var3) {
      var1.saveDataTag$v1_18_2(var2, var3);
      File var4 = var1.levelPath$v1_16_1.toFile();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
                  var3.getLevelName(), var4
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 35
   )
   @Redirect(
      method = {"doWorldLoad$v1_19_pre", "doWorldLoad$v1_19_3", "doWorldLoad$v1_20_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelStorageSource$LevelStorageAccess;saveDataTag$v1_18_2(Lnet/minecraft/core/RegistryAccess_v1_18_2;Lnet/minecraft/world/level/storage/WorldData;)V"
      )}
   )
   public void lunar$launchIntegratedServer$1_19(LevelStorageAccess var1, RegistryAccess_v1_18_2 var2, WorldData var3) {
      var1.saveDataTag$v1_18_2(var2, var3);
      File var4 = var1.levelDirectory$v1_19_pre.path().toFile();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
                  var3.getLevelName(), var4
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Redirect(
      method = {"doWorldLoad$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelStorageSource$LevelStorageAccess;saveDataTag$v26_1(Lnet/minecraft/world/level/storage/WorldData;)V"
      )}
   )
   public void lunar$launchIntegratedServer$v21_6(LevelStorageAccess var1, WorldData var2) {
      var1.saveDataTag$v26_1(var2);
      File var3 = var1.levelDirectory$v1_19_pre.path().toFile();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
                  var2.getLevelName(), var3
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 10
   )
   @Inject(
      method = {"startAttack$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$specLookBlockAttack$v1_16_1(CallbackInfo var1) {
      if (IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCRORRCRHORRIHIOOHIHIIOOHHOIR()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11
   )
   @Inject(
      method = {"startAttack$v1_18_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$specLookBlockAttack$v1_18_2(CallbackInfoReturnable<Boolean> var1) {
      if (IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCRORRCRHORRIHIOOHIHIIOOHHOIR()) {
         var1.setReturnValue(false);
      }
   }

   @ModifyVariable(
      method = {"continueAttack"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private boolean lunar$specLookBlockDigging(boolean var1) {
      return var1 && !IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCRORRCRHORRIHIOOHIHIIOOHHOIR();
   }

   @Inject(
      method = {"startUseItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$specLookBlockUseItem(CallbackInfo var1) {
      if (IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCRORRCRHORRIHIOOHIHIIOOHHOIR()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 10
   )
   @Inject(
      method = {"startAttack$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void apollo$clickMouseLegacyCombat(CallbackInfo var1) {
      this.apollo$processMissPenalty();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11
   )
   @Inject(
      method = {"startAttack$v1_18_2"},
      at = {@At("HEAD")}
   )
   private void apollo$clickMouseLegacyCombat(CallbackInfoReturnable<Boolean> var1) {
      this.apollo$processMissPenalty();
   }

   @Unique
   private void apollo$processMissPenalty() {
      if (this.hitResult != null) {
         SimpleOption var1 = this.hitResult.getType() == Type.BLOCK ? CombatModule.DISABLE_BLOCK_MISS_PENALTY : CombatModule.DISABLE_MISS_PENALTY;
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(CombatModule.class)
            .filter(var1x -> (Boolean)var1x.getOptions().get(var1))
            .ifPresent(var1x -> this.missTime = 0);
      }
   }

   @WrapOperation(
      method = {"continueAttack"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"
      )}
   )
   private boolean apollo$allowDiggingWhileUsingItem(LocalPlayer var1, Operation<Boolean> var2) {
      return this.apollo$isDigAndUseAllowed() ? false : (Boolean)var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying()Z"
      )}
   )
   private boolean apollo$allowUseWhileDigging(MultiPlayerGameMode var1, Operation<Boolean> var2) {
      return this.apollo$isDigAndUseAllowed() ? false : (Boolean)var2.call(new Object[]{var1});
   }

   @Unique
   private boolean apollo$isDigAndUseAllowed() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(CombatModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(CombatModule.ALLOW_DIG_AND_USE))
         .isPresent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"setLevel$v1_16_1"},
      at = {@At("HEAD")}
   )
   public void lunar$callWorldLoadEvent$pre$v1_16(ClientLevel var1, CallbackInfo var2) {
      this.lunar$worldLoadEvent(var1, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"setLevel$v1_16_1"},
      at = {@At("RETURN")}
   )
   public void lunar$callWorldLoadEvent$post$v1_16(ClientLevel var1, CallbackInfo var2) {
      this.lunar$worldLoadEvent(var1, true);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 32
   )
   @Inject(
      method = {"setLevel$v1_20_5"},
      at = {@At("HEAD")}
   )
   public void lunar$callWorldLoadEvent$pre$v1_20_5(ClientLevel var1, Reason var2, CallbackInfo var3) {
      this.lunar$worldLoadEvent(var1, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 32
   )
   @Inject(
      method = {"setLevel$v1_20_5"},
      at = {@At("RETURN")}
   )
   public void lunar$callWorldLoadEvent$post$v1_20_5(ClientLevel var1, Reason var2, CallbackInfo var3) {
      this.lunar$worldLoadEvent(var1, true);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"updateLevelInEngines"},
      at = {@At("HEAD")}
   )
   public void lunar$callWorldLoadEvent$pre$v1_21_9(ClientLevel var1, CallbackInfo var2) {
      this.lunar$worldLoadEvent(var1, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"updateLevelInEngines"},
      at = {@At("RETURN")}
   )
   public void lunar$callWorldLoadEvent$post$v1_21_9(ClientLevel var1, CallbackInfo var2) {
      this.lunar$worldLoadEvent(var1, true);
   }

   @Unique
   private void lunar$worldLoadEvent(ClientLevel var1, boolean var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
      if (var2) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var3
                  )
            );
      } else {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var3
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 10
   )
   @Inject(
      method = {"startAttack$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void onSwing(CallbackInfo var1) {
      if (this.missTime <= 0) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CIICOCHROOOORCCICIOIOHIOCCROHR.class, () -> new CIICOCHROOOORCCICIOIOHIOCCROHR((CRORHCOICCROICICCIOHROHOCIROOR)this.hitResult)
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11
   )
   @Inject(
      method = {"startAttack$v1_18_2"},
      at = {@At("HEAD")}
   )
   private void onSwing(CallbackInfoReturnable<Boolean> var1) {
      if (this.missTime <= 0) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CIICOCHROOOORCCICIOIOHIOCCROHR.class, () -> new CIICOCHROOOORCCICIOIOHIOCCROHR((CRORHCOICCROICICCIOHROHOCIROOR)this.hitResult)
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Redirect(
      method = {"<init>"},
      at = {@At(
         value = "NEW",
         target = "(Ljava/io/File;Lnet/minecraft/server/packs/repository/PackSource;)Lnet/minecraft/server/packs/repository/FolderRepositorySource;"
      )}
   )
   private FolderRepositorySource lunar$replaceFolderRepositorySource(File var1, PackSource var2) {
      return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 18
   )
   @Redirect(
      method = {"<init>"},
      at = {@At(
         value = "NEW",
         target = "(Ljava/nio/file/Path;Lnet/minecraft/server/packs/PackType;Lnet/minecraft/server/packs/repository/PackSource;)Lnet/minecraft/server/packs/repository/FolderRepositorySource;"
      )}
   )
   private FolderRepositorySource lunar$replaceFolderRepositorySource(Path var1, PackType var2, PackSource var3) {
      return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2, var3
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Redirect(
      method = {"<init>"},
      at = {@At(
         value = "NEW",
         target = "(Ljava/nio/file/Path;Lnet/minecraft/server/packs/PackType;Lnet/minecraft/server/packs/repository/PackSource;Lnet/minecraft/world/level/validation/DirectoryValidator;)Lnet/minecraft/server/packs/repository/FolderRepositorySource;"
      )}
   )
   private FolderRepositorySource lunar$replaceFolderRepositorySource(Path var1, PackType var2, PackSource var3, DirectoryValidator var4) {
      return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2, var3, var4
      );
   }

   @ModifyConstant(
      method = {"rollbackResourcePacks$v1_16_1", "rollbackResourcePacks$v1_20_2", "rollbackResourcePacks$v26_2"},
      constant = {@Constant(
         intValue = 1
      )}
   )
   private int lunar$increaseDefaultResourcePackCount$v1_16_1(int var1) {
      return var1 + 1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 9
   )
   @WrapWithCondition(
      method = {"createSocialInteractions$v1_16_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/apache/logging/log4j/Logger;error(Ljava/lang/String;Ljava/lang/Throwable;)V"
      )}
   )
   private boolean lunar$suppressAuthErrorInDev$v1_16_5(Logger var1, String var2, Throwable var3) {
      return com.moonsworth.lunar.client.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHRCHROHHHIIRHRROCCHIRCRROHRRC;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11,
      max = 19
   )
   @WrapWithCondition(
      method = {"createUserApiService$v1_18_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/slf4j/Logger;error(Ljava/lang/String;Ljava/lang/Throwable;)V"
      )}
   )
   @Dynamic
   private boolean lunar$suppressAuthErrorInDev$v1_18_2(org.slf4j.Logger var1, String var2, Throwable var3) {
      return com.moonsworth.lunar.client.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHRCHROHHHIIRHRROCCHIRCRROHRRC;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({10})
   @WrapWithCondition(
      method = {"createUserApiService$v1_18_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/apache/logging/log4j/Logger;error(Ljava/lang/String;Ljava/lang/Throwable;)V"
      )}
   )
   @Dynamic
   private boolean lunar$suppressAuthErrorInDev$v1_18_1(Logger var1, String var2, Throwable var3) {
      return com.moonsworth.lunar.client.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHRCHROHHHIIRHRROCCHIRCRROHRRC;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Inject(
      method = {"getMainRenderTarget$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$replaceFramebuffer(CallbackInfoReturnable<RenderTarget> var1) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         var1.setReturnValue(
            (RenderTarget)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCRCHIHRHCCOOOHCCOOROOHHRICR
               .IOHRCHRCOORCIIOCCCORIHRIOCCCHH()
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI();
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var2.CIRCRIROCCCOORROOHCCCOIOCOICII();
         if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
            && var3.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRCCOIIOCCRCHRHCHHCICHCIORIRRI()
            && var3.IIOCIROHHOOIRIROHRORIHRCHOCCRO().IIHRRCHHHIRIRICHHICHIHRRIHRROH()) {
            var1.setReturnValue((RenderTarget)var3.IIOCIROHHOOIRIROHRORIHRCHOCCRO().HCHHIOOOIRRRIHHIHCICOIHCHCRHCH().IOHRCHRCOORCIIOCCCORIHRIOCCCHH());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen$v1_21_5()V",
         shift = Shift.AFTER
      ), @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen(II)V",
         shift = Shift.AFTER
      )},
      require = 1
   )
   @Dynamic
   private void lunar$afterFramebufferCopy(CallbackInfo var1) {
      com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOCIHRIOCOIIOICRCICHOCHHHOIIH();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen$v1_21_5()V",
         shift = Shift.AFTER
      ), @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuSurface;blitFromTexture(Lcom/mojang/blaze3d/systems/CommandEncoder_v26_1;Lcom/mojang/blaze3d/textures/GpuTextureView;)V",
         shift = Shift.AFTER
      ), @At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/device/GpuSurface;blitFromTexture(Lcom/mojang/renderpearl/api/commands/CommandEncoder;Lcom/mojang/renderpearl/api/textures/GpuTextureView;)V",
         shift = Shift.AFTER
      )},
      require = 1
   )
   private void lunar$afterFramebufferCopy$v26_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOCIHRIOCOIIOICRCICHOCHHHOIIH();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 19
   )
   @Inject(
      method = {"crash$v1_16_1"},
      at = {@At("HEAD")}
   )
   private static void lunar$reportCrash$v1_16(CrashReport var0, CallbackInfo var1) {
      com.moonsworth.lunar.client.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI)var0
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20,
      max = 38
   )
   @Inject(
      method = {"crash$v1_20_3"},
      at = {@At("HEAD")}
   )
   private static void lunar$reportCrash$v1_20(Minecraft var0, File var1, CrashReport var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI)var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"crash$v26_2"},
      at = {@At("HEAD")}
   )
   private static void lunar$reportCrash$v26_2(Minecraft var0, File var1, CrashReport var2, int var3, CallbackInfo var4) {
      com.moonsworth.lunar.client.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI)var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;render$v1_16_1(FJZ)V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$onRenderTick$PRE$v1_16(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  this.pause ? this.pausePartialTick$v1_16_1 : this.timer$v1_16_1.partialTick
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;render$v1_16_1(FJZ)V",
         shift = Shift.AFTER
      )}
   )
   @Dynamic
   private void lunar$onRenderTick$POST$v1_16(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.pause ? this.pausePartialTick$v1_16_1 : this.timer$v1_16_1.partialTick
               )
         );
   }

   @Unique
   private static void lunar$postUseItemOnEvent(InteractionHand var0, BlockHitResult var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  new Vector3i(var1.blockPos.x, var1.blockPos.y, var1.blockPos.z),
                  var0.ordinal(),
                  var1.direction.ordinal(),
                  ((COIIHHICRRRHRRCHHOIIORHHICIOOO)var1.location).IIORHRIRHIOHHOHHCHHHOCRICCHRRI(),
                  var1.miss,
                  var1.inside
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn$v1_16_1(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult_v1_16_1;"
      )}
   )
   @Dynamic
   private InteractionResult_v1_16_1 lunar$onUseItemOn$v1_16_1(
      MultiPlayerGameMode var1, LocalPlayer var2, ClientLevel var3, InteractionHand var4, BlockHitResult var5, Operation<InteractionResult_v1_16_1> var6
   ) {
      lunar$postUseItemOnEvent(var4, var5);
      return (InteractionResult_v1_16_1)var6.call(new Object[]{var1, var2, var3, var4, var5});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 25
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn$v1_19_pre(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult_v1_16_1;"
      )}
   )
   @Dynamic
   private InteractionResult_v1_16_1 lunar$onUseItemOn$v1_19_pre(
      MultiPlayerGameMode var1, LocalPlayer var2, InteractionHand var3, BlockHitResult var4, Operation<InteractionResult_v1_16_1> var5
   ) {
      lunar$postUseItemOnEvent(var3, var4);
      return (InteractionResult_v1_16_1)var5.call(new Object[]{var1, var2, var3, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn$v1_21_2(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult_v1_21_2;"
      )}
   )
   private InteractionResult_v1_21_2 lunar$onUseItemOn$v1_21_2(
      MultiPlayerGameMode var1, LocalPlayer var2, InteractionHand var3, BlockHitResult var4, Operation<InteractionResult_v1_21_2> var5
   ) {
      lunar$postUseItemOnEvent(var3, var4);
      return (InteractionResult_v1_21_2)var5.call(new Object[]{var1, var2, var3, var4});
   }

   @Unique
   private static void lunar$postUseItemEvent(InteractionHand var0) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var0.ordinal()
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem$v1_16_1(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult_v1_16_1;"
      )}
   )
   @Dynamic
   private InteractionResult_v1_16_1 lunar$onUseItem$v1_16_1(
      MultiPlayerGameMode var1, Player var2, Level var3, InteractionHand var4, Operation<InteractionResult_v1_16_1> var5
   ) {
      lunar$postUseItemEvent(var4);
      return (InteractionResult_v1_16_1)var5.call(new Object[]{var1, var2, var3, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 25
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem$v1_19_pre(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult_v1_16_1;"
      )}
   )
   @Dynamic
   private InteractionResult_v1_16_1 lunar$onUseItem$v1_19_pre(
      MultiPlayerGameMode var1, Player var2, InteractionHand var3, Operation<InteractionResult_v1_16_1> var4
   ) {
      lunar$postUseItemEvent(var3);
      return (InteractionResult_v1_16_1)var4.call(new Object[]{var1, var2, var3});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem$v1_21_2(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult_v1_21_2;"
      )}
   )
   private InteractionResult_v1_21_2 lunar$onUseItem$v1_21_2(
      MultiPlayerGameMode var1, Player var2, InteractionHand var3, Operation<InteractionResult_v1_21_2> var4
   ) {
      lunar$postUseItemEvent(var3);
      return (InteractionResult_v1_21_2)var4.call(new Object[]{var1, var2, var3});
   }

   @WrapOperation(
      method = {"runTick"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;pause:Z",
         opcode = 181
      )}
   )
   private void lunar$addRewindPauseLogic(Minecraft var1, boolean var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var4.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         boolean var5 = ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var4.CIRCRIROCCCOORROOHCCCOIOCOICII()
               .CRRRCHCHCRRHIHCIHCIRRCCIRORCHO()
               .get())
            .OCOHIIOROCOIICIOCHIOHCCOIRCHHR();
         var3.call(new Object[]{var1, var5});
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   @WrapOperation(
      method = {"reloadResourcePacks"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/repository/PackRepository_v1_16_1;openAllSelected()Ljava/util/List;"
      )}
   )
   @Dynamic
   private List<PackResources> lunar$addRewindResourcePacks$v1_16_1(PackRepository_v1_16_1 var1, Operation<List<PackResources>> var2) {
      return lunar$injectRewindResourcePacks(var1, var2, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @WrapOperation(
      method = {"reloadResourcePacks"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/repository/PackRepository_v1_16_5;openAllSelected()Ljava/util/List;"
      )}
   )
   @Dynamic
   private List<PackResources> lunar$addRewindResourcePacks$v1_16_1(PackRepository_v1_16_5 var1, Operation<List<PackResources>> var2) {
      return lunar$injectRewindResourcePacks(var1, var2, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @WrapOperation(
      method = {"reloadResourcePacks$v1_17_0", "reloadResourcePacks$v1_20_2", "reloadResourcePacks$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/repository/PackRepository_v1_16_5;openAllSelected()Ljava/util/List;"
      )}
   )
   private List<PackResources> lunar$addRewindResourcePacks$v1_20_2(
      PackRepository_v1_16_5 var1, Operation<List<PackResources>> var2, @Local(argsOnly = true) boolean var3
   ) {
      return lunar$injectRewindResourcePacks(var1, var2, var3);
   }

   @Unique
   private static List<PackResources> lunar$injectRewindResourcePacks(Object var0, Operation<List<PackResources>> var1, boolean var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         Object var3 = (List)var1.call(new Object[]{var0});
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI();
         if (var4.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC() && !var2) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = var4.CIRCRIROCCCOORROOHCCCOIOCOICII();
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 = (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var5.CRRRCHCHCRRHIHCIHCIRRCCIRORCHO()
               .get();
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH var7 = var5.COIOOHRRHOIHIHIROOOOCOCHCOOOIH();
            var3 = new ArrayList((Collection)var3);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               var3.removeIf(
                  var0x -> (var0x instanceof FilePackResources || var0x instanceof PathPackResources)
                        && !(
                           var0x instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI
                        )
               );
            } else {
               var3.removeIf(
                  var0x -> (var0x instanceof FilePackResources || var0x instanceof FolderPackResources)
                        && !(
                           var0x instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
                        )
               );
            }

            if (!(Boolean)var7.HIIICICIHORHOIOCICOORHHORHIHCH().get() || (Boolean)var7.RIRRIOHOCROOHORIHHHHHIOORIHOCI().get()) {
               var3.addAll(var6.RICOROORIHHIICCRCHORICRIHIIIHO());
            }

            if ((Boolean)var7.HIIICICIHORHOIOCICOORHHORHIHCH().get()) {
               for (File var9 : lunar$getFiles(var7.RIIICOHCRCCRHIIHRRCORRRHRCIIOO())) {
                  try {
                     var3.add(
                        (PackResources)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9, false)
                     );
                  } catch (Exception var11) {
                     var11.printStackTrace();
                  }
               }
            }

            if (!(Boolean)var7.HIIICICIHORHOIOCICOORHHORHIHCH().get() || (Boolean)var7.HICCCCHHHROCRCHROCCCOORCROHHCI().get()) {
               var3.addAll(var6.HCHORCIROOHHRCCRRCIHIRHORCHOOI());
            }
         }

         return (List<PackResources>)var3;
      } else {
         return (List<PackResources>)var1.call(new Object[]{var0});
      }
   }

   @Unique
   private static List<File> lunar$getFiles(HICIOHHOROCHOCRHOHCCHHOCCIHOHO<String> var0) {
      return ((List)var0.get())
         .stream()
         .map(
            var0x -> {
               File var1 = new File(new File(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMcDataDir(), "assets"), var0x);
               return var1.exists()
                  ? var1
                  : new File(new File(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMcDataDir(), "resourcepacks"), var0x);
            }
         )
         .toList();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"reloadResourcePacks"},
      at = {@At("HEAD")}
   )
   private void lunar$refillGlBuffers(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      lunar$ensureGlBatchesFilled();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"reloadResourcePacks"},
      at = {@At("RETURN")}
   )
   private void lunar$fixHudCachePacksMemoryLeak(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORCIRHOHRIHIIHHOCHORHIICIRIRCO();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"reloadResourcePacks$v1_17_0", "reloadResourcePacks$v1_20_2", "reloadResourcePacks$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$refillGlBuffers$v1_17_0(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         lunar$ensureGlBatchesFilled();
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 36) {
            if (RenderSystem.getDevice$v1_21_5() instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
               )
             {
               var2 = var3;
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39) {
            if (RenderSystem.getDevice$v26_1().backend instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5
               )
             {
               var2 = var5;
            }
         } else if (((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).backend instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6
            )
          {
            var2 = var6;
         }

         if (var2 != null) {
            var2.lunar$ensureBatchedBuffersFilled();
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   private static void lunar$ensureGlBatchesFilled() {
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.ICRORHIHHCRHOHRCCIIORRCRCOOICC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL11::glGenTextures, true);
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.OICOICHOHHOOIOOHHICCOROOICICRC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL45::glCreateBuffers, true);
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.HCRHCOICIRCHCORROHRICHOCOIOORC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL45::glCreateFramebuffers, true);
   }

   @Inject(
      method = {"runTick"},
      at = {@At("HEAD")}
   )
   private void lunar$onTick(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.HRHRHOIHHCROROIOIRHOCRRIROCIRH::new
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;render$v1_21_0(Lnet/minecraft/client/DeltaTracker;Z)V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$onRenderTick$PRE$v1_21(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     this.timer$v1_21_0.getGameTimeDeltaPartialTick(this.isLevelRunningNormally$v1_21_0())
                  )
            );
      } else {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     this.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(this.isLevelRunningNormally$v1_21_0())
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;update$v26_1(Lnet/minecraft/client/DeltaTracker;Z)V",
         shift = Shift.BEFORE
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;update$v26_2(Lnet/minecraft/client/DeltaTracker;)V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$onRenderTick$PRE$v26_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  this.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(this.isLevelRunningNormally$v1_21_0())
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;render$v1_21_0(Lnet/minecraft/client/DeltaTracker;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$onRenderTick$POST$v1_21(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.timer$v1_21_0.getGameTimeDeltaPartialTick(this.isLevelRunningNormally$v1_21_0())
                  )
            );
      } else {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(this.isLevelRunningNormally$v1_21_0())
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @Inject(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;render$v1_21_0(Lnet/minecraft/client/DeltaTracker;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$onRenderTick$POST$v26_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(this.isLevelRunningNormally$v1_21_0())
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;render$v26_3()V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$onRenderTick$POST$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(this.isLevelRunningNormally$v1_21_0())
               )
         );
   }

   @WrapWithCondition(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;tick()V"
      )}
   )
   private boolean lunar$fixNullPlayer(MultiPlayerGameMode var1) {
      return this.player != null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @WrapOperation(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;bindWrite(Z)V"
      )}
   )
   @Dynamic
   private void lunar$rewindFramebuffer$v1_16_1(RenderTarget var1, boolean var2, Operation<Void> var3) {
      if (!this.lunar$rewindFramebuffer(var2)) {
         var3.call(new Object[]{var1, var2});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 35
   )
   @WrapOperation(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v1_21_5;clearColorAndDepthTextures(Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   @Dynamic
   private void lunar$rewindFramebuffer$v1_21_5(CommandEncoder_v1_21_5 var1, GpuTexture var2, int var3, GpuTexture var4, double var5, Operation<Void> var7) {
      if (!this.lunar$rewindFramebuffer(false)) {
         var7.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private boolean lunar$rewindFramebuffer(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI();
         if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
            && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                  .RCCIRRIOCRHOORRHOIRHRIRIICRRHH()
               == com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHIHRIICHHIHRCIRCCCRIHRHOIOHRC
            )
          {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var2.CIRCRIROCCCOORROOHCCCOIOCOICII();
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 = var3.IIOCIROHHOOIRIROHRORIHRCHOCCRO();
            var4.HHIIRRRRHHCIRCHOOOHROOIIRIICII();
            boolean var5 = var4.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this.window.framebufferWidth, this.window.framebufferHeight, var1);
            if (var5) {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var6 = var4.HCHHIOOOIRRRIHHIHCICOIHCHCRHCH()
                  .IOHRCHRCOORCIIOCCCORIHRIOCCCHH();
               this.window.framebufferWidth = var6.bridge$framebufferWidth();
               this.window.framebufferHeight = var6.bridge$framebufferHeight();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
                  this.window
                     .setGuiScale$v1_16_1(
                        com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                           (double)this.window
                              .calculateScale(
                                 OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getGuiScale(),
                                 this.isEnforceUnicode()
                              )
                        )
                     );
               } else {
                  this.window
                     .setGuiScale$v1_21_6(
                        (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                           (double)this.window
                              .calculateScale(
                                 OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getGuiScale(),
                                 this.isEnforceUnicode()
                              )
                        )
                     );
               }

               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  new CORIOICICHCORORHHHORRIROHHHIOI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this
                  )
               );
               return true;
            }
         }
      }

      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @WrapOperation(
      method = {"resizeDisplay$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/Window;setGuiScale$v1_16_1(D)V"
      )}
   )
   private void lunar$highDPIGuiScale$v1_16_1(Window var1, double var2, Operation<Void> var4) {
      var4.call(
         new Object[]{
            var1,
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
               var2
            )
         }
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"resizeDisplay$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/Window;setGuiScale$v1_21_6(I)V"
      )}
   )
   private void lunar$highDPIGuiScale$v1_21_6(Window var1, int var2, Operation<Void> var3) {
      var3.call(
         new Object[]{
            var1,
            (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
               (double)var2
            )
         }
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"resizeGui$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/Window;setGuiScale$v1_21_6(I)V"
      )}
   )
   private void lunar$highDPIGuiScale$v26_1(Window var1, int var2, Operation<Void> var3) {
      var3.call(
         new Object[]{
            var1,
            (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
               (double)var2
            )
         }
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapOperation(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Util;getMillis()J"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=fpsUpdate"}
         )
      )}
   )
   private long lunar$rewindFpsSystemTime$v1_16_1(Operation<Long> var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRealSystemTime();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Util;getMillis()J"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=fpsUpdate"}
         )
      )}
   )
   private long lunar$rewindFpsSystemTime$v26_1(Operation<Long> var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRealSystemTime();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Inject(
      method = {"rollbackResourcePacks$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$printPackError(Throwable var1, CallbackInfo var2) {
      var1.printStackTrace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 38
   )
   @Inject(
      method = {"rollbackResourcePacks$v1_20_2"},
      at = {@At("HEAD")}
   )
   private void lunar$printPackError(Throwable var1, GameLoadCookie var2, CallbackInfo var3) {
      var1.printStackTrace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"rollbackResourcePacks$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$printPackError$v26_2(Throwable var1, net.minecraft.client.GameLoadCookie var2, CallbackInfo var3) {
      var1.printStackTrace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"runTick"},
      at = {@At("HEAD")}
   )
   private void lunar$webosr$runTick$head(CallbackInfo var1, @Share("isCurrentScreenDummyScreen") LocalBooleanRef var2) {
      var2.set(
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHHRHCOIOCHCOOOROOCHOIICCHOOIH()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;unbindWrite()V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$webosr$runTick$tail$v1_16_1(CallbackInfo var1, @Share("isCurrentScreenDummyScreen") LocalBooleanRef var2) {
      this.lunar$webosr$runTick$tail(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 35
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/Window;isMinimized$v1_21_4()Z",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$webosr$runTick$tail$v1_21_5(CallbackInfo var1, @Share("isCurrentScreenDummyScreen") LocalBooleanRef var2) {
      this.lunar$webosr$runTick$tail(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"renderFrame$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$webosr$renderFrame$head(CallbackInfo var1, @Share("isCurrentScreenDummyScreen") LocalBooleanRef var2) {
      var2.set(
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHHRHCOIOCHCOOOROOCHOIICCHOOIH()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/WindowRenderState;isMinimized:Z",
         opcode = 180
      )}
   )
   private void lunar$webosr$runTick$tail$v26_1(CallbackInfo var1, @Share("isCurrentScreenDummyScreen") LocalBooleanRef var2) {
      this.lunar$webosr$runTick$tail(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$webosr$runTick$tail(LocalBooleanRef var1) {
      boolean var2 = var1.get()
         && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
      if (!var2) {
         if ((OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 || !this.noRender$v1_16_1) && this.overlay$v1_16_1 == null) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
               .bridge$getRenderBuffers();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = var3
                  != null
               ? var3.bridge$bufferSource()
               : null;
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17
                     ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                        .RHRCOIOIHCOCRCIORROCCOCRIRHCIH()
                     : null
               )
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                     new PoseStack()
                  )
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4)
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  () -> {
                     var5.push();
                     com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                        .IICORCHRCRCHRIRHCRRORIIRORCHCC(
                           new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                              var5
                           )
                        );
                     var5.pop();
                     if (var4 != null) {
                        var4.bridge$endBatch();
                     }
                  },
                  true
               );
               return;
            }

            var5.push();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
               var5.translate(0.0, 0.0, OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? -11000.0 : -2000.0);
            }

            com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
               .IICORCHRCRCHRIRHCRRORIIRORCHCC(
                  new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var5
                  )
               );
            var5.pop();
            if (var4 != null) {
               var4.bridge$endBatch();
            }
         }
      }
   }

   @WrapOperation(
      method = {"handleKeybinds"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z"
      )}
   )
   private boolean lunar$rewindDisableDrop(KeyMapping var1, Operation<Boolean> var2) {
      return var1 == this.options.keyDrop
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         ? false
         : (Boolean)var2.call(new Object[]{var1});
   }

   @Inject(
      method = {"runTick"},
      at = {@At("HEAD")}
   )
   private void lunar$rewindDisableDrop(boolean var1, CallbackInfo var2) {
      if (!var1
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .RCIHOORHHHHHCOIHIROCIIHCHRORRR()
            != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIICOCHROOOORCCICIOIOHIOCCROHR()
            );
      }
   }

   @Inject(
      method = {"handleKeybinds"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindPreventKeybind(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 10
   )
   @Inject(
      method = {"startAttack$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$fakeSwing$v1_16_1(CallbackInfo var1) {
      if (this.missTime > 0
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HRRIOCCOCCOCCCHRCOORRCIHHROIHO()) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$swingHandVisually(0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11
   )
   @Inject(
      method = {"startAttack$v1_18_2"},
      at = {@At("HEAD")}
   )
   private void lunar$fakeSwing$v1_18_2(CallbackInfoReturnable<Boolean> var1) {
      if (this.missTime > 0
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HRRIOCCOCCOCCCHRCOORRCIHHROIHO()) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$swingHandVisually(0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;swing$v1_16_1(Lnet/minecraft/world/InteractionHand;)V"
      )}
   )
   private void lunar$onUse$v1_16_1(LocalPlayer var1, InteractionHand var2, Operation<Void> var3, @Local ItemStack var4) {
      var3.call(new Object[]{var1, var2});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
         .OOCOCHORHCRCROHCICCHIIRCHCOIIR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var4
         )) {
         var1.swinging$v1_16_1 = false;
         var1.swingTime$v1_16_1 = 0;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;swing$v26_3(Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/component/SwingAnimation;Z)Z"
      )}
   )
   private boolean lunar$onUse$v26_3(LocalPlayer var1, InteractionHand var2, SwingAnimation var3, boolean var4, Operation<Boolean> var5, @Local ItemStack var6) {
      boolean var7 = (Boolean)var5.call(new Object[]{var1, var2, var3, var4});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
         .OOCOCHORHCRCROHCICCHIIRCHCOIIR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var6
         )) {
         var1.swingState$v26_3.currentSwing = null;
         var1.swingState$v26_3.ticks = 0;
         return false;
      } else {
         return var7;
      }
   }

   @Inject(
      method = {"pickBlock$v1_16_1", "pickBlockOrEntity$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$pickBlockEvent(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR::new
         );
      if (var2 != null && var2.isCancelled()) {
         var1.cancel();
      }
   }

   @ModifyExpressionValue(
      method = {"handleKeybinds"},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;keyDrop:Lnet/minecraft/client/KeyMapping;",
            opcode = 180
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z",
         ordinal = 0
      )}
   )
   private boolean lunar$cancelItemDrop(boolean var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getHeldItem()
               )
         );
      return var2 != null && var2.isCancelled() ? true : var1;
   }

   @WrapWithCondition(
      method = {"handleKeybinds"},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;keySwapOffhand:Lnet/minecraft/client/KeyMapping;",
            opcode = 180
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V",
         ordinal = 0
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;method_2883(Lnet/minecraft/network/protocol/Packet;)V",
         ordinal = 0
      )}
   )
   @Dynamic
   private boolean lunar$cancelSwapOffHand(ClientPacketListener var1, Packet<?> var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 = var3.OCROCHIRORROOHIHOIIHIIIHCCRCHH();
      return var3.isEnabled() && var4.isEnabled()
         ? !var4.HIRROIOHCHRHCRIHOOOHRRCIICOICR(
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCCOCRROORICRRRIIIHICCOCRORCI
            )
            && !var4.HIRROIOHCHRHCRIHOOOHRRCIICOICR(
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OIHICRHCOOOIHCCIORICCCRRHOCICI()
            )
         : true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @WrapWithCondition(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen$v1_16_1(II)V"
      )}
   )
   @Dynamic
   private boolean lunar$rewindLimitDisplayUpdateWhenRendering$blitToScreen$v1_16_1(RenderTarget var1, int var2, int var3) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 35
   )
   @WrapWithCondition(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen$v1_21_5()V"
      )}
   )
   private boolean lunar$rewindLimitDisplayUpdateWhenRendering$blitToScreen$v1_21_5(RenderTarget var1) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapWithCondition(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen$v1_21_5()V"
      )}
   )
   private boolean lunar$rewindLimitDisplayUpdateWhenRendering$blitToScreen$v26_1(RenderTarget var1) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapWithCondition(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuSurface;blitFromTexture(Lcom/mojang/blaze3d/systems/CommandEncoder_v26_1;Lcom/mojang/blaze3d/textures/GpuTextureView;)V"
      )}
   )
   private boolean lunar$rewindLimitDisplayUpdateWhenRendering$blitToScreen$v26_2(GpuSurface var1, CommandEncoder_v26_1 var2, GpuTextureView var3) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/device/GpuSurface;blitFromTexture(Lcom/mojang/renderpearl/api/commands/CommandEncoder;Lcom/mojang/renderpearl/api/textures/GpuTextureView;)V"
      )}
   )
   private boolean lunar$rewindLimitDisplayUpdateWhenRendering$blitToScreen$v26_3(
      com.mojang.renderpearl.api.device.GpuSurface var1, CommandEncoder var2, com.mojang.renderpearl.api.textures.GpuTextureView var3
   ) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapWithCondition(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuSurface;present()V"
      )}
   )
   private static boolean lunar$rewindLimitDisplayUpdateWhenRendering$updateDisplay$v26_2(GpuSurface var0) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/device/GpuSurface;present()V"
      )}
   )
   private static boolean lunar$rewindLimitDisplayUpdateWhenRendering$updateDisplay$v26_3(com.mojang.renderpearl.api.device.GpuSurface var0) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v26_1;submit$v26_2()V"
      ), @At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/CommandEncoder;submit()V"
      )}
   )
   private void lunar$clearTesselator(boolean var1, CallbackInfo var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCIIICROHOCCIROHORHCIOCRIRHC()
         .clear();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/client/main/GameConfig;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MapRenderer;<init>(Lnet/minecraft/client/resources/model/sprite/AtlasManager;Lnet/minecraft/client/resources/MapTextureManager;)V"
      )}
   )
   private void lunar$initTesselator(GameConfig var1, CallbackInfo var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.init();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Redirect(
      method = {"<init>(Lnet/minecraft/client/main/GameConfig;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vulkan/VulkanBackend;checkBackendAvailable()Lcom/mojang/blaze3d/systems/BackendCreationException;"
      )}
   )
   @org.jspecify.annotations.Nullable
   private BackendCreationException lunar$skipVulkanProbe$v26_2() {
      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Redirect(
      method = {"<init>(Lnet/minecraft/client/main/GameConfig;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/vulkan/VulkanBackend;checkBackendAvailable()Lcom/mojang/renderpearl/api/device/BackendCreationException;"
      )}
   )
   @org.jspecify.annotations.Nullable
   private com.mojang.renderpearl.api.device.BackendCreationException lunar$skipVulkanProbe$v26_3() {
      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapWithCondition(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;limitDisplayFPS(I)V"
      )}
   )
   private boolean lunar$rewindUnlimitFpsWhenRendering(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.RIHOOHHHHCHHOIIRHRCRIIICICHOCH().HRRORCHROCOHOCCRCRRROROCHHCIOO());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapWithCondition(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/FramerateLimiter;limitDisplayFPS(I)V"
      )}
   )
   private boolean lunar$rewindUnlimitFpsWhenRendering$26_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.RIHOOHHHHCHHOIIRHRCRIIICICHOCH().HRRORCHROCOHOCCRCRRROROCHHCIOO());
   }

   @Unique
   private static boolean lunar$rewindCanUpdateDisplay() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(
               var0 -> var0.RIHOOHHHHCHHOIIRHRCRIIICICHOCH().HRRORCHROCOHOCCRCRRROROCHHCIOO()
                     && !var0.RIHOOHHHHCHHOIIRHRCRIIICICHOCH().HORHHHCRHCHORCICHHOORHORRCHICH()
            );
   }

   @Inject(
      method = {"pauseGame"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindPreventPauseMenu(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderNames$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$rewindForceNametagRenderingInFreecam(CallbackInfoReturnable<Boolean> var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var1.CRROROCORRCIRRHIIORHICIRIHICIH(var0x -> !var0x.HCCRCIHCIORCOHIICRCOIHICOIICOR().RRIROCIRIIHICICIRIICCCRRHRORCH().isFixedToPlayer())) {
         var0.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"renderFpsMeter$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$showPieChart(PoseStack var1, ProfileResults var2, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 25
   )
   @Inject(
      method = {"renderFpsMeter$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$showPieChart(GuiGraphics var1, ProfileResults var2, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @ModifyReturnValue(
      method = {"shouldRenderFpsPie$v1_16_1"},
      at = {@At("RETURN")}
   )
   private boolean lunar$shouldRenderPieChart(boolean var1) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCRRIHOHOIHOOORHIOORRCCCRIOROC()
         ? true
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 35
   )
   @WrapOperation(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/profiling/metrics/profiling/MetricsRecorder;isRecording()Z"
      )}
   )
   private boolean lunar$shouldRunGpuTimings(MetricsRecorder var1, Operation<Boolean> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .ICICCROHICHHRCORRCRORCCRROCCOH()
            .HCIOOIORRICRIHORHHCCCIHCROCHOC()
         ? true
         : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/profiling/metrics/profiling/MetricsRecorder;isRecording()Z"
      )}
   )
   private boolean lunar$shouldRunGpuTimings$v26_1(MetricsRecorder var1, Operation<Boolean> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .ICICCROHICHHRCORRCRORCCRROCCOH()
            .HCIOOIORRICRIHORHHCCCIHCROCHOC()
         ? true
         : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"pick$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/phys/EntityHitResult;getEntity()Lnet/minecraft/world/entity/Entity;"
      )}
   )
   private Entity apollo$reachCheck$v1_20_5(EntityHitResult var1, Operation<Entity> var2) {
      Entity var3 = (Entity)var2.call(new Object[]{var1});
      if (!(var3 instanceof AbstractClientPlayer)) {
         return var3;
      } else {
         double var4 = var1.distanceTo(var3);
         apollo$reachCheck(var3, var4);
         return var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private static void apollo$reachCheck(Entity var0, double var1) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(PacketEnrichmentModule.class)
         .filter(var0x -> (Boolean)var0x.getOptions().get(PacketEnrichmentModule.PLAYER_ATTACK_PACKET))
         .ifPresent(var3 -> ((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var3).ICORRHHCCHCHOICROCRCOOIHRCOORR().put(var0.getUUID(), var1));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"close"},
      at = {@At("TAIL")}
   )
   private void lunar$shutdown(CallbackInfo var1) {
      if (Minecraft.delayedCrash$v26_1 == null) {
         System.exit(0);
      }
   }
}
