package com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH;

import org.objectweb.asm.Type;

public interface CRROROCORRCIRRHIIORHICIRIHICIH {
   String getDescriptor();

   default int getOpcode(int var1) {
      return Type.getType(this.getDescriptor()).getOpcode(var1);
   }

   default int getSize() {
      return Type.getType(this.getDescriptor()).getSize();
   }
}
