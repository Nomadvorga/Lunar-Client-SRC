package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.MutableComponent_v1_16_1;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ProblemReporter.ScopedCollector;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.AbstractBannerBlock;
import net.minecraft.world.level.block.AbstractCauldronBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.LeafLitterBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.NetherRootsBlock;
import net.minecraft.world.level.block.NetherSproutsBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RootsBlock;
import net.minecraft.world.level.block.SeagrassBlock;
import net.minecraft.world.level.block.ShortDryGrassBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.TallDryGrassBlock;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.TintedGlassBlock;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WeightedPressurePlateBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Block.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   extends BlockBehaviour
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public StateDefinition<Block, BlockState> stateDefinition;

   @Shadow
   public abstract ItemStack getCloneItemStack$v1_16_1(BlockGetter var1, BlockPos var2, BlockState var3);

   @Shadow
   public abstract ItemStack getCloneItemStack$v1_20_3(LevelReader var1, BlockPos var2, BlockState var3);

   @Shadow
   public abstract MutableComponent_v1_16_1 getName$v1_16_1();

   @Shadow
   public abstract MutableComponent_v1_19_pre getName$v1_19_pre();

   @Shadow
   public abstract BlockState defaultBlockState();

   @Shadow
   public abstract Block asBlock();

   @Shadow
   public abstract Reference<Block> builtInRegistryHolder$v1_18_2();

   @Shadow
   public abstract float getFriction();

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getValidStates() {
      return (List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR>)this.stateDefinition
         .getPossibleStates();
   }

   public boolean bridge$isSkull() {
      return (Block)this instanceof SkullBlock;
   }

   public boolean bridge$isFoliage() {
      Block var1 = (Block)this;
      if (!(var1 instanceof DoublePlantBlock) && !(var1 instanceof TallGrassBlock) && !(var1 instanceof SeagrassBlock) && !(var1 instanceof NetherSproutsBlock)
         )
       {
         return (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? !(var1 instanceof NetherRootsBlock) : !(var1 instanceof RootsBlock))
            ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
               && (var1 instanceof BushBlock || var1 instanceof ShortDryGrassBlock || var1 instanceof TallDryGrassBlock || var1 instanceof LeafLitterBlock)
            : true;
      } else {
         return true;
      }
   }

   public boolean bridge$isFlower() {
      Block var1 = (Block)this;
      return var1 instanceof FlowerBlock || var1 instanceof TallFlowerBlock;
   }

   public boolean bridge$isWater() {
      Block var1 = (Block)this;
      return var1 instanceof LiquidBlock var2 ? Objects.equals(var2.fluid, Fluids.WATER) : false;
   }

   public boolean bridge$isBubbleColumn() {
      return (Block)this instanceof BubbleColumnBlock;
   }

   public boolean bridge$isAir() {
      return ((Block)this).properties.isAir;
   }

   public boolean bridge$isFire() {
      return (Block)this instanceof BaseFireBlock;
   }

   public boolean bridge$isCarpet() {
      return (Block)this instanceof CarpetBlock;
   }

   public boolean bridge$isSign() {
      return (Block)this instanceof SignBlock;
   }

   public boolean bridge$isPressurePlate() {
      return (Block)this instanceof BasePressurePlateBlock;
   }

   public boolean bridge$isSmallPot() {
      return (Block)this instanceof FlowerPotBlock;
   }

   public boolean bridge$isBanner() {
      return (Block)this instanceof AbstractBannerBlock;
   }

   public boolean bridge$isHandOpenableTrapDoor() {
      Block var2 = (Block)this;
      if (var2 instanceof TrapDoorBlock var1) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16
            ? var1.properties.material$v1_16_1 != Material.METAL
            : var1.type$v1_19_4.canOpenByHand$v1_20_0();
      } else {
         return false;
      }
   }

   public boolean bridge$isFenceGate() {
      return (Block)this instanceof FenceGateBlock;
   }

   public boolean bridge$isFlippedLever(int var1, int var2, int var3) {
      Block var4 = (Block)this;
      if (var4 instanceof LeverBlock) {
         ClientLevel var5 = Minecraft.getInstance().level;
         return (Boolean)var5.getBlockState(new BlockPos(var1, var2, var3)).getValue(LeverBlock.POWERED);
      } else {
         return false;
      }
   }

   public boolean bridge$isDepressedPlate(int var1, int var2, int var3) {
      Block var4 = (Block)this;
      if (var4 instanceof PressurePlateBlock) {
         ClientLevel var6 = Minecraft.getInstance().level;
         return (Boolean)var6.getBlockState(new BlockPos(var1, var2, var3)).getValue(PressurePlateBlock.POWERED);
      } else if (var4 instanceof WeightedPressurePlateBlock) {
         ClientLevel var5 = Minecraft.getInstance().level;
         return (Integer)var5.getBlockState(new BlockPos(var1, var2, var3)).getValue(WeightedPressurePlateBlock.POWER) != 0;
      } else {
         return false;
      }
   }

   public boolean bridge$isCauldron() {
      return (Block)this instanceof AbstractCauldronBlock;
   }

   public boolean bridge$isCake() {
      return (Block)this instanceof CakeBlock;
   }

   public boolean bridge$isAnyChest() {
      return (Block)this instanceof ChestBlock;
   }

   public boolean bridge$isMushroom() {
      return (Block)this instanceof MushroomBlock;
   }

   public boolean bridge$isFlowerPot() {
      return (Block)this instanceof FlowerPotBlock;
   }

   public Component bridge$getName() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getName$v1_19_pre()
         )
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getName$v1_16_1()
         );
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getStack(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1) {
      if ((Block)this instanceof FlowerPotBlock) {
         return (IROORICIORORHHCIRCHOCRHIOOCHHR)(new ItemStack(Items.FLOWER_POT));
      } else {
         ClientLevel var2 = Minecraft.getInstance().level;
         BlockPos var3 = (BlockPos)var1;
         if ((Block)this instanceof BaseEntityBlock) {
            ItemStack var11 = this.bridge$getCloneItemStack(var2, var3);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               BlockEntity var5 = var2.getBlockEntity(var3);
               if (var5 != null) {
                  ScopedCollector var6 = new ScopedCollector(var5.problemPath$v1_21_6(), BlockEntity.LOGGER$v1_18_2);

                  try {
                     TagValueOutput var7 = TagValueOutput.createWithContext(var6, (Provider)var2.registryAccess$v1_19_4());
                     var5.saveCustomOnly$v1_21_6(var7);
                     var5.removeComponentsFromTag$v1_21_6(var7);
                     BlockItem.setBlockEntityData$v1_21_6(var11, var5.getType(), var7);
                     var11.applyComponents$v1_20_5(var5.collectComponents$v1_20_5());
                  } finally {
                     var6.close();
                  }
               }
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
               BlockEntity var12 = var2.getBlockEntity(var3);
               CompoundTag var14 = var12.saveCustomAndMetadata$v1_20_5((Provider)var2.registryAccess$v1_19_4());
               var12.removeComponentsFromTag$v1_20_5(var14);
               BlockItem.setBlockEntityData$v1_18_1(var11, var12.getType(), var14);
               var11.applyComponents$v1_20_5(var12.collectComponents$v1_20_5());
            } else {
               BlockEntity var13 = var2.getBlockEntity(var3);
               if (var13 != null) {
                  IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var15 = (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)Minecraft.getInstance();
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
                     var15.bridge$addCustomNbtData$v1_20_5(var11, var13, var2.registryAccess$v1_19_4());
                  } else {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 15) {
                        return (IROORICIORORHHCIRCHOCRHIOOCHHR)var15.bridge$addCustomNbtData$v1_16_1(var11, var13);
                     }

                     var15.bridge$addCustomNbtData$v1_19_3(var11, var13);
                  }
               }
            }

            return (IROORICIORORHHCIRCHOCRHIOOCHHR)var11;
         } else {
            ItemStack var4 = this.bridge$getCloneItemStack(var2, var3);
            return (IROORICIORORHHCIRCHOCRHIOOCHHR)var4;
         }
      }
   }

   @Unique
   private ItemStack bridge$getCloneItemStack(Level var1, BlockPos var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         return this.getCloneItemStack$v1_21_4((LevelReader)var1, var2, var1.getBlockState(var2), true);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20
            ? this.getCloneItemStack$v1_20_3((LevelReader)var1, var2, var1.getBlockState(var2))
            : this.getCloneItemStack$v1_16_1((BlockGetter)var1, var2, var1.getBlockState(var2));
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$clip(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2,
      COIIHHICRRRHRRCHHOIIORHHICIOOO var3,
      COIIHHICRRRHRRCHHOIIORHHICIOOO var4
   ) {
      var2 = (OOCOCHORHCRCROHCICCHIIRCHCOIIR)(new BlockPos(var2.bridge$getX(), var2.bridge$getY(), var2.bridge$getZ()));
      return var1.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var2).bridge$clip(var1, var2, var3, var4);
   }

   public boolean bridge$isExcludedFromMinimap() {
      Block var1 = (Block)this;
      return var1 == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20 ? Blocks.SHORT_GRASS$v1_20_3 : Blocks.GRASS$v1_16_1) || var1 == Blocks.TALL_GRASS;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getAABB(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      BlockState var3 = (BlockState)var1.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var2);
      VoxelShape var4 = var3.getShape((BlockGetter)var1, (BlockPos)var2);
      return var4.isEmpty()
         ? null
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.bounds();
   }

   public boolean bridge$hasCollision(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      return this.hasCollision;
   }

   public boolean bridge$entityCanStandOn(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3
   ) {
      BlockState var4 = (BlockState)var1.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var2);
      return var4.entityCanStandOn((BlockGetter)var1, (BlockPos)var2, (Entity)var3);
   }

   public int bridge$getPreFlatteningID() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOCHHCHHCHCOIRRIIOCOCHOHHCHHCH
         .getOrDefault((Block)this, -1);
   }

   public String bridge$getRegistryName() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
         ? Registry_v1_16_1.BLOCK.getKey(this.asBlock()).toString()
         : BuiltInRegistries.BLOCK.getKey(this.asBlock()).toString();
   }

   public float bridge$getDestroySpeed() {
      LocalPlayer var1 = Minecraft.getInstance().player;
      Block var2 = (Block)this;
      float var3 = var1.getDestroySpeed(var2.defaultBlockState());
      float var4 = (float)((double)this.defaultBlockState().getDestroySpeed(null, null) * (var1.hasCorrectToolForDrops(this.defaultBlockState()) ? 1.5 : 5.0));
      return var4 / var3;
   }

   public float bridge$getFriction() {
      return this.getFriction();
   }

   public boolean bridge$breaksByPickaxe() {
      Item var1 = Items.WOODEN_PICKAXE;
      ItemStack var2 = new ItemStack(var1);
      return var1.getDestroySpeed(var2, this.defaultBlockState()) != 1.0F;
   }

   public boolean bridge$breaksByAxe() {
      Item var1 = Items.WOODEN_AXE;
      ItemStack var2 = new ItemStack(var1);
      return var1.getDestroySpeed(var2, this.defaultBlockState()) != 1.0F;
   }

   public boolean bridge$breaksByShovel() {
      Item var1 = Items.WOODEN_SHOVEL;
      ItemStack var2 = new ItemStack(var1);
      return var1.getDestroySpeed(var2, this.defaultBlockState()) != 1.0F;
   }

   public boolean bridge$breaksByHoe() {
      Item var1 = Items.WOODEN_HOE;
      ItemStack var2 = new ItemStack(var1);
      return var1.getDestroySpeed(var2, this.defaultBlockState()) != 1.0F;
   }

   public boolean bridge$breaksByShears() {
      boolean var2;
      boolean var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         var2 = this.builtInRegistryHolder$v1_18_2().is(BlockTags.LEAVES$v1_18_2);
         var3 = this.builtInRegistryHolder$v1_18_2().is(BlockTags.WOOL$v1_18_2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
         var2 = this.defaultBlockState().is$v1_18_2(BlockTags.LEAVES$v1_18_2);
         var3 = this.defaultBlockState().is$v1_18_2(BlockTags.WOOL$v1_18_2);
      } else {
         var2 = this.defaultBlockState().is$v1_16_1(BlockTags.LEAVES$v1_16_1);
         var3 = this.defaultBlockState().is$v1_16_1(BlockTags.WOOL$v1_16_1);
      }

      return var2
         || this == Blocks.COBWEB
         || this == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20 ? Blocks.SHORT_GRASS$v1_20_3 : Blocks.GRASS$v1_16_1)
         || this == Blocks.TALL_GRASS
         || this == Blocks.FERN
         || this instanceof DoublePlantBlock
         || this == Blocks.DEAD_BUSH
         || this == Blocks.VINE
         || this == Blocks.TRIPWIRE
         || var3;
   }

   public boolean bridge$isCubeBlock() {
      return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.defaultBlockState())
         .bridge$isCubeBlock();
   }

   public boolean bridge$isSpawner() {
      return this == Blocks.SPAWNER;
   }

   public boolean bridge$isGlass() {
      return this == Blocks.GLASS
         || this instanceof StainedGlassBlock
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 20 && this instanceof GlassBlock
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 7 && this instanceof TintedGlassBlock;
   }

   public boolean bridge$isBonemealable() {
      return this instanceof BonemealableBlock;
   }

   public boolean bridge$isTorch() {
      return (Block)this instanceof TorchBlock;
   }

   public boolean bridge$isBlockEntity() {
      return this instanceof EntityBlock;
   }
}
