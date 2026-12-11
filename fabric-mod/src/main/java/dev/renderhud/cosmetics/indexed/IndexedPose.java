package dev.renderhud.cosmetics.indexed;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import static dev.renderhud.cosmetics.indexed.IndexedDefinitions.*;
import static dev.renderhud.cosmetics.indexed.IndexedTransform.*;

/** Procedural sparse-index transforms recovered from the supplemental current installed client. */
public final class IndexedPose {
    private IndexedPose() {}
    public record Bounds(double minX,double minY,double minZ,double maxX,double maxY,double maxZ) {
        public Bounds {
            if (!(minX<=maxX && minY<=maxY && minZ<=maxZ)) throw new IllegalArgumentException("Invalid bounds");
        }
    }
    public enum Region { HEAD,FRONT,BACK,AROUND }
    public static Region region(BodyPart part, Bounds bounds) {
        if (part==BodyPart.HEAD) return Region.HEAD;
        if (bounds==null) return Region.FRONT;
        double center=(bounds.minZ()+bounds.maxZ())/2.0;
        if (center>0.015625) return Region.BACK;
        return bounds.minZ() < -0.125 && bounds.maxZ() > 0.125 ? Region.AROUND : Region.FRONT;
    }
    public static boolean scaleWithHelmet(Boolean override, Bounds bounds) {
        if (override!=null) return override;
        return bounds==null || bounds.minY()<0.46875 && sides(bounds.minX(),bounds.maxX())==2
                && sides(bounds.minZ(),bounds.maxZ())==2;
    }
    private static int sides(double min,double max) { return (min<=-0.21875 ? 1 : 0)+(max>=0.21875 ? 1 : 0); }
    private static int side(double min,double max) { return sides(min,max)!=1 ? 0 : max>=0.21875 ? 1 : -1; }

