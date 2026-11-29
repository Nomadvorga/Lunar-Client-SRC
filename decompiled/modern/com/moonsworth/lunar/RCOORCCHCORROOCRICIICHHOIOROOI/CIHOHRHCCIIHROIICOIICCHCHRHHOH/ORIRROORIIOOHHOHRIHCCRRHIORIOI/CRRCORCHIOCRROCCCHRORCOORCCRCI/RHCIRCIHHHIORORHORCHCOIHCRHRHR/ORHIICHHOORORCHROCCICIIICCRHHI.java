package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.AxisCycle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape.IntLineConsumer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({VoxelShape.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public DiscreteVoxelShape shape;

   @Shadow
   public abstract boolean isEmpty();

   @Shadow
   public abstract int findIndex(Axis var1, double var2);

   @Shadow
   public abstract VoxelShape getFaceShape(Direction var1);

   @Shadow
   public abstract VoxelShape calculateFace(Direction var1);

   @Shadow
   public abstract AABB bounds();

   @Shadow
   public abstract double get(Axis var1, int var2);

   @Shadow
   public abstract List<AABB> toAabbs();

   @Shadow
   public abstract VoxelShape move(double var1, double var3, double var5);

   @Shadow
   public abstract double max(Axis var1);

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$clip(
      COIIHHICRRRHRRCHHOIIORHHICIOOO var1, COIIHHICRRRHRRCHHOIIORHHICIOOO var2, OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      if (this.isEmpty()) {
         return null;
      } else {
         Vec3 var4 = ((Vec3)var2).subtract((Vec3)var1);
         if (var4.lengthSqr() < 1.0E-7) {
            return null;
         } else {
            Vec3 var5 = ((Vec3)var1).add(var4.scale(0.001));
            return this.shape
                  .isFullWide(
                     this.findIndex(Axis.X, var5.x - (double)var3.bridge$getX()),
                     this.findIndex(Axis.Y, var5.y - (double)var3.bridge$getY()),
                     this.findIndex(Axis.Z, var5.z - (double)var3.bridge$getZ())
                  )
               ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (COIIHHICRRRHRRCHHOIIORHHICIOOO)var5, var3
               )
               : lunar$clipAabb(((VoxelShape)this).toAabbs(), (Vec3)var1, (Vec3)var2, (BlockPos)var3);
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getFaceShape(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getFaceShape(
         Direction.values()[var1.getId()]
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$calculateFace(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.calculateFace(
         Direction.values()[var1.getId()]
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$bounds() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.bounds();
   }

   public void bridge$forAllEdges(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.shape
         .forAllEdges(
            (var2, var3, var4, var5, var6, var7) -> var1.consume(
                  this.get(Axis.X, var2),
                  this.get(Axis.Y, var3),
                  this.get(Axis.Z, var4),
                  this.get(Axis.X, var5),
                  this.get(Axis.Y, var6),
                  this.get(Axis.Z, var7)
               ),
            true
         );
   }

   public void bridge$forAllAxisEdges(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      ((OROIHROHIRIOOOCCICOOOICHRCOCHI)this.shape)
         .bridge$forAllAxisEdges(
            (var2x, var3, var4, var5, var6, var7) -> var2.consume(
                  this.get(Axis.X, var2x),
                  this.get(Axis.Y, var3),
                  this.get(Axis.Z, var4),
                  this.get(Axis.X, var5),
                  this.get(Axis.Y, var6),
                  this.get(Axis.Z, var7)
               ),
            AxisCycle.values()[var1.ordinal()],
            true
         );
   }

   public void bridge$forAllAxisEdgesExclude(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      IntLineConsumer var3 = (var2x, var3x, var4x, var5, var6, var7) -> var2.consume(
            this.get(Axis.X, var2x), this.get(Axis.Y, var3x), this.get(Axis.Z, var4x), this.get(Axis.X, var5), this.get(Axis.Y, var6), this.get(Axis.Z, var7)
         );
      OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = (OROIHROHIRIOOOCCICOOOICHRCOCHI)this.shape;
      if (var1
         != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE
         )
       {
         var4.bridge$forAllAxisEdges(var3, AxisCycle.NONE, true);
      }

      if (var1
         != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FORWARD
         )
       {
         var4.bridge$forAllAxisEdges(var3, AxisCycle.FORWARD, true);
      }

      if (var1
         != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.BACKWARD
         )
       {
         var4.bridge$forAllAxisEdges(var3, AxisCycle.BACKWARD, true);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$join(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Shapes.or(
         (VoxelShape)this, (VoxelShape)var1
      );
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$toAabbs() {
      return this.toAabbs();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$move(
      double var1, double var3, double var5
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.move(
         var1, var3, var5
      );
   }

   public boolean bridge$isEmpty() {
      return this.isEmpty();
   }

   public double bridge$max(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      Axis var2 = switch (var1) {
         case X -> Axis.X;
         case Y -> Axis.Y;
         case Z -> Axis.Z;
         default -> throw new IncompatibleClassChangeError();
      };
      return this.max(var2);
   }

   @Unique
   @Nullable
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$clipAabb(
      Iterable<AABB> var0, Vec3 var1, Vec3 var2, BlockPos var3
   ) {
      double[] var4 = new double[]{1.0};
      Direction var5 = null;
      double var6 = var2.x - var1.x;
      double var8 = var2.y - var1.y;
      double var10 = var2.z - var1.z;

      for (AABB var12 : var0) {
         var5 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$getDirection(var12.move(var3), var1, var4, var5, var6, var8, var10);
      }

      if (var5 == null) {
         return null;
      } else {
         double var15 = var4[0];
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var1.add(var15 * var6, var15 * var8, var15 * var10),
            (OOCOCHORHCRCROHCICCHIIRCHCOIIR)var3,
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.byId(
               var5.ordinal()
            )
         );
      }
   }
}
