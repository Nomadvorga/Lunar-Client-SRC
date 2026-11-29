/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.keyframe;

import com.eliotlash.molang.ast.Evaluatable;
import software.bernie.geckolib3.core.keyframe.KeyFrame;
import software.bernie.geckolib3.core.keyframe.VectorKeyFrameList;

public class BoneAnimation {
    public String boneName;
    public VectorKeyFrameList<KeyFrame<Evaluatable>> rotationKeyFrames;
    public VectorKeyFrameList<KeyFrame<Evaluatable>> positionKeyFrames;
    public VectorKeyFrameList<KeyFrame<Evaluatable>> scaleKeyFrames;

    public BoneAnimation() {
        super();
    }
}

