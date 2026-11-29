package org.spongepowered.asm.mixin.injection.selectors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.logging.ILogger;
import org.spongepowered.asm.mixin.FabricUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.injection.selectors.throwables.SelectorConstraintException;
import org.spongepowered.asm.mixin.injection.struct.InvalidMemberDescriptorException;
import org.spongepowered.asm.mixin.injection.struct.TargetNotSupportedException;
import org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException;
import org.spongepowered.asm.mixin.refmap.IMixinContext;
import org.spongepowered.asm.mixin.struct.AnnotatedMethodInfo;
import org.spongepowered.asm.mixin.transformer.meta.MixinMerged;
import org.spongepowered.asm.service.MixinService;
import org.spongepowered.asm.util.Annotations;
import org.spongepowered.asm.util.Bytecode;
import org.spongepowered.asm.util.NameAndDesc;
import org.spongepowered.include.com.google.common.collect.Lists;

public class TargetSelectors implements Iterable<TargetSelectors.SelectedMethod> {
   private static final ILogger logger = MixinService.getService().getLogger("mixin");
   private final ISelectorContext context;
   private final ClassNode targetClassNode;
   private final IMixinContext mixin;
   private final Object method;
   private final boolean isStatic;
   private final Map<NameAndDesc, MethodNode> methodIndex;
   private boolean scrapedLambdas = false;
   private final Map<MethodNode, List<ElementNode<?>>> containedLambdas = new IdentityHashMap<>();
   private final Set<MethodNode> lambdaMethods = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Set<ITargetSelector> selectors = new LinkedHashSet<>();
   private final List<TargetSelectors.SelectedMethod> targets = new ArrayList<>();

   public TargetSelectors(ISelectorContext var1, ClassNode var2) {
      this.context = var1;
      this.targetClassNode = var2;
      this.mixin = var1.getMixin();
      this.method = var1.getMethod();
      this.isStatic = this.method instanceof MethodNode && Bytecode.isStatic((MethodNode)this.method);
      this.methodIndex = var2.methods.stream().collect(Collectors.toMap(NameAndDesc::new, Function.identity(), (var0, var1x) -> var0));
   }

   public void parse(Set<ITargetSelector> var1) {
      for (ITargetSelector var3 : var1) {
         try {
            this.validateSelector(var3);
            this.addSelector(var3.attach(this.context));
         } catch (InvalidMemberDescriptorException var5) {
            throw new InvalidInjectionException(
               this.context,
               String.format(
                  "%s, has invalid target descriptor: %s. %s",
                  this.context.getElementDescription(),
                  var5.getMessage(),
                  this.mixin.getReferenceMapper().getStatus()
               )
            );
         } catch (TargetNotSupportedException var6) {
            throw new InvalidInjectionException(
               this.context, String.format("%s specifies a target class '%s', which is not supported", this.context.getElementDescription(), var6.getMessage())
            );
         } catch (InvalidSelectorException var7) {
            throw new InvalidInjectionException(
               this.context, String.format("%s is decorated with an invalid selector: %s", this.context.getElementDescription(), var7.getMessage())
            );
         }
      }
   }

   private void validateSelector(ITargetSelector var1) {
      var1.validate();
      if (FabricUtil.getCompatibility(this.context) >= 17005) {
         var1.validateNext();
      }
   }

   public TargetSelectors addSelector(ITargetSelector var1) {
      this.selectors.add(var1);
      return this;
   }

   public int size() {
      return this.targets.size();
   }

   public void clear() {
      this.targets.clear();
   }

   @Override
   public Iterator<TargetSelectors.SelectedMethod> iterator() {
      return this.targets.iterator();
   }

   public void remove(TargetSelectors.SelectedMethod var1) {
      this.targets.remove(var1);
   }

