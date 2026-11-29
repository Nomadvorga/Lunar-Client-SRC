package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.common.base.Preconditions;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.AABB;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends WorldBorder
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private final String IICHORRRICHOCCIOCCHIICICCORIRH;
   private int color;
   private boolean cancelExit;
   private boolean cancelEntry;
   private boolean RRRRIOCHHOHCCCHRCOCOHIOICRIIHC;
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORCOHHROIOOHOCOCRIRICRHRCRIHRI;
   private final List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR> HHCIHIHROORHROCICRIORROORIRHRI = new ArrayList<>(
      4
   );

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, int var2) {
      this.IICHORRRICHOCCIOCCHIICICCORIRH = var1;
      this.color = var2;
      this.addListener(new OROIHROHIRIOOOCCICOOOICHRCOCHI());
   }

   public boolean isStatic() {
      return this.ORCOHHROIOOHOCOCRIRICRHRCRIHRI != null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   public void lerpSizeBetween$v1_16_1(double var1, double var3, long var5) {
      Preconditions.checkArgument(!this.isStatic(), "Cannot transition static border");
      super.lerpSizeBetween$v1_16_1(var1, var3, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public void lerpSizeBetween$v1_21_11(double var1, double var3, long var5, long var7) {
      Preconditions.checkArgument(!this.isStatic(), "Cannot transition static border");
      super.lerpSizeBetween$v1_21_11(var1, var3, var5, var7);
   }

   public double getMinX() {
      return this.isStatic() ? this.ORCOHHROIOOHOCOCRIRICRHRCRIHRI.bridge$getMinX() : super.getMinX();
   }

   public double getMinZ() {
      return this.isStatic() ? this.ORCOHHROIOOHOCOCRIRICRHRCRIHRI.bridge$getMinZ() : super.getMinZ();
   }

   public double getMaxX() {
      return this.isStatic() ? this.ORCOHHROIOOHOCOCRIRICRHRCRIHRI.bridge$getMaxX() : super.getMaxX();
   }

   public double getMaxZ() {
      return this.isStatic() ? this.ORCOHHROIOOHOCOCRIRICRHRCRIHRI.bridge$getMaxZ() : super.getMaxZ();
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR> OHIRCOOCIOCHIOHCOOIOIRIHRCICCC() {
      if (!this.HHCIHIHROORHROCICRIORROORIRHRI.isEmpty() && this.isStatic()) {
         return this.HHCIHIHROORHROCICRIORROORIRHRI;
      } else {
         double var1 = this.getMinX();
         double var3 = this.getMinZ();
         double var5 = this.getMaxX();
         double var7 = this.getMaxZ();
         this.HHCIHIHROORHROCICRIORROORIRHRI.clear();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            double var9 = 0.1;
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)new AABB(
                        var1, -2.1474836E9F, var3, var5, 2.147483647E9, var3
                     )
                     .expandTowards(var9, var9, var9)
               );
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)new AABB(
                        var1, -2.1474836E9F, var3, var1, 2.147483647E9, var7
                     )
                     .expandTowards(var9, var9, var9)
               );
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)new AABB(
                        var5, -2.1474836E9F, var3, var5, 2.147483647E9, var7
                     )
                     .expandTowards(var9, var9, var9)
               );
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)new AABB(
                        var1, -2.1474836E9F, var7, var5, 2.147483647E9, var7
                     )
                     .expandTowards(var9, var9, var9)
               );
         } else {
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
                     new AABB(var1, -2.1474836E9F, var3, var5, 2.147483647E9, var3)
                  )
               );
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
                     new AABB(var1, -2.1474836E9F, var3, var1, 2.147483647E9, var7)
                  )
               );
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
                     new AABB(var5, -2.1474836E9F, var3, var5, 2.147483647E9, var7)
                  )
               );
            this.HHCIHIHROORHROCICRIORROORIRHRI
               .add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
                     new AABB(var1, -2.1474836E9F, var7, var5, 2.147483647E9, var7)
                  )
               );
         }

         return this.HHCIHIHROORHROCICRIORROORIRHRI;
      }
   }

   public boolean shouldRender() {
      return com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .IRCOHIIOICOHHIRICHIOIICCCIHIRO(this.IICHORRRICHOCCIOCCHIICICCORIRH);
   }

   public boolean contains(double var1, double var3) {
      BlockPos var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? BlockPos.containing$v1_19_4(var1, 100.0, var3) : new BlockPos(var1, 100.0, var3);
      return this.isWithinBounds(var5);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var1, double var3, double var5, double var7, int var9) {
      double var10 = (var5 - var1) / 2.0;
      double var12 = (var7 - var3) / 2.0;
      double var14 = var10 + var12;
      if (var9 != 0 && this.RRRRIOCHHOHCCCHRCOCOHIOICRIIHC) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getSize(), var14, (long)var9 * 50L, Util.getMillis());
      } else {
         this.setSize(var14);
      }
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(double var1) {
      this.setSize(var1);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var1, double var3, long var5, long var7) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.lerpSizeBetween$v1_21_11(var1, var3, var5, var7);
      } else {
         this.lerpSizeBetween$v1_16_1(var1, var3, var5);
      }
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(double var1, double var3) {
      this.setCenter(var1, var3);
   }

   public double RCOHRIIOOHIHCRRRIROCIORCIHCCHR() {
      return this.getCenterX();
   }

   public double RRORRHRRIIHOHHCIHOCCCHCIIIRHIR() {
      return this.getCenterZ();
   }

   public double CCCRIROROCORHRRIIOCIOHRCROIOHH(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      return this.getDistanceToBorder((Entity)var1);
   }

   public double CIHOHRHCCIIHROIICOIICCHCHRHHOH(double var1, double var3) {
      return this.getDistanceToBorder(var1, var3);
   }

   public double RRHCIOCHHCHCHOROHOHIOOOIIRIIOC() {
      return this.getMinX();
   }

   public double OCORIHOROHHIRCIHIOIOOOCRICOOOH() {
      return this.getMinZ();
   }

   public double HCOHRCCOOIHOCRCCRCROOCHIORROOR() {
      return this.getMaxX();
   }

   public double RHHRHCCIICIHIRIIOCHRCROCOHIHIH() {
      return this.getMaxZ();
   }

   @Generated
   public String getWorld() {
      return this.IICHORRRICHOCCIOCCHIICICCORIRH;
   }

   @Generated
   public int getColor() {
      return this.color;
   }

   @Generated
   public boolean isCancelExit() {
      return this.cancelExit;
   }

   @Generated
   public boolean isCancelEntry() {
      return this.cancelEntry;
   }

   @Generated
   public boolean HOOHCIOCOIIHHCOHCHCCORCRIHICIH() {
      return this.RRRRIOCHHOHCCCHRCOCOHIOICRIIHC;
   }

   @Generated
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR HOCRHRICIOIIRCHOHICRHICOHRICIC() {
      return this.ORCOHHROIOOHOCOCRIRICRHRCRIHRI;
   }

   @Generated
   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR> IRCRICIOCROROCIOCRCOCHHIIROOHI() {
      return this.HHCIHIHROORHROCICRIORROORIRHRI;
   }

   @Generated
   public void IHCOHCICCORIIRCIRIORIICICHOIRC(int var1) {
      this.color = var1;
   }

   @Generated
   public void CIICOCHROOOORCCICIOIOHIOCCROHR(boolean var1) {
      this.cancelExit = var1;
   }

   @Generated
   public void ORIRROORIIOOHHOHRIHCCRRHIORIOI(boolean var1) {
      this.cancelEntry = var1;
   }

   @Generated
   public void CRHHIICHIHHRROHRRHCORCOHRCHCIO(boolean var1) {
      this.RRRRIOCHHOHCCCHRCOCOHIOICRIIHC = var1;
   }

   @Generated
   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      this.ORCOHHROIOOHOCOCRIRICRHRCRIHRI = var1;
   }
}
