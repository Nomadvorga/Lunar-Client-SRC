/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.tuple.Pair
 */
package software.bernie.geckolib3.core.processor;

import com.eliotlash.molang.ast.Evaluator;
import com.eliotlash.molang.variables.ExecutionContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.IAnimatableModel;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.keyframe.AnimationPoint;
import software.bernie.geckolib3.core.keyframe.BoneAnimationQueue;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.core.snapshot.BoneSnapshot;
import software.bernie.geckolib3.core.snapshot.DirtyTracker;
import software.bernie.geckolib3.core.util.MathUtil;

public class AnimationProcessor<T extends IAnimatable> {
    public boolean reloadAnimations = false;
    private List<IBone> modelRendererList = new ArrayList<IBone>();
    private double lastTickValue = -1.0;
    private Set<Integer> animatedEntities = new HashSet<Integer>();
    private final IAnimatableModel animatedModel;

    public AnimationProcessor(IAnimatableModel iAnimatableModel) {
        super();
        this.animatedModel = iAnimatableModel;
    }

    public void tickAnimation(IAnimatable iAnimatable, Integer n, double d, AnimationEvent animationEvent, Evaluator evaluator, ExecutionContext executionContext, boolean bl) {
        BoneSnapshot boneSnapshot;
        BoneSnapshot boneSnapshot2;
        IBone iBone;
        if (d != this.lastTickValue) {
            this.animatedEntities.clear();
        } else if (this.animatedEntities.contains(n)) {
            return;
        }
        this.lastTickValue = d;
        this.animatedEntities.add(n);
        AnimationData animationData = iAnimatable.getFactory().getOrCreateAnimationData(n);
        HashMap<String, DirtyTracker> hashMap = this.createNewDirtyTracker();
        this.updateBoneSnapshots(animationData.getBoneSnapshotCollection());
        HashMap<String, Pair<IBone, BoneSnapshot>> hashMap2 = animationData.getBoneSnapshotCollection();
        for (AnimationController animationController : animationData.getAnimationControllers().values()) {
            if (this.reloadAnimations) {
                animationController.markNeedsReload();
                animationController.getBoneAnimationQueues().clear();
            }
            animationController.isJustStarting = animationData.isFirstTick;
            animationEvent.setController(animationController);
            animationController.process(d, animationEvent, this.modelRendererList, hashMap2, evaluator, executionContext, bl);
            for (BoneAnimationQueue object : animationController.getBoneAnimationQueues().values()) {
                iBone = object.bone;
                boneSnapshot2 = (BoneSnapshot)hashMap2.get(iBone.getName()).getRight();
                boneSnapshot = iBone.getInitialSnapshot();
                AnimationPoint animationPoint = (AnimationPoint)object.rotationXQueue.poll();
                AnimationPoint animationPoint2 = (AnimationPoint)object.rotationYQueue.poll();
                AnimationPoint animationPoint3 = (AnimationPoint)object.rotationZQueue.poll();
                AnimationPoint animationPoint4 = (AnimationPoint)object.positionXQueue.poll();
                AnimationPoint animationPoint5 = (AnimationPoint)object.positionYQueue.poll();
                AnimationPoint animationPoint6 = (AnimationPoint)object.positionZQueue.poll();
                AnimationPoint animationPoint7 = (AnimationPoint)object.scaleXQueue.poll();
                AnimationPoint animationPoint8 = (AnimationPoint)object.scaleYQueue.poll();
                AnimationPoint animationPoint9 = (AnimationPoint)object.scaleZQueue.poll();
                DirtyTracker dirtyTracker = hashMap.get(iBone.getName());
                if (dirtyTracker == null) continue;
                if (animationPoint != null && animationPoint2 != null && animationPoint3 != null) {
                    iBone.setRotationX(MathUtil.lerpValues(animationPoint, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs) + boneSnapshot.rotationValueX);
                    iBone.setRotationY(MathUtil.lerpValues(animationPoint2, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs) + boneSnapshot.rotationValueY);
                    iBone.setRotationZ(MathUtil.lerpValues(animationPoint3, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs) + boneSnapshot.rotationValueZ);
                    boneSnapshot2.rotationValueX = iBone.getRotationX();
                    boneSnapshot2.rotationValueY = iBone.getRotationY();
                    boneSnapshot2.rotationValueZ = iBone.getRotationZ();
                    boneSnapshot2.isCurrentlyRunningRotationAnimation = true;
                    dirtyTracker.hasRotationChanged = true;
                }
                if (animationPoint4 != null && animationPoint5 != null && animationPoint6 != null) {
                    iBone.setPositionX(MathUtil.lerpValues(animationPoint4, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs));
                    iBone.setPositionY(MathUtil.lerpValues(animationPoint5, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs));
                    iBone.setPositionZ(MathUtil.lerpValues(animationPoint6, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs));
                    boneSnapshot2.positionOffsetX = iBone.getPositionX();
                    boneSnapshot2.positionOffsetY = iBone.getPositionY();
                    boneSnapshot2.positionOffsetZ = iBone.getPositionZ();
                    boneSnapshot2.isCurrentlyRunningPositionAnimation = true;
                    dirtyTracker.hasPositionChanged = true;
                }
                if (animationPoint7 == null || animationPoint8 == null || animationPoint9 == null) continue;
                iBone.setScaleX(MathUtil.lerpValues(animationPoint7, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs));
                iBone.setScaleY(MathUtil.lerpValues(animationPoint8, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs));
                iBone.setScaleZ(MathUtil.lerpValues(animationPoint9, animationController.easingType, animationController.customEasingMethod, animationController.easingArgs));
                boneSnapshot2.scaleValueX = iBone.getScaleX();
                boneSnapshot2.scaleValueY = iBone.getScaleY();
                boneSnapshot2.scaleValueZ = iBone.getScaleZ();
                boneSnapshot2.isCurrentlyRunningScaleAnimation = true;
                dirtyTracker.hasScaleChanged = true;
            }
        }
        this.reloadAnimations = false;
        double d2 = animationData.getResetSpeed();
        for (Map.Entry<String, DirtyTracker> entry : hashMap.entrySet()) {
            double d3;
            iBone = entry.getValue().model;
            boneSnapshot2 = iBone.getInitialSnapshot();
            boneSnapshot = (BoneSnapshot)hashMap2.get(entry.getKey()).getRight();
            if (boneSnapshot == null) {
                if (!bl) continue;
                throw new RuntimeException("Could not find save snapshot for bone: " + entry.getValue().model.getName() + ". Please don't add bones that are used in an animation at runtime.");
            }
            if (!entry.getValue().hasRotationChanged) {
                if (boneSnapshot.isCurrentlyRunningRotationAnimation) {
                    boneSnapshot.mostRecentResetRotationTick = (float)d;
                    boneSnapshot.isCurrentlyRunningRotationAnimation = false;
                }
                d3 = Math.min((d - (double)boneSnapshot.mostRecentResetRotationTick) / d2, 1.0);
                iBone.setRotationX(MathUtil.lerpValues(d3, boneSnapshot.rotationValueX, boneSnapshot2.rotationValueX));
                iBone.setRotationY(MathUtil.lerpValues(d3, boneSnapshot.rotationValueY, boneSnapshot2.rotationValueY));
                iBone.setRotationZ(MathUtil.lerpValues(d3, boneSnapshot.rotationValueZ, boneSnapshot2.rotationValueZ));
                if (d3 >= 1.0) {
                    boneSnapshot.rotationValueX = iBone.getRotationX();
                    boneSnapshot.rotationValueY = iBone.getRotationY();
                    boneSnapshot.rotationValueZ = iBone.getRotationZ();
                }
            }
            if (!entry.getValue().hasPositionChanged) {
                if (boneSnapshot.isCurrentlyRunningPositionAnimation) {
                    boneSnapshot.mostRecentResetPositionTick = (float)d;
                    boneSnapshot.isCurrentlyRunningPositionAnimation = false;
                }
                d3 = Math.min((d - (double)boneSnapshot.mostRecentResetPositionTick) / d2, 1.0);
                iBone.setPositionX(MathUtil.lerpValues(d3, boneSnapshot.positionOffsetX, boneSnapshot2.positionOffsetX));
                iBone.setPositionY(MathUtil.lerpValues(d3, boneSnapshot.positionOffsetY, boneSnapshot2.positionOffsetY));
                iBone.setPositionZ(MathUtil.lerpValues(d3, boneSnapshot.positionOffsetZ, boneSnapshot2.positionOffsetZ));
                if (d3 >= 1.0) {
                    boneSnapshot.positionOffsetX = iBone.getPositionX();
                    boneSnapshot.positionOffsetY = iBone.getPositionY();
                    boneSnapshot.positionOffsetZ = iBone.getPositionZ();
                }
            }
            if (entry.getValue().hasScaleChanged) continue;
            if (boneSnapshot.isCurrentlyRunningScaleAnimation) {
                boneSnapshot.mostRecentResetScaleTick = (float)d;
                boneSnapshot.isCurrentlyRunningScaleAnimation = false;
            }
            d3 = Math.min((d - (double)boneSnapshot.mostRecentResetScaleTick) / d2, 1.0);
            iBone.setScaleX(MathUtil.lerpValues(d3, boneSnapshot.scaleValueX, boneSnapshot2.scaleValueX));
            iBone.setScaleY(MathUtil.lerpValues(d3, boneSnapshot.scaleValueY, boneSnapshot2.scaleValueY));
            iBone.setScaleZ(MathUtil.lerpValues(d3, boneSnapshot.scaleValueZ, boneSnapshot2.scaleValueZ));
            if (!(d3 >= 1.0)) continue;
            boneSnapshot.scaleValueX = iBone.getScaleX();
            boneSnapshot.scaleValueY = iBone.getScaleY();
            boneSnapshot.scaleValueZ = iBone.getScaleZ();
        }
        animationData.isFirstTick = false;
    }

