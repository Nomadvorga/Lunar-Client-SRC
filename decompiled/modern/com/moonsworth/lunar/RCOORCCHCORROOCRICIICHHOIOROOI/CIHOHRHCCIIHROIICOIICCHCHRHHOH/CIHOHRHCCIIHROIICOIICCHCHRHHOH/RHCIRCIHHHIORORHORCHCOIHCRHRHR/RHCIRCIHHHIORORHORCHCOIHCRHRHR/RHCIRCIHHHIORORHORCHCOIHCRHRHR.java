package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.math.Quaternion;
import com.mojang.math.Transformation;
import com.mojang.math.Vector3f;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Transformation.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public boolean decomposed;
   @Shadow
   public Vector3f translation$v1_16_1;
   @Shadow
   public Quaternion rightRotation$v1_16_1;
   @Shadow
   public Vector3f scale$v1_16_1;

   @Shadow
   public abstract Matrix4f getMatrix$v1_19_3();

   @Shadow
   public abstract com.mojang.math.Matrix4f getMatrix$v1_16_1();

   @Shadow
   public abstract Matrix4fc getMatrix$v1_21_5();

   @Shadow
   public abstract Vector3f getTranslation$v1_17_0();

   @Shadow
   public abstract org.joml.Vector3f getTranslation$v1_19_3();

   @Shadow
   public abstract Vector3fc getTranslation$v1_21_11();

   @Shadow
   public abstract Vector3fc translation$v26_1();

   @Shadow
   public abstract Quaternion getLeftRotation$v1_16_1();

   @Shadow
   public abstract Quaternionf getLeftRotation$v1_19_3();

   @Shadow
   public abstract Quaternionfc getLeftRotation$v1_21_11();

   @Shadow
   public abstract Quaternionfc leftRotation$v26_1();

   @Shadow
   public abstract Quaternion getRightRotation$v1_17_0();

   @Shadow
   public abstract Quaternionf getRightRotation$v1_19_3();

   @Shadow
   public abstract Quaternionfc getRightRotation$v1_21_11();

   @Shadow
   public abstract Quaternionfc rightRotation$v26_1();

   @Shadow
   public abstract Vector3f getScale$v1_17_0();

   @Shadow
   public abstract org.joml.Vector3f getScale$v1_19_3();

   @Shadow
   public abstract Vector3fc getScale$v1_21_11();

   @Shadow
   public abstract Vector3fc scale$v26_1();

   public Matrix4fc bridge$getMatrix() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         return (Matrix4fc)this.getMatrix$v1_16_1();
      } else {
         return (Matrix4fc)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28 ? this.getMatrix$v1_19_3() : this.getMatrix$v1_21_5());
      }
   }

   public boolean bridge$isDecomposed() {
      return this.decomposed;
   }

   public Vector3fc bridge$getTranslation() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         return (Vector3fc)this.translation$v1_16_1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         return (Vector3fc)this.getTranslation$v1_17_0();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         return this.getTranslation$v1_19_3();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35 ? this.getTranslation$v1_21_11() : this.translation$v26_1();
      }
   }

   public Quaternionfc bridge$getLeftRotation() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         return (Quaternionfc)this.getLeftRotation$v1_16_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         return this.getLeftRotation$v1_19_3();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35 ? this.getLeftRotation$v1_21_11() : this.leftRotation$v26_1();
      }
   }

   public Quaternionfc bridge$getRightRotation() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         return (Quaternionfc)this.rightRotation$v1_16_1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         return (Quaternionfc)this.getRightRotation$v1_17_0();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         return this.getRightRotation$v1_19_3();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35 ? this.getRightRotation$v1_21_11() : this.rightRotation$v26_1();
      }
   }

   public Vector3fc bridge$getScale() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         return (Vector3fc)this.scale$v1_16_1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         return (Vector3fc)this.getScale$v1_17_0();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         return this.getScale$v1_19_3();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35 ? this.getScale$v1_21_11() : this.scale$v26_1();
      }
   }
}
