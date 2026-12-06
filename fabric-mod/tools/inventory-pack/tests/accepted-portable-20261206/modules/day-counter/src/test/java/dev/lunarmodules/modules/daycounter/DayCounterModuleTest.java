package dev.lunarmodules.modules.daycounter;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.TextAlignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Map;

/** Fixtures: DayCounter.C_03110.m_15366, m_15369, m_15370; C_04338.m_15191. */
public final class DayCounterModuleTest {
    private static int checks;
    public static void main(String[] args) {
        DayCounterModule module = new DayCounterModule();
        eq(module.settings().useWorldType, false); eq(module.settings().hud.enabled, false);
        eq(module.settings().hud.anchor, Anchor.TOP_CENTER);
        eq(DayCounterModule.SIZE.minWidth(), 46); eq(DayCounterModule.SIZE.width(), 56);
        eq(DayCounterModule.SIZE.maxWidth(), 62); eq(DayCounterModule.SIZE.height(), 18);
        DayCounterModule.TranslationProvider tr = (key, days) -> key + ":" + days;
        eq(module.value(new DayCounterModule.Input(false, false, 0, 0, false), tr), null);
        eq(module.value(new DayCounterModule.Input(false, false, 0, 0, true), tr), "days:21");
        eq(module.value(new DayCounterModule.Input(true, false, 48000, 24000, false), tr), null);
        for (long[] fixture : new long[][] {{0,0},{23999,0},{24000,1},{47999,1},{48000,2},
                {-23999,0},{-24000,-1},{Long.MAX_VALUE,384307168202282L}}) {
            long ticks = fixture[0], days = fixture[1];
            eq(module.value(new DayCounterModule.Input(true, true, 999999, ticks, false), tr),
                (days == 1 ? "day:" : "days:") + days);
        }
        module.settings().useWorldType = true;
        eq(module.value(new DayCounterModule.Input(true, true, 24000, 48000, false), tr), "day:1");
        eq(module.value(new DayCounterModule.Input(true, false, 24000, 48000, true), tr), "days:21");
        RecordingCanvas c = new RecordingCanvas();
        var input = new DayCounterModule.Input(true, true, 24000, 0, false);
        eq(module.render(c, input, tr, 320, 240), null); eq(c.text.size(), 0);
        module.settings().hud.enabled = true;
        var layout = module.render(c, input, tr, 320, 240);
        eq(layout.text(), "day:1"); near(layout.placement().width(), 38f);
        // C_04309 places using the previous frame's dimensions; a fresh HUD starts at width zero.
        near(layout.placement().height(), 18f); near(layout.placement().x(), 160f);
        near(layout.placement().y(), 2f); near(layout.textY(), 18f / 1.88f - 4.5f + 0.5f);
        eq(c.fills, 1); eq(c.pushes, c.pops);
        // Fixed policy overrides a true user option and ignores backgroundWidth=62.
        module.settings().hud.backgroundWidth = 62;
        layout = module.render(c, input, tr, 320, 240);
        near(layout.placement().width(), 38f); near(layout.placement().x(), 141f);
        module.settings().hud.background = false;
        module.settings().hud.bracketColor = 0xff00ff00;
        c.text.clear();
        layout = module.render(c, input, tr, 320, 240);
        eq(layout.text(), "[day:1]"); near(layout.placement().width(), 42f);
        near(layout.placement().height(), 9f); eq(c.text, List.of("[", "day:1", "]"));
        module.settings().hud.enabled = false;
        eq(module.render(c, new DayCounterModule.Input(false, false, 0, 0, true), tr, 320, 240).text(), "[days:21]");
        eq(c.pushes, c.pops);
        // C_02712 persists nondefaults; the policy is independent of its saved static-width preference.
        module.settings().hud.enabled = true;
        module.settings().hud.x = 12; module.settings().hud.textColor = 0xff123456;
        var saved = module.save();
        DayCounterModule loaded = new DayCounterModule(); loaded.load(saved);
        eq(loaded.save(), saved); eq(loaded.settings().useWorldType, true);
        eq(loaded.settings().hud.textColor, 0xff123456);
        eq(loaded.settings().hud.effectiveStaticWidth("text"), false);
        eq(saved.toString().contains("gameTime"), false);
        loaded.load(Map.of("version", 26)); near(loaded.settings().hud.x, 0);
        eq(loaded.settings().useWorldType, false); eq(loaded.settings().hud.enabled, false);
        loaded.settings().hud.anchor = Anchor.BOTTOM_RIGHT; loaded.settings().hud.x = 50;
        loaded.resetPosition(); near(loaded.settings().hud.x, 0); eq(loaded.settings().hud.anchor, Anchor.BOTTOM_RIGHT);
        try { loaded.load(Map.of("version", 25)); throw new AssertionError("historical codec required"); }
        catch (UnsupportedOperationException expected) { checks++; }
        DayCounterModule frames = new DayCounterModule(); frames.settings().hud.enabled = true;
        var one = new DayCounterModule.Input(true, true, 0, 24000, false);
        var two = new DayCounterModule.Input(true, true, 0, 48000, false);
        near(frames.render(c, one, tr, 320, 240).placement().x(), 160);
        near(frames.render(c, one, tr, 320, 240).placement().x(), 141);
        layout = frames.render(c, two, tr, 320, 240);
        near(layout.placement().x(), 141); near(layout.placement().width(), 44);
        near(frames.render(c, two, tr, 320, 240).placement().x(), 138);
        // C_02712.load retains existing values when a range codec rejects an import.
        frames.settings().hud.scale = 2; frames.settings().hud.backgroundWidth = 60;
        frames.load(Map.of("version",26,"options",Map.of("scale",6,"backgroundWidth",63)));
        near(frames.settings().hud.scale,2); eq(frames.settings().hud.backgroundWidth,60);
        frames.load(Map.of("version",26)); near(frames.settings().hud.scale,1);
        eq(frames.settings().hud.backgroundWidth,56);
        geometry();
        System.out.println("DayCounterModuleTest: " + checks + " checks passed");
    }
    private static void geometry() {
        // DayCounter.C_03110 constructor; C_04309 edge/scale math; C_04338 scalar spacing.
        DayCounterModule module = new DayCounterModule(); var h = module.settings().hud;
        near(h.x,0); near(h.y,0); near(h.scale,1); eq(h.anchor,Anchor.TOP_CENTER);
        eq(h.textAlignment,TextAlignment.CENTER); eq(h.backgroundWidth,56); eq(h.backgroundHeight,18);
        eq(DayCounterModule.SIZE.minHeight(),10); eq(DayCounterModule.SIZE.maxHeight(),22);
        eq(h.backgroundSizeRevision(),0L); h.enabled = true;
        RecordingCanvas c = new RecordingCanvas();
        var input = new DayCounterModule.Input(true,true,0,0,false);
        DayCounterModule.TranslationProvider tr = (key,days) -> "AB";
        var l = module.render(c,input,tr,320,240);
        near(l.placement().x(),160); near(l.placement().y(),2); near(l.placement().width(),20);
        near(l.textX(),4); near(l.textY(),18f/1.88f-4.5f+0.5f);
        eq(c.rects.get(0),new Rect(160,2,20,18));
        eq(c.draws.get(0),new Draw("AB",164,2+l.textY()));
        h.scale = 2; h.staticBackgroundHeight = false; h.border = true; h.borderThickness = 0.75f;
        c.rects.clear(); l = module.render(c,input,tr,320,240);
        near(l.placement().x(),70); near(l.placement().screenX(),140); near(l.placement().screenY(),4);
        near(c.lastX,0); near(c.lastY,0); near(c.lastScale,2);
        near(l.placement().height(),17); near(l.textY(),17f/1.88f-4.5f+0.5f);
        eq(c.rects,List.of(new Rect(70,2,20,17),new Rect(68.5f,0.5f,23,1.5f),
            new Rect(68.5f,19,23,1.5f),new Rect(68.5f,2,1.5f,17),new Rect(90,2,1.5f,17)));
        eq(c.draws.get(c.draws.size()-1),new Draw("AB",74,2+l.textY()));
        // The host/UI callback seeds placement with option dimensions before dynamic measurement.
        h.setBackgroundSize(60,22); l = module.render(c,input,tr,320,240);
        near(l.placement().x(),50); near(l.placement().width(),20); near(l.textX(),4);
        near(module.render(c,input,tr,320,240).placement().x(),70);
        h.background = false; h.border = false; c.text.clear(); c.rects.clear();
        l = module.render(c,input,tr,320,240);
        near(l.placement().width(),24); near(l.placement().height(),9); near(l.textX(),0);
        near(l.textY(),9f/1.88f-4.5f+0.5f); eq(c.rects.size(),0);
        eq(c.draws.subList(c.draws.size()-3,c.draws.size()),List.of(new Draw("[",70,2+l.textY()),
            new Draw("AB",76,2+l.textY()),new Draw("]",88,2+l.textY())));
        DayCounterModule loaded = new DayCounterModule();
        loaded.load(Map.of("version",26,"enabled",true,"options",Map.of("backgroundWidth",60,"backgroundHeight",22)));
        l = loaded.render(c,input,tr,320,240); near(l.placement().x(),130); near(l.placement().height(),22);
        near(loaded.render(c,input,tr,320,240).placement().x(),150);
        long revision = loaded.settings().hud.backgroundSizeRevision();
        loaded.load(Map.of("version",26,"enabled",true,"options",Map.of("backgroundWidth",60,"backgroundHeight",22)));
        eq(loaded.settings().hud.backgroundSizeRevision(),revision);
        near(loaded.render(c,input,tr,320,240).placement().x(),150);
        // C_04338 CENTER is evaluated in absolute source order before the font sees coordinates.
        DayCounterModule fractional=new DayCounterModule(); var q=fractional.settings().hud;
        q.enabled=true; q.anchor=Anchor.TOP_LEFT; q.x=0.1f; q.y=0.25f; c.draws.clear();
        l=fractional.render(c,input,tr,320,240);
        float sourceX=l.placement().x()+l.placement().width()/2f-12f/2f;
        eq(Float.floatToIntBits(c.draws.get(0).x()),Float.floatToIntBits(sourceX));
        eq(Float.floatToIntBits(sourceX)==Float.floatToIntBits(l.placement().x()+l.textX()),false);
        q.background=false; c.draws.clear(); c.quantizeAdvance=true;
        l=fractional.render(c,input,tr,320,240);
        sourceX=l.placement().x()+l.placement().width()/2f-24f/2f;
        eq(c.draws,List.of(new Draw("[",sourceX,2.25f+l.textY()),
            new Draw("AB",8,2.25f+l.textY()),new Draw("]",20,2.25f+l.textY())));
        eq(c.pushes,c.pops);
    }
    private static void eq(Object actual, Object expected) {
        checks++; if (!Objects.equals(actual, expected)) throw new AssertionError(actual + " != " + expected);
    }
    private static void near(float actual, float expected) {
        checks++; if (Math.abs(actual - expected) > 0.0001f) throw new AssertionError(actual + " != " + expected);
    }
    private record Rect(float x,float y,float width,float height) {}
    private record Draw(String text,float x,float y) {}
    private static final class RecordingCanvas implements HudCanvas {
        final List<String> text = new ArrayList<>(); int fills, pushes, pops;
        final List<Rect> rects = new ArrayList<>(); final List<Draw> draws = new ArrayList<>();
        float lastX,lastY,lastScale;
        boolean quantizeAdvance;
        public float textWidth(String text) { return text.length() * 6f; }
        public float fontHeight() { return 9f; }
        public void push(float x, float y, float scale) { pushes++; lastX=x; lastY=y; lastScale=scale; }
        public void pop() { pops++; }
        public void fill(float x, float y, float w, float h, int color) { fills++; rects.add(new Rect(x,y,w,h)); }
        public float drawText(String text,float x,float y,int color,boolean shadow) {
            float end=HudCanvas.super.drawText(text,x,y,color,shadow);
            return quantizeAdvance ? (float)Math.floor(end) : end;
        }
        public void text(String text, float x, float y, int color, boolean shadow) {
            this.text.add(text); draws.add(new Draw(text,x,y));
        }
    }
}
