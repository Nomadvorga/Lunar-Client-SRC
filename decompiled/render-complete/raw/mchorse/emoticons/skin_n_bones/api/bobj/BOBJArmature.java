/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.bobj;

import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.vecmath.Matrix4f;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJBone;

public class BOBJArmature
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public String name;
    public String action = "";
    public Map<String, BOBJBone> bones = new HashMap<String, BOBJBone>();
    public List<BOBJBone> orderedBones = new ArrayList<BOBJBone>();
    public List<BOBJBone> ikBones = new ArrayList<BOBJBone>();
    public Matrix4f[] matrices;
    private boolean initialized;

    public BOBJArmature(String string) {
        super();
        this.name = string;
    }

    public void addBone(BOBJBone bOBJBone) {
        this.bones.put(bOBJBone.name, bOBJBone);
        this.orderedBones.add(bOBJBone);
    }

    public void initArmature() {
        if (!this.initialized) {
            ArrayList<BOBJBone> arrayList = new ArrayList<BOBJBone>();
            for (BOBJBone bOBJBone2 : this.bones.values()) {
                if (bOBJBone2.hasModifiers()) {
                    arrayList.add(bOBJBone2);
                }
                if (!bOBJBone2.parent.isEmpty()) {
                    bOBJBone2.parentBone = this.bones.get(bOBJBone2.parent);
                    bOBJBone2.relBoneMat.set(bOBJBone2.parentBone.boneMat);
                    bOBJBone2.relBoneMat.invert();
                    bOBJBone2.relBoneMat.mul(bOBJBone2.boneMat);
                    continue;
                }
                bOBJBone2.relBoneMat.set(bOBJBone2.boneMat);
            }
            if (!arrayList.isEmpty()) {
                this.ikBones = arrayList;
            }
            this.orderedBones.sort(Comparator.comparingInt(bOBJBone -> bOBJBone.index));
            this.matrices = new Matrix4f[this.orderedBones.size()];
            this.initialized = true;
        }
    }

    public void setupMatrices() {
        for (BOBJBone bOBJBone : this.orderedBones) {
            this.matrices[bOBJBone.index] = bOBJBone.compute();
        }
    }

    @Override
    public void applyBoneTransform(Matrix4f matrix4f, String string) {
        BOBJBone bOBJBone = this.bones.get(string);
        if (bOBJBone != null) {
            matrix4f.mul(bOBJBone.mat);
        }
    }
}

