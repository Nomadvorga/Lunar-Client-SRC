package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.InputStream;
import java.nio.ByteBuffer;

public class RCOORCCHCORROOCRICIICHHOIOROOI extends InputStream {
   protected final ByteBuffer CHOHHRRIOHOICORICICOCHROCIIIRO;

   public RCOORCCHCORROOCRICIICHHOIOROOI(ByteBuffer var1) {
      this.CHOHHRRIOHOICORICICOCHROCIIIRO = var1;
   }

   @Override
   public int available() {
      return this.CHOHHRRIOHOICORICICOCHROCIIIRO.remaining();
   }

   @Override
   public int read() {
      return this.CHOHHRRIOHOICORICICOCHROCIIIRO.hasRemaining() ? this.CHOHHRRIOHOICORICICOCHROCIIIRO.get() & 0xFF : -1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) {
      if (!this.CHOHHRRIOHOICORICICOCHROCIIIRO.hasRemaining()) {
         return -1;
      } else {
         var3 = Math.min(var3, this.CHOHHRRIOHOICORICICOCHROCIIIRO.remaining());
         this.CHOHHRRIOHOICORICICOCHROCIIIRO.get(var1, var2, var3);
         return var3;
      }
   }
}
