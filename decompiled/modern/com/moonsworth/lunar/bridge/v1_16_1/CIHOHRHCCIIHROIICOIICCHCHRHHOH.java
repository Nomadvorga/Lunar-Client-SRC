package com.moonsworth.lunar.bridge.v1_16_1;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Override
   public com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI getMinecraftVersion() {
      return com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIHHORHICHHCOCIOCHRROIHRHHIIOO;
   }

   @Override
   public ClientPacketListener HHIRCHCCRIROHRICOOOCIIHOCIROHC() {
      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft.getInstance());
   }

   @Override
   public Component HOHCICRCRCCOIHRHIRCRROIORCCHII(String var1) {
      return new TextComponent(var1);
   }

   @Override
   public Component OCRRCCIOIOHIIICHIHRCOOHRORHIOI(String var1) {
      return new TranslatableComponent(var1);
   }

   @Override
   public Component RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, Object... var2) {
      return new TranslatableComponent(var1, var2);
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(BufferBuilder var1) {
      var1.end();
      BufferUploader.end(var1);
   }
}