   public void find() {
      LinkedHashSet var1 = new LinkedHashSet();

      for (ITargetSelector var3 : this.selectors) {
         List var4 = this.findRootTargets(var3);
         if (!var4.isEmpty()) {
            if (var3.next() != null && FabricUtil.getCompatibility(this.context) >= 17005) {
               this.scrapeLambdas();
               LinkedHashSet var9 = var4.stream()
                  .filter(var1x -> !this.lambdaMethods.contains(var1x))
                  .map(var1x -> ElementNode.of(this.targetClassNode, var1x))
                  .collect(Collectors.toCollection(LinkedHashSet::new));

               while (var3.next() != null) {
                  int var6 = var3.getMinRecurseDepth();
                  int var7 = var3.getMaxRecurseDepth();
                  var3 = var3.next().configure(ITargetSelector.Configure.SELECT_LAMBDA);
                  LinkedHashSet var8 = this.findNested(var3, var9, var6, var7);
                  this.checkMinMatches(var3, var8.size());
                  var9 = var8;
               }

               for (ElementNode var11 : var9) {
                  var1.add(this.findMethod(var11));
               }
            } else {
               if (var3.next() != null) {
                  String var5 = MixinService.getService().getAdviceProvider().higherCompatibilityNeeded(17005, "0.17.5");
                  logger.warn(
                     "{} specifies a nested target selector which is being ignored at the current compatibility version. Advice for the author: {}",
                     this.context,
                     var5
                  );
               }

               var1.addAll(var4);
            }
         }
      }

      this.submitTargets(var1);
   }

   private LinkedHashSet<ElementNode<?>> findNested(ITargetSelector var1, Collection<ElementNode<?>> var2, int var3, int var4) {
      LinkedHashSet var5 = new LinkedHashSet();
      if (var1.getMaxMatchCount() <= 0) {
         return var5;
      } else {
         for (ElementNode var7 : var2) {
            ArrayList var8 = new ArrayList();
            var8.add(new TargetSelectors.WithDepth<>(var7, 0));

            while (!var8.isEmpty()) {
               TargetSelectors.WithDepth var9 = (TargetSelectors.WithDepth)var8.remove(var8.size() - 1);
               if (var9.depth >= var3 && var1.match((ElementNode)var9.value).isExactMatch()) {
                  var5.add(var9.value);
                  if (var5.size() == var1.getMaxMatchCount()) {
                     return var5;
                  }
               }

               if (var9.depth < var4) {
                  for (ElementNode var11 : Lists.reverse(this.containedLambdas.get(this.findMethod((ElementNode<?>)var9.value)))) {
                     var8.add(new TargetSelectors.WithDepth<>(var11, var9.depth + 1));
                  }
               }
            }
         }

         return var5;
      }
   }

   private List<MethodNode> findRootTargets(ITargetSelector var1) {
      var1 = var1.configure(ITargetSelector.Configure.SELECT_MEMBER);
      ArrayList var2 = new ArrayList();
      int var3 = var1.getMaxMatchCount();

      for (MethodNode var5 : this.targetClassNode.methods) {
         if (var1.match(ElementNode.of(this.targetClassNode, var5)).isExactMatch()) {
            boolean var6 = Annotations.getVisible(var5, MixinMerged.class) != null;
            if (var3 <= 1 || (this.isStatic || !Bytecode.isStatic(var5)) && var5 != this.method && !var6) {
               var2.add(var5);
            }

            if (var2.size() >= var3) {
               break;
            }
         }
      }

      this.checkMinMatches(var1, var2.size());
      return var2;
   }

   private void checkMinMatches(ITargetSelector var1, int var2) {
      if (var2 < var1.getMinMatchCount()) {
         throw new InvalidInjectionException(
            this.context,
            new SelectorConstraintException(
               var1,
               String.format(
                  "Injection validation failed: %s for %s did not match the required number of targets (required=%d, matched=%d). %s%s",
                  var1,
                  this.context.getElementDescription(),
                  var1.getMinMatchCount(),
                  var2,
                  this.mixin.getReferenceMapper().getStatus(),
                  AnnotatedMethodInfo.getDynamicInfo(this.method)
               )
            )
         );
      }
   }

   private void submitTargets(Iterable<MethodNode> var1) {
      for (MethodNode var3 : var1) {
         this.checkTarget(var3);
         this.targets.add(new TargetSelectors.SelectedMethod(var3));
      }
   }

