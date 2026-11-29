/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.tuple.Pair
 */
package software.bernie.geckolib3.core.controller;

import com.eliotlash.molang.ast.Evaluatable;
import com.eliotlash.molang.ast.Evaluator;
import com.eliotlash.molang.variables.ExecutionContext;
import com.eliotlash.molang.variables.VariableFlavor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.lang3.tuple.Pair;
import software.bernie.geckolib3.core.AnimationState;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.IAnimatableModel;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.builder.Animation;
import software.bernie.geckolib3.core.builder.AnimationBuilder;
import software.bernie.geckolib3.core.easing.EasingType;
import software.bernie.geckolib3.core.event.CustomInstructionKeyframeEvent;
import software.bernie.geckolib3.core.event.ParticleKeyFrameEvent;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.keyframe.AnimationPoint;
import software.bernie.geckolib3.core.keyframe.BoneAnimation;
import software.bernie.geckolib3.core.keyframe.BoneAnimationQueue;
import software.bernie.geckolib3.core.keyframe.EventKeyFrame;
import software.bernie.geckolib3.core.keyframe.KeyFrame;
import software.bernie.geckolib3.core.keyframe.KeyFrameLocation;
import software.bernie.geckolib3.core.keyframe.ParticleEventKeyFrame;
import software.bernie.geckolib3.core.keyframe.VectorKeyFrameList;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.core.snapshot.BoneSnapshot;
import software.bernie.geckolib3.core.util.Axis;

public class AnimationController<T extends IAnimatable> {
    static List<ModelFetcher<?>> modelFetchers = new ArrayList();
    protected T animatable;
    protected IAnimationPredicate<T> animationPredicate;
    private final String name;
    protected AnimationState animationState = AnimationState.Stopped;
    public double transitionLengthTicks;
    private ISoundListener<T> soundListener;
    private IParticleListener<T> particleListener;
    private ICustomInstructionListener<T> customInstructionListener;
    public boolean isJustStarting = false;
    public boolean initializingModel = true;
    private final HashMap<String, BoneAnimationQueue> boneAnimationQueues = new HashMap();
    public double tickOffset;
    protected Queue<Animation> animationQueue = new LinkedList<Animation>();
    protected Animation currentAnimation;
    protected Animation previousAnimation;
    protected AnimationBuilder currentAnimationBuilder = new AnimationBuilder();
    protected boolean shouldResetTick = false;
    private final HashMap<String, BoneSnapshot> boneSnapshots = new HashMap();
    private boolean justStopped = false;
    protected boolean justStartedTransition = false;
    public Function<Double, Double> customEasingMethod;
    protected boolean needsAnimationReload = false;
    public double animationSpeed = 1.0;
    private final Set<EventKeyFrame<?>> executedKeyFrames = new HashSet();
    private Set<String> missingAnimations = new HashSet<String>();
    public EasingType easingType = EasingType.NONE;
    public List<Double> easingArgs = null;

    public static void addModelFetcher(ModelFetcher<?> modelFetcher) {
        modelFetchers.add(modelFetcher);
    }

