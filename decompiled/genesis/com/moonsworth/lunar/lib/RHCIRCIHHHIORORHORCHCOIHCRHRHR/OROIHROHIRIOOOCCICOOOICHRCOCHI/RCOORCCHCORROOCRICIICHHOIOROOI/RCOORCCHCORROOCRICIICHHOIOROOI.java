package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.DataOutput;
import java.io.OutputStream;

public class RCOORCCHCORROOCRICIICHHOIOROOI extends OutputStream {
   protected final DataOutput HIOCHHCOHORHCCHROOCOOHCRHICHRR;

   public RCOORCCHCORROOCRICIICHHOIOROOI(DataOutput var1) {
      this.HIOCHHCOHORHCCHROOCOOHCRHICHRR = var1;
   }

   @Override
   public void write(int var1) {
      this.HIOCHHCOHORHCCHROOCOOHCRHICHRR.write(var1);
   }

   @Override
   public void write(byte[] var1) {
      this.HIOCHHCOHORHCCHROOCOOHCRHICHRR.write(var1, 0, var1.length);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) {
      this.HIOCHHCOHORHCCHROOCOOHCRHICHRR.write(var1, var2, var3);
   }
}
