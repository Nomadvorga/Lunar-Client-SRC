package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.common.collect.ImmutableMap;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.TypedInstance;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagCollection;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.Property.Value;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MapColor.Brightness;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({BlockState.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends BlockStateBase
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlock() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getBlock();
   }

   @Nullable
   public OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$clip(
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1, OOCOCHORHCRCROHCICCHIIRCHCOIIR var2, COIIHHICRRRHRRCHHOIIORHHICIOOO var3, COIIHHICRRRHRRCHHOIIORHHICIOOO var4
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = this.bridge$getBlockShape(
         var1, var2
      );
      return var5.bridge$clip(var3, var4, var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockShape(
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1, OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getShape(
         (BlockGetter)var1, (BlockPos)var2
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getInteractionShape(
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1, OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getInteractionShape(
         (BlockGetter)var1, (BlockPos)var2
      );
   }

   public double bridge$getCollisionHeight(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, ORHIICHHOORORCHROCCICIIICCRHHI var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getShape(
         (BlockGetter)var1, (BlockPos)var2
      );
      return var3.bridge$isEmpty()
         ? 0.0
         : var3.bridge$max(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.Y
         );
   }

   public double bridge$getCollisionShapeMaxY(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, OOCOCHORHCRCROHCICCHIIRCHCOIIR var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getCollisionShape(
         (BlockGetter)var1, (BlockPos)var2
      );
      return var3.bridge$isEmpty()
         ? 0.0
         : var3.bridge$max(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.Y
         );
   }

   public IHCOHCICCORIIRCIRIORIICICHOIRC bridge$getFacingValue() {
      return (IHCOHCICCORIIRCIRIORIICICHOIRC)this.getValue(
         (Property)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? DirectionalBlock.FACING$v1_21_2 : DirectionalBlock.FACING$v1_16_1)
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBedPartValue() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getValue(
            BedBlock.PART
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getValue(
            BedBlock.PART$v1_16_1
         );
   }

   public int bridge$getMapColor(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      int var2,
      int var3,
      int var4
   ) {
      BlockPos var5 = new BlockPos((var1.bridge$getX() << 4) + var2, var3, (var1.bridge$getZ() << 4) + var4);
      BlockState var7 = (BlockState)this;
      int var6;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
         BlockAndTintGetter var8 = (BlockAndTintGetter)var1.bridge$getWorld();
         var6 = Minecraft.getInstance().blockColors.getColor$v1_16_1(var7, var8, var5, 1);
      } else {
         net.minecraft.client.renderer.block.BlockAndTintGetter var10 = (net.minecraft.client.renderer.block.BlockAndTintGetter)var1.bridge$getWorld();
         BlockTintSource var9 = Minecraft.getInstance().blockColors.getTintSource$v26_1(var7, 0);
         if (var9 == null) {
            var6 = -1;
         } else {
            var6 = var9.colorInWorld(var7, var10, var5);
         }
      }

      if (var6 != -1) {
         return this.lunar$calculateRgbColor(var6);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return this.lunar$calculateRgbColor(this.getMapColor((BlockGetter)var1, var5).col);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10
            ? this.getMapColor((BlockGetter)var1, var5).calculateRGBColor$v1_18_1(Brightness.NORMAL)
            : this.getMapColor((BlockGetter)var1, var5).calculateRGBColor$v1_16_1(1);
      }
   }

   @Unique
   private int lunar$calculateRgbColor(int var1) {
      short var2 = 220;
      int var3 = (var1 >> 16 & 0xFF) * var2 / 255;
      int var4 = (var1 >> 8 & 0xFF) * var2 / 255;
      int var5 = (var1 & 0xFF) * var2 / 255;
      return 0xFF000000 | var5 << 16 | var4 << 8 | var3;
   }

   public boolean bridge$isFluid() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? !this.fluidState$v1_19_3.isEmpty()
         : this.getBlock() == Blocks.WATER || this.getBlock() == Blocks.LAVA;
   }

   public boolean bridge$isSolid() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16 ? this.getMaterial$v1_16_1().isSolid() : this.isSolid$v1_20_0();
   }

   public boolean bridge$isPathfindable(
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3
   ) {
      PathComputationType var4 = switch (var3) {
         case AIR -> PathComputationType.AIR;
         case LAND -> PathComputationType.LAND;
         case WATER -> PathComputationType.WATER;
         default -> throw new IncompatibleClassChangeError();
      };
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21
         ? this.isPathfindable$v1_16_1((BlockGetter)var1, (BlockPos)var2, var4)
         : this.isPathfindable$v1_20_5(var4);
   }

   public int bridge$getBites() {
      return (Integer)this.getValue(CakeBlock.BITES);
   }

   public int bridge$getLayersValue() {
      return (Integer)this.getValue(SnowLayerBlock.LAYERS);
   }

   public boolean bridge$getOpenValue() {
      return (Boolean)this.getValue(TrapDoorBlock.OPEN);
   }

   public boolean bridge$getPowered() {
      return (Boolean)this.getValue(ButtonBlock.POWERED);
   }

   public float bridge$getHardness(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      return this.getDestroySpeed((BlockGetter)var1, (BlockPos)var2);
   }

   public boolean bridge$breaksWithPickaxe() {
      Item var1 = Items.WOODEN_PICKAXE;
      ItemStack var2 = new ItemStack(var1);
      return var1.getDestroySpeed(var2, (BlockState)this) != 1.0F;
   }

   public boolean bridge$breaksWithAxe() {
      Item var1 = Items.WOODEN_AXE;
      ItemStack var2 = new ItemStack(var1);
      return var1.getDestroySpeed(var2, (BlockState)this) != 1.0F;
   }

   public boolean bridge$breaksWithShovel() {
      Item var1 = Items.WOODEN_SHOVEL;
      ItemStack var2 = new ItemStack(var1);
      return var1.getDestroySpeed(var2, (BlockState)this) != 1.0F;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getRenderShape() {
      RenderShape var1 = this.getRenderShape();

      return switch (var1) {
         case INVISIBLE -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.INVISIBLE;
         case MODEL -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.MODEL;
         default -> {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 27 || var1 != RenderShape.ENTITYBLOCK_ANIMATED$v1_16_1) {
               throw new EnumConstantNotPresentException(RenderShape.class, var1.name());
            }

            yield com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ENTITYBLOCK_ANIMATED;
         }
      };
   }

   public boolean bridge$isCollisionShapeFullBlock(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, ORHIICHHOORORCHROCCICIIICCRHHI var2) {
      return this.isCollisionShapeFullBlock((BlockGetter)var1, (BlockPos)var2);
   }

   public boolean bridge$isCollisionFaceFull(
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      ORHIICHHOORORCHROCCICIIICCRHHI var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3
   ) {
      Direction var4 = Direction.VALUES[var3.getId()];
      return Block.isFaceFull(this.getCollisionShape((BlockGetter)var1, (BlockPos)var2), var4);
   }

   public boolean bridge$isViewBlocking(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, ORHIICHHOORORCHROCCICIIICCRHHI var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         Minecraft var3 = Minecraft.getInstance();
         CameraRenderState var4 = var3.gameRenderer.gameRenderState$v26_2().levelRenderState.cameraRenderState;
         return this.isViewBlocking$v26_3(
            (BlockGetter)var1, (BlockPos)var2, var4.cullFrustum.getNearPlaneBounds$v26_3().move(var3.player.getEyePosition$v1_17_0())
         );
      } else {
         return this.isViewBlocking$v1_16_1((BlockGetter)var1, (BlockPos)var2);
      }
   }

   public boolean bridge$isOcclusionFaceFull(
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      ORHIICHHOORORCHROCCICIIICCRHHI var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3
   ) {
      Direction var4 = Direction.VALUES[var3.getId()];
      VoxelShape var5;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var5 = this.getFaceOcclusionShape$v1_21_2(var4);
      } else {
         var5 = this.getFaceOcclusionShape$v1_16_1((BlockGetter)var1, (BlockPos)var2, var4);
      }

      return var5 == Shapes.block();
   }

   public boolean bridge$isCubeBlock() {
      Block var1 = this.getBlock();
      if (!(var1 instanceof SlabBlock) && !(var1 instanceof StairBlock)) {
         BlockState var2 = (BlockState)this;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 17) {
            Material var3 = var2.getMaterial$v1_16_1();
            if (!var3.blocksMotion() || !var3.isSolid()) {
               return false;
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            if (!((TypedInstance)var2).is(BlockTags.CAUSES_SUFFOCATION$v26_3) || !var2.isSolid$v1_20_0()) {
               return false;
            }
         } else if (!var2.blocksMotion$v1_20_0() || !var2.isSolid$v1_20_0()) {
            return false;
         }

         VoxelShape var12 = var2.getShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO, CollisionContext.empty());
         if (var12.isEmpty()) {
            return false;
         } else {
            AABB var4 = var12.bounds();
            double var5 = var4.maxX - var4.minX;
            double var7 = var4.maxY - var4.minY;
            double var9 = var4.maxZ - var4.minZ;
            boolean var11 = var5 >= 0.5 && var7 >= 0.5 && var9 >= 0.5;
            return !var11 ? false : var12.toAabbs().size() == 1;
         }
      } else {
         return true;
      }
   }

   public ImmutableMap<String, Comparable<?>> bridge$getStringProperties() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return this.getValues$v26_1().collect(ImmutableMap.toImmutableMap(var0 -> var0.property$v1_18_1().getName(), Value::value));
      } else {
         Object var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? this.getValues$v1_20_5() : this.getValues$v1_16_1();
         return var1.entrySet().stream().collect(ImmutableMap.toImmutableMap(var0 -> ((Property)var0.getKey()).getName(), var0 -> (Comparable)var0.getValue()));
      }
   }

   public List<RROHRHCCHOHRRRCIOHHIICIRHRICCC> bridge$getTags() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return this.getBlock().builtInRegistryHolder$v1_18_2().tags().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0.location).toList();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
         return this.getTags$v1_18_2().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0.location).toList();
      } else {
         ClientPacketListener var1 = Minecraft.getInstance().getConnection();
         if (var1 == null) {
            return List.of();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6) {
            return var1.getTags$v1_16_1()
               .getBlocks$v1_16_1()
               .getMatchingTags$v1_16_1((Block)this.owner)
               .stream()
               .map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0)
               .toList();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 7) {
            return var1.getTags$v1_16_5().getBlocks().getMatchingTags((Block)this.owner).stream().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0).toList();
         } else {
            TagCollection var2 = var1.getTags$v1_17_0().getOrEmpty(Registry_v1_16_1.BLOCK_REGISTRY);
            return var2.getMatchingTags((Block)this.owner).stream().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0).toList();
         }
      }
   }

   public boolean bridge$isSmoothDiorite() {
      return this.getBlock() == Blocks.POLISHED_DIORITE;
   }

   public boolean bridge$isCandle() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && this.getBlock() instanceof CandleBlock;
   }

   public boolean bridge$isFlowerPot() {
      return this.getBlock() instanceof FlowerPotBlock;
   }

   public boolean bridge$isSign() {
      return this.getBlock() instanceof SignBlock;
   }

   public boolean bridge$hasBlockEntity() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? this.hasBlockEntity$v1_17_0() : this.getBlock().isEntityBlock$v1_16_1();
   }
}
