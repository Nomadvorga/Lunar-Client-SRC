package org.spongepowered.asm.util;

import java.util.Objects;
import org.objectweb.asm.tree.MethodNode;

public final class NameAndDesc {
   public final String name;
   public final String desc;

   public NameAndDesc(String var1, String var2) {
      this.name = var1;
      this.desc = var2;
   }

   public NameAndDesc(MethodNode var1) {
      this(var1.name, var1.desc);
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof NameAndDesc)) {
         return false;
      } else {
         NameAndDesc var2 = (NameAndDesc)var1;
         return Objects.equals(this.name, var2.name) && Objects.equals(this.desc, var2.desc);
      }
   }

   @Override
   public int hashCode() {
      return this.name.hashCode() * 31 + this.desc.hashCode();
   }

   @Override
   public String toString() {
      return this.name + ' ' + this.desc;
   }
}