    private HashMap<String, DirtyTracker> createNewDirtyTracker() {
        HashMap<String, DirtyTracker> hashMap = new HashMap<String, DirtyTracker>();
        for (IBone iBone : this.modelRendererList) {
            hashMap.put(iBone.getName(), new DirtyTracker(false, false, false, iBone));
        }
        return hashMap;
    }

    private void updateBoneSnapshots(HashMap<String, Pair<IBone, BoneSnapshot>> hashMap) {
        for (IBone iBone : this.modelRendererList) {
            if (hashMap.containsKey(iBone.getName())) continue;
            hashMap.put(iBone.getName(), (Pair<IBone, BoneSnapshot>)Pair.of((Object)iBone, (Object)new BoneSnapshot(iBone.getInitialSnapshot())));
        }
    }

    public IBone getBone(String string) {
        return this.modelRendererList.stream().filter(iBone -> iBone.getName().equals(string)).findFirst().orElse(null);
    }

    public void registerModelRenderer(IBone iBone) {
        iBone.saveInitialSnapshot();
        this.modelRendererList.add(iBone);
    }

    public void clearModelRendererList() {
        this.modelRendererList.clear();
    }

    public List<IBone> getModelRendererList() {
        return this.modelRendererList;
    }

    public void preAnimationSetup(IAnimatable iAnimatable, double d) {
        this.animatedModel.setMolangQueries(iAnimatable, d);
    }
}

