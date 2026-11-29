package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.debug.BeeDebugRenderer;
import net.minecraft.client.renderer.debug.BrainDebugRenderer;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.client.renderer.debug.GameEventListenerRenderer;
import net.minecraft.client.renderer.debug.GoalSelectorDebugRenderer;
import net.minecraft.client.renderer.debug.PathfindingRenderer;
import net.minecraft.client.renderer.debug.RaidDebugRenderer;
import net.minecraft.client.renderer.debug.StructureRenderer;
import net.minecraft.client.renderer.debug.VillageSectionsDebugRenderer;
import net.minecraft.client.renderer.debug.DebugRenderer.SimpleDebugRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({DebugRenderer.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Final
   @Shadow
   public PathfindingRenderer pathfindingRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer waterDebugRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer collisionBoxRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer neighborsUpdateRenderer$v1_16_1;
   @Final
   @Shadow
   public StructureRenderer structureRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer lightDebugRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer worldGenAttemptRenderer$v1_16_1;
   @Final
   @Shadow
   public BrainDebugRenderer brainDebugRenderer$v1_16_1;
   @Final
   @Shadow
   public VillageSectionsDebugRenderer villageSectionsDebugRenderer$v1_16_1;
   @Final
   @Shadow
   public BeeDebugRenderer beeDebugRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer chunkRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer solidFaceRenderer$v1_16_1;
   @Final
   @Shadow
   public SimpleDebugRenderer heightMapRenderer$v1_16_1;
   @Final
   @Shadow
   public RaidDebugRenderer raidDebugRenderer$v1_16_1;
   @Final
   @Shadow
   public GoalSelectorDebugRenderer goalSelectorRenderer$v1_16_1;
   @Final
   @Shadow
   public GameEventListenerRenderer gameEventListenerRenderer$v1_17_0;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"switchRenderChunkborder$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$toggleChunkBorders(CallbackInfoReturnable<Boolean> var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RCCHOIICHCCCOHRIIOHHOOHHHCCROO();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH var3 = (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH)var2.IICORCHRCRCHRIRHCRRORIIRORCHCC(
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IOOOCOIHCICCHCICCOOCRRIIRHHRII
      );
      if (var3 != null) {
         var3.setEnabled(!var3.isEnabled());
         var1.setReturnValue(var3.isEnabled());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$enableDebugRenderers(PoseStack var1, BufferSource var2, double var3, double var5, double var7, CallbackInfo var9) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.IHCOHCICCORIIRCIRIORIICICHOIRC var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
      if (var10 != null && var10.isEnabled()) {
         boolean var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentServerData() == null;
         if (var11) {
            if ((Boolean)var10.HIIIHCRHIHHCRIRIRHICIOICHRIHRH().get()) {
               this.brainDebugRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.ROORRHHROIIRORICIORHOIIIOHOCHC().get()) {
               this.goalSelectorRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.IRCCCIRHRCOCOHIOIIRHIOCRCHHHCR().get()) {
               this.pathfindingRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.HROCHIRHCCCHHHHORORHHOIROCOCRH().get()) {
               this.neighborsUpdateRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.IRIRCCOCRHCHRIRIHCROCRCRCOIOOR().get()) {
               this.structureRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.RCIHIHOIHRCCOHRIIIRICIHRICHCHI().get()) {
               this.worldGenAttemptRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.HIHCCIOCOOCCOHIRORHHORHRRRCCIH().get()) {
               this.villageSectionsDebugRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.CROICHCICCOHCIHHIHROHCRICOOIRO().get()) {
               this.beeDebugRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if ((Boolean)var10.RRCCHOCRCOCHOCHHROIOHHIIRICRRO().get()) {
               this.raidDebugRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && (Boolean)var10.OCIHRIRCHROHHHORHRRCCOIRCHOCHC().get()) {
               this.gameEventListenerRenderer$v1_17_0.render$v1_16_1(var1, var2, var3, var5, var7);
            }
         }

         if ((Boolean)var10.CCOICCCOHIIHCCCIOHOCCRICIICHIH().get()) {
            this.heightMapRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
         }

         if ((Boolean)var10.HHHOOCICOHIRHRICIROOHHCORHOIOC().get()) {
            this.collisionBoxRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
         }

         if ((Boolean)var10.ICOHORCOOICRIOCOOOOHOCHIHHHHRO().get()) {
            this.lightDebugRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
         }

         if ((Boolean)var10.HRCIHRCOCOIRRICOCROHHCCOIIIHOI().get()) {
            this.chunkRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
         }

         if ((Boolean)var10.HIRCHOORICHCROHRCIHCOCCCIHROHH().get()) {
            RenderSystem.enableDepthTest$v1_16_1();
            this.solidFaceRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
         }

         if ((Boolean)var10.CRCCCIHCRIIHIIICIHCHHCIOHCHRIO().get()) {
            this.waterDebugRenderer$v1_16_1.render$v1_16_1(var1, var2, var3, var5, var7);
         }
      }
   }
}
