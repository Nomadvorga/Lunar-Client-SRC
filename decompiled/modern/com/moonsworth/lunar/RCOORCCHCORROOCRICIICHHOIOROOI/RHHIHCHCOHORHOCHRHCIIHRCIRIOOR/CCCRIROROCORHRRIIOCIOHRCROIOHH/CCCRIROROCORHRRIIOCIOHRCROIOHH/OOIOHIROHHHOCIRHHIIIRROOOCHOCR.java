package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.IndexType;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IOHOIRHOROHCIHROHHIIOROHCOHCCO;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RORHIICOCCORRHOOCIHRHRCOCRHHOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.Reference2IntMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Stack;
import java.util.function.Consumer;
import java.util.function.Function;
import lombok.Generated;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer.Group;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIICOCHROOOORCCICIOIOHIOCCROHR,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI,
   AutoCloseable {
   private final StagedVertexBuffer CIHCRHOHRRIHCCOIORHROHIOIOOICR;
   private final boolean OCHIIORIOCIHOCOIOOIHOCOIOHIIHI;
   private final List<Draw> RRHIICICHIICIRCHCOORCIIHRHCRRR = new ArrayList<>();
   private final List<RenderType> RRRROIIRCCCIOORHOHCOCHIRCHHCRR = new ArrayList<>();
   private final Reference2IntMap<RenderType> OCIHCOIROOHRRRHHORCOHRCHORHOHC = new Reference2IntOpenHashMap();
   private StagedVertexBuffer HCCIOCROCIIRORCOOCIIOOIRCOCHCC;
   private Function<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> OOIICRHCOIHHRCCOIHHORIRHRHOICI;
   private Stack<Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH>> OHCHCOOIOCCIIIHCIHORRRRCROOIII;

   public OOIOHIROHHHOCIRHHIIIRROOOCHOCR(int var1) {
      this(var1, true);
   }

   public OOIOHIROHHHOCIRHHIIIRROOOCHOCR(int var1, boolean var2) {
      this.CIHCRHOHRRIHCCOIORHROHIOIOOICR = new StagedVertexBuffer(() -> "MultiBufferSourceWrapper", var1);
      this.OCHIIORIOCIHOCOIOOIHOCOIOHIIHI = var2;
   }

   public void bridge$pushTracker(
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH> var1
   ) {
      if (this.OHCHCOOIOCCIIIHCIHORRRRCROOIII == null) {
         this.OHCHCOOIOCCIIIHCIHORRRRCROOIII = new Stack<>();
      }

      this.OHCHCOOIOCCIIIHCIHORRRRCROOIII.push(var1);
   }

   public void bridge$popTracker() {
      if (this.OHCHCOOIOCCIIIHCIHORRRRCROOIII != null) {
         this.OHCHCOOIOCCIIIHCIHORRRRCROOIII.pop();
      }
   }

   public void bridge$setDelegate(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      Function<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> var2
   ) {
      this.HCCIOCROCIIRORCOOCIIOOIRCOCHCC = (StagedVertexBuffer)var1;
      this.OOIICRHCOIHHRCCOIHHORIRHRHOICI = var2;
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> bridge$getBuffer(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
   ) {
      if (this.OHCHCOOIOCCIIIHCIHORRRRCROOIII != null && !this.OHCHCOOIOCCIIIHCIHORRRRCROOIII.isEmpty()) {
         this.OHCHCOOIOCCIIIHCIHORRRRCROOIII.peek().accept(var1);
      }

      if (this.OOIICRHCOIHHRCCOIHHORIRHRHOICI != null) {
         return Optional.of(this.OOIICRHCOIHHRCCOIHHORIRHRHOICI.apply(var1));
      } else {
         RenderType var2 = (RenderType)var1;
         if (!this.RRRROIIRCCCIOORHOHCOCHIRCHHCRR.isEmpty()
            && this.RRRROIIRCCCIOORHOHCOCHIRCHHCRR.get(this.RRRROIIRCCCIOORHOHCOCHIRCHHCRR.size() - 1) == var2
            && var2.canConsolidateConsecutiveGeometry()) {
            return Optional.of(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)this.CIHCRHOHRRIHCCOIORHROHIOIOOICR
                  .getVertexBuilder(this.RRHIICICHIICIRCHCOORCIIHRHCRRR.get(this.RRHIICICHIICIRCHCOORCIIHRHCRRR.size() - 1))
            );
         } else {
            int var3 = this.OCIHCOIROOHRRRHHORCOHRCHORHOHC.getOrDefault(var2, -1);
            Draw var4;
            if (var3 != -1) {
               var4 = this.RRHIICICHIICIRCHCOORCIIHRHCRRR.get(var3);
            } else {
               var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
            }

            return Optional.of(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)this.CIHCRHOHRRIHCCOIORHROHIOIOOICR
                  .getVertexBuilder(var4)
            );
         }
      }
   }

   private Draw RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderType var1) {
      Draw var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var2 = this.CIHCRHOHRRIHCCOIORHROHIOIOOICR
            .appendDraw$v26_3(
               var1.format$v26_3(), var1.primitiveTopology$v26_3(), var1.sortOnUpload() ? RenderSystem.getProjectionType$v1_21_2().vertexSorting() : null
            );
      } else {
         var2 = this.CIHCRHOHRRIHCCOIORHROHIOIOOICR
            .appendDraw$v26_2(
               var1.format$v1_21_11(), var1.primitiveTopology$v26_2(), var1.sortOnUpload() ? RenderSystem.getProjectionType$v1_21_2().vertexSorting() : null
            );
      }

      this.RRHIICICHIICIRCHCOORCIIHRHCRRR.add(var2);
      this.RRRROIIRCCCIOORHOHCOCHIRCHHCRR.add(var1);
      return var2;
   }

   private void OIRRIIIROCCHHICRRRORROOHRCHIHH() {
      if (this.HCCIOCROCIIRORCOOCIIOOIRCOCHCC != null) {
         if (this.OCHIIORIOCIHOCOIOOIHOCOIOHIIHI) {
            this.close();
         }
      } else {
         if (!this.RRHIICICHIICIRCHCOORCIIHRHCRRR.isEmpty()) {
            ProfilerFiller var1 = Profiler.get();
            var1.push("uploadMultiBufferSource");
            this.CIHCRHOHRRIHCCOIORHROHIOIOOICR.upload();
            var1.popPush("drawMultiBufferSource");

            for (int var2 = 0; var2 < this.RRHIICICHIICIRCHCOORCIIHRHCRRR.size(); var2++) {
               Draw var3 = this.RRHIICICHIICIRCHCOORCIIHRHCRRR.get(var2);
               RenderType var4 = this.RRRROIIRCCCIOORHOHCOCHIRCHHCRR.get(var2);
               if (!this.OCIHCOIROOHRRRHHORCOHRCHORHOHC.containsKey(var4)) {
                  ExecuteInfo var5 = this.CIHCRHOHRRIHCCOIORHROHIOIOOICR.getExecuteInfo(var3);
                  if (var5 != null) {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                        RenderTarget var6 = (RenderTarget)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var4)
                           .bridge$getRenderTarget();
                        if (var6 == null) {
                           var6 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
                        }

                        PreparedRenderType var7 = var4.prepare$v26_2();
                        RenderPass var8 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var6);

                        try {
                           RenderSystem.bindDefaultUniforms$v26_3(var8);
                           var7.drawFromBuffer$v26_3(var5, var8);
                        } catch (Throwable var12) {
                           if (var8 != null) {
                              try {
                                 var8.close();
                              } catch (Throwable var11) {
                                 var12.addSuppressed(var11);
                              }
                           }

                           throw var12;
                        }

                        if (var8 != null) {
                           var8.close();
                        }
                     } else {
                        var4.prepare$v26_2().drawFromBuffer$v26_2(var5);
                     }
                  }
               }
            }

            if (this.OCHIIORIOCIHOCOIOOIHOCOIOHIIHI) {
               this.CORIIRHRICOOCCIOIRHIOOCHOORCCH();
            } else {
               this.CIHCRHOHRRIHCCOIORHROHIOIOOICR.endDraw();
            }

            var1.pop();
            this.RRHIICICHIICIRCHCOORCIIHRHCRRR.clear();
            this.RRRROIIRCCCIOORHOHCOCHIRCHHCRR.clear();
            this.OCIHCOIROOHRRRHHORCOHRCHORHOHC.clear();
         }

         if (this.OCHIIORIOCIHOCOIOOIHOCOIOHIIHI) {
            this.close();
         }
      }
   }

   public void bridge$endBatch() {
      this.OIRRIIIROCCHHICRRRORROOHRCHIHH();
   }

   public void bridge$endBatch(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
   ) {
      this.OIRRIIIROCCHHICRRRORROOHRCHIHH();
   }

   @Override
   public void close() {
      this.CIHCRHOHRRIHCCOIORHROHIOIOOICR.close();
   }

   public void CORIIRHRICOOCCIOIRHIOOCHOORCCH() {
      this.CIHCRHOHRRIHCCOIORHROHIOIOOICR.endFrame();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private static RenderPass CCCRIROROCORHRRIIOCIOHRCROIOHH(RenderTarget var0) {
      GpuTextureView var1 = var0.getColorTextureView$v26_3();
      GpuTextureView var2 = var0.depthFormat$v26_3 != null ? var0.getDepthTextureView$v26_3() : null;
      if (!(
         var0 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      )) {
         if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROHIOHCOORORRIRHHOCIHCOHRCHO
            != null) {
            var1 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROHIOHCOORORRIRHHOCIHCOHRCHO;
         }

         if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIORRRIIORRRIHCIIIHRIOCRRRCHHH
            != null) {
            var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIORRRIIORRRIHCIIIHRIOCRRRCHHH;
         }
      }

      return RenderSystem.getDevice$v26_3()
         .createCommandEncoder()
         .createRenderPass(() -> "MultiBufferSourceWrapper", var1, Optional.empty(), var2, OptionalDouble.empty());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private boolean ICORCIIRIOHOOOCORCHOORCICOCIIO;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(RenderTypeFeatureRenderer<?> var1) {
         super(var1);
      }

      @Override
      public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> bridge$getBuffer(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
      ) {
         RenderType var2 = (RenderType)var1;
         if (!var2.isOutline()) {
            var2 = (RenderType)var2.outline().orElse(null);
            if (var2 == null) {
               return Optional.empty();
            }
         }

         if (this.ICORCIIRIOHOOOCORCHOORCICOCIIO) {
            var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var2
            );
         }

         return super.bridge$getBuffer(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var2
         );
      }

      public boolean isOutlineBufferSource() {
         return true;
      }

      @Generated
      public void CCHHRCCRICCCOIIIIHHROIIOCORORR(boolean var1) {
         this.ICORCIIRIOHOOOCORCHOORCICOCIIO = var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private final RenderTypeFeatureRenderer<?> OHHHRHIORRROOCHOOOHRRHRIHRIICO;
      private final Map<Group, List<Runnable>> RIRCRICCOCHCCOCOOOIOIHOROOCRII;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderTypeFeatureRenderer<?> var1) {
         this.OHHHRHIORRROOCHOOOHRRHRIHRIICO = var1;
         this.RIRCRICCOCHCCOCOOOIOIHOROOCRII = new HashMap<>();
      }

      public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> bridge$getBuffer(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
      ) {
         return Optional.of(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH)this.OHHHRHIORRROOCHOOOHRRHRIHRIICO)
               .bridge$getVertexBuilder((RenderType)var1)
         );
      }

      public void bridge$endBatch() {
         if (!this.RIRCRICCOCHCCOCOOOIOIHOROOCRII.isEmpty()) {
            this.RIRCRICCOCHCCOCOOOIOIHOROOCRII.values().forEach(var0 -> var0.forEach(Runnable::run));
            this.RIRCRICCOCHCCOCOOOIOIHOROOCRII.clear();
         }
      }

      public void bridge$endBatch(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
      ) {
         if (!this.OHHHRHIORRROOCHOOOHRRHRIHRIICO.currentGroup.draws.isEmpty()) {
            ((RORHIICOCCORRHOOCIHRHRCOCRHHOR)this.OHHHRHIORRROOCHOOOHRRHRIHRIICO.currentGroup.stagedBuffer).bridge$finishLastVertexBuilder();
            LinkedList var2 = null;
            LinkedList var3 = null;
            Iterator var4 = this.OHHHRHIORRROOCHOOOHRRHRIHRIICO.currentGroup.draws.iterator();
            Iterator var5 = this.OHHHRHIORRROOCHOOOHRRHRIHRIICO.currentGroup.drawRenderTypes.iterator();

            while (var4.hasNext()) {
               Draw var6 = (Draw)var4.next();
               PreparedRenderType var7 = (PreparedRenderType)var5.next();
               if (var7 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR
                  )
                {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7;
                  if (var8.lunar$getRenderType() == var1) {
                     if (var2 == null) {
                        var2 = new LinkedList();
                     }

                     if (var3 == null) {
                        var3 = new LinkedList();
                     }

                     var4.remove();
                     var5.remove();
                     var2.add(var6);
                     var3.add(var7);
                  }
               }
            }

            if (var2 != null) {
               int var28 = 0;
               int var29 = 0;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  for (Draw var9 : var2) {
                     if (!var9.isEmpty()) {
                        var9.vertexOffset = Mth.roundToward$v1_17_0(var28, var9.format$v26_3.getVertexSize());
                        var28 = var9.vertexOffset + var9.vertexBufferSize;
                        if (var9.quadSorting != null) {
                           IndexType var10 = ((IOHOIRHOROHCIHROHHIIOROHCOHCCO)var9).bridge$indexType$v26_3();
                           var9.indexOffset = Mth.roundToward$v1_17_0(var29, var10.bytes);
                           var29 = var9.indexOffset + var9.indexCount * var10.bytes;
                        } else {
                           AutoStorageIndexBuffer var36 = RenderSystem.getSequentialBuffer$v26_3(var9.primitiveTopology$v26_3);
                           var36.getBuffer$v26_3(var9.indexCount);
                        }
                     }
                  }
               } else {
                  for (Draw var33 : var2) {
                     if (!var33.isEmpty()) {
                        var33.vertexOffset = Mth.roundToward$v1_17_0(var28, var33.format$v26_2.getVertexSize());
                        var28 = var33.vertexOffset + var33.vertexBufferSize;
                        if (var33.quadSorting != null) {
                           com.mojang.blaze3d.IndexType var37 = ((IOHOIRHOROHCIHROHHIIOROHCOHCCO)var33).bridge$indexType$v26_2();
                           var33.indexOffset = Mth.roundToward$v1_17_0(var29, var37.bytes);
                           var29 = var33.indexOffset + var33.indexCount * var37.bytes;
                        } else {
                           AutoStorageIndexBuffer var38 = RenderSystem.getSequentialBuffer$v26_2(var33.primitiveTopology$v26_2);
                           var38.getBuffer$v1_21_5(var33.indexCount);
                        }
                     }
                  }
               }

               StagedVertexBuffer var32 = this.OHHHRHIORRROOCHOOOHRRHRIHRIICO.currentGroup.stagedBuffer;
               if (var28 != 0) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                     GpuDevice var34 = RenderSystem.getDevice$v26_3();
                     GpuBuffer var39 = var32.vertexBufferPool.acquire$v26_3(var34, var28);
                     GpuBuffer var11 = var29 > 0 ? var32.indexBufferPool.acquire$v26_3(var34, var29) : null;
                     ((RORHIICOCCORRHOOCIHRHRCOCRHHOR)this.OHHHRHIORRROOCHOOOHRRHRIHRIICO.currentGroup.stagedBuffer)
                        .bridge$uploadDrawsToBuffers$v26_3(var34, var2, var39, var11, var28, var29);
                     Iterator var12 = var3.iterator();

                     for (Draw var14 : var2) {
                        PreparedRenderType var15 = (PreparedRenderType)var12.next();
                        int var16 = var14.vertexOffset / var14.format$v26_3.getVertexSize();
                        if (var11 != null && var14.quadSorting != null) {
                           IndexType var47 = ((IOHOIRHOROHCIHROHHIIOROHCOHCCO)var14).bridge$indexType$v26_3();
                           int var50 = var14.indexOffset / var47.bytes;
                           ExecuteInfo var53 = new ExecuteInfo(var39, var11, var47, var16, var50, var14.indexCount, var14.primitiveTopology$v26_3);
                           RenderTarget var56 = (RenderTarget)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var15)
                              .lunar$getRenderType()
                              .bridge$getRenderTarget();
                           if (var56 == null) {
                              var56 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
                           }

                           RenderPass var57 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CCCRIROROCORHRRIIOCIOHRCROIOHH(var56);

                           try {
                              RenderSystem.bindDefaultUniforms$v26_3(var57);
                              var15.drawFromBuffer$v26_3(var53, var57);
                           } catch (Throwable var27) {
                              if (var57 != null) {
                                 try {
                                    var57.close();
                                 } catch (Throwable var25) {
                                    var27.addSuppressed(var25);
                                 }
                              }

                              throw var27;
                           }

                           if (var57 != null) {
                              var57.close();
                           }
                        } else {
                           AutoStorageIndexBuffer var17 = RenderSystem.getSequentialBuffer$v26_3(var14.primitiveTopology$v26_3);
                           GpuBuffer var18 = var17.getBuffer$v26_3(var14.indexCount);
                           ExecuteInfo var19 = new ExecuteInfo(var39, var18, var17.type$v26_3(), var16, 0, var14.indexCount, var14.primitiveTopology$v26_3);
                           RenderTarget var20 = (RenderTarget)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var15)
                              .lunar$getRenderType()
                              .bridge$getRenderTarget();
                           if (var20 == null) {
                              var20 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
                           }

                           RenderPass var21 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CCCRIROROCORHRRIIOCIOHRCROIOHH(var20);

                           try {
                              RenderSystem.bindDefaultUniforms$v26_3(var21);
                              var15.drawFromBuffer$v26_3(var19, var21);
                           } catch (Throwable var26) {
                              if (var21 != null) {
                                 try {
                                    var21.close();
                                 } catch (Throwable var24) {
                                    var26.addSuppressed(var24);
                                 }
                              }

                              throw var26;
                           }

                           if (var21 != null) {
                              var21.close();
                           }
                        }
                     }
                  } else {
                     GpuDevice_v26_1 var35 = RenderSystem.getDevice$v26_1();
                     com.mojang.blaze3d.buffers.GpuBuffer var40 = var32.vertexBufferPool.acquire$v26_2(var35, var28);
                     com.mojang.blaze3d.buffers.GpuBuffer var41 = var29 > 0 ? var32.indexBufferPool.acquire$v26_2(var35, var29) : null;
                     ((RORHIICOCCORRHOOCIHRHRCOCRHHOR)this.OHHHRHIORRROOCHOOOHRRHRIHRIICO.currentGroup.stagedBuffer)
                        .bridge$uploadDrawsToBuffers$v26_2(var35, var2, var40, var41, var28, var29);
                     Iterator var42 = var3.iterator();

                     for (Draw var44 : var2) {
                        PreparedRenderType var45 = (PreparedRenderType)var42.next();
                        int var46 = var44.vertexOffset / var44.format$v26_2.getVertexSize();
                        if (var41 != null && var44.quadSorting != null) {
                           com.mojang.blaze3d.IndexType var49 = ((IOHOIRHOROHCIHROHHIIOROHCOHCCO)var44).bridge$indexType$v26_2();
                           int var52 = var44.indexOffset / var49.bytes;
                           ExecuteInfo var55 = new ExecuteInfo(var40, var41, var49, var46, var52, var44.indexCount);
                           var45.drawFromBuffer$v26_2(var55);
                        } else {
                           AutoStorageIndexBuffer var48 = RenderSystem.getSequentialBuffer$v26_2(var44.primitiveTopology$v26_2);
                           com.mojang.blaze3d.buffers.GpuBuffer var51 = var48.getBuffer$v1_21_5(var44.indexCount);
                           ExecuteInfo var54 = new ExecuteInfo(var40, var51, var48.type$v26_2(), var46, 0, var44.indexCount);
                           var45.drawFromBuffer$v26_2(var54);
                        }
                     }
                  }
               }
            }
         }
      }

      public void bridge$renderUnbatchableAfter(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1,
         Runnable var2
      ) {
         this.RIRCRICCOCHCCOCOOOIOIHOROOCRII
            .computeIfAbsent(
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH)this.OHHHRHIORRROOCHOOOHRRHRIHRIICO)
                  .bridge$currentGroup(),
               var0 -> new ArrayList<>()
            )
            .add(() -> super.bridge$renderUnbatchableAfter(var1, var2));
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Group var1) {
         if (!this.RIRCRICCOCHCCOCOOOIOIHOROOCRII.isEmpty()) {
            List var2 = this.RIRCRICCOCHCCOCOOOIOIHOROOCRII.remove(var1);
            if (var2 != null) {
               var2.forEach(Runnable::run);
            }
         }
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 40
      )
      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Group var1, @Nullable OitStage var2) {
         if (var2 == null) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
         } else {
            if (!this.RIRCRICCOCHCCOCOOOIOIHOROOCRII.isEmpty()) {
               List var3 = this.RIRCRICCOCHCCOCOOOIOIHOROOCRII.remove(var1);
               if (var3 != null) {
                  CIORRIHHOHCOOOHRIIRORCORIIOIRH.ROOOOIRORIROCOHRHROOCCICIORCCO(var3);
               }
            }
         }
      }
   }
}
