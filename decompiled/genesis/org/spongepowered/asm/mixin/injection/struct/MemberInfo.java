package org.spongepowered.asm.mixin.injection.struct;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.spongepowered.asm.mixin.FabricUtil;
import org.spongepowered.asm.mixin.extensibility.IRemapper;
import org.spongepowered.asm.mixin.injection.selectors.ElementNode;
import org.spongepowered.asm.mixin.injection.selectors.ISelectorContext;
import org.spongepowered.asm.mixin.injection.selectors.ITargetSelector;
import org.spongepowered.asm.mixin.injection.selectors.ITargetSelectorConstructor;
import org.spongepowered.asm.mixin.injection.selectors.ITargetSelectorRemappable;
import org.spongepowered.asm.mixin.injection.selectors.MatchResult;
import org.spongepowered.asm.mixin.throwables.MixinException;
import org.spongepowered.asm.obfuscation.mapping.IMapping;
import org.spongepowered.asm.obfuscation.mapping.common.MappingField;
import org.spongepowered.asm.obfuscation.mapping.common.MappingMethod;
import org.spongepowered.asm.util.Bytecode;
import org.spongepowered.asm.util.Quantifier;
import org.spongepowered.asm.util.SignaturePrinter;
import org.spongepowered.asm.util.asm.ASM;
import org.spongepowered.include.com.google.common.base.Strings;

public final class MemberInfo implements ITargetSelectorConstructor, ITargetSelectorRemappable {
   private static final Pattern PARSER = Pattern.compile("(?<root>.*?\\S)\\s+->(?<nextDepth>\\{.*?}|\\S*)\\s+(?<next>\\S.*)");
   private static final Quantifier DEFAULT_DEPTH = new Quantifier(1, 1);
   private final String owner;
   private final String name;
   private final String desc;
   private final Quantifier matches;
   private final boolean forceField;
   private final String input;
   private final MemberInfo next;
   private Quantifier nextDepth = DEFAULT_DEPTH;

   public MemberInfo(String var1, Quantifier var2) {
      this(var1, null, var2);
   }

   public MemberInfo(String var1, String var2, Quantifier var3) {
      this(var1, var2, null, var3);
   }

   public MemberInfo(String var1, String var2, String var3) {
      this(var1, var2, var3, Quantifier.DEFAULT);
   }

   public MemberInfo(String var1, String var2, String var3, Quantifier var4) {
      this(var1, var2, var3, var4, null, DEFAULT_DEPTH, null);
   }

   public MemberInfo(AbstractInsnNode var1) {
      this.matches = Quantifier.DEFAULT;
      this.forceField = false;
      this.input = null;
      this.next = null;
      if (var1 instanceof MethodInsnNode) {
         MethodInsnNode var2 = (MethodInsnNode)var1;
         this.owner = var2.owner;
         this.name = var2.name;
         this.desc = var2.desc;
      } else {
         if (!(var1 instanceof FieldInsnNode)) {
            throw new IllegalArgumentException("insn must be an instance of MethodInsnNode or FieldInsnNode");
         }

         FieldInsnNode var3 = (FieldInsnNode)var1;
         this.owner = var3.owner;
         this.name = var3.name;
         this.desc = var3.desc;
      }
   }

   public MemberInfo(IMapping<?> var1) {
      this.owner = var1.getOwner();
      this.name = var1.getSimpleName();
      this.desc = var1.getDesc();
      this.matches = Quantifier.SINGLE;
      this.forceField = var1.getType() == IMapping.Type.FIELD;
      this.input = null;
      this.next = null;
   }

   private MemberInfo(MemberInfo var1, MappingMethod var2, boolean var3) {
      this.owner = var3 ? var2.getOwner() : var1.owner;
      this.name = var2.getSimpleName();
      this.desc = var2.getDesc();
      this.matches = var1.matches;
      this.forceField = false;
      this.input = null;
      this.next = var1.next;
      this.nextDepth = var1.nextDepth;
   }

