package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.Pack.PackConstructor_v1_16_1;
import net.minecraft.server.packs.repository.Pack.PackConstructor_v1_16_5;
import net.minecraft.server.packs.repository.Pack.Position;
import net.minecraft.world.level.validation.DirectoryValidator;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends FolderRepositorySource {
   public static Map<Path, List<String>> IOCHHRCHOOHOOIRCHRICCIOCRRRICO = null;
   private final Path root;
   private final Function<Path, FolderRepositorySource> CRCCHIIOIHCRIRIOHROOIOROIHOIRC;

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(File var1, PackSource var2) {
      super(var1, var2);
      this.root = Objects.requireNonNull(var1.toPath());
      this.CRCCHIIOIHCRIRIOHROOIOROIHOIRC = var1x -> new FolderRepositorySource(var1x.toFile(), var2);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 18
   )
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Path var1, PackType var2, PackSource var3) {
      super(var1, var2, var3);
      this.root = Objects.requireNonNull(var1);
      this.CRCCHIIOIHCRIRIOHROOIOROIHOIRC = var2x -> new FolderRepositorySource(var2x, var2, var3);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Path var1, PackType var2, PackSource var3, DirectoryValidator var4) {
      super(var1, var2, var3, var4);
      this.root = Objects.requireNonNull(var1);
      this.CRCCHIIOIHCRIRIOHROOIOROIHOIRC = var3x -> new FolderRepositorySource(var3x, var2, var3, var4);
   }

   private void IORHHOIRIROCHCOHORCOIIHIHCICCR(final Consumer<FolderRepositorySource> var1) {
      if (!Files.isDirectory(this.root)) {
         Files.createDirectories(this.root);
      }

      if (IOCHHRCHOOHOOIRCHRICCIOCRRRICO == null) {
         Files.walkFileTree(this.root, new SimpleFileVisitor<Path>() {
            public FileVisitResult preVisitDirectory(Path var1x, BasicFileAttributes var2) {
               if (Files.isRegularFile(var1x.resolve("pack.mcmeta")) && !Files.isSameFile(var1x, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.root)) {
                  return FileVisitResult.SKIP_SUBTREE;
               } else {
                  var1.accept(RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CRCCHIIOIHCRIRIOHROOIOROIHOIRC.apply(var1x));
                  return FileVisitResult.CONTINUE;
               }
            }
         });
      } else {
         for (Entry var3 : IOCHHRCHOOHOOIRCHRICCIOCRRRICO.entrySet()) {
            Path var4 = (Path)var3.getKey();
            List var5 = (List)var3.getValue();
            FolderRepositorySource var6 = this.CRCCHIIOIHCRIRIOHROOIOROIHOIRC.apply(var4);
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6)
               .bridge$setPackFilters(var5);
            var1.accept(var6);
         }
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   public <T extends Pack> void loadPacks$v1_16_1(Consumer<T> var1, PackConstructor_v1_16_1<T> var2) {
      try {
         this.IORHHOIRIROCHCOHORCOIIHIHCICCR(
            var3 -> {
               Consumer var4x = var2xx -> {
                  var1.accept(var2xx);
                  if (var2xx instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3x
                     )
                   {
                     var3x.bridge$setParentDir(var3.folder$v1_16_1.toPath());
                  }
               };
               List var5 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3)
                  .bridge$getPackFilters();
               if (var5 == null) {
                  var3.loadPacks$v1_16_1(var4x, var2);
               } else {
                  this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4x, var2, var5);
               }
            }
         );
      } catch (IOException var4) {
         var4.printStackTrace();
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 14
   )
   public void loadPacks$v1_16_5(Consumer<Pack> var1, PackConstructor_v1_16_5 var2) {
      try {
         this.IORHHOIRIROCHCOHORCOIIHIHCICCR(
            var3 -> {
               Consumer var4x = var2xx -> {
                  var1.accept(var2xx);
                  if (var2xx instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3x
                     )
                   {
                     var3x.bridge$setParentDir(var3.folder$v1_16_1.toPath());
                  }
               };
               List var5 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3)
                  .bridge$getPackFilters();
               if (var5 == null) {
                  var3.loadPacks$v1_16_5(var4x, var2);
               } else {
                  this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4x, var2, var5);
               }
            }
         );
      } catch (IOException var4) {
         var4.printStackTrace();
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   public void loadPacks$v1_19_3(Consumer<Pack> var1) {
      try {
         this.IORHHOIRIROCHCOHORCOIIHIHCICCR(
            var1x -> var1x.loadPacks$v1_19_3(
                  var2 -> {
                     var1.accept(var2);
                     if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3x
                        )
                      {
                        var3x.bridge$setParentDir(var1x.folder$v1_19_3);
                     }
                  }
               )
         );
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   private <T extends Pack> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      FolderRepositorySource var1, Consumer<T> var2, PackConstructor_v1_16_1<T> var3, List<String> var4
   ) {
      for (String var6 : var4) {
         File var7 = new File(var1.folder$v1_16_1, var6.replaceFirst("file/", ""));
         if (var7.exists()) {
            Pack var8 = Pack.create$v1_16_1(
               var6,
               false,
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this)
                  .bridge$createSupplier$v1_16_1(var7),
               var3,
               Position.TOP,
               this.packSource
            );
            if (var8 != null) {
               var2.accept(var8);
            }
         }
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 14
   )
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(FolderRepositorySource var1, Consumer<Pack> var2, PackConstructor_v1_16_5 var3, List<String> var4) {
      for (String var6 : var4) {
         File var7 = new File(var1.folder$v1_16_1, var6.replaceFirst("file/", ""));
         if (var7.exists()) {
            Pack var8 = Pack.create$v1_16_5(
               var6,
               false,
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this)
                  .bridge$createSupplier$v1_16_1(var7),
               var3,
               Position.TOP,
               this.packSource
            );
            if (var8 != null) {
               var2.accept(var8);
            }
         }
      }
   }
}
