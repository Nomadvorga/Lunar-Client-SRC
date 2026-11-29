/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.keyframe;

import java.util.ArrayList;
import java.util.List;
import software.bernie.geckolib3.core.keyframe.KeyFrame;

public class VectorKeyFrameList<T extends KeyFrame> {
    public List<T> xKeyFrames;
    public List<T> yKeyFrames;
    public List<T> zKeyFrames;

    public VectorKeyFrameList(List<T> list, List<T> list2, List<T> list3) {
        super();
        this.xKeyFrames = list;
        this.yKeyFrames = list2;
        this.zKeyFrames = list3;
    }

    public VectorKeyFrameList() {
        super();
        this.xKeyFrames = new ArrayList<T>();
        this.yKeyFrames = new ArrayList<T>();
        this.zKeyFrames = new ArrayList<T>();
    }

    public double getLastKeyframeTime() {
        double d = 0.0;
        for (KeyFrame keyFrame : this.xKeyFrames) {
            d += keyFrame.getLength().doubleValue();
        }
        double d2 = 0.0;
        for (KeyFrame keyFrame : this.yKeyFrames) {
            d2 += keyFrame.getLength().doubleValue();
        }
        double d3 = 0.0;
        for (KeyFrame keyFrame : this.zKeyFrames) {
            d3 += keyFrame.getLength().doubleValue();
        }
        return Math.max(d, Math.max(d2, d3));
    }
}

