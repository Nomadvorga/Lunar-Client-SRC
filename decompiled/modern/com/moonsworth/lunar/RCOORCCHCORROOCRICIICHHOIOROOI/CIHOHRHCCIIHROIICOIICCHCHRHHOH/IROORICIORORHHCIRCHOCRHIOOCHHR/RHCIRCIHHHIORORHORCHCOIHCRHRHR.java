package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({CompoundTag.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public abstract long getLong$v1_16_1(String var1);

   @Shadow
   public abstract byte getByte$v1_16_1(String var1);

   @Shadow
   public abstract int getInt$v1_16_1(String var1);

   @Shadow
   public abstract String getString$v1_16_1(String var1);

   @Shadow
   public abstract float getFloat$v1_16_1(String var1);

   @Shadow
   public abstract double getDouble$v1_16_1(String var1);

   @Shadow
   public abstract short getShort$v1_16_1(String var1);

   @Shadow
   public abstract boolean getBoolean$v1_16_1(String var1);

   @Shadow
   public abstract CompoundTag getCompound$v1_16_1(String var1);

   @Shadow
   public abstract void putString(String var1, String var2);

   @Shadow
   public abstract Set<String> getAllKeys$v1_16_1();

   @Shadow
   public abstract boolean contains$v1_16_1(String var1, int var2);

   @Shadow
   public abstract ListTag getList$v1_16_1(String var1, int var2);

   @Shadow
   public abstract boolean isEmpty();

   @Shadow
   public abstract long getLongOr$v1_21_5(String var1, long var2);

   @Shadow
   public abstract byte getByteOr$v1_21_5(String var1, byte var2);

   @Shadow
   public abstract int getIntOr$v1_21_5(String var1, int var2);

   @Shadow
   public abstract String getStringOr$v1_21_5(String var1, String var2);

   @Shadow
   public abstract float getFloatOr$v1_21_5(String var1, float var2);

   @Shadow
   public abstract double getDoubleOr$v1_21_5(String var1, double var2);

   @Shadow
   public abstract short getShortOr$v1_21_5(String var1, short var2);

   @Shadow
   public abstract boolean getBooleanOr$v1_21_5(String var1, boolean var2);

   @Shadow
   public abstract ListTag getListOrEmpty$v1_21_5(String var1);

   @Shadow
   public abstract CompoundTag getCompoundOrEmpty$v1_21_5(String var1);

   @Shadow
   public abstract boolean contains(String var1);

   @Shadow
   public abstract Set<String> keySet$v1_21_5();

   @Shadow
   @Nullable
   public abstract Tag put(String var1, Tag var2);

   @Shadow
   public abstract Optional<byte[]> getByteArray$v1_21_5(String var1);

   @Shadow
   public abstract byte[] getByteArray$v1_16_1(String var1);

   public long bridge$getLong(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getLongOr$v1_21_5(var1, 0L) : this.getLong$v1_16_1(var1);
   }

   public byte bridge$getByte(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getByteOr$v1_21_5(var1, (byte)0) : this.getByte$v1_16_1(var1);
   }

   public byte[] bridge$getByteArray(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getByteArray$v1_21_5(var1).orElse(new byte[0]) : this.getByteArray$v1_16_1(var1);
   }

   public int bridge$getInteger(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getIntOr$v1_21_5(var1, 0) : this.getInt$v1_16_1(var1);
   }

   public String bridge$getString(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getStringOr$v1_21_5(var1, "") : this.getString$v1_16_1(var1);
   }

   public float bridge$getFloat(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getFloatOr$v1_21_5(var1, 0.0F) : this.getFloat$v1_16_1(var1);
   }

   public double bridge$getDouble(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getDoubleOr$v1_21_5(var1, 0.0) : this.getDouble$v1_16_1(var1);
   }

   public short bridge$getShort(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getShortOr$v1_21_5(var1, (short)0) : this.getShort$v1_16_1(var1);
   }

   public boolean bridge$getBoolean(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getBooleanOr$v1_21_5(var1, false) : this.getBoolean$v1_16_1(var1);
   }

   public ORHIICHHOORORCHROCCICIIICCRHHI bridge$getList(String var1, int var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? (ORHIICHHOORORCHROCCICIIICCRHHI)this.getListOrEmpty$v1_21_5(var1)
         : (ORHIICHHOORORCHROCCICIIICCRHHI)this.getList$v1_16_1(var1, var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getCompoundTag(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getCompoundOrEmpty$v1_21_5(
            var1
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getCompound$v1_16_1(var1);
   }

   public void bridge$putString(@NotNull String var1, String var2) {
      this.putString(var1, var2);
   }

   public void bridge$putCompound(
      String var1, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      this.put(var1, (Tag)var2);
   }

   public boolean bridge$contains(String var1, int var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.contains(var1) : this.contains$v1_16_1(var1, var2);
   }

   public boolean bridge$isEmpty() {
      return this.isEmpty();
   }

   public Set<String> bridge$getAllKeys() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.keySet$v1_21_5() : this.getAllKeys$v1_16_1();
   }
}
