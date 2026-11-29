package org.spongepowered.tools.obfuscation;

import org.spongepowered.asm.mixin.extensibility.IRemapper;
import org.spongepowered.asm.mixin.injection.struct.MemberInfo;
import org.spongepowered.asm.obfuscation.mapping.common.MappingField;
import org.spongepowered.asm.obfuscation.mapping.common.MappingMethod;
import org.spongepowered.tools.obfuscation.interfaces.IObfuscationDataProvider;

class ObfuscationEnvironmentRemapper implements IRemapper {
   private final ObfuscationEnvironment env;
   private final IObfuscationDataProvider dataProvider;

   public ObfuscationEnvironmentRemapper(ObfuscationEnvironment var1, IObfuscationDataProvider var2) {
      this.env = var1;
      this.dataProvider = var2;
   }

   @Override
   public String mapMethodName(String var1, String var2, String var3) {
      MappingMethod var4 = this.dataProvider.getObfMethodRecursive(new MemberInfo(var2, var1, var3)).get(this.env.getType());
      return var4 != null ? var4.getSimpleName() : var2;
   }

   @Override
   public String mapFieldName(String var1, String var2, String var3) {
      MappingField var4 = this.dataProvider.getObfFieldRecursive(new MemberInfo(var2, var1, var3)).get(this.env.getType());
      return var4 != null ? var4.getSimpleName() : var2;
   }

   @Override
   public String map(String var1) {
      String var2 = this.dataProvider.getObfClass(var1).get(this.env.getType());
      return var2 != null ? var2 : var1;
   }

   @Override
   public String unmap(String var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public String mapDesc(String var1) {
      return this.env.remapDescriptor(var1);
   }

   @Override
   public String unmapDesc(String var1) {
      throw new UnsupportedOperationException();
   }
}
