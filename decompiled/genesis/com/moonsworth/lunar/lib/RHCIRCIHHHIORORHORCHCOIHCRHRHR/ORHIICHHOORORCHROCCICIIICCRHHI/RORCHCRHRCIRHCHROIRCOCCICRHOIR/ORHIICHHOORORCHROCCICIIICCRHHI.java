package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import java.io.Serializable;
import java.util.Objects;

public final class ORHIICHHOORORCHROCCICIIICCRHHI implements Serializable {
   private static final long IHCOHICHRIHCHRIRIRCRCRHRHOROHO = 1L;
   protected final Class<?> OHHHIROIRCHOIHCCHOIOIOHHIOCIIH;
   protected final int RIHIRRHRCIOCRRHIRROHROIROIOOCC;
   protected String ORRIIICOIORIORIROHORCIRRHOOIRR;

   public ORHIICHHOORORCHROCCICIIICCRHHI(Class<?> var1) {
      this(var1, null);
   }

   public ORHIICHHOORORCHROCCICIIICCRHHI(Class<?> var1, String var2) {
      this.OHHHIROIRCHOIHCCHOIOIOHHIOCIIH = var1;
      this.RIHIRRHRCIOCRRHIRROHROIROIOOCC = var1.getName().hashCode() + (var2 == null ? 0 : var2.hashCode());
      this.setName(var2);
   }

   public Class<?> getType() {
      return this.OHHHIROIRCHOIHCCHOIOIOHHIOCIIH;
   }

   public String getName() {
      return this.ORRIIICOIORIORIROHORCIRRHOOIRR;
   }

   public void setName(String var1) {
      this.ORRIIICOIORIORIROHORCIRRHOOIRR = var1 != null && !var1.isEmpty() ? var1 : null;
   }

   public boolean hasName() {
      return this.ORRIIICOIORIORIROHORCIRRHOOIRR != null;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (var1.getClass() != this.getClass()) {
         return false;
      } else {
         ORHIICHHOORORCHROCCICIIICCRHHI var2 = (ORHIICHHOORORCHROCCICIIICCRHHI)var1;
         return this.OHHHIROIRCHOIHCCHOIOIOHHIOCIIH == var2.OHHHIROIRCHOIHCCHOIOIOHHIOCIIH
            && Objects.equals(this.ORRIIICOIORIORIROHORCIRRHOOIRR, var2.ORRIIICOIORIORIROHORCIRRHOOIRR);
      }
   }

   @Override
   public int hashCode() {
      return this.RIHIRRHRCIOCRRHIRROHROIROIOOCC;
   }

   @Override
   public String toString() {
      return "[NamedType, class "
         + this.OHHHIROIRCHOIHCCHOIOIOHHIOCIIH.getName()
         + ", name: "
         + (this.ORRIIICOIORIORIROHORCIRRHOOIRR == null ? "null" : "'" + this.ORRIIICOIORIORIROHORCIRRHOOIRR + "'")
         + "]";
   }
}
