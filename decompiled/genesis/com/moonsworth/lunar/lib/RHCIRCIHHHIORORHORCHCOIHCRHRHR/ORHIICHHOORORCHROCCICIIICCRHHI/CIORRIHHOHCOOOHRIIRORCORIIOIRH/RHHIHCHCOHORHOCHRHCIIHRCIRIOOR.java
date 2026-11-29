package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.OutputStream;
import java.nio.ByteBuffer;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends OutputStream {
   protected final ByteBuffer RCRRICROCCROHOHRRHRCOROOHOHOCH;

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(ByteBuffer var1) {
      this.RCRRICROCCROHOHRRHRCOROOHOHOCH = var1;
   }

   @Override
   public void write(int var1) {
      this.RCRRICROCCROHOHRRHRCOROOHOHOCH.put((byte)var1);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) {
      this.RCRRICROCCROHOHRRHRCOROOHOHOCH.put(var1, var2, var3);
   }
}
