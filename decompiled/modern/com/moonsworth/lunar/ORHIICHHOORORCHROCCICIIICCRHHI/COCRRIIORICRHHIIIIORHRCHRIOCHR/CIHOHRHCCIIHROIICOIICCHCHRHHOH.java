package com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.ReloadableResourceManager;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Override
   public com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI getMinecraftVersion() {
      return com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RRCORIIHCOIHHRCIIIHIIIRRHHRHIC;
   }

   @Override
   public ClientPacketListener HHIRCHCCRIROHRICOOOCIIHOCIROHC() {
      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft.getInstance());
   }

   @Override
   public void CCOCCIOOHHRRIICHOIIOHCOCHIRHHI() {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIRRIHOOHHROOCIOCOOIOOOORRCIRH();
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
      BlockModelResolver var3 = var1.blockModelResolver;
      ItemModelResolver var4 = var1.itemModelResolver;
      ReloadableResourceManager var5 = var1.resourceManager;
      EntityModelSet var6 = var1.getEntityModels();
      Font var7 = var1.font;
      return new Context(var2, var3, var4, var1.mapRenderer, var5, var6, new EquipmentAssetManager(), var1.atlasManager, var7, var1.playerSkinRenderCache);
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         try {
            VertexFormat var3 = var2.drawState.format;
            var3.uploadImmediateVertexBuffer(var2.vertexBuffer());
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
