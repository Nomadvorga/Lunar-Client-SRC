package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.util.HIRRCRHRCICRRCHRRIHROICHCCIRRH;
import com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.SectionUpdateTracker;
import net.minecraft.client.SectionUpdateTracker.SectionDirtyState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SectionOcclusionGraph;
import net.minecraft.client.renderer.chunk.CompiledSectionMesh;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_21_9;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.core.SectionPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({LevelExtractor.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public ClientLevel level;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public SectionUpdateTracker sectionUpdateTracker;
   @Unique
   boolean lunar$waitForNextLazyCompile;
   @Unique
   private int lunar$chunksToWait;
   @Unique
   private int lunar$lastFov;

   @Inject(
      method = {"allChanged"},
      at = {@At("RETURN")}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$rebuildAllTurboSections(CallbackInfo var1) {
      if (this.level != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IRIRIHOHHHIOICICHHICOHROHRCOII().clear();
      }
   }

   @WrapMethod(
      method = {"extractEntity"}
   )
   private EntityRenderState lunar$extractWorldEntity$v26_2(Entity var1, float var2, Operation<EntityRenderState> var3) {
      boolean var4 = OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI;
      OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI = true;

      EntityRenderState var5;
      try {
         var5 = (EntityRenderState)var3.call(new Object[]{var1, var2});
      } finally {
         OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI = var4;
      }

      return var5;
   }

   @WrapOperation(
      method = {"extractVisibleEntities"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;entity$v1_21_11()Lnet/minecraft/world/entity/Entity;"
      )}
   )
   private Entity lunar$rewindRenderPlayer$getEntity$v26_2(Camera var1, Operation<Entity> var2) {
      return (Entity)(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR() ? Minecraft.getInstance().player : (Entity)var2.call(new Object[]{var1}));
   }

   @WrapOperation(
      method = {"extractVisibleEntities"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;entity$v1_21_11()Lnet/minecraft/world/entity/Entity;",
         ordinal = 3
      )}
   )
   private Entity lunar$rewindRenderPlayer$passPlayer$v26_2(Camera var1, Operation<Entity> var2) {
      return (Entity)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.HCCRCIHCIORCOHIICRCOIHICOIICOR().IOCIOHCCORHOROHOCIORIORHORRHCI())
         ? Minecraft.getInstance().player
         : (Entity)var2.call(new Object[]{var1}));
   }

   @WrapOperation(
      method = {"extractVisibleEntities"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;isDetached()Z",
         slice = "entities"
      )}
   )
   private boolean lunar$rewindRenderPlayer$isDetached$v26_2(Camera var1, Operation<Boolean> var2) {
      return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR() ? true : (Boolean)var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = {"extractVisibleEntities"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;"
      )}
   )
   private Iterable<Entity> lunar$getEntitiesForRendering$v26_2(ClientLevel var1, Operation<Iterable<Entity>> var2) {
      Iterable var3 = (Iterable)var2.call(new Object[]{var1});
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.FAST_TURBO_EXTRACT
         .isEnabled()) {
         return var3;
      } else {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (!var4.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()) {
            return var3;
         } else {
            EntityRenderDispatcher var5 = this.minecraft.entityRenderDispatcher;
            return new HIRRCRHRCICRRCHRRIHROICHCCIRRH(
               var3,
               var2x -> {
                  if (var2x instanceof ORHIICHHOORORCHROCCICIIICCRHHI) {
                     return true;
                  } else {
                     CIHOHRHCCIIHROIICOIICCHCHRHHOH var3x = (CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2x;
                     if (!var3x.lunar$supportsTurbo()) {
                        return true;
                     } else {
                        if (var2x.xRot != var2x.xRotO || var2x.yRot != var2x.yRotO) {
                           var3x.bridge$stopTurbo(null);
                        }

                        boolean var4x = var3x.bridge$isTurbo();
                        if (!var4x) {
                           return true;
                        } else if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
                              .bridge$showDebugBoundingBox()
                           && !var2x.isInvisible()
                           && !Minecraft.getInstance().showOnlyReducedInfo()) {
                           return true;
                        } else {
                           EntityRenderer_v1_21_2 var5x;
                           boolean var6;
                           label45: {
                              var5x = (EntityRenderer_v1_21_2)var5.renderers$v1_21_2.get(var2x.getType());
                              double var7 = var5.distanceToSqr((Entity)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI());
                              if (var5x instanceof LivingEntityRenderer_v1_21_9 var9 && var2x instanceof LivingEntity var10) {
                                 var6 = ((IROORICIORORHHCIRCHOCRHIOOCHHR)var9).bridge$shouldShowName(var10, var7);
                                 break label45;
                              }

                              var6 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var5x)
                                 .bridge$shouldShowName(var2x, var7);
                           }

                           if (var6) {
                              return true;
                           } else {
                              if (!((Entity)var3x).isSpectator() && var5x instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH var12 && var12.bridge$containsVboLayer()) {
                                 return true;
                              }

                              com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var13 = var4.OIORIORCRRRICCCOOHIRIHIIOOCIRH();
                              com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = var13.ROHCICOOHHIHICOCHRHCCHRIHCCRHC();
                              if (!var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13, var3x)) {
                                 SectionPos var11 = SectionPos.of(
                                    SectionPos.blockToSectionCoord(var3x.bridge$getBlockX()),
                                    SectionPos.blockToSectionCoord(var3x.bridge$getBlockY()),
                                    SectionPos.blockToSectionCoord(var3x.bridge$getBlockZ())
                                 );
                                 var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13, (COCRRIIORICRHHIIIIORHRCHRIOCHR)var11, var3x, false);
                                 return true;
                              } else {
                                 return false;
                              }
                           }
                        }
                     }
                  }
               }
            );
         }
      }
   }

   @Redirect(
      method = {"extractVisibleEntities"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )}
   )
   private boolean lunar$attachTurboState(List var1, Object var2, @Local Entity var3) {
      if (var2 instanceof ArmorStandRenderState
         && !(
            var3 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )) {
         return var1.add(var2);
      } else {
         if (var2 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 && var4.bridge$getUniqueID() == null) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2)
               .lunar$extractPlayerState((LivingEntity)var3);
         }

         if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var20
            )
          {
            CRRCORCHIOCRROCCCHRORCOORCCRCI var5;
            CIHOHRHCCIIHROIICOIICCHCHRHHOH var6;
            EntityRenderDispatcher var7;
            EntityRenderer_v1_21_2 var8;
            boolean var9;
            label89: {
               var5 = new CRRCORCHIOCRROCCCHRORCOORCCRCI();
               var20.lunar$setTurboState(var5);
               var6 = (CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3;
               var7 = this.minecraft.entityRenderDispatcher;
               var8 = var7.getRenderer$v1_21_5((EntityRenderState)var2);
               double var10 = var7.distanceToSqr((Entity)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI());
               if (var8 instanceof LivingEntityRenderer_v1_21_9 var12 && var3 instanceof LivingEntity var13) {
                  var9 = ((IROORICIORORHHCIRCHOCRHIOOCHHR)var12).bridge$shouldShowName(var13, var10);
                  break label89;
               }

               var9 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var8)
                  .bridge$shouldShowName(var3, var10);
            }

            if (var6.lunar$supportsTurbo()) {
               com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var21 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .IRIRIHOHHHIOICICHHICOHROHRCOII();
               if (var21.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()) {
                  if (var3.xRot != var3.xRotO || var3.yRot != var3.yRotO) {
                     var6.bridge$stopTurbo(null);
                  }

                  boolean var23 = var6.bridge$isTurbo();
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var14 = var21.OIORIORCRRRICCCOOHIRIHIIOOCIRH();
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var15 = var14.ROHCICOOHHIHICOCHRHCCHRIHCCRHC();
                  boolean var16 = var15.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14, var6);
                  if (var23 != var16) {
                     SectionPos var24 = SectionPos.of(
                        SectionPos.blockToSectionCoord(var6.bridge$getBlockX()),
                        SectionPos.blockToSectionCoord(var6.bridge$getBlockY()),
                        SectionPos.blockToSectionCoord(var6.bridge$getBlockZ())
                     );
                     var15.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14, (COCRRIIORICRHHIIIIORHRCHRIOCHR)var24, var6, var16);
                  } else if (var23) {
                     boolean var17 = true;
                     if (var9
                        && (
                           !(var3 instanceof ORHIICHHOORORCHROCCICIIICCRHHI var18)
                              || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                                 .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
                                 .HIRRCRHRCICRRCHRRIHROICHCCIRRH(var18)
                        )) {
                        var17 = false;
                        var5.CIOIHIIIRCRCRIHOIORIIHHCIROCOI = true;
                     }

                     if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7)
                           .bridge$showDebugBoundingBox()
                        && !var3.isInvisible()
                        && !Minecraft.getInstance().showOnlyReducedInfo()) {
                        var17 = false;
                        var5.RCHOOROHORCCICHHIORIIRRHCRRRRO = true;
                     }

                     boolean var25 = false;
                     if (!((Entity)var6).isSpectator() && var8 instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH var19 && var19.bridge$containsVboLayer()) {
                        var17 = false;
                        OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI = true;
                        var25 = true;
                     }

                     if (var17) {
                        return false;
                     }

                     if (!var25) {
                        var5.IOCHOOCIHRRIHRICOHHROOOICCOHCH = true;
                     }

                     var5.HOOIHCOCOHHOOHIOOCRORIRCROHCOR = var8;
                  }
               }
            }

            if (var9
               && (
                  !(var3 instanceof ORHIICHHOORORCHROCCICIIICCRHHI var22)
                     || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OORCIIHOORHHCIHHHHCRCIRHOHOCOO().HIRRCRHRCICRRCHRRIHROICHCCIRRH(var22)
               )) {
               var5.HOOIHCOCOHHOOHIOOCRORIRCROHCOR = var8;
               var5.CIOIHIIIRCRCRIHOIORIIHHCIROCOI = true;
            }
         }

         return var1.add(var2);
      }
   }

   @Inject(
      method = {"allChanged"},
      at = {@At("RETURN")}
   )
   private void lunar$onChunkReload(CallbackInfo var1) {
      if (this.level != null) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI::new
            );
      }
   }

   @Inject(
      method = {"applyFrustum"},
      at = {@At("RETURN")}
   )
   private void lunar$onApplyFrustum(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR::new
         );
   }

   @Inject(
      method = {"extract"},
      at = {@At("HEAD")}
   )
   private void lunar$beginLazyChunkLoading$v26_2(CallbackInfo var1, @Share("lazyAmt") LocalIntRef var2, @Share("sections") LocalIntRef var3) {
      var2.set(
         ((com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .HRIHIOICHIIRIIIIHIRICIIHCRRHIC()
               .get())
            .getAmount()
      );
      var3.set(24);
      this.lunar$waitForNextLazyCompile = false;
   }

   @WrapOperation(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/SectionUpdateTracker$SectionDirtyState;isDirty()Z"
      )}
   )
   private boolean lunar$applyLazyChunkLoading$v26_2(
      SectionDirtyState var1, Operation<Boolean> var2, @Local RenderSection var3, @Share("lazyAmt") LocalIntRef var4, @Share("sections") LocalIntRef var5
   ) {
      if (this.lunar$waitForNextLazyCompile) {
         return false;
      } else {
         boolean var6 = (Boolean)var2.call(new Object[]{var1});
         if (var6
            && (
               var3.sectionMesh$v1_21_6.get() != CompiledSectionMesh.UNCOMPILED
                  || this.sectionUpdateTracker.hasAllNeighbors(this.level, var3.getSectionNode$v1_21_2())
            )) {
            int var7 = var5.get();
            if (var7 > 0) {
               var5.set(var7 - 1);
            } else {
               int var8 = var4.get();
               if (var8 > 1) {
                  if (this.lunar$chunksToWait > 0) {
                     this.lunar$chunksToWait--;
                     this.lunar$waitForNextLazyCompile = true;
                     return false;
                  }

                  this.lunar$chunksToWait = var8;
               }
            }
         }

         return var6;
      }
   }

   @WrapOperation(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SectionOcclusionGraph;consumeFrustumUpdate()Z"
      )}
   )
   private boolean lunar$frustumImprovements(SectionOcclusionGraph var1, Operation<Boolean> var2, @Local(argsOnly = true,name = {"camera"}) Camera var3) {
      boolean var4 = false;
      int var5 = 0;
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.FRUSTUM_IMPROVEMENTS
         .isEnabled()) {
         var5 = (int)Math.floor((double)var3.fov$v26_1 / 2.0);
      }

      if (this.lunar$lastFov != var5) {
         var4 = true;
      }

      return (Boolean)var2.call(new Object[]{var1}) || var4;
   }

   @Inject(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/extract/LevelExtractor;applyFrustum(Lnet/minecraft/client/renderer/culling/Frustum;)V"
      )}
   )
   private void lunar$frustumImprovementsRecord(DeltaTracker var1, Camera var2, float var3, CallbackInfo var4) {
      int var5 = 0;
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.FRUSTUM_IMPROVEMENTS
         .isEnabled()) {
         var5 = (int)Math.floor((double)var2.fov$v26_1 / 2.0);
      }

      this.lunar$lastFov = var5;
   }
}