    public void setAnimation(AnimationBuilder animationBuilder) {
        IAnimatableModel<T> iAnimatableModel = this.getModel(this.animatable);
        if (iAnimatableModel != null) {
            if (animationBuilder == null || animationBuilder.getRawAnimationList().size() == 0) {
                this.animationState = AnimationState.Stopped;
            } else if (!animationBuilder.getRawAnimationList().equals(this.currentAnimationBuilder.getRawAnimationList()) || this.needsAnimationReload) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                LinkedList linkedList = animationBuilder.getRawAnimationList().stream().map(rawAnimation -> {
                    Animation animation = iAnimatableModel.getAnimation(rawAnimation.animationName, (IAnimatable)this.animatable);
                    if (animation == null && !this.missingAnimations.contains(rawAnimation.animationName)) {
                        System.out.printf("%s: Could not play animation: %s. Is it missing?\n", iAnimatableModel.getModelName(), rawAnimation.animationName);
                        this.missingAnimations.add(rawAnimation.animationName);
                        atomicBoolean.set(true);
                    }
                    if (animation != null && rawAnimation.loop != null) {
                        animation.loop = rawAnimation.loop;
                    }
                    return animation;
                }).collect(Collectors.toCollection(LinkedList::new));
                if (atomicBoolean.get()) {
                    return;
                }
                this.animationQueue = linkedList;
                this.currentAnimationBuilder = animationBuilder;
                this.shouldResetTick = true;
                this.animationState = AnimationState.Transitioning;
                this.justStartedTransition = true;
                this.needsAnimationReload = false;
            }
        }
    }

    public AnimationController(T t2, String string, float f, IAnimationPredicate<T> iAnimationPredicate) {
        super();
        this.animatable = t2;
        this.name = string;
        this.transitionLengthTicks = f;
        this.animationPredicate = iAnimationPredicate;
        this.tickOffset = 0.0;
    }

    public AnimationController(T t2, String string, float f, EasingType easingType, IAnimationPredicate<T> iAnimationPredicate) {
        super();
        this.animatable = t2;
        this.name = string;
        this.transitionLengthTicks = f;
        this.easingType = easingType;
        this.animationPredicate = iAnimationPredicate;
        this.tickOffset = 0.0;
    }

    public AnimationController(T t2, String string, float f, Function<Double, Double> function, IAnimationPredicate<T> iAnimationPredicate) {
        super();
        this.animatable = t2;
        this.name = string;
        this.transitionLengthTicks = f;
        this.customEasingMethod = function;
        this.easingType = EasingType.CUSTOM;
        this.animationPredicate = iAnimationPredicate;
        this.tickOffset = 0.0;
    }

    public String getName() {
        return this.name;
    }

    public Animation getCurrentAnimation() {
        return this.currentAnimation;
    }

    public AnimationState getAnimationState() {
        return this.animationState;
    }

    public HashMap<String, BoneAnimationQueue> getBoneAnimationQueues() {
        return this.boneAnimationQueues;
    }

    public void registerSoundListener(ISoundListener<T> iSoundListener) {
        this.soundListener = iSoundListener;
    }

    public void registerParticleListener(IParticleListener<T> iParticleListener) {
        this.particleListener = iParticleListener;
    }

    public void registerCustomInstructionListener(ICustomInstructionListener<T> iCustomInstructionListener) {
        this.customInstructionListener = iCustomInstructionListener;
    }

    public void process(double d, AnimationEvent<T> animationEvent, List<IBone> list, HashMap<String, Pair<IBone, BoneSnapshot>> hashMap, Evaluator evaluator, ExecutionContext executionContext, boolean bl) {
        IAnimatableModel<T> iAnimatableModel;
        executionContext.setVariable(VariableFlavor.QUERY, "life_time", d / 20.0);
        if (this.currentAnimation != null && (iAnimatableModel = this.getModel(this.animatable)) != null) {
            Animation animation = iAnimatableModel.getAnimation(this.currentAnimation.animationName, (IAnimatable)this.animatable);
            if (animation != null) {
                boolean bl2 = this.currentAnimation.loop;
                this.previousAnimation = this.currentAnimation;
                this.currentAnimation = animation;
                this.currentAnimation.loop = bl2;
            } else {
                return;
            }
        }
        this.createInitialQueues(list);
        double d2 = d;
        d = this.adjustTick(d);
        if (this.animationState == AnimationState.Transitioning && (d >= this.transitionLengthTicks || this.initializingModel)) {
            this.shouldResetTick = true;
            this.animationState = AnimationState.Running;
            d = this.adjustTick(d2);
            this.initializingModel = false;
        }
        assert (d >= 0.0) : "GeckoLib: Tick was less than zero";
        PlayState playState = this.testAnimationPredicate(animationEvent);
        if (playState == PlayState.STOP || this.currentAnimation == null && this.animationQueue.size() == 0) {
            this.animationState = AnimationState.Stopped;
            this.justStopped = true;
            return;
        }
        if (this.justStartedTransition && (this.shouldResetTick || this.justStopped)) {
            this.justStopped = false;
            d = this.adjustTick(d2);
        } else if (this.currentAnimation == null && this.animationQueue.size() != 0) {
            this.shouldResetTick = true;
            this.animationState = AnimationState.Transitioning;
            this.justStartedTransition = true;
            this.needsAnimationReload = false;
            d = this.adjustTick(d2);
        } else if (this.animationState != AnimationState.Transitioning) {
            this.animationState = AnimationState.Running;
        }
        if (this.animationState == AnimationState.Transitioning) {
            if (d == 0.0 || this.isJustStarting) {
                this.justStartedTransition = false;
                this.currentAnimation = this.animationQueue.poll();
                this.resetEventKeyFrames();
                this.saveSnapshotsForAnimation(this.currentAnimation, hashMap);
            }
            if (this.currentAnimation != null) {
                this.setAnimTime(executionContext, 0.0);
                for (IBone iBone : list) {
                    AnimationPoint animationPoint;
                    AnimationPoint animationPoint2;
                    AnimationPoint animationPoint3;
                    BoneAnimation boneAnimation;
                    BoneAnimationQueue boneAnimationQueue = this.boneAnimationQueues.get(iBone.getName());
                    BoneSnapshot boneSnapshot = this.boneSnapshots.get(iBone.getName());
                    if (boneSnapshot == null) continue;
                    BoneSnapshot boneSnapshot2 = iBone.getInitialSnapshot();
                    BoneAnimation boneAnimation2 = this.currentAnimation.boneAnimations.get(iBone.getName());
                    BoneAnimation boneAnimation3 = boneAnimation = this.previousAnimation == null ? null : this.previousAnimation.boneAnimations.get(iBone.getName());
                    if (boneAnimation2 != null && !boneAnimation2.rotationKeyFrames.xKeyFrames.isEmpty()) {
                        animationPoint3 = this.getTransitionPointAtTick(executionContext, boneAnimation2.rotationKeyFrames.xKeyFrames, d, true, Axis.X, evaluator);
                        animationPoint2 = this.getTransitionPointAtTick(executionContext, boneAnimation2.rotationKeyFrames.yKeyFrames, d, true, Axis.Y, evaluator);
                        animationPoint = this.getTransitionPointAtTick(executionContext, boneAnimation2.rotationKeyFrames.zKeyFrames, d, true, Axis.Z, evaluator);
                        boneAnimationQueue.rotationXQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.rotationValueX - boneSnapshot2.rotationValueX, (double)animationPoint3.animationStartValue));
                        boneAnimationQueue.rotationYQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.rotationValueY - boneSnapshot2.rotationValueY, (double)animationPoint2.animationStartValue));
                        boneAnimationQueue.rotationZQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.rotationValueZ - boneSnapshot2.rotationValueZ, (double)animationPoint.animationStartValue));
                    } else if (boneAnimation != null && !boneAnimation.rotationKeyFrames.xKeyFrames.isEmpty()) {
                        boneAnimationQueue.rotationXQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.rotationValueX, boneSnapshot2.rotationValueX));
                        boneAnimationQueue.rotationYQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.rotationValueY, boneSnapshot2.rotationValueY));
                        boneAnimationQueue.rotationZQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.rotationValueZ, boneSnapshot2.rotationValueZ));
                    }
                    if (boneAnimation2 != null && !boneAnimation2.positionKeyFrames.xKeyFrames.isEmpty()) {
                        animationPoint3 = this.getTransitionPointAtTick(executionContext, boneAnimation2.positionKeyFrames.xKeyFrames, d, false, Axis.X, evaluator);
                        animationPoint2 = this.getTransitionPointAtTick(executionContext, boneAnimation2.positionKeyFrames.yKeyFrames, d, false, Axis.Y, evaluator);
                        animationPoint = this.getTransitionPointAtTick(executionContext, boneAnimation2.positionKeyFrames.zKeyFrames, d, false, Axis.Z, evaluator);
                        boneAnimationQueue.positionXQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.positionOffsetX, (double)animationPoint3.animationStartValue));
                        boneAnimationQueue.positionYQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.positionOffsetY, (double)animationPoint2.animationStartValue));
                        boneAnimationQueue.positionZQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.positionOffsetZ, (double)animationPoint.animationStartValue));
                    } else if (boneAnimation != null && !boneAnimation.positionKeyFrames.xKeyFrames.isEmpty()) {
                        boneAnimationQueue.positionXQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.positionOffsetX, boneSnapshot2.positionOffsetX));
                        boneAnimationQueue.positionYQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.positionOffsetY, boneSnapshot2.positionOffsetY));
                        boneAnimationQueue.positionZQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.positionOffsetZ, boneSnapshot2.positionOffsetZ));
                    }
                    if (boneAnimation2 != null && !boneAnimation2.scaleKeyFrames.xKeyFrames.isEmpty()) {
                        animationPoint3 = this.getTransitionPointAtTick(executionContext, boneAnimation2.scaleKeyFrames.xKeyFrames, d, false, Axis.X, evaluator);
                        animationPoint2 = this.getTransitionPointAtTick(executionContext, boneAnimation2.scaleKeyFrames.yKeyFrames, d, false, Axis.Y, evaluator);
                        animationPoint = this.getTransitionPointAtTick(executionContext, boneAnimation2.scaleKeyFrames.zKeyFrames, d, false, Axis.Z, evaluator);
                        boneAnimationQueue.scaleXQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.scaleValueX, (double)animationPoint3.animationStartValue));
                        boneAnimationQueue.scaleYQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.scaleValueY, (double)animationPoint2.animationStartValue));
                        boneAnimationQueue.scaleZQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.scaleValueZ, (double)animationPoint.animationStartValue));
                        continue;
                    }
                    if (boneAnimation == null || boneAnimation.scaleKeyFrames.xKeyFrames.isEmpty()) continue;
                    boneAnimationQueue.scaleXQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.scaleValueX, boneSnapshot2.scaleValueX));
                    boneAnimationQueue.scaleYQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.scaleValueY, boneSnapshot2.scaleValueY));
                    boneAnimationQueue.scaleZQueue.add(new AnimationPoint(null, d, this.transitionLengthTicks, boneSnapshot.scaleValueZ, boneSnapshot2.scaleValueZ));
                }
            }
        } else if (this.getAnimationState() == AnimationState.Running) {
            this.processCurrentAnimation(d, d2, evaluator, executionContext, bl);
        }
    }

    private void setAnimTime(ExecutionContext executionContext, double d) {
        executionContext.setVariable(VariableFlavor.QUERY, "anim_time", d / 20.0);
    }

    private IAnimatableModel<T> getModel(T t2) {
        for (ModelFetcher<?> modelFetcher : modelFetchers) {
            IAnimatableModel iAnimatableModel = (IAnimatableModel)modelFetcher.apply(t2);
            if (iAnimatableModel == null) continue;
            return iAnimatableModel;
        }
        System.out.printf("Could not find suitable model for animatable of type %s. Did you register a Model Fetcher?%n", t2.getClass());
        return null;
    }

    protected PlayState testAnimationPredicate(AnimationEvent<T> animationEvent) {
        return this.animationPredicate.test(animationEvent);
    }

    private void saveSnapshotsForAnimation(Animation animation, HashMap<String, Pair<IBone, BoneSnapshot>> hashMap) {
        for (Pair<IBone, BoneSnapshot> pair : hashMap.values()) {
            this.boneSnapshots.put(((IBone)pair.getLeft()).getName(), new BoneSnapshot((BoneSnapshot)pair.getRight()));
        }
    }

    private void processCurrentAnimation(double d, double d2, Evaluator evaluator, ExecutionContext executionContext, boolean bl) {
        Object object;
        assert (this.currentAnimation != null);
        if (d >= this.currentAnimation.animationLength) {
            this.resetEventKeyFrames();
            if (!this.currentAnimation.loop) {
                Animation animation = this.animationQueue.peek();
                if (animation == null) {
                    this.animationState = AnimationState.Stopped;
                    return;
                }
                this.animationState = AnimationState.Transitioning;
                this.shouldResetTick = true;
                this.previousAnimation = this.currentAnimation;
                this.currentAnimation = this.animationQueue.peek();
            } else {
                this.shouldResetTick = true;
                d = this.adjustTick(d2);
            }
        }
        this.setAnimTime(executionContext, d);
        for (BoneAnimation particleEventKeyFrame : this.currentAnimation.boneAnimations.values()) {
            object = this.boneAnimationQueues.get(particleEventKeyFrame.boneName);
            if (object == null) {
                if (!bl) continue;
                throw new RuntimeException("Could not find bone: " + particleEventKeyFrame.boneName);
            }
            VectorKeyFrameList<KeyFrame<Evaluatable>> vectorKeyFrameList = particleEventKeyFrame.rotationKeyFrames;
            VectorKeyFrameList<KeyFrame<Evaluatable>> vectorKeyFrameList2 = particleEventKeyFrame.positionKeyFrames;
            VectorKeyFrameList<KeyFrame<Evaluatable>> vectorKeyFrameList3 = particleEventKeyFrame.scaleKeyFrames;
            if (!vectorKeyFrameList.xKeyFrames.isEmpty()) {
                ((BoneAnimationQueue)object).rotationXQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList.xKeyFrames, d, true, Axis.X, evaluator));
                ((BoneAnimationQueue)object).rotationYQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList.yKeyFrames, d, true, Axis.Y, evaluator));
                ((BoneAnimationQueue)object).rotationZQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList.zKeyFrames, d, true, Axis.Z, evaluator));
            }
            if (!vectorKeyFrameList2.xKeyFrames.isEmpty()) {
                ((BoneAnimationQueue)object).positionXQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList2.xKeyFrames, d, false, Axis.X, evaluator));
                ((BoneAnimationQueue)object).positionYQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList2.yKeyFrames, d, false, Axis.Y, evaluator));
                ((BoneAnimationQueue)object).positionZQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList2.zKeyFrames, d, false, Axis.Z, evaluator));
            }
            if (vectorKeyFrameList3.xKeyFrames.isEmpty()) continue;
            ((BoneAnimationQueue)object).scaleXQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList3.xKeyFrames, d, false, Axis.X, evaluator));
            ((BoneAnimationQueue)object).scaleYQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList3.yKeyFrames, d, false, Axis.Y, evaluator));
            ((BoneAnimationQueue)object).scaleZQueue.add(this.getAnimationPointAtTick(vectorKeyFrameList3.zKeyFrames, d, false, Axis.Z, evaluator));
        }
        if (this.soundListener != null) {
            for (EventKeyFrame<String> eventKeyFrame : this.currentAnimation.soundKeyFrames) {
                if (this.executedKeyFrames.contains(eventKeyFrame) || !(d >= eventKeyFrame.getStartTick())) continue;
                object = new SoundKeyframeEvent<T>(this.animatable, d, eventKeyFrame.getEventData(), this, executionContext);
                this.soundListener.playSound((SoundKeyframeEvent<T>)object);
                this.executedKeyFrames.add(eventKeyFrame);
            }
        }
        if (this.particleListener != null) {
            for (ParticleEventKeyFrame particleEventKeyFrame : this.currentAnimation.particleKeyFrames) {
                if (this.executedKeyFrames.contains(particleEventKeyFrame) || !(d >= particleEventKeyFrame.getStartTick())) continue;
                object = new ParticleKeyFrameEvent<T>(this.animatable, d, particleEventKeyFrame.effect, particleEventKeyFrame.locator, particleEventKeyFrame.script, this, executionContext);
                this.particleListener.summonParticle((ParticleKeyFrameEvent<T>)object);
                this.executedKeyFrames.add(particleEventKeyFrame);
            }
        }
        if (this.customInstructionListener != null) {
            for (EventKeyFrame<Object> eventKeyFrame : this.currentAnimation.customInstructionKeyframes) {
                if (this.executedKeyFrames.contains(eventKeyFrame) || !(d >= eventKeyFrame.getStartTick())) continue;
                object = new CustomInstructionKeyframeEvent<T>(this.animatable, d, (Evaluatable)eventKeyFrame.getEventData(), this, executionContext);
                this.customInstructionListener.executeInstruction((CustomInstructionKeyframeEvent<T>)object);
                this.executedKeyFrames.add(eventKeyFrame);
            }
        }
        if (this.transitionLengthTicks == 0.0 && this.shouldResetTick && this.animationState == AnimationState.Transitioning) {
            this.previousAnimation = this.currentAnimation;
            this.currentAnimation = this.animationQueue.poll();
        }
    }

    private void createInitialQueues(List<IBone> list) {
        this.boneAnimationQueues.clear();
        for (IBone iBone : list) {
            this.boneAnimationQueues.put(iBone.getName(), new BoneAnimationQueue(iBone));
        }
    }

    protected double adjustTick(double d) {
        if (this.shouldResetTick) {
            if (this.getAnimationState() == AnimationState.Transitioning) {
                this.tickOffset = d;
            } else if (this.getAnimationState() == AnimationState.Running) {
                this.tickOffset = d;
            }
            this.shouldResetTick = false;
            return 0.0;
        }
        return this.animationSpeed * Math.max(d - this.tickOffset, 0.0);
    }

    private AnimationPoint getTransitionPointAtTick(ExecutionContext executionContext, List<KeyFrame<Evaluatable>> list, double d, boolean bl, Axis axis, Evaluator evaluator) {
        this.setAnimTime(executionContext, d);
        return this.getAnimationPointAtTick(list, d, bl, axis, evaluator);
    }

    private AnimationPoint getAnimationPointAtTick(List<KeyFrame<Evaluatable>> list, double d, boolean bl, Axis axis, Evaluator evaluator) {
        KeyFrameLocation<KeyFrame<Evaluatable>> keyFrameLocation = this.getCurrentKeyFrameLocation(list, d);
        Object t2 = keyFrameLocation.currentFrame;
        double d2 = ((Evaluatable)((KeyFrame)t2).getStartValue()).evaluate(evaluator);
        double d3 = ((Evaluatable)((KeyFrame)t2).getEndValue()).evaluate(evaluator);
        if (bl) {
            if (!((Evaluatable)((KeyFrame)t2).getStartValue()).isConstant()) {
                d2 = Math.toRadians(d2);
                if (axis == Axis.X || axis == Axis.Y) {
                    d2 *= -1.0;
                }
            }
            if (!((Evaluatable)((KeyFrame)t2).getEndValue()).isConstant()) {
                d3 = Math.toRadians(d3);
                if (axis == Axis.X || axis == Axis.Y) {
                    d3 *= -1.0;
                }
            }
        }
        return new AnimationPoint((KeyFrame<Evaluatable>)t2, (Double)keyFrameLocation.currentTick, ((KeyFrame)t2).getLength(), d2, (Double)d3);
    }

    private KeyFrameLocation<KeyFrame<Evaluatable>> getCurrentKeyFrameLocation(List<KeyFrame<Evaluatable>> list, double d) {
        double d2 = 0.0;
        for (KeyFrame<Evaluatable> keyFrame : list) {
            if (!((d2 += keyFrame.getLength().doubleValue()) > d)) continue;
            double d3 = d - (d2 - keyFrame.getLength());
            return new KeyFrameLocation<KeyFrame<Evaluatable>>(keyFrame, d3);
        }
        return new KeyFrameLocation<KeyFrame<Evaluatable>>(list.get(list.size() - 1), d);
    }

    private void resetEventKeyFrames() {
        this.executedKeyFrames.clear();
    }

    public void markNeedsReload() {
        this.needsAnimationReload = true;
    }

    public void clearAnimationCache() {
        this.currentAnimationBuilder = new AnimationBuilder();
    }

    public double getAnimationSpeed() {
        return this.animationSpeed;
    }

    public void setAnimationSpeed(double d) {
        this.animationSpeed = d;
    }

    static {
    }

    @FunctionalInterface
    public static interface IAnimationPredicate<P extends IAnimatable> {
        public PlayState test(AnimationEvent<P> var1);
    }

    @FunctionalInterface
    public static interface ISoundListener<A extends IAnimatable> {
        public void playSound(SoundKeyframeEvent<A> var1);
    }

    @FunctionalInterface
    public static interface IParticleListener<A extends IAnimatable> {
        public void summonParticle(ParticleKeyFrameEvent<A> var1);
    }

    @FunctionalInterface
    public static interface ICustomInstructionListener<A extends IAnimatable> {
        public void executeInstruction(CustomInstructionKeyframeEvent<A> var1);
    }

    @FunctionalInterface
    public static interface ModelFetcher<T>
    extends Function<IAnimatable, IAnimatableModel<T>> {
    }
}

