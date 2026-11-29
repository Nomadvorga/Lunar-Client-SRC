package com.moonsworth.lunar.ichor.util;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private ClassNode classNode;
   private byte[] RRCRCIOIRCIHOHICIRRORIRCORCOOH;
   private String className;

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(byte[] var1) {
      this.RRCRCIOIRCIHOHICIRRORIRCORCOOH = var1;
      ClassReader var2 = new ClassReader(this.RRCRCIOIRCIHOHICIRRORIRCORCOOH);
      this.className = var2.readClass(var2.header + 2, new char[var2.getMaxStringLength()]);
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(ClassNode var1) {
      this.classNode = var1;
   }

   public ClassNode getClassNode() {
      if (this.classNode == null) {
         throw new IllegalStateException("Trying to get class node too early");
      } else {
         return this.classNode;
      }
   }

   public byte[] getClassBytes() {
      if (this.RRCRCIOIRCIHOHICIRRORIRCORCOOH == null) {
         throw new IllegalStateException("Trying to get class node too late");
      } else {
         return this.RRCRCIOIRCIHOHICIRRORIRCORCOOH;
      }
   }

   public boolean CRIOCCHCRCRHICRHCIRRRHRRICOROR() {
      return this.classNode != null;
   }

   public void HORHHICRICRIRORRRICCCOOHOHHIHI(ClassNode var1) {
      this.classNode = var1;
      this.RRCRCIOIRCIHOHICIRRORIRCORCOOH = null;
      this.className = null;
   }

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(byte[] var1, String var2) {
      this.RRCRCIOIRCIHOHICIRRORIRCORCOOH = var1;
      this.className = var2;
      this.classNode = null;
   }

   public void RRCRCCCOHORHHIIOHCIRCHORIIHOCI(int var1) {
      if (this.RRCRCIOIRCIHOHICIRRORIRCORCOOH == null) {
         throw new IllegalStateException("Trying to parse class node too late");
      } else {
         this.classNode = RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.RRCRCIOIRCIHOHICIRRORIRCORCOOH, var1);
         this.RRCRCIOIRCIHOHICIRRORIRCORCOOH = null;
         this.className = null;
      }
   }

   public String getClassName() {
      return this.className == null ? this.classNode.name : this.className;
   }
}
