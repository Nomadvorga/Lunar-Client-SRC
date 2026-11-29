package com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IIHCRRRORCCHCOCRHOIHICRHROHRHO;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Override
   public com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI getMinecraftVersion() {
      return com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OIRRIHORORROIOCICHOIHHOHOOCRCI;
   }

   @Override
   public Reference<DimensionType> RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1) {
      return var1.registryAccess().lookupOrThrow(Registries.DIMENSION_TYPE).getOrThrow(BuiltinDimensionTypes.OVERWORLD);
   }

   @Override
   public ClientPacketListener HHIRCHCCRIROHRICOOOCIIHOCIROHC() {
      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft.getInstance());
   }

   @Override
   public Component HOHCICRCRCCOIHRHIRCRROIORCCHII(String var1) {
      return Component.literal(var1);
   }

   @Override
   public Component OCRRCCIOIOHIIICHIHRCOOHRORHIOI(String var1) {
      return Component.translatable(var1);
   }

   @Override
   public Component RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, Object... var2) {
      return Component.translatable(var1, var2);
   }

   @Override
   public Context ORIORIICIIHHRCHICIHCIHIIOCIRCI() {
      Minecraft var1 = Minecraft.getInstance();
      EntityRenderDispatcher var2 = var1.entityRenderDispatcher;
      BlockModelResolver var3 = var1.entityRenderDispatcher.blockModelResolver;
      ItemModelResolver var4 = var1.itemModelResolver;
      ReloadableResourceManager var5 = var1.resourceManager;
      EntityModelSet var6 = var1.getEntityModels();
      Font var7 = var1.font;
      return new Context(
         var2,
         var3,
         var4,
         var1.mapRenderer,
         var5,
         var6,
         new EquipmentAssetManager(),
         var1.atlasManager,
         var7,
         var1.playerSkinRenderCache,
         var1.getPalettedTextureManager()
      );
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         try {
            VertexFormat var3 = var2.drawState.format;
            RenderSystem.getDevice().createBuffer(() -> "Immediate vertex buffer for " + var3, 40, var2.vertexBuffer());
         } finally {
            var2.close();
         }
      }
   }

   @Override
   public Provider HICRHORRHRORRRCOHRCRIROHCIOHCI() {
      return new ORHIICHHOORORCHROCCICIIICCRHHI();
   }
}
