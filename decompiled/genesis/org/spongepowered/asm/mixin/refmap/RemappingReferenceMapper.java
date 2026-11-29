package org.spongepowered.asm.mixin.refmap;

import java.util.HashMap;
import java.util.Map;
import org.spongepowered.asm.logging.ILogger;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.extensibility.IRemapper;
import org.spongepowered.asm.mixin.injection.struct.MemberInfo;
import org.spongepowered.asm.service.MixinService;

public final class RemappingReferenceMapper implements IClassReferenceMapper, IReferenceMapper {
   private static final ILogger logger = MixinService.getService().getLogger("mixin");
   private final IReferenceMapper refMap;
   private final IRemapper remapper;
   private final Map<String, String> mappedReferenceCache = new HashMap<>();

   private RemappingReferenceMapper(MixinEnvironment var1, IReferenceMapper var2) {
      this.refMap = var2;
      this.remapper = var1.getRemappers();
      logger.debug("Remapping refMap {} using remapper chain", var2.getResourceName());
   }

   @Override
   public boolean isDefault() {
      return this.refMap.isDefault();
   }

   @Override
   public String getResourceName() {
      return this.refMap.getResourceName();
   }

   @Override
   public String getStatus() {
      return this.refMap.getStatus();
   }

   @Override
   public String getContext() {
      return this.refMap.getContext();
   }

   @Override
   public void setContext(String var1) {
      this.refMap.setContext(var1);
   }

   @Override
   public String remap(String var1, String var2) {
      return this.remapWithContext(this.getContext(), var1, var2);
   }

   @Override
   public String remapWithContext(String var1, String var2, String var3) {
      if (var3.isEmpty()) {
         return var3;
      } else {
         String var4 = this.refMap.remapWithContext(var1, var2, var3);
         String var5 = this.mappedReferenceCache.get(var4);
         if (var5 != null) {
            return var5;
         } else {
            MemberInfo var6 = MemberInfo.parse(var4, null).remapUsing(this.remapper);
            String var7 = var6 != null ? var6.toString() : var4;
            this.mappedReferenceCache.put(var4, var7);
            return var7;
         }
      }
   }

   public static IReferenceMapper of(MixinEnvironment var0, IReferenceMapper var1) {
      return (IReferenceMapper)(!var1.isDefault() ? new RemappingReferenceMapper(var0, var1) : var1);
   }

   @Override
   public String remapClassName(String var1, String var2) {
      return this.remapClassNameWithContext(this.getContext(), var1, var2);
   }

   @Override
   public String remapClassNameWithContext(String var1, String var2, String var3) {
      String var4;
      if (this.refMap instanceof IClassReferenceMapper) {
         var4 = ((IClassReferenceMapper)this.refMap).remapClassNameWithContext(var1, var2, var3);
      } else {
         var4 = this.refMap.remapWithContext(var1, var2, var3);
      }

      return this.remapper.map(var4.replace('.', '/'));
   }
}
