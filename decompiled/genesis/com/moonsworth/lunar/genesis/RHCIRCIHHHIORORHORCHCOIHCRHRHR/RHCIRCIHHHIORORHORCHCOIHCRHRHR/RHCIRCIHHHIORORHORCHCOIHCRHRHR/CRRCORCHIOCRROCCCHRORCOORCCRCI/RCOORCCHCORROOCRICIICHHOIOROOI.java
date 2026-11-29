package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@CanIgnoreReturnValue
abstract class RCOORCCHCORROOCRICIICHHOIOROOI extends CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private final ByteBuffer CICOHOIIHHCRCIOIROHHHCHORCHRHC;
   private final int IIOCRIRRHOICOOOOIORHCORHIIIOOO;
   private final int IICORRHOOCORCIROOIIOHRHOHORCCO;

   protected RCOORCCHCORROOCRICIICHHOIOROOI(int var1) {
      this(var1, var1);
   }

   protected RCOORCCHCORROOCRICIICHHOIOROOI(int var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 % var1 == 0
      );
      this.CICOHOIIHHCRCIOIROHHHCHORCHRHC = ByteBuffer.allocate(var2 + 7).order(ByteOrder.LITTLE_ENDIAN);
      this.IIOCRIRRHOICOOOOIORHCORHIIIOOO = var2;
      this.IICORRHOOCORCIROOIIOHRHOHORCCO = var1;
   }

   protected abstract void process(ByteBuffer var1);

   protected void processRemaining(ByteBuffer var1) {
      ((Buffer)var1).position(var1.limit());
      ((Buffer)var1).limit(this.IICORRHOOCORCIROOIIOHRHOHORCCO + 7);

      while (var1.position() < this.IICORRHOOCORCIROOIIOHRHOHORCCO) {
         var1.putLong(0L);
      }

      ((Buffer)var1).limit(this.IICORRHOOCORCIROOIIOHRHOHORCCO);
      ((Buffer)var1).flip();
      this.process(var1);
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH IICORCHRCRCHRIRHCRRORIIRORCHCC(byte[] var1, int var2, int var3) {
      return this.OHOICORIHCIHIRCCHHCIRHIIICOOIH(ByteBuffer.wrap(var1, var2, var3).order(ByteOrder.LITTLE_ENDIAN));
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH OOIOHIROHHHOCIRHHIIIRROOOCHOCR(ByteBuffer var1) {
      ByteOrder var2 = var1.order();

      CIORRIHHOHCOOOHRIIRORCORIIOIRH var3;
      try {
         var1.order(ByteOrder.LITTLE_ENDIAN);
         var3 = this.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1);
      } finally {
         var1.order(var2);
      }

      return var3;
   }

   private CIORRIHHOHCOOOHRIIRORCORIIOIRH OHOICORIHCIHIRCCHHCIRHIIICOOIH(ByteBuffer var1) {
      if (var1.remaining() <= this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.remaining()) {
         this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.put(var1);
         this.munchIfFull();
         return this;
      } else {
         int var2 = this.IIOCRIRRHOICOOOOIORHCORHIIIOOO - this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.position();

         for (int var3 = 0; var3 < var2; var3++) {
            this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.put(var1.get());
         }

         this.munch();

         while (var1.remaining() >= this.IICORRHOOCORCIROOIIOHRHOHORCCO) {
            this.process(var1);
         }

         this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.put(var1);
         return this;
      }
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(byte var1) {
      this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.put(var1);
      this.munchIfFull();
      return this;
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH CIHOHRHCCIIHROIICOIICCHCHRHHOH(short var1) {
      this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.putShort(var1);
      this.munchIfFull();
      return this;
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(char var1) {
      this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.putChar(var1);
      this.munchIfFull();
      return this;
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH OICCHHHCIRCOOIRHCHCORRCHHOIIRR(int var1) {
      this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.putInt(var1);
      this.munchIfFull();
      return this;
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH HIRCICHHOOHHOCOIHHHRIOIORIOCCH(long var1) {
      this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.putLong(var1);
      this.munchIfFull();
      return this;
   }

   @Override
   public final IROORICIORORHHCIRCHOCRHIOOCHHR HIIORIOORORIRHHIHCORIIRICCOHHC() {
      this.munch();
      ((Buffer)this.CICOHOIIHHCRCIOIROHHHCHORCHRHC).flip();
      if (this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.remaining() > 0) {
         this.processRemaining(this.CICOHOIIHHCRCIOIROHHHCHORCHRHC);
         ((Buffer)this.CICOHOIIHHCRCIOIROHHHCHORCHRHC).position(this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.limit());
      }

      return this.HRHOOICRIHOIOORROHROOOHCRCHOOO();
   }

   protected abstract IROORICIORORHHCIRCHOCRHIOOCHHR HRHOOICRIHOIOORROHROOOHCRCHOOO();

   private void munchIfFull() {
      if (this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.remaining() < 8) {
         this.munch();
      }
   }

   private void munch() {
      ((Buffer)this.CICOHOIIHHCRCIOIROHHHCHORCHRHC).flip();

      while (this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.remaining() >= this.IICORRHOOCORCIROOIIOHRHOHORCCO) {
         this.process(this.CICOHOIIHHCRCIOIROHHHCHORCHRHC);
      }

      this.CICOHOIIHHCRCIOIROHHHCHORCHRHC.compact();
   }
}
