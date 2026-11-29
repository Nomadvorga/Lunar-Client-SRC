/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.bobj;

import java.util.ArrayList;
import java.util.List;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJBone;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJChannel;

public class BOBJGroup {
    public String name;
    public List<BOBJChannel> channels = new ArrayList<BOBJChannel>();

    public BOBJGroup(String string) {
        super();
        this.name = string;
    }

    public void apply(BOBJBone bOBJBone, float f) {
        for (BOBJChannel bOBJChannel : this.channels) {
            bOBJChannel.apply(bOBJBone, f);
        }
    }

    public void applyInterpolate(BOBJBone bOBJBone, float f, float f2) {
        for (BOBJChannel bOBJChannel : this.channels) {
            bOBJChannel.applyInterpolate(bOBJBone, f, f2);
        }
    }

    public int getDuration() {
        int n = 0;
        for (BOBJChannel bOBJChannel : this.channels) {
            int n2 = bOBJChannel.keyframes.size();
            if (n2 <= 0) continue;
            n = Math.max(n, (int)bOBJChannel.keyframes.get((int)(n2 - 1)).frame);
        }
        return n;
    }
}