   private MemberInfo(MemberInfo var1, String var2) {
      this.owner = var2;
      this.name = var1.name;
      this.desc = var1.desc;
      this.matches = var1.matches;
      this.forceField = var1.forceField;
      this.input = null;
      this.next = var1.next;
      this.nextDepth = var1.nextDepth;
   }

   private MemberInfo(String var1, String var2, String var3, Quantifier var4, MemberInfo var5, Quantifier var6, String var7) {
      this.owner = var2;
      this.name = var1;
      this.desc = var3;
      this.matches = var4;
      this.forceField = false;
      this.input = var7;
      this.next = var5;
      this.nextDepth = var6;
   }

   private MemberInfo(MemberInfo var1, Quantifier var2) {
      this(var1.name, var1.owner, var1.desc, var2, var1.next, var1.nextDepth, null);
   }

   @Override
   public ITargetSelector next() {
      return this.next;
   }

   @Override
   public int getMinRecurseDepth() {
      return this.nextDepth.getClampedMin();
   }

   @Override
   public int getMaxRecurseDepth() {
      return this.nextDepth.getClampedMax();
   }

   @Override
   public String getOwner() {
      return this.owner;
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public String getDesc() {
      return this.desc;
   }

   @Override
   public int getMinMatchCount() {
      return this.matches.getClampedMin();
   }

   @Override
   public int getMaxMatchCount() {
      return this.matches.getClampedMax();
   }

   @Override
   public String toString() {
      String var1 = "";
      if (this.next != null) {
         var1 = " ->" + this.recurseDepthToString() + ' ' + this.next;
      }

      return this.headToString() + var1;
   }

   public String headToString() {
      String var1 = this.owner != null ? "L" + this.owner + ";" : "";
      String var2 = this.name != null ? this.name : "";
      String var3 = this.matches.toString();
      String var4 = this.desc != null ? this.desc : "";
      String var5 = var4.startsWith("(") ? "" : (this.desc != null ? ":" : "");
      return var1 + var2 + var3 + var5 + var4;
   }

   public String recurseDepthToString() {
      return this.getMinRecurseDepth() == 1 && this.getMaxRecurseDepth() == 1 ? "" : this.nextDepth.toString();
   }

   @Deprecated
   public String toSrg() {
      if (!this.isFullyQualified()) {
         throw new MixinException("Cannot convert unqualified reference to SRG mapping");
      } else {
         return this.desc.startsWith("(") ? this.owner + "/" + this.name + " " + this.desc : this.owner + "/" + this.name;
      }
   }

   @Override
   public String toDescriptor() {
      return this.desc == null ? "" : new SignaturePrinter(this).setFullyQualified(true).toDescriptor();
   }

   @Override
   public String toCtorType() {
      if (this.input == null) {
         return null;
      } else {
         String var1 = this.getReturnType();
         if (var1 != null) {
            return var1;
         } else if (this.owner != null) {
            return this.owner;
         } else if (this.name != null && this.desc == null) {
            return this.name;
         } else {
            return this.desc != null ? this.desc : this.input;
         }
      }
   }

   @Override
   public String toCtorDesc() {
      return Bytecode.changeDescriptorReturnType(this.desc, "V");
   }

   private String getReturnType() {
      if (this.desc != null && this.desc.indexOf(41) != -1 && this.desc.indexOf(40) == 0) {
         String var1 = this.desc.substring(this.desc.indexOf(41) + 1);
         return var1.startsWith("L") && var1.endsWith(";") ? var1.substring(1, var1.length() - 1) : var1;
      } else {
         return null;
      }
   }

   @Override
   public IMapping<?> asMapping() {
      return (IMapping<?>)(this.isField() ? this.asFieldMapping() : this.asMethodMapping());
   }

   @Override
   public MappingMethod asMethodMapping() {
      if (!this.isFullyQualified()) {
         throw new MixinException("Cannot convert unqualified reference " + this + " to MethodMapping");
      } else if (this.isField()) {
         throw new MixinException("Cannot convert a non-method reference " + this + " to MethodMapping");
      } else {
         return new MappingMethod(this.owner, this.name, this.desc);
      }
   }

   @Override
   public MappingField asFieldMapping() {
      if (!this.isField()) {
         throw new MixinException("Cannot convert non-field reference " + this + " to FieldMapping");
      } else {
         return new MappingField(this.owner, this.name, this.desc);
      }
   }

   @Override
   public boolean isFullyQualified() {
      return this.owner != null && this.name != null && this.desc != null;
   }

   @Override
   public boolean isField() {
      return this.forceField || this.desc != null && !this.desc.startsWith("(");
   }

   @Override
   public boolean isConstructor() {
      return "<init>".equals(this.name);
   }

   @Override
   public boolean isClassInitialiser() {
      return "<clinit>".equals(this.name);
   }

   @Override
   public boolean isInitialiser() {
      return this.isConstructor() || this.isClassInitialiser();
   }

   public MemberInfo validate() {
      if (!this.matches.isInvalid() && this.matches.getClampedMax() != 0 && !this.nextDepth.isInvalid()) {
         if (this.owner != null) {
            if (!this.owner.matches("(?i)^[\\w\\p{Sc}/]+$")) {
               throw new InvalidMemberDescriptorException(this.input, "Invalid owner: " + this.owner);
            }

            if (this.input != null && this.input.lastIndexOf(46) > 0 && this.owner.startsWith("L")) {
               throw new InvalidMemberDescriptorException(
                  this.input,
                  "Malformed owner: "
                     + this.owner
                     + " If you are seeing this messageunexpectedly and the owner appears to be correct, replace the owner descriptor with formal type L"
                     + this.owner
                     + "; to suppress this error"
               );
            }
         }

         if (this.name != null && !this.name.matches("(?i)^<?[\\w\\p{Sc}]+>?$")) {
            throw new InvalidMemberDescriptorException(this.input, "Invalid name: " + this.name);
         } else if (this.desc == null) {
            return this;
         } else if (!this.desc.matches("^(\\([\\w\\p{Sc}\\[/;]*\\))?\\[*[\\w\\p{Sc}/;]+$")) {
            throw new InvalidMemberDescriptorException(this.input, "Invalid descriptor: " + this.desc);
         } else if (this.isField()) {
            if (!this.desc.equals(Type.getType(this.desc).getDescriptor())) {
               throw new InvalidMemberDescriptorException(this.input, "Invalid field type in descriptor: " + this.desc);
            } else {
               return this;
            }
         } else {
            try {
               Type[] var1 = Type.getArgumentTypes(this.desc);
               if (ASM.isAtLeastVersion(6)) {
                  for (Type var5 : var1) {
                     var5.getInternalName();
                  }
               }
            } catch (Exception var7) {
               throw new InvalidMemberDescriptorException(this.input, "Invalid descriptor: " + this.desc);
            }

            String var8 = this.desc.substring(this.desc.indexOf(41) + 1);

            try {
               Type var9 = Type.getType(var8);
               int var10 = var9.getSort();
               if (var10 >= 9) {
                  var9.getInternalName();
               }

               if (var8.equals(var9.getDescriptor())) {
                  return this;
               } else {
                  throw new InvalidMemberDescriptorException(this.input, "Invalid return type \"" + var8 + "\" in descriptor: " + this.desc);
               }
            } catch (Exception var6) {
               throw new InvalidMemberDescriptorException(this.input, "Invalid return type \"" + var8 + "\" in descriptor: " + this.desc);
            }
         }
      } else {
         throw new InvalidMemberDescriptorException(this.input, "Malformed quantifier in selector: " + this.input);
      }
   }

   @Override
   public <TNode> MatchResult match(ElementNode<TNode> var1) {
      return var1 == null ? MatchResult.NONE : this.matches(var1.getOwner(), var1.getName(), var1.getDesc());
   }

   @Override
   public MatchResult matches(String var1, String var2, String var3) {
      if (this.desc != null && var3 != null && !this.desc.equals(var3)) {
         return MatchResult.NONE;
      } else if (this.owner != null && var1 != null && !this.owner.equals(var1)) {
         return MatchResult.NONE;
      } else if (this.name == null || var2 == null) {
         return MatchResult.EXACT_MATCH;
      } else if (this.name.equals(var2)) {
         return MatchResult.EXACT_MATCH;
      } else {
         return this.name.equalsIgnoreCase(var2) ? MatchResult.MATCH : MatchResult.NONE;
      }
   }

   @Override
   public ITargetSelector configure(ITargetSelector.Configure var1, String... var2) {
      var1.checkArgs(var2);
      switch (var1) {
         case SELECT_MEMBER:
            if (this.matches.isDefault()) {
               return new MemberInfo(this, Quantifier.SINGLE);
            }
            break;
         case SELECT_LAMBDA:
         case SELECT_INSTRUCTION:
            if (this.matches.isDefault()) {
               return new MemberInfo(this, Quantifier.ANY);
            }
            break;
         case MOVE:
            return this.move(Strings.emptyToNull(var2[0]));
         case ORPHAN:
            return this.move(null);
         case TRANSFORM:
            return this.transform(Strings.emptyToNull(var2[0]));
         case PERMISSIVE:
            return this.transform(null);
         case CLEAR_LIMITS:
            if (this.matches.getMin() != 0 || this.matches.getMax() < Integer.MAX_VALUE) {
               return new MemberInfo(this, Quantifier.ANY);
            }
      }

      return this;
   }

   @Override
   public ITargetSelector attach(ISelectorContext var1) {
      if (this.owner != null && !this.owner.equals(var1.getMixin().getTargetClassRef())) {
         throw new TargetNotSupportedException(this.owner);
      } else {
         return this;
      }
   }

   @Override
   public ITargetSelectorRemappable move(String var1) {
      return (var1 != null || this.owner != null) && (var1 == null || !var1.equals(this.owner)) ? new MemberInfo(this, var1) : this;
   }

   @Override
   public ITargetSelectorRemappable transform(String var1) {
      return (var1 != null || this.desc != null) && (var1 == null || !var1.equals(this.desc))
         ? new MemberInfo(this.name, this.owner, var1, this.matches)
         : this;
   }

   @Override
   public ITargetSelectorRemappable remapUsing(MappingMethod var1, boolean var2) {
      return new MemberInfo(this, var1, var2);
   }

   public MemberInfo remapUsing(IRemapper var1) {
      boolean var2 = false;
      String var3 = this.name;
      if (var3 != null) {
         if (this.isField()) {
            var3 = var1.mapFieldName(this.owner, var3, this.desc);
         } else {
            var3 = var1.mapMethodName(this.owner, var3, this.desc);
         }

         var2 = var2 || !this.name.equals(var3);
      }

      String var4 = this.owner;
      if (var4 != null) {
         var4 = var1.map(var4);
         var2 = var2 || !this.owner.equals(var4);
      }

      String var5 = this.desc;
      if (var5 != null) {
         var5 = var1.mapDesc(var5);
         var2 = var2 || !this.desc.equals(var5);
      }

      MemberInfo var6 = this.next;
      if (var6 != null) {
         MemberInfo var7 = var6.remapNestedUsing(var1);
         if (var7 != null) {
            var2 = true;
            var6 = var7;
         }
      }

      return !var2 ? null : new MemberInfo(var3, var4, var5, this.matches, var6, this.nextDepth, null);
   }

   public MemberInfo remapNestedUsing(IRemapper var1) {
      boolean var2 = false;
      String var3 = this.desc;
      if (var3 != null) {
         var3 = var1.mapDesc(var3);
         var2 = var2 || !this.desc.equals(var3);
      }

      String var4 = this.owner;
      String var5 = null;
      if (var4 != null) {
         var4 = var1.map(var4);
         var2 = var2 || this.name != null || !this.owner.equals(var4);
      } else {
         var5 = this.name;
      }

      MemberInfo var6 = this.next;
      if (var6 != null) {
         MemberInfo var7 = var6.remapNestedUsing(var1);
         if (var7 != null) {
            var2 = true;
            var6 = var7;
         }
      }

      return !var2 ? null : new MemberInfo(var5, var4, var3, this.matches, var6, this.nextDepth, null);
   }

   public static MemberInfo parse(String var0, ISelectorContext var1) {
      boolean var2 = var1 == null || FabricUtil.getCompatibility(var1) >= 17005;
      String var3 = null;
      String var4 = null;
      String var5 = Strings.nullToEmpty(var0);
      MemberInfo var6 = null;
      Quantifier var7 = DEFAULT_DEPTH;
      if (var2) {
         if (var1 != null) {
            var5 = var1.remap(var5);
         }

         var5 = var5.trim();
         Matcher var8 = PARSER.matcher(var5);
         if (var8.matches()) {
            var5 = var8.group("root").trim();
            Quantifier var9 = Quantifier.parse(var8.group("nextDepth"));
            if (!var9.isDefault()) {
               var7 = var9;
            }

            var6 = parse(var8.group("next"), null);
         }
      } else {
         var5 = var5.replaceAll("\\s", "");
         int var18 = var5.indexOf("->");
         if (var18 > -1) {
            var6 = parse(var5.substring(var18 + 2), var1);
            var5 = var5.substring(0, var18);
         }

         var5 = var1.remap(var5);
      }

      int var19 = var5.indexOf(40);
      int var20 = var5.indexOf(58);
      if (var19 > -1) {
         var3 = var5.substring(var19).trim();
         var5 = var5.substring(0, var19).trim();
      } else if (var20 > -1) {
         var3 = var5.substring(var20 + 1).trim();
         var5 = var5.substring(0, var20).trim();
      }

      int var10 = var5.lastIndexOf(46);
      int var11 = var5.indexOf(59);
      if (var10 > -1) {
         var4 = var5.substring(0, var10).replace('.', '/').trim();
         var5 = var5.substring(var10 + 1).trim();
      } else if (var11 > -1 && var5.startsWith("L")) {
         var4 = var5.substring(1, var11).replace('.', '/').trim();
         var5 = var5.substring(var11 + 1).trim();
      }

      if ((var5.indexOf(47) > -1 || var5.indexOf(46) > -1) && var4 == null) {
         var4 = var5;
         var5 = "";
      }

      Quantifier var12 = Quantifier.DEFAULT;
      if (var5.endsWith("*")) {
         var12 = Quantifier.ANY;
         var5 = var5.substring(0, var5.length() - 1).trim();
      } else if (var5.endsWith("+")) {
         var12 = Quantifier.PLUS;
         var5 = var5.substring(0, var5.length() - 1).trim();
      } else if (var5.endsWith("}")) {
         var12 = Quantifier.NONE;
         int var13 = var5.indexOf("{");
         if (var13 >= 0) {
            try {
               var12 = Quantifier.parse(var5.substring(var13, var5.length()));
               var5 = var5.substring(0, var13).trim();
            } catch (Exception var15) {
            }
         }
      } else if (var5.contains("{")) {
         var12 = Quantifier.NONE;
      }

      if (var5.isEmpty()) {
         var5 = null;
      }

      return new MemberInfo(var5, var4, var3, var12, var6, var7, var0);
   }

   public static MemberInfo fromMapping(IMapping<?> var0) {
      return new MemberInfo(var0);
   }
}
