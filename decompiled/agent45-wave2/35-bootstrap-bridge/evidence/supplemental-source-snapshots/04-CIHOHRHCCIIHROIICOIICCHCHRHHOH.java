package com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import org.objectweb.asm.tree.ClassNode;

public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   ClassNode transformClassNode(CRRCORCHIOCRROCCCHRORCOORCCRCI var1, String var2, String var3, @Nullable ClassNode var4);

   default void HCIRROOCRRCOOOHIHHHHCRCCICHROI(List<String> var1) {
      this.registerMixins(var1, true);
   }

   void registerMixins(List<String> var1, boolean var2);

   void setMixinDecorations(List<String> var1, Map<String, Object> var2);

   void gotoDefaultPhase();

   Set<String> getMixinAndTargetClasses();

   Set<String> getSyntheticClasses();

   void audit(ClassLoader var1);

   Map<String, byte[]> getExtraClassDefinitions();

   void reselectMixins();
}
