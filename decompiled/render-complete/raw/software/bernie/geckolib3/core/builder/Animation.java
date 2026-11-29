/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.builder;

import com.eliotlash.molang.ast.Evaluatable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import software.bernie.geckolib3.core.keyframe.BoneAnimation;
import software.bernie.geckolib3.core.keyframe.EventKeyFrame;
import software.bernie.geckolib3.core.keyframe.ParticleEventKeyFrame;

public class Animation {
    public String animationName;
    public Double animationLength;
    public boolean loop = true;
    public Map<String, BoneAnimation> boneAnimations;
    public List<EventKeyFrame<String>> soundKeyFrames = new ArrayList<EventKeyFrame<String>>();
    public List<ParticleEventKeyFrame> particleKeyFrames = new ArrayList<ParticleEventKeyFrame>();
    public List<EventKeyFrame<Evaluatable>> customInstructionKeyframes = new ArrayList<EventKeyFrame<Evaluatable>>();

    public Animation() {
        super();
    }
}