    /** Inputs are evaluated source conditions, including the caller's global helmet-scale setting. */
    public static IndexedTransform armorFit(Definition definition, Bounds bounds, Boolean metadataHelmetScale,
                                            boolean globalHelmetScale, boolean helmetCondition, boolean chestplateCondition) {
        var operations=new ArrayList<Operation>();
        Region region=region(definition.bodyPart(),bounds);
        if (region==Region.HEAD) {
            if (globalHelmetScale && helmetCondition) {
                if (scaleWithHelmet(definition.scaleWithHelmet(metadataHelmetScale),bounds)) {
                    operations.add(new Translate(0,-0.25f,0)); operations.add(new Scale(1.25f));
                    operations.add(new Translate(0,0.25f,0));
                } else if (bounds!=null) {
                    operations.add(new Translate(-side(bounds.minX(),bounds.maxX())*0.0625f,
                            bounds.maxY()>0.53125 ? -0.0625f : 0f,side(bounds.minZ(),bounds.maxZ())*0.0625f));
                }
            }
        } else if (chestplateCondition) {
            switch(region) {
                case FRONT -> operations.add(new Translate(0,0,-0.0625f));
                case BACK -> operations.add(new Translate(0,0,0.0625f));
                case AROUND -> operations.add(new Scale(1.25f,1,1.5f));
                default -> { }
            }
        }
        return new IndexedTransform(operations);
    }
    public static IndexedTransform skinLayerFit(Definition definition, boolean skinLayerCondition) {
        var fit=definition.skinLayerFit();
        return fit!=null && skinLayerCondition
                ? new IndexedTransform(List.of(new Translate(0,fit.translateY(),0),new Scale(fit.scale())))
                : new IndexedTransform(List.of());
    }
    public static float heightOffset(float setting, int sourceVersionIndex, boolean emoteBoneAvailable) {
        float offset=setting*0.1f;
        boolean negate=sourceVersionIndex<6 || sourceVersionIndex>=8 || emoteBoneAvailable;
        return negate ? -offset : offset;
    }
    public enum Attachment { NONE,NATIVE_PART,EMOTE_BONE }
    public enum Rejection { NONE,INVISIBLE,EMOTE_ATTACHMENT,EMOTE_DISALLOWED,ARMOR_HIDDEN,FAST_RENDER }
    /** Source state queries stay caller-owned; visibleArmor excludes elytra and hidden armor. */
    public record Eligibility(boolean playerPresent,boolean invisible,boolean emoting,
                              boolean emoteAllowsCosmetics,boolean visibleArmorInAttachmentSlot,
                              boolean showOverAttachmentArmor,boolean fastRender) {}
    public static Rejection eligibility(Definition definition, boolean renderAsHat, int sourceVersionIndex, Eligibility state) {
        if (!state.playerPresent()) return Rejection.NONE;
        if (state.invisible()) return Rejection.INVISIBLE;
        if (state.emoting()) {
            if (!renderAsHat && definition.bodyPart()!=BodyPart.BODY) return Rejection.EMOTE_ATTACHMENT;
            if (sourceVersionIndex>=6 && !state.emoteAllowsCosmetics()) return Rejection.EMOTE_DISALLOWED;
        }
        if (definition.bodyPart().hasArmorSlot() && state.visibleArmorInAttachmentSlot()) {
            if (sourceVersionIndex>=6 && state.fastRender()) return Rejection.FAST_RENDER;
            if (!definition.showWithArmor() || !state.showOverAttachmentArmor()) return Rejection.ARMOR_HIDDEN;
        }
        return Rejection.NONE;
    }
    /** emoteBoneAvailable is separate from emoting, as in the source's nullable bone lookup. */
    public record Context(int sourceVersionIndex,boolean renderAsHat,Eligibility eligibility,
                          boolean emoteBoneAvailable,boolean nativePartAvailable,boolean visiblyCrouching,
                          float hatHeightOffset,Boolean metadataHelmetScale,boolean globalHelmetScale,
                          boolean helmetCondition,boolean chestplateCondition,boolean skinLayerCondition) {
        public Context { Objects.requireNonNull(eligibility); }
    }
    /** Apply the caller's chosen native part/emote bone once, then the local operations. */
    public record Plan(Rejection rejection,Attachment attachment,BodyPart bodyPart,String emoteBone,
                       IndexedTransform beforeAttachment,IndexedTransform local) {
        public boolean eligible() { return rejection==Rejection.NONE; }
        public Evidence evidence() { return Evidence.SUPPLEMENTAL_SPARSE; }
    }
    public static Plan plan(Definition definition, Bounds bounds, Context context) {
        Objects.requireNonNull(definition); Objects.requireNonNull(context);
        var state=context.eligibility();
        Rejection rejection=eligibility(definition,context.renderAsHat(),context.sourceVersionIndex(),state);
        var before=new ArrayList<Operation>(); var local=new ArrayList<Operation>();
        Attachment attachment=Attachment.NONE;
        boolean bone=state.playerPresent() && state.emoting() && context.emoteBoneAvailable();
        if (!state.playerPresent()) {
            if (region(definition.bodyPart(),bounds)!=Region.BACK) local.add(new Rotate(Axis.Y,(float)Math.PI));
        } else if (bone) {
            attachment=Attachment.EMOTE_BONE;
            local.add(new Rotate(Axis.Z,(float)Math.PI));
            if (context.renderAsHat()) local.add(new Rotate(Axis.Y,(float)Math.PI));
            else local.add(new Translate(0,-0.35f,0));
        } else {
            if (context.sourceVersionIndex()<6 && context.sourceVersionIndex()!=0 && context.visiblyCrouching())
                before.add(new Translate(0,0.2f,0));
            if (context.nativePartAvailable()) attachment=Attachment.NATIVE_PART;
        }
        if (state.playerPresent()) {
            local.addAll(armorFit(definition,bounds,context.metadataHelmetScale(),context.globalHelmetScale(),
                    context.helmetCondition(),context.chestplateCondition()).operations());
            if (context.renderAsHat()) local.add(new Translate(0,heightOffset(context.hatHeightOffset(),context.sourceVersionIndex(),bone),0));
            local.addAll(skinLayerFit(definition,context.skinLayerCondition()).operations());
        }
        local.add(new Scale(-1,-1,1));
        return new Plan(rejection,attachment,definition.bodyPart(),definition.bodyPart().emoteBone(),
                new IndexedTransform(before),new IndexedTransform(local));
    }
}
