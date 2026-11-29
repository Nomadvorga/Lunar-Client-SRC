package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Vec3.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH implements COIIHHICRRRHRRCHHOIIORHHICIOOO {
   @Final
   @Shadow
   public double x;
   @Final
   @Shadow
   public double y;
   @Final
   @Shadow
   public double z;

   @Shadow
   public abstract double length();

   @Shadow
   public abstract double dot(Vec3 var1);

   @Shadow
   public abstract Vec3 normalize();

   @Shadow
   public abstract Vec3 cross(Vec3 var1);

   @Shadow
   public abstract Vec3 multiply(Vec3 var1);

   @Shadow
   public abstract Vec3 add(Vec3 var1);

   @Shadow
   public abstract Vec3 subtract(Vec3 var1);

   public double bridge$xCoord() {
      return this.x;
   }

   public double bridge$yCoord() {
      return this.y;
   }

   public double bridge$zCoord() {
      return this.z;
   }

   public double bridge$lengthVector() {
      return this.length();
   }

   public double bridge$dotProduct(COIIHHICRRRHRRCHHOIIORHHICIOOO var1) {
      return this.dot((Vec3)var1);
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$normalize() {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.normalize();
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$crossProduct(COIIHHICRRRHRRCHHOIIORHHICIOOO var1) {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.cross((Vec3)var1);
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$subtract(COIIHHICRRRHRRCHHOIIORHHICIOOO var1) {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.subtract((Vec3)var1);
   }
}
