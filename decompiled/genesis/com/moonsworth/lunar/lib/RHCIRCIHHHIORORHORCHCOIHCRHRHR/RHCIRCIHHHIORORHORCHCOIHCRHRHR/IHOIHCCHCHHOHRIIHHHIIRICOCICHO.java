package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.UUID;

public class IHOIHCCHCHHOHRIIHHHIIRICOCICHO {
   public static final class CCCRIROROCORHRRIIOCIOHRCROIOHH extends IHOIHCCHCHHOHRIIHHHIIRICOCICHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<String> {
      private static final long HIROIIRHICIIHCCOIOIOOIHCOHIHCR = 1L;

      public CCCRIROROCORHRRIIOCIOHRCROIOHH() {
         this(Object.class);
      }

      private CCCRIROROCORHRRIIOCIOHRCROIOHH(Class<?> var1) {
         super(Object.class);
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII<String> CIHOCRHIICRCOCHOOCHIIIICCHOHHC(Class<?> var1) {
         return this;
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII<String> CCHHRCIHCOHRRRRHCHRCCCROHICHIR(Object var1) {
         return this;
      }

      public String CORIHOICIHRRCRRHHRROHCICCHRRCC(Object var1) {
         return UUID.randomUUID().toString();
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR HIHRHICCIIOCRRHOCIICOIHHRRCIRR(Object var1) {
         return var1 == null ? null : new OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getClass(), null, var1);
      }

      @Override
      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(OORCIIICCRCICIIOORRCHCROCRHCII<?> var1) {
         return var1 instanceof IHOIHCCHCHHOHRIIHHHIIRICOCICHO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
      }
   }

   public abstract static class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends IHOIHCCHCHHOHRIIHHHIIRICOCICHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<Object> {
      private static final long IHRRRCIRCIOHIRCCORROHCCRIRIHOO = 1L;

      protected CIHOHRHCCIIHROIICOIICCHCHRHHOH(Class<?> var1) {
         super(var1);
      }
   }

   public abstract static class ORHIICHHOORORCHROCCICIIICCRHHI extends OORCIIICCRCICIIOORRCHCROCRHCII<Object> {
   }

   public static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends IHOIHCCHCHHOHRIIHHHIIRICOCICHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<Integer> {
      private static final long HOORHRIHOCOHOOOHHRCOOHIIOHCORR = 1L;
      protected transient int OCROCCHIRHOCRCCIIRRIOHRHCRIRHI;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         this(Object.class, -1);
      }

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var1, int var2) {
         super(var1);
         this.OCROCCHIRHOCRCCIIRRIOHRHCRIRHI = var2;
      }

      protected int IRCIOHHCCIOORRIOOHOOICRIICCIHO() {
         return 1;
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII<Integer> CIHOCRHIICRCOCHOOCHIIIICCHOHHC(Class<?> var1) {
         return this.IRHCIOOIOHIOHHHCHRRORCROCCHIHC == var1
            ? this
            : new IHOIHCCHCHHOHRIIHHHIIRICOCICHO.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, this.OCROCCHIRHOCRCCIIRRIOHRHCRIRHI);
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII<Integer> CCHHRCIHCOHRRRRHCHRCCCROHICHIR(Object var1) {
         return new IHOIHCCHCHHOHRIIHHHIIRICOCICHO.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.IRHCIOOIOHIOHHHCHRRORCROCCHIHC, this.IRCIOHHCCIOORRIOOHOOICRIICCIHO());
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR HIHRHICCIIOCRRHOCIICOIHHRRCIRR(Object var1) {
         return var1 == null
            ? null
            : new OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getClass(), this.IRHCIOOIOHIOHHHCHRRORCROCCHIHC, var1);
      }

      public Integer RRCCROIRHCOICCOCCHOIHHOOHHCRCO(Object var1) {
         if (var1 == null) {
            return null;
         } else {
            int var2 = this.OCROCCHIRHOCRCCIIRRIOHRHCRIRHI++;
            return var2;
         }
      }
   }

   public static final class RCOORCCHCORROOCRICIICHHOIOROOI extends IHOIHCCHCHHOHRIIHHHIIRICOCICHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<UUID> {
      private static final long CHCORCOROICOHOOHRRHOIIHHRRRICI = 1L;

      public RCOORCCHCORROOCRICIICHHOIOROOI() {
         this(Object.class);
      }

      private RCOORCCHCORROOCRICIICHHOIOROOI(Class<?> var1) {
         super(Object.class);
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII<UUID> CIHOCRHIICRCOCHOOCHIIIICCHOHHC(Class<?> var1) {
         return this;
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII<UUID> CCHHRCIHCOHRRRRHCHRCCCROHICHIR(Object var1) {
         return this;
      }

      public UUID HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(Object var1) {
         return UUID.randomUUID();
      }

      @Override
      public OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR HIHRHICCIIOCRRHOCIICOIHHRRCIRR(Object var1) {
         return var1 == null ? null : new OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getClass(), null, var1);
      }

      @Override
      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(OORCIIICCRCICIIOORRCHCROCRHCII<?> var1) {
         return var1.getClass() == this.getClass();
      }
   }

   private abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T> extends OORCIIICCRCICIIOORRCHCROCRHCII<T> {
      protected final Class<?> IRHCIOOIOHIOHHHCHRRORCROCCHIHC;

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var1) {
         this.IRHCIOOIOHIOHHHCHRRORCROCCHIHC = var1;
      }

      @Override
      public final Class<?> ROOIROOHRHOORRCHOIHRICRICCRRIO() {
         return this.IRHCIOOIOHIOHHHCHRRORCROCCHIHC;
      }

      @Override
      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(OORCIIICCRCICIIOORRCHCROCRHCII<?> var1) {
         return var1.getClass() == this.getClass() && var1.ROOIROOHRHOORRCHOIHRICRICCRRIO() == this.IRHCIOOIOHIOHHHCHRRORCROCCHIHC;
      }

      @Override
      public abstract T CCRICORORHHCICOOOHOHCIORIOORHR(Object var1);
   }
}
