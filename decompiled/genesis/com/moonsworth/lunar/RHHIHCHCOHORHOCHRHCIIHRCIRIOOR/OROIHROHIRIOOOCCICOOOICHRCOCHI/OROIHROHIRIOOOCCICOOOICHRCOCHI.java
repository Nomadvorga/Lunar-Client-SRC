package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import lombok.Generated;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private transient ORHIICHHOORORCHROCCICIIICCRHHI RRRIOHHIHHRROOICHHCCIRRORCROIR = null;
   @SerializedName("id")
   private String id;
   @SerializedName("javaVersion")
   private JsonObject COHOHIHOHCHCRHCCHOORRRCRHHCCII;
   @SerializedName("assetIndex")
   private com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHIRCOIORRRCCRIOOHHIOOCORIOHII;
   @SerializedName("mainClass")
   private String mainClass;
   @SerializedName("type")
   private String type;
   @SerializedName("time")
   private String OOROCCOHCOHRHICCCCIICIHRHOIIIC;
   @SerializedName("releaseTime")
   private String OIRIORCHOIIIRHRHIIRIICHRHIIHHO;
   @SerializedName("downloads")
   private Map<String, OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> RCCOICCHHRICHHIROOHRHOIHHHRHIC;

   @Generated
   public ORHIICHHOORORCHROCCICIIICCRHHI HRIRRCCOCIRIHOOIHHOHCCRCHIIOCO() {
      return this.RRRIOHHIHHRROOICHHCCIRRORCROIR;
   }

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public JsonObject RCHCIICIOCCRHRICOOCIOROOHRCIOR() {
      return this.COHOHIHOHCHCRHCCHOORRRCRHHCCII;
   }

   @Generated
   public com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR HORCOIRRRRCCCHOHIOHIOCOROIOOHC() {
      return this.RHIRCOIORRRCCRIOOHHIOOCORIOHII;
   }

   @Generated
   public String getMainClass() {
      return this.mainClass;
   }

   @Generated
   public String getType() {
      return this.type;
   }

   @Generated
   public String RHCIIHRIHCOCICIROIROICHCIOORIH() {
      return this.OOROCCOHCOHRHICCCCIICIHRHOIIIC;
   }

   @Generated
   public String HHIHOOCCIRRHIROROROIHRHOCIIIOC() {
      return this.OIRIORCHOIIIRHRHIIRIICHRHIIHHO;
   }

   @Generated
   public Map<String, OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> CORCROROOCHRRCCIOOHHROIRHOIIIC() {
      return this.RCCOICCHHRICHHIROOHRHOIHHHRHIC;
   }

   @Generated
   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      this.RRRIOHHIHHRROOICHHCCIRRORCROIR = var1;
   }

   @Generated
   public void setId(String var1) {
      this.id = var1;
   }

   @Generated
   public void RHCCCOROCRCCHHHOROOIRCIIIIRCHO(JsonObject var1) {
      this.COHOHIHOHCHCRHCCHOORRRCRHHCCII = var1;
   }

   @Generated
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      this.RHIRCOIORRRCCRIOOHHIOOCORIOHII = var1;
   }

   @Generated
   public void OHCCHHOCCRHRIHICHRRCCIHHCROHRO(String var1) {
      this.mainClass = var1;
   }

   @Generated
   public void setType(String var1) {
      this.type = var1;
   }

   @Generated
   public void HHIHIRORIRRCHHOIOIRRICRIRIHORI(String var1) {
      this.OOROCCOHCOHRHICCCCIICIHRHOIIIC = var1;
   }

   @Generated
   public void HRCCRRHIRROIOHRIOIICCOOICIIOCC(String var1) {
      this.OIRIORCHOIIIRHRHIIRIICHRHIIHHO = var1;
   }

   @Generated
   public void COHRCOHIIRHHOHOOICIHHHRIRRCHCI(Map<String, OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1) {
      this.RCCOICCHHRICHHIROOHRHOIHHHRHIC = var1;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI var2)) {
         return false;
      } else if (!var2.canEqual(this)) {
         return false;
      } else {
         String var3 = this.getId();
         String var4 = var2.getId();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            JsonObject var5 = this.RCHCIICIOCCRHRICOOCIOROOHRCIOR();
            JsonObject var6 = var2.RCHCIICIOCCRHRICOOCIOROOHRCIOR();
            if (var5 == null ? var6 == null : var5.equals(var6)) {
               com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = this.HORCOIRRRRCCCHOHIOHIOCOROIOOHC();
               com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = var2.HORCOIRRRRCCCHOHIOHIOCOROIOOHC();
               if (var7 == null ? var8 == null : var7.equals(var8)) {
                  String var9 = this.getMainClass();
                  String var10 = var2.getMainClass();
                  if (var9 == null ? var10 == null : var9.equals(var10)) {
                     String var11 = this.getType();
                     String var12 = var2.getType();
                     if (var11 == null ? var12 == null : var11.equals(var12)) {
                        String var13 = this.RHCIIHRIHCOCICIROIROICHCIOORIH();
                        String var14 = var2.RHCIIHRIHCOCICIROIROICHCIOORIH();
                        if (var13 == null ? var14 == null : var13.equals(var14)) {
                           String var15 = this.HHIHOOCCIRRHIROROROIHRHOCIIIOC();
                           String var16 = var2.HHIHOOCCIRRHIROROROIHRHOCIIIOC();
                           if (var15 == null ? var16 == null : var15.equals(var16)) {
                              Map var17 = this.CORCROROOCHRRCCIOOHHROIRHOIIIC();
                              Map var18 = var2.CORCROROOCHRRCCIOOHHROIRHOIIIC();
                              return var17 == null ? var18 == null : var17.equals(var18);
                           } else {
                              return false;
                           }
                        } else {
                           return false;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      String var3 = this.getId();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      JsonObject var4 = this.RCHCIICIOCCRHRICOOCIOROOHRCIOR();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = this.HORCOIRRRRCCCHOHIOHIOCOROIOOHC();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      String var6 = this.getMainClass();
      var2 = var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      String var7 = this.getType();
      var2 = var2 * 59 + (var7 == null ? 43 : var7.hashCode());
      String var8 = this.RHCIIHRIHCOCICIROIROICHCIOORIH();
      var2 = var2 * 59 + (var8 == null ? 43 : var8.hashCode());
      String var9 = this.HHIHOOCCIRRHIROROROIHRHOCIIIOC();
      var2 = var2 * 59 + (var9 == null ? 43 : var9.hashCode());
      Map var10 = this.CORCROROOCHRRCCIOOHHROIRHOIIIC();
      return var2 * 59 + (var10 == null ? 43 : var10.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "ResolvedVersion(parent="
         + this.HRIRRCCOCIRIHOOIHHOHCCRCHIIOCO()
         + ", id="
         + this.getId()
         + ", javaVersion="
         + this.RCHCIICIOCCRHRICOOCIOROOHRCIOR()
         + ", assetIndex="
         + this.HORCOIRRRRCCCHOHIOHIOCOROIOOHC()
         + ", mainClass="
         + this.getMainClass()
         + ", type="
         + this.getType()
         + ", time="
         + this.RHCIIHRIHCOCICIROIROICHCIOORIH()
         + ", releaseTime="
         + this.HHIHOOCCIRRHIROROROIHRHOCIIIOC()
         + ", downloads="
         + this.CORCROROOCHRRCCIOOHHROIRHOIIIC()
         + ")";
   }

   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      @SerializedName("sha1")
      private String RRCOOORHHHRHHCCORROHCCHOHOHHHO;
      @SerializedName("url")
      private String url;

      @Generated
      public String CRRIHHHCIOICIOCOHORIROOHCCCIIC() {
         return this.RRCOOORHHHRHHCCORROHCCHOHOHHHO;
      }

      @Generated
      public String getUrl() {
         return this.url;
      }

      @Generated
      public void IHCCRORCROIHROHCIOOIHIHIRRIHRO(String var1) {
         this.RRCOOORHHHRHHCCORROHCCHOHOHHHO = var1;
      }

      @Generated
      public void setUrl(String var1) {
         this.url = var1;
      }

      @Generated
      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2)) {
            return false;
         } else {
            String var3 = this.CRRIHHHCIOICIOCOHORIROOHCCCIIC();
            String var4 = var2.CRRIHHHCIOICIOCOHORIROOHCCCIIC();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               String var5 = this.getUrl();
               String var6 = var2.getUrl();
               return var5 == null ? var6 == null : var5.equals(var6);
            } else {
               return false;
            }
         }
      }

      @Generated
      @Override
      public int hashCode() {
         byte var1 = 59;
         int var2 = 1;
         String var3 = this.CRRIHHHCIOICIOCOHORIROOHCCCIIC();
         var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
         String var4 = this.getUrl();
         return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      }

      @Generated
      @Override
      public String toString() {
         return "ResolvedVersion.DownloadInfo(sha1=" + this.CRRIHHHCIOICIOCOHORIROOHCCCIIC() + ", url=" + this.getUrl() + ")";
      }
   }
}