   private void checkTarget(MethodNode var1) {
      AnnotationNode var2 = Annotations.getVisible(var1, MixinMerged.class);
      if (var2 != null) {
         if (Annotations.getVisible(var1, Final.class) != null) {
            throw new InvalidInjectionException(
               this.context,
               String.format(
                  "%s cannot inject into @Final method %s::%s%s merged by %s",
                  this,
                  this.mixin.getTargetClassName(),
                  var1.name,
                  var1.desc,
                  Annotations.getValue(var2, "mixin")
               )
            );
         }
      }
   }

   private void scrapeLambdas() {
      if (!this.scrapedLambdas) {
         this.scrapedLambdas = true;

         for (MethodNode var2 : this.targetClassNode.methods) {
            List var3 = this.findContainedLambdas(var2);
            this.containedLambdas.put(var2, var3);

            for (ElementNode var5 : var3) {
               this.lambdaMethods.add(this.findMethod(var5));
            }
         }
      }
   }

   private List<ElementNode<?>> findContainedLambdas(MethodNode var1) {
      ArrayList var2 = new ArrayList();

      for (ElementNode var4 : ElementNode.lmfInsnList(var1.instructions)) {
         if (var4 != null && var4.getImplOwner().equals(this.mixin.getTargetClassRef())) {
            MethodNode var5 = this.findMethod(var4);
            if (Bytecode.hasFlag(var5, 4096) && !Bytecode.hasFlag(var5, 64)) {
               var2.add(var4);
            }
         }
      }

      return var2;
   }

   private MethodNode findMethod(ElementNode<?> var1) {
      NameAndDesc var2 = new NameAndDesc(var1.getImplName(), var1.getImplDesc());
      MethodNode var3 = this.methodIndex.get(var2);
      if (var3 == null) {
         throw new InvalidInjectionException(
            this.context, String.format("%s failed to find %s in target class %s", this.context.getElementDescription(), var2, this.mixin.getTargetClassRef())
         );
      } else {
         return var3;
      }
   }

   public void validate(int var1, int var2) {
      int var3 = this.targets.size();
      if (var3 <= 0) {
         if (this.mixin.getOption(MixinEnvironment.Option.DEBUG_INJECTORS) && var1 > 0) {
            throw new InvalidInjectionException(
               this.context,
               String.format(
                  "Injection validation failed: %s could not find any targets matching %s in %s. %s%s",
                  this.context.getElementDescription(),
                  namesOf(this.selectors),
                  this.mixin.getTargetClassRef(),
                  this.mixin.getReferenceMapper().getStatus(),
                  AnnotatedMethodInfo.getDynamicInfo(this.method)
               )
            );
         } else if (var2 > 0) {
            throw new InvalidInjectionException(
               this.context,
               String.format(
                  "Critical injection failure: %s could not find any targets matching %s in %s. %s%s",
                  this.context.getElementDescription(),
                  namesOf(this.selectors),
                  this.mixin.getTargetClassRef(),
                  this.mixin.getReferenceMapper().getStatus(),
                  AnnotatedMethodInfo.getDynamicInfo(this.method)
               )
            );
         }
      }
   }

   private static String namesOf(Collection<ITargetSelector> var0) {
      int var1 = 0;
      int var2 = var0.size();
      StringBuilder var3 = new StringBuilder();

      for (ITargetSelector var5 : var0) {
         if (var1 > 0) {
            if (var1 == var2 - 1) {
               var3.append(" or ");
            } else {
               var3.append(", ");
            }
         }

         var3.append('\'').append(var5.toString()).append('\'');
         var1++;
      }

      return var3.toString();
   }

   public static class SelectedMethod {
      private final MethodNode method;

      SelectedMethod(MethodNode var1) {
         this.method = var1;
      }

      @Override
      public String toString() {
         return this.method.name + this.method.desc;
      }

      public MethodNode getMethod() {
         return this.method;
      }
   }

   private static final class WithDepth<T> {
      public final T value;
      public final int depth;

      public WithDepth(T var1, int var2) {
         this.value = (T)var1;
         this.depth = var2;
      }
   }
}
