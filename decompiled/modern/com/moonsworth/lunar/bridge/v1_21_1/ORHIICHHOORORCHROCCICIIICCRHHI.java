package com.moonsworth.lunar.bridge.v1_21_1;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.MeshData;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.ReloadableResourceManager;

public class ORHIICHHOORORCHROCCICIIICCRHHI extends CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Override
   public com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI getMinecraftVersion() {
      return com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRIRICCIHRHOICRRRCHRIHHRCIOIHR;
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
      ItemRenderer var3 = var1.itemRenderer;
      BlockRenderDispatcher var4 = var1.blockRenderer;
      ReloadableResourceManager var5 = var1.resourceManager;
      EntityModelSet var6 = var1.entityModels;
      Font var7 = var1.font;
      ItemInHandRenderer var8 = var1.entityRenderDispatcher.itemInHandRenderer;
      return new Context(var2, var3, var4, var8, var5, var6, var7);
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         BufferUploader.draw(var2);
      }
   }
}
