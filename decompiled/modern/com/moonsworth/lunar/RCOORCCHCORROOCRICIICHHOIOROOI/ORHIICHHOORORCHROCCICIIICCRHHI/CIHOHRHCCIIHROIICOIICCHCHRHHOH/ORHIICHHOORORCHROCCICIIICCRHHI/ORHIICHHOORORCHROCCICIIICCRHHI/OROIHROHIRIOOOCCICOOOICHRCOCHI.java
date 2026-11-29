package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.DynamicGpuData;
import net.minecraft.client.renderer.DynamicGpuDataStorageNonMapped;
import net.minecraft.client.renderer.DynamicGpuData.ChunkSectionInfo;
import net.minecraft.client.renderer.DynamicGpuData.IndexedDraw;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender.DrawIndirect;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.util.Util;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
public final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   public static final OROIHROHIRIOOOCCICOOOICHRCOCHI OCCHCRHHHIHCRHOIOHORHRCCRCOORO = new OROIHROHIRIOOOCCICOOOICHRCOCHI();
   private static final int HHIRHIICHCOCHRIRROHHHOOCOCHCIC = 1024;
   private volatile boolean HIIROCCICIHICRIRRIIOOHOOOHRORR = true;
   private boolean CHICIICIOIORIOIRCIRHICICOHHROH;
   private boolean RCRICOCIOICROCHOHHICRCICORRRHH;
   private boolean IOOHCCICCHOOHIRRRROOCHCIIRIICR;
   private long ICRICIHRCIRROOCHOCHCRCRHHOIIOC;
   @Nullable
   private DrawIndirect OHROIHIOHICCICHICOHRIRCOHICRHI;
   @Nullable
   private DynamicGpuDataStorageNonMapped<IndexedDraw> ORIOOORRRRIIIORIROHOHOCCCRHOOI;
   @Nullable
   private DynamicGpuDataStorageNonMapped<ChunkSectionInfo> CCIHIICOCOHHROROOOOCCCCHHCICOR;
   private final List<RenderSection> HIOIOHCCOHICCCORIIRRHHHCORCIRO = new ArrayList<>();
   @Nullable
   private List<ChunkSectionInfo> OCHORCIRCCHRRIHIRRCOOCHHCICOCC;

   private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean var1, long var2) {
      return this.OHROIHIOHICCICHICOHRIRCOHICRHI != null
         && !this.HIIROCCICIHICRIRRIIOOHOOOHRORR
         && var1 == this.IOOHCCICCHOOHIRRRROOCHCIIRIICR
         && var2 == this.ICRICIHRCIRROOCHOCHCRCRHHOIIOC;
   }

   public ChunkSectionsToRender RHCIRCIHHHIORORHORCHCOIHCRHRHR(Matrix4fc var1, int var2, int var3) {
      DrawIndirect var4 = this.OHROIHIOHICCICHICOHRIRCOHICRHI;
      if (var4 == null) {
         throw new IllegalStateException("No chunk renders captured");
      } else {
         if (this.OCHORCIRCCHRRIHIRRCOOCHHCICOCC != null) {
            this.OOCCHCHCHICHHCOORHRCOIRIOIORHR(this.OCHORCIRCCHRRIHIRRCOOCHHCICOCC);
         }

         GpuBufferSlice var5 = RenderSystem.getDynamicUniforms$v26_3().writeTerrainTransform(var1, var2, var3);
         if (var4.maxIndicesRequired != 0) {
            RenderSystem.getSequentialBuffer$v26_3(PrimitiveTopology.QUADS).requestIndexCount$v26_3(var4.maxIndicesRequired);
         }

         return new DrawIndirect(var5, var4.drawGroupsPerLayer, var4.maxIndicesRequired, var4.chunkSectionInfos);
      }
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(boolean var1, long var2) {
      this.HIIROCCICIHICRIRRIIOOHOOOHRORR = false;
      this.OHROIHIOHICCICHICOHRIRCOHICRHI = null;
      this.CHICIICIOIORIOIRCIRHICICOHHROH = true;
      this.RCRICOCIOICROCHOHHICRCICORRRHH = true;
      this.IOOHCCICCHOOHIRRRROOCHCIIRIICR = var1;
      this.ICRICIHRCIRROOCHOCHCRCRHHOIIOC = var2;
      this.HIOIOHCCOHICCCORIIRRHHHCORCIRO.clear();
      this.OCHORCIRCCHRRIHIRRCOOCHHCICOCC = null;
   }

   public boolean RORHCOCRRCOROHCCORHHOCCORIHCIC() {
      return this.CHICIICIOIORIOIRCIRHICICOHHROH;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderSection var1) {
      this.HIOIOHCCOHICCCORIIRRHHHCORCIRO.add(var1);
   }

   public GpuBufferSlice[] RIORCICRCICRRIORHICHHHROHOCOCO(List<List<IndexedDraw>> var1) {
      if (this.ORIOOORRRRIIIORIROHOHOCCCRHOOI == null) {
         this.ORIOOORRRRIIIORIROHOHOCCCRHOOI = new DynamicGpuDataStorageNonMapped("Lunar Cached Chunk Commands", 20, 512, 1024);
      }

      this.ORIOOORRRRIIIORIROHOHOCCCRHOOI.endFrame();
      return this.ORIOOORRRRIIIORIROHOHOCCCRHOOI.writeDataBatchedMultiple(var1);
   }

   public GpuBufferSlice CCHRIRHIHICCROIHCIROCHHHIIOOOO(List<ChunkSectionInfo> var1) {
      if (var1.isEmpty() || var1.size() != this.HIOIOHCCOHICCCORIIRRHHHCORCIRO.size()) {
         this.RCRICOCIOICROCHOHHICRCICORRRHH = false;
      } else if (OOHIHCORCHOOIHOOHOOHICIHORIRRC(var1)) {
         this.OCHORCIRCCHRRIHIRRCOOCHHCICOCC = var1;
      }

      return this.ICCIOCIRCHHIIHHHOHIOROOHHROOHO(var1);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable ChunkSectionsToRender var1) {
      this.CHICIICIOIORIOIRCIRHICICOHHROH = false;
      if (this.RCRICOCIOICROCHOHHICRCICORRRHH && var1 instanceof DrawIndirect var2) {
         this.OHROIHIOHICCICHICOHRIRCOHICRHI = var2;
      }
   }

   public void close() {
      this.HIIROCCICIHICRIRRIIOOHOOOHRORR = true;
      this.CHICIICIOIORIOIRCIRHICICOHHROH = false;
      this.OHROIHIOHICCICHICOHRIRCOHICRHI = null;
      this.HIOIOHCCOHICCCORIIRRHHHCORCIRO.clear();
      this.OCHORCIRCCHRRIHIRRCOOCHHCICOCC = null;
      if (this.ORIOOORRRRIIIORIROHOHOCCCRHOOI != null) {
         this.ORIOOORRRRIIIORIROHOHOCCCRHOOI.close();
         this.ORIOOORRRRIIIORIROHOHOCCCRHOOI = null;
      }

      if (this.CCIHIICOCOHHROROOOOCCCCHHCICOR != null) {
         this.CCIHIICOCOHHROROOOOCCCCHHCICOR.close();
         this.CCIHIICOCOHHROROOOOCCCCHHCICOR = null;
      }
   }

   public static void HCRIIOCRHRIHOHORIICCHICCCIRROR() {
      OCCHCRHHHIHCRHOIOHORHRCCRCOORO.HIIROCCICIHICRIRRIIOOHOOOHRORR = true;
   }

   private void OOCCHCHCHICHHCOORHRCOIRIOIORHR(List<ChunkSectionInfo> var1) {
      long var2 = Util.getMillis();
      boolean var4 = false;

      for (int var5 = 0; var5 < var1.size(); var5++) {
         ChunkSectionInfo var6 = (ChunkSectionInfo)var1.get(var5);
         if (var6.visibility() < 1.0F) {
            float var7 = this.HIOIOHCCOHICCCORIIRRHHHCORCIRO.get(var5).getVisibility$v26_3(var2, this.ICRICIHRCIRROOCHOCHCRCRHHOIIOC);
            var1.set(var5, new ChunkSectionInfo(var6.x(), var6.y(), var6.z(), var7));
            var4 |= var7 < 1.0F;
         }
      }

      if (!var4) {
         this.OCHORCIRCCHRRIHIRRCOOCHHCICOCC = null;
      }

      this.ICCIOCIRCHHIIHHHOHIOROOHHROOHO(var1);
   }

   private GpuBufferSlice ICCIOCIRCHHIIHHHOHIOROOHHROOHO(List<ChunkSectionInfo> var1) {
      if (this.CCIHIICOCOHHROROOOOCCCCHHCICOR == null) {
         this.CCIHIICOCOHHROROOOOCCCCHHCICOR = new DynamicGpuDataStorageNonMapped(
            "Lunar Cached Chunk Sections", DynamicGpuData.CHUNK_SECTION_UBO_SIZE, 32, 1024
         );
      }

      this.CCIHIICOCOHHROROOOOCCCCHHCICOR.endFrame();
      return this.CCIHIICOCOHHROROOOOCCCCHHCICOR.writeDataBatched(var1);
   }

   private static boolean OOHIHCORCHOOIHOOHOOHICIHORIRRC(List<ChunkSectionInfo> var0) {
      for (ChunkSectionInfo var2 : var0) {
         if (var2.visibility() < 1.0F) {
            return true;
         }
      }

      return false;
   }
}
