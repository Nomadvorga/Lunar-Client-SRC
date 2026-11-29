/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.lwjgl.opengl.GL15
 */
package mchorse.emoticons.skin_n_bones.api.animation;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMesh;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionPlayback;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJAction;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJLoader;
import mchorse.mclib.utils.resources.RLUtils;
import org.lwjgl.opengl.GL15;

public class Animation {
    public String name;
    public BOBJLoader.BOBJData data;
    public List<AnimationMesh> meshes;
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO mc;

    public Animation(String string, BOBJLoader.BOBJData bOBJData) {
        super();
        this.name = string;
        this.data = bOBJData;
        this.mc = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR();
        this.meshes = new ArrayList<AnimationMesh>();
    }

    public void reload(BOBJLoader.BOBJData bOBJData) {
        this.data = bOBJData;
        this.delete();
        this.init();
    }

    public ActionPlayback createAction(ActionPlayback actionPlayback, ActionConfig actionConfig, boolean bl) {
        return this.createAction(actionPlayback, actionConfig, bl, 1);
    }

    public ActionPlayback createAction(ActionPlayback actionPlayback, ActionConfig actionConfig, boolean bl, int n) {
        BOBJAction bOBJAction = this.data.actions.get(actionConfig.name);
        if (bOBJAction == null) {
            return null;
        }
        if (actionPlayback != null && actionPlayback.action == bOBJAction) {
            actionPlayback.config = actionConfig;
            actionPlayback.setSpeed(1.0f);
            return actionPlayback;
        }
        return new ActionPlayback(bOBJAction, actionConfig, bl, n);
    }

    public void init() {
        Map<String, BOBJLoader.CompiledData> map = BOBJLoader.loadMeshes(this.data);
        for (Map.Entry<String, BOBJLoader.CompiledData> entry : map.entrySet()) {
            String string = entry.getKey();
            AnimationMesh animationMesh = new AnimationMesh(this, string, entry.getValue());
            animationMesh.texture = RLUtils.create("s_b", this.name + "/textures/" + string + "/default.png");
            this.meshes.add(animationMesh);
        }
    }

    public void delete() {
        for (AnimationMesh animationMesh : this.meshes) {
            animationMesh.delete();
        }
        this.meshes.clear();
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public void renderLegacy(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR, Map<String, AnimationMeshConfig> map) {
        for (AnimationMesh animationMesh : this.meshes) {
            animationMesh.renderLegacy(cOCIOCRRHIIRIROIHICIROOIIHCHIR, this.mc, map == null ? null : map.get(animationMesh.name));
        }
        GL15.glBindBuffer((int)34962, (int)0);
        GL15.glBindBuffer((int)34963, (int)0);
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public List<com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> renderPasses(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Map<String, AnimationMeshConfig> map, int n) {
        ArrayList<com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> arrayList = new ArrayList<com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH>();
        for (AnimationMesh animationMesh : this.meshes) {
            AnimationMeshConfig animationMeshConfig = map == null ? null : map.get(animationMesh.name);
            arrayList.add(new com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(animationMesh.getTexture(animationMeshConfig), (bl, hRIIORRRCCIIHRRIOHOHHIHROCIOHI) -> animationMesh.renderModern(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, animationMeshConfig, (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)hRIIORRRCCIIHRRIOHOHHIHROCIOHI, (boolean)bl, null)));
            if (animationMeshConfig == null || animationMeshConfig.extraAttachedPass == null) continue;
            arrayList.add(new com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(animationMeshConfig.extraAttachedPass.atlasLocation, (bl, hRIIORRRCCIIHRRIOHOHHIHROCIOHI) -> animationMesh.renderModern(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, animationMeshConfig, (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)hRIIORRRCCIIHRRIOHOHHIHROCIOHI, (boolean)bl, animationMeshConfig.extraAttachedPass), animationMeshConfig.extraAttachedPass.renderType, true));
        }
        return arrayList;
    }
}

