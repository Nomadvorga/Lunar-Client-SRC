package dev.lunarmodules.modules.blockoutline;

import static dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.*;
import static dev.lunarmodules.modules.blockoutline.BlockOutlineGeometry.*;
import static dev.lunarmodules.modules.blockoutline.BlockOutlineSettings.*;
import java.util.List;
import java.util.Objects;

/** Recovered event dispatch, color traversal and world-selection rendering. */
public final class BlockOutline implements AutoCloseable {
    public static final String ID="BLOCK_OUTLINE", MODULE_ID="block-outline";
    public final BlockOutlineSettings settings=new BlockOutlineSettings();
    private int outlineTicks,overlayTicks;
    private AutoCloseable registration;
    public int outlineTicks() { return outlineTicks; }
    public int overlayTicks() { return overlayTicks; }
    /** C_04508 cadence is provided by the adapter; this is not wall time or a guessed frame clock. */
    public void onTraversalEvent() {
        if(!settings.enabled) return;
        outlineTicks++;
        if(outlineTicks >= 60.0f*settings.blockOutlineTraversalSpeed()) outlineTicks=0;
        overlayTicks++;
        if(overlayTicks >= 60.0f*settings.blockOverlayTraversalSpeed()) overlayTicks=0;
    }
    public record Colors(Rgba first,Rgba second,boolean gradient) { }
    public Colors colors(boolean overlay,Renderer renderer,ColorContext context) {
        ColorSetting start=overlay ? settings.blockOverlayColor:settings.blockOutlineColor;
        ColorSetting end=overlay ? settings.blockOverlayColorEnd:settings.blockOutlineColorEnd;
        String mode=overlay ? settings.blockOverlayMode().name():settings.blockOutlineMode().name();
        if(mode.equals("INVERTED") || mode.equals("DARKEN")) {
            Rgba c=new Rgba(255.0f,255.0f,255.0f,255.0f); return new Colors(c,c,false);
        }
        // Each accessor independently samples the source clock, matching C_02748 calls.
        float r=start.red(0.0f,context),g=start.green(0.0f,context),b=start.blue(0.0f,context),a=start.alpha(0.0f,context);
        Rgba first=new Rgba(r,g,b,a);
        if(mode.equals("STATIC")) return new Colors(first,first,false);
        boolean traversal=overlay ? settings.blockOverlayTraversal:settings.blockOutlineTraversal;
        if(mode.equals("RAINBOW")) {
            float R,G,B;
            if(traversal) { R=start.red(50.0f,context); G=start.green(50.0f,context); B=start.blue(50.0f,context); }
            else { R=1.0f-r; G=1.0f-g; B=1.0f-b; }
            return new Colors(first,new Rgba(R,G,B,a),true);
        }
        float R=end.red(50.0f,context),G=end.green(50.0f,context),B=end.blue(50.0f,context),A=end.alpha(0.0f,context);
        boolean interpolate=(overlay ? settings.blockOverlayInterpolateAlpha:settings.blockOutlineInterpolateAlpha) && a!=A;
        float firstAlpha,secondAlpha;
        if(!traversal && !interpolate) firstAlpha=secondAlpha=a;
        else {
            float speed=overlay ? settings.blockOverlayTraversalSpeed():settings.blockOutlineTraversalSpeed();
            int tick=overlay ? overlayTicks:outlineTicks;
            float t=(tick+renderer.partialTicks())/(30.0f*speed);
            t=t>=1.0f ? 2.0f-t:t;
            if(interpolate) { firstAlpha=lerp(a,A,t); secondAlpha=lerp(a,A,1.0f-t); }
            else firstAlpha=secondAlpha=a;
            if(traversal) {
                float v=lerp(r,R,t); R=lerp(R,r,t); r=v;
                v=lerp(g,G,t); G=lerp(G,g,t); g=v;
                v=lerp(b,B,t); B=lerp(B,b,t); b=v;
            }
        }
        return new Colors(new Rgba(r,g,b,firstAlpha),new Rgba(R,G,B,secondAlpha),true);
    }
    private static float lerp(float first,float second,float t) { return t>=1.0f ? second : (t<=0.0f ? first : first+(second-first)*t); }
    public void onSelection(Event event,int sourceVersion,Game game,ColorContext colorContext,JomlPrimitives math) {
        Objects.requireNonNull(event);
        if(!settings.enabled) return;
        event.cancel();
        if(!settings.blockOutlineShowHiddenFoliage && hiddenFoliage(Objects.requireNonNull(game))) {
            Hit hit=game.mouseOver();
            if(game.world().foliage(hit.position())) return;
        }
        if(settings.blockOverlay) pass(true,event,sourceVersion,game,colorContext,math);
        if(settings.blockOutline) pass(false,event,sourceVersion,game,colorContext,math);
    }
    private static boolean hiddenFoliage(Game game) {
        OverlayState overlay=game.overlayMod();
        return overlay!=null && overlay.enabled() && overlay.hideFoliage();
    }
    private void pass(boolean overlay,Event event,int version,Game game,ColorContext context,JomlPrimitives math) {
        Renderer r=Objects.requireNonNull(event.renderer(),"native renderer required");
        Colors colors=colors(overlay,r,context);
        boolean inverted=overlay && (settings.blockOverlayMode()==OverlayMode.INVERTED || settings.blockOverlayMode()==OverlayMode.DARKEN);
        if(inverted) {
            r.state(StateCall.CONTEXT_01245); r.globalColor(1.0f,1.0f,1.0f,1.0f);
            if(settings.blockOverlayMode()==OverlayMode.INVERTED) r.blend(Blend.DST_COLOR,Blend.ONE_MINUS_DST_COLOR);
            else r.blend(Blend.ONE_MINUS_DST_COLOR,Blend.DST_COLOR);
        } else { r.shade(Shade.SMOOTH); r.globalColor(1.0f,1.0f,1.0f,1.0f); }
        Side side=null;
        if(settings.blockOutlineSide) { Hit hit=Objects.requireNonNull(game).mouseOver(); if(hit.block()) side=hit.side(); }
        if(version<=5) {
            LegacySelection selection=(LegacySelection)event.selection();
            if(overlay) overlay(r,false,pipeline(),side,selection.box(),null,colors.first,colors.second,false,math);
            else {
                LegacyLines lines=new LegacyLines(r,settings.blockOutlineWidth()); lines.color(colors.first);
                // m_16027 re-reads mouseOver when a side was supplied; a changed miss renders the whole box.
                if(side!=null) { Hit hit=Objects.requireNonNull(game).mouseOver(); side=hit.block() ? hit.side():null; }
                boxLines(lines,side,selection.box(),colors.first,colors.second); lines.end();
            }
        } else {
            ModernSelection selection=(ModernSelection)event.selection();
            Shape shape=selection.shape();
            if(settings.blockOutlineMultiBlock) shape=multiBlock(shape,Objects.requireNonNull(game));
            if(overlay) renderModernOverlay(r,shape,side,colors,math);
            else {
                r.state(StateCall.CONTEXT_01252);
                if(settings.blockOutlineAccurate) {
                    ModernLines lines=Objects.requireNonNull(r.modernLines(settings.blockOutlineWidth(),false),"modern line service");
                    shapeLines(lines,selection.pose(),shape,side,colors.first,colors.second,colors.gradient,math); lines.end();
                    if(colors.gradient) { if(inverted) r.state(StateCall.CONTEXT_01247); else r.shade(Shade.FLAT); return; }
                } else {
                    ModernLines lines=Objects.requireNonNull(r.modernLines(settings.blockOutlineWidth(),false),"modern line service");
                    // m_01174 sets source default color; m_01177 is native modern line implementation.
                    NativeLineSegments segments = nativeSegments(lines);
                    ((ModernSegmentLines)lines).defaultColor(colors.first);
                    Side boxSide=side;
                    if(boxSide!=null) { Hit hit=Objects.requireNonNull(game).mouseOver(); boxSide=hit.block() ? hit.side():null; }
                    boxLines(segments,boxSide,shape.bounds(),colors.first,colors.second); lines.end();
                }
                r.state(StateCall.CONTEXT_01253);
            }
        }
        if(inverted) r.state(StateCall.CONTEXT_01247); else r.shade(Shade.FLAT);
    }
    /** m_01177 modern behavior is version native; caller must supply this primitive alongside per-vertex lines. */
    public interface NativeLineSegments extends Lines { }
    public interface ModernSegmentLines extends ModernLines, NativeLineSegments {
        /** Source m_01174 is distinct from per-vertex m_01180/color. */
        void defaultColor(Rgba color);
    }
    private static NativeLineSegments nativeSegments(ModernLines lines) {
        if(lines instanceof ModernSegmentLines segments) return segments;
        throw new UnsupportedOperationException("Modern bounds outline requires native C_00337.m_01177 primitive; implementation absent from original JAR");
    }
    private Pipeline pipeline() { return switch(settings.blockOverlayMode()) { case INVERTED -> Pipeline.INVERTED; case DARKEN -> Pipeline.DARKEN; default -> Pipeline.GENERIC; }; }
    private void renderModernOverlay(Renderer r,Shape shape,Side side,Colors c,JomlPrimitives math) {
        if(settings.blockOverlayAccurate) {
            if(!c.gradient) {
                for(Box box:shape.boxes()) overlay(r,true,pipeline(),side,box,null,c.first,c.second,false,math);
                return;
            }
            List<Box> boxes=shape.boxes();
            if(boxes.size()!=1) {
                Box bounds=shape.bounds();
                // m_16033 calls toAabbs again; preserve the provider access/cadence.
                for(Box box:shape.boxes()) overlay(r,true,pipeline(),side,box,bounds,c.first,c.second,true,math);
                return;
            }
        }
        overlay(r,true,pipeline(),side,shape.bounds(),null,c.first,c.second,false,math);
    }
    public static Shape multiBlock(Shape shape,Game game) {
        World world=game.world();
        if(world==null) return shape;
        Hit hit=game.mouseOver();
        if(hit.block()) {
            Position p=hit.position(); Side direction=world.state(p).multiBlockDirection(world,p);
            if(direction!=null) {
                Position neighbor=p.add(direction); BlockState other=world.state(neighbor); Camera camera=game.camera();
                Shape moved=other.shape(world,neighbor).move(neighbor.x()-camera.x(),neighbor.y()-camera.y(),neighbor.z()-camera.z());
                return shape.join(moved);
            }
        }
        return shape;
    }
    private static final class LegacyLines implements Lines {
        final Renderer renderer; final float width; Buffer buffer; boolean colored,source01602;
        LegacyLines(Renderer r,float width) { renderer=r; this.width=width; begin(Format.POSITION); }
        void begin(Format format) { buffer=Objects.requireNonNull(renderer.legacyLines(format)); source01602=renderer.query(StateQuery.NATIVE_01602); }
        void color(Rgba c) {
            if(!colored) { colored=true; renderer.lineWidth(width); buffer.end(); begin(Format.POSITION_COLOR); }
        }
        public void line(double x,double y,double z,double X,double Y,double Z,Rgba a,Rgba b) {
            buffer.position(x,y,z); if(colored) buffer.color(a.r(),a.g(),a.b(),a.a()); buffer.endVertex();
            buffer.position(X,Y,Z); if(colored) buffer.color(b.r(),b.g(),b.b(),b.a()); buffer.endVertex();
        }
        void end() { renderer.lineWidth(width); renderer.state(StateCall.NATIVE_01601); buffer.end(); if(source01602) renderer.state(StateCall.NATIVE_01600); }
    }
    @FunctionalInterface public interface HookInstaller { AutoCloseable install(BlockOutline hooks,int priority); }
    public void attach(HookInstaller installer) {
        if(registration!=null) throw new IllegalStateException("BlockOutline hooks already attached");
        registration=Objects.requireNonNull(Objects.requireNonNull(installer).install(this,100));
    }
    @Override public void close() throws Exception { if(registration!=null) { registration.close(); registration=null; } }
}
