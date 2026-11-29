package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.platform.MemoryTracker;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.math.Vector3f;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import net.minecraft.util.Mth;
import org.lwjgl.system.MemoryUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sun.misc.Unsafe;

@Mixin({BufferBuilder.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public ByteBuffer buffer$v1_16_1;
   @Final
   @Shadow
   public ByteBufferBuilder buffer$v1_21_0;
   @Shadow
   public int vertices;
   @Final
   @Shadow
   public VertexFormat format$v1_16_1;
   @Final
   @Shadow
   public Mode mode$v1_17_0;
   @Shadow
   public Vector3f[] sortingPoints$v1_17_0;
   @Shadow
   public org.joml.Vector3f[] sortingPoints$v1_19_3;
   @Shadow
   public boolean closed$v1_20_3;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Unique
   private static final Unsafe lunar$UNSAFE = lunar$createUnsafe();

   @Shadow
   public abstract void discard$v1_16_1();

   @Shadow
   public abstract MeshData buildOrThrow$v1_21_0();

   @Shadow
   public abstract void release$v1_20_3();

   @Shadow
   public abstract void reset$v1_19_pre();

   public long bridge$getCapacity() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return this.buffer$v1_21_0.capacity$v1_21_6;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 ? (long)this.buffer$v1_21_0.capacity$v1_21_0 : (long)this.buffer$v1_16_1.capacity();
      }
   }

   public long bridge$getBufferAllocatedSize() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return this.buffer$v1_21_0.writeOffset$v1_21_6 - this.buffer$v1_21_0.nextResultOffset$v1_21_6;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         return (long)(this.buffer$v1_21_0.writeOffset$v1_21_0 - this.buffer$v1_21_0.nextResultOffset$v1_21_0);
      } else {
         int var1 = 0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? this.sortingPoints$v1_19_3 : this.sortingPoints$v1_17_0) != null) {
            int var2 = this.mode$v1_17_0.indexCount(this.vertices);
            IndexType var3 = IndexType.least(var2);
            var1 = Mth.roundToward$v1_17_0(var2 * var3.bytes, 4);
         }

         return (long)this.vertices * (long)this.format$v1_16_1.getVertexSize() + (long)var1;
      }
   }

   public void bridge$resize(long var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.buffer$v1_21_0.pointer = ByteBufferBuilder.ALLOCATOR.realloc(this.buffer$v1_21_0.pointer, var1);
         if (this.buffer$v1_21_0.pointer == 0L) {
            long var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 ? this.buffer$v1_21_0.capacity$v1_21_6 : (long)this.buffer$v1_21_0.capacity$v1_21_0;
            throw new OutOfMemoryError("Failed to resize buffer from " + var3 + " bytes to " + var1 + " bytes");
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.buffer$v1_21_0.capacity$v1_21_6 = var1;
         } else {
            this.buffer$v1_21_0.capacity$v1_21_0 = (int)var1;
         }
      } else {
         ByteBuffer var5;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 9) {
            var5 = MemoryTracker.resize$v1_17_1(this.buffer$v1_16_1, (int)var1);
         } else {
            var5 = MemoryTracker.createByteBuffer$v1_16_1((int)var1);
            this.buffer$v1_16_1.position(0);
            var5.put(this.buffer$v1_16_1);
         }

         var5.rewind();
         this.buffer$v1_16_1 = var5;
      }
   }

   public void bridge$close() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.buffer$v1_21_0.close();
      } else {
         this.discard$v1_16_1();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
            this.reset$v1_19_pre();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
            this.release$v1_20_3();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 9) {
            MemoryTracker.ALLOCATOR$v1_17_1.free(MemoryUtil.memAddress(this.buffer$v1_16_1));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Unique
   private static Unsafe lunar$createUnsafe() {
      try {
         Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
         var0.setAccessible(true);
         return (Unsafe)var0.get(null);
      } catch (IllegalAccessException | NoSuchFieldException var1) {
         return null;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$buildOrThrow() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this.buildOrThrow$v1_21_0();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Redirect(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;memPutFloat(JF)V"
      )},
      require = 0
   )
   private static void lunar$fastUnsafePutFloat(long var0, float var2) {
      if (lunar$UNSAFE != null) {
         lunar$UNSAFE.putFloat(var0, var2);
      } else {
         MemoryUtil.memPutFloat(var0, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Redirect(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;memPutByte(JB)V"
      )},
      require = 0
   )
   private static void lunar$fastUnsafePutByte(long var0, byte var2) {
      if (lunar$UNSAFE != null) {
         lunar$UNSAFE.putByte(var0, var2);
      } else {
         MemoryUtil.memPutByte(var0, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Redirect(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;memPutInt(JI)V"
      )},
      require = 0
   )
   private static void lunar$fastUnsafePutInt(long var0, int var2) {
      if (lunar$UNSAFE != null) {
         lunar$UNSAFE.putInt(var0, var2);
      } else {
         MemoryUtil.memPutInt(var0, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Redirect(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;memPutShort(JS)V"
      )},
      require = 0
   )
   private static void lunar$fastUnsafePutShort(long var0, short var2) {
      if (lunar$UNSAFE != null) {
         lunar$UNSAFE.putShort(var0, var2);
      } else {
         MemoryUtil.memPutShort(var0, var2);
      }
   }
}
