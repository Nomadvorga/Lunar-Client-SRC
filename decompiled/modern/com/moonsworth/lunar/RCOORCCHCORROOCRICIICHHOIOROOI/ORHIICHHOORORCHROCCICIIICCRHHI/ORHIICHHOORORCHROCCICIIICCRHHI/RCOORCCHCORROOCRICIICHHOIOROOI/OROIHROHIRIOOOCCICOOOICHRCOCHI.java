package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.util.Date;
import net.minecraft.SharedConstants;
import net.minecraft.SystemReport;
import net.minecraft.WorldVersion;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.world.level.storage.DataVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
@Mixin({SystemReport.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 38
   )
   @Inject(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/SharedConstants;getCurrentVersion$v1_18_1()Lnet/minecraft/WorldVersion;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   private void lunar$setVersionIfTooEarly$v1_18_1(CallbackInfo var1) {
      lunar$setVersionIfTooEarly();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"lambda$new$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/SharedConstants;getCurrentVersion$v1_18_1()Lnet/minecraft/WorldVersion;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   private static void lunar$setVersionIfTooEarly$v26_2(CallbackInfoReturnable<Object> var0) {
      lunar$setVersionIfTooEarly();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Unique
   private static void lunar$setVersionIfTooEarly() {
      if (SharedConstants.CURRENT_VERSION$v1_18_1 == null) {
         SharedConstants.CURRENT_VERSION$v1_18_1 = new WorldVersion() {
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 10,
               max = 29
            )
            public DataVersion getDataVersion$v1_18_1() {
               return DataVersion.newInstance$v1_18_1(0);
            }

            public DataVersion dataVersion$v1_21_6() {
               return DataVersion.newInstance(0, "");
            }

            public String id$v1_21_6() {
               return "";
            }

            public String name$v1_21_6() {
               return "";
            }

            public int protocolVersion$v1_21_6() {
               return 0;
            }

            public int packVersion$v1_21_6(PackType var1) {
               return 0;
            }

            public Date buildTime$v1_21_6() {
               return null;
            }

            public boolean stable$v1_21_6() {
               return false;
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 33
            )
            public PackFormat packVersion$v1_21_9(PackType var1) {
               return PackFormat.of(121, 0);
            }

            public String getId$v1_19_4() {
               return "not set yet";
            }

            public String getName$v1_19_4() {
               return "not set yet";
            }

            public int getProtocolVersion$v1_19_4() {
               return 0;
            }

            public int getPackVersion$v1_19_4(PackType var1) {
               return 0;
            }

            public Date getBuildTime$v1_19_4() {
               return new Date();
            }

            public boolean isStable$v1_19_4() {
               return false;
            }
         };
      }
   }
}
