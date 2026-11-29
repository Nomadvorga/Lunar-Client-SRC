package com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.launchwrapper.Launch;
import org.spongepowered.asm.service.IGlobalPropertyService;
import org.spongepowered.asm.service.IPropertyKey;

public class RCOORCCHCORROOCRICIICHHOIOROOI implements IGlobalPropertyService {
   private final Map<String, Object> blackboard;

   public RCOORCCHCORROOCRICIICHHOIOROOI() {
      if (this.getClass().getClassLoader() instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI) {
         this.blackboard = new HashMap<>();
      } else {
         this.blackboard = Launch.blackboard;
      }
   }

   @Override
   public IPropertyKey resolveKey(String var1) {
      return new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @Override
   public <T> T getProperty(IPropertyKey var1) {
      return (T)this.blackboard.get(var1.toString());
   }

   @Override
   public void setProperty(IPropertyKey var1, Object var2) {
      this.blackboard.put(var1.toString(), var2);
   }

   @Override
   public <T> T getProperty(IPropertyKey var1, T var2) {
      return (T)this.blackboard.getOrDefault(var1.toString(), var2);
   }

   @Override
   public String getPropertyString(IPropertyKey var1, String var2) {
      return this.getProperty(var1, var2);
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements IPropertyKey {
      private final String ROROHRHIHHHICHHHRRORCICCORCICI;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1) {
         this.ROROHRHIHHHICHHHRRORCICCORCICI = var1;
      }

      @Override
      public String toString() {
         return this.ROROHRHIHHHICHHHRRORCICCORCICI;
      }
   }
}
