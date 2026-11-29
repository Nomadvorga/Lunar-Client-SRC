package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({FriendlyByteBuf.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI extends ByteBuf implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public abstract ByteBuf writeInt(int var1);

   @Shadow
   public abstract FriendlyByteBuf writeUtf(String var1);

   @Shadow
   public abstract String readUtf(int var1);

   @Shadow
   public abstract ByteBuf writeLong(long var1);

   @Shadow
   public abstract long readLong();

   @Shadow
   public abstract boolean readBoolean();

   @Shadow
   public abstract FriendlyByteBuf writeVarInt(int var1);

   @Shadow
   public abstract int readVarInt();

   @Shadow
   public abstract ByteBuf writeShort(int var1);

   @Shadow
   public abstract short readShort();

   @Shadow
   public abstract ByteBuf writeBytes(byte[] var1);

   @Shadow
   public abstract ByteBuf readBytes(int var1);

   @Shadow
   public abstract float readFloat();

   @Shadow
   public abstract ByteBuf writeBoolean(boolean var1);

   public ByteBuf bridge$writeInt(int var1) {
      return this.writeInt(var1);
   }

   public int bridge$readInt() {
      return this.readInt();
   }

   public void bridge$writeString(String var1) {
      this.writeUtf(var1);
   }

   public String bridge$readStringFromBuffer(int var1) {
      return this.readUtf(var1);
   }

   public ByteBuf bridge$writeLong(long var1) {
      return this.writeLong(var1);
   }

   public long bridge$readLong() {
      return this.readLong();
   }

   public boolean bridge$readBoolean() {
      return this.readBoolean();
   }

   public void bridge$writeVarIntToBuffer(int var1) {
      this.writeVarInt(var1);
   }

   public int bridge$readVarIntFromBuffer() {
      return this.readVarInt();
   }

   public ByteBuf bridge$writeShort(int var1) {
      return this.writeShort(var1);
   }

   public short bridge$readShort() {
      return this.readShort();
   }

   public ByteBuf bridge$writeBytes(byte[] var1) {
      return this.writeBytes(var1);
   }

   public ByteBuf bridge$readBytes(byte[] var1) {
      return this.readBytes(var1);
   }

   public float bridge$readFloat() {
      return this.readFloat();
   }

   public ByteBuf bridge$writeBoolean(boolean var1) {
      return this.writeBoolean(var1);
   }

   @Shadow
   public abstract int readableBytes();

   public int bridge$readableBytes() {
      return this.readableBytes();
   }

   @Shadow
   public abstract boolean release();

   public boolean bridge$release() {
      return this.release();
   }

   public ByteBuf bridge$writeFloat(float var1) {
      return this.writeFloat(var1);
   }
}
