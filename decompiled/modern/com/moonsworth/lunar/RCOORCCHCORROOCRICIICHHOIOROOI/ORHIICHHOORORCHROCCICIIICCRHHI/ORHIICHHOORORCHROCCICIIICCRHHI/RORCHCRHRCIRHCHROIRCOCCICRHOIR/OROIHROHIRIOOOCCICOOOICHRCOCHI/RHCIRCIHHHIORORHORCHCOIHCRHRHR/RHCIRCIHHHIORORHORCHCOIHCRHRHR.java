package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.network.Utf8String;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({ServerboundChatPacket.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @ModifyConstant(
      method = {"<init>(Ljava/lang/String;)V"},
      constant = {@Constant(
         intValue = 256
      )}
   )
   public int apollo$setMaxLength$init(int var1) {
      return apollo$getMaxLength(var1);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 39
   )
   @ModifyExpressionValue(
      method = {"write$v1_16_1"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=256"}
      )}
   )
   public int apollo$setMaxLength$write(int var1) {
      return apollo$getMaxLength(var1);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 39
   )
   @ModifyConstant(
      method = {"<init>(Lnet/minecraft/network/FriendlyByteBuf;)V"},
      constant = {@Constant(
         intValue = 256
      )}
   )
   private static int apollo$initModern(int var0) {
      return apollo$getMaxLength(var0);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @ModifyArg(
      method = {"read$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/FriendlyByteBuf;readUtf(I)Ljava/lang/String;"
      )}
   )
   public int apollo$read$v1_16_1(int var1) {
      return apollo$getMaxLength(var1);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Redirect(
      method = {"<clinit>"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/codec/ByteBufCodecs;stringUtf8(I)Lnet/minecraft/network/codec/StreamCodec;"
      )}
   )
   private static StreamCodec<ByteBuf, String> apollo$setMaxLength$codec(final int var0) {
      return new StreamCodec<ByteBuf, String>() {
         @Nonnull
         public String ORHIICHHOORORCHROCCICIIICCRHHI(@Nonnull ByteBuf var1) {
            return Utf8String.read(var1, RHCIRCIHHHIORORHORCHCOIHCRHRHR.apollo$getMaxLength(var0));
         }

         public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nonnull ByteBuf var1, @Nonnull String var2) {
            Utf8String.write(var1, var2, RHCIRCIHHHIORORHORCHCOIHCRHRHR.apollo$getMaxLength(var0));
         }
      };
   }

   @Unique
   private static int apollo$getMaxLength(int var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0x -> (Boolean)var0x.getOptions().get(ServerRuleModule.OVERRIDE_MAX_CHAT_LENGTH))
         .map(var0x -> ((Number)var0x.getOptions().get(ServerRuleModule.MAX_CHAT_LENGTH)).intValue())
         .orElse(var0);
   }
}
