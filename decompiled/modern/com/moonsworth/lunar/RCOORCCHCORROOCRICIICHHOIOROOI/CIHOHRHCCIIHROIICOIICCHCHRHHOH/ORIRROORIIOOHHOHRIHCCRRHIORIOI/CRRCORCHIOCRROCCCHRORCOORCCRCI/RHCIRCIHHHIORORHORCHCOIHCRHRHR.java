package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({AABB.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public double minX;
   @Final
   @Shadow
   public double minY;
   @Final
   @Shadow
   public double minZ;
   @Final
   @Shadow
   public double maxX;
   @Final
   @Shadow
   public double maxY;
   @Final
   @Shadow
   public double maxZ;

   @Shadow
   public abstract AABB expandTowards(double var1, double var3, double var5);

   @Shadow
   public abstract AABB move(Vec3 var1);

   @Shadow
   public abstract boolean intersects(AABB var1);

   @Shadow
   public abstract boolean hasNaN();

   @Shadow
   public abstract double getSize();

   @Shadow
   public abstract AABB minmax(AABB var1);

   public double bridge$getMinX() {
      return this.minX;
   }

   public double bridge$getMinY() {
      return this.minY;
   }

   public double bridge$getMinZ() {
      return this.minZ;
   }

   public double bridge$getMaxX() {
      return this.maxX;
   }

   public double bridge$getMaxY() {
      return this.maxY;
   }

   public double bridge$getMaxZ() {
      return this.maxZ;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$expand(
      double var1, double var3, double var5
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.expandTowards(
         var1, var3, var5
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$offset(
      double var1, double var3, double var5
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.move(
         new Vec3(var1, var3, var5)
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$union(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.minmax((AABB)var1);
   }

   public boolean bridge$intersectsWith(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      return this.intersects((AABB)var1);
   }

   public double bridge$calculateXOffset(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, double var2
   ) {
      if (var1.bridge$getMaxY() > this.bridge$getMinY()
         && var1.bridge$getMinY() < this.bridge$getMaxY()
         && var1.bridge$getMaxZ() > this.bridge$getMinZ()
         && var1.bridge$getMinZ() < this.bridge$getMaxZ()) {
         if (var2 > 0.0 && var1.bridge$getMaxX() <= this.bridge$getMinX()) {
            double var6 = this.bridge$getMinX() - var1.bridge$getMaxX();
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.bridge$getMinX() >= this.bridge$getMaxX()) {
            double var4 = this.bridge$getMaxX() - var1.bridge$getMinX();
            if (var4 > var2) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public double bridge$calculateYOffset(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, double var2
   ) {
      if (var1.bridge$getMaxX() > this.bridge$getMinX()
         && var1.bridge$getMinX() < this.bridge$getMaxX()
         && var1.bridge$getMaxZ() > this.bridge$getMinZ()
         && var1.bridge$getMinZ() < this.bridge$getMaxZ()) {
         if (var2 > 0.0 && var1.bridge$getMaxY() <= this.bridge$getMinY()) {
            double var6 = this.bridge$getMinY() - var1.bridge$getMaxY();
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.bridge$getMinY() >= this.bridge$getMaxY()) {
            double var4 = this.bridge$getMaxY() - var1.bridge$getMinY();
            if (var4 > var2) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public double bridge$calculateZOffset(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, double var2
   ) {
      if (var1.bridge$getMaxX() > this.bridge$getMinX()
         && var1.bridge$getMinX() < this.bridge$getMaxX()
         && var1.bridge$getMaxY() > this.bridge$getMinY()
         && var1.bridge$getMinY() < this.bridge$getMaxY()) {
         if (var2 > 0.0 && var1.bridge$getMaxZ() <= this.bridge$getMinZ()) {
            double var6 = this.bridge$getMinZ() - var1.bridge$getMaxZ();
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.bridge$getMinZ() >= this.bridge$getMaxZ()) {
            double var4 = this.bridge$getMaxZ() - var1.bridge$getMinZ();
            if (var4 > var2) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public boolean bridge$hasNaN() {
      return this.hasNaN();
   }

   public double bridge$getSize() {
      return this.getSize();
   }
}
