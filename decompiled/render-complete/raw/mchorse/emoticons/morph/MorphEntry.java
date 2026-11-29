/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package mchorse.emoticons.morph;

import java.util.List;
import lombok.Generated;
import mchorse.emoticons.morph.Morph;

public class MorphEntry {
    private String title;
    private String description;
    private List<Morph> morphs;

    @Generated
    public String getTitle() {
        return this.title;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public List<Morph> getMorphs() {
        return this.morphs;
    }

    @Generated
    public MorphEntry(String string, String string2, List<Morph> list) {
        super();
        this.title = string;
        this.description = string2;
        this.morphs = list;
    }
}

