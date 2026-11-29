package org.spongepowered.asm.mixin.injection.selectors;

public interface ITargetSelector {
   ITargetSelector next();

   default int getMinRecurseDepth() {
      return 1;
   }

   default int getMaxRecurseDepth() {
      return 1;
   }

   ITargetSelector configure(ITargetSelector.Configure var1, String... var2);

   ITargetSelector validate();

   default void validateNext() {
      ITargetSelector var1 = this.next();
      if (var1 != null) {
         var1.validate().validateNext();
      }
   }

   ITargetSelector attach(ISelectorContext var1);

   int getMinMatchCount();

   int getMaxMatchCount();

   <TNode> MatchResult match(ElementNode<TNode> var1);

   public static enum Configure {
      SELECT_MEMBER(0),
      SELECT_LAMBDA(0),
      SELECT_INSTRUCTION(0),
      MOVE(1),
      ORPHAN(0),
      TRANSFORM(1),
      PERMISSIVE(0),
      CLEAR_LIMITS(0);

      private int requiredArgs;

      private Configure(int var3) {
         this.requiredArgs = var3;
      }

      public void checkArgs(String... var1) {
         int var2 = var1 == null ? 0 : var1.length;
         if (var2 < this.requiredArgs) {
            throw new IllegalArgumentException(
               "Insufficient arguments for " + this.name() + " mutation. Required " + this.requiredArgs + " but received " + var2
            );
         }
      }
   }
}
