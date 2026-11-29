package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Optional;
import org.cadixdev.lorenz.io.MappingFormat;
import org.cadixdev.lorenz.io.MappingsReader;
import org.cadixdev.lorenz.io.MappingsWriter;

public class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   public static MappingFormat RCIIRORIHROCIOCOICHOHCCIRRRICC = new MappingFormat() {
      @Override
      public MappingsReader createReader(InputStream var1) {
         return new RCOORCCHCORROOCRICIICHHOIOROOI(var1);
      }

      @Override
      public MappingsWriter createWriter(OutputStream var1) {
         return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
      }

      @Override
      public Optional<String> getStandardFileExtension() {
         return Optional.of("kin");
      }
   };
}
