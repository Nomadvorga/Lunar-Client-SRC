/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.tuple.Pair
 */
package software.bernie.geckolib3.core.manager;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.lang3.tuple.Pair;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.core.snapshot.BoneSnapshot;

public class AnimationData {
    private HashMap<String, Pair<IBone, BoneSnapshot>> boneSnapshotCollection;
    private HashMap<String, AnimationController> animationControllers = new LinkedHashMap<String, AnimationController>();
    public double tick;
    public boolean isFirstTick = true;
    private double resetTickLength = 1.0;
    public Double startTick;
    public Object ticker;
    public boolean shouldPlayWhilePaused = false;

    public AnimationData() {
        super();
        this.boneSnapshotCollection = new HashMap();
    }

    public AnimationController addAnimationController(AnimationController animationController) {
        return this.animationControllers.put(animationController.getName(), animationController);
    }

    public HashMap<String, Pair<IBone, BoneSnapshot>> getBoneSnapshotCollection() {
        return this.boneSnapshotCollection;
    }

    public void setBoneSnapshotCollection(HashMap<String, Pair<IBone, BoneSnapshot>> hashMap) {
        this.boneSnapshotCollection = hashMap;
    }

    public void clearSnapshotCache() {
        this.boneSnapshotCollection = new HashMap();
    }

    public double getResetSpeed() {
        return this.resetTickLength;
    }

    public void setResetSpeedInTicks(double d) {
        this.resetTickLength = d < 0.0 ? 0.0 : d;
    }

    public Map<String, AnimationController> getAnimationControllers() {
        return this.animationControllers;
    }
}

