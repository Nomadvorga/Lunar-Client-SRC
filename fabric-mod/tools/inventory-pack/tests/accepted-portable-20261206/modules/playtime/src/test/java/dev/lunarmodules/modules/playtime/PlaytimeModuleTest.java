package dev.lunarmodules.modules.playtime;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.TextAlignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Map;

/** Fixtures: C_04822.m_26205/C_04824 constructor tuples, Playtime constructor and m_16367. */
public final class PlaytimeModuleTest {
    private static int checks;
    public static void main(String[] args) {
        PlaytimeModule module = new PlaytimeModule();
        eq(module.settings().hud.enabled, false); eq(module.settings().hud.anchor, Anchor.TOP_LEFT);
        near(module.settings().hud.x, 90); near(module.settings().hud.y, 46);
        eq(module.settings().timeDisplayOption, PlaytimeModule.TimeDisplay.DEFAULT);
        eq(PlaytimeModule.METADATA_PREVIEW, "12:34:56");
        String[] fixtures = {"12:34:56", "12:34", "12:34:56.789", "12:34:56:789", "12 : 34 : 56",
            "12 : 34", "12 : 34 : 56 . 789", "12 : 34 : 56 : 789", "12h 34m", "12h 34m 56s",
            "12h 34m 56s 789ms", "45296.789s", "45296789ms"};
        var modes = PlaytimeModule.TimeDisplay.values();
        eq(modes.length, 13);
        for (int i = 0; i < modes.length; i++) eq(modes[i].format(45296789, Locale.ROOT), fixtures[i]);
        eq(PlaytimeModule.TimeDisplay.DEFAULT.format(86400000L, Locale.ROOT), "0:00:00");
        eq(PlaytimeModule.TimeDisplay.DEFAULT.format(90061000L, Locale.ROOT), "1:01:01");
        eq(PlaytimeModule.TimeDisplay.EASY_1.format(0, Locale.ROOT), " 0h  0m");
        eq(PlaytimeModule.TimeDisplay.DEFAULT.format(-61001, Locale.ROOT), "0:-1:-1");
        eq(PlaytimeModule.TimeDisplay.STOPWATCH.format(-1, Locale.ROOT), "0.-01s");
        eq(PlaytimeModule.TimeDisplay.MILLISECONDS.format(-1, Locale.ROOT), "-1ms");
        var input = new PlaytimeModule.Input(1000, 1001, Locale.ROOT, false);
        eq(module.value(input), "0:00:00"); // no absolute-value or clamping in playtime
        module.settings().timeDisplayOption = PlaytimeModule.TimeDisplay.MILLISECONDS;
        eq(module.value(input), "-1ms");
        List<String> intercepted = new ArrayList<>();
        eq(module.value(input, (key, value) -> { intercepted.add(key + ":" + value); return 123456L; }), "123456ms");
        eq(intercepted, List.of("time:-1"));
        eq(module.value(new PlaytimeModule.Input(Long.MIN_VALUE, 1, Locale.ROOT, false)), Long.MAX_VALUE + "ms");
        // Locale is passed through String.format, not forced to ASCII by the module.
        eq(PlaytimeModule.TimeDisplay.MILLISECONDS.format(123, Locale.forLanguageTag("ar")), "١٢٣ms");
        module.settings().timeDisplayOption = PlaytimeModule.TimeDisplay.DEFAULT;
        RecordingCanvas c = new RecordingCanvas();
        var renderInput = new PlaytimeModule.Input(45297789, 1000, Locale.ROOT, false);
        eq(module.render(c, renderInput, PlaytimeModule.LIVE, 320, 240), null);
        module.settings().hud.enabled = true;
        var layout = module.render(c, renderInput, PlaytimeModule.LIVE, 320, 240);
        eq(layout.text(), "12:34:56"); near(layout.placement().x(), 92); near(layout.placement().y(), 48);
        near(layout.placement().width(), 56); near(layout.placement().height(), 18);
        module.settings().hud.backgroundWidth = 120;
        near(module.render(c, renderInput, PlaytimeModule.LIVE, 320, 240).placement().width(), 56);
        module.settings().hud.background = false;
        c.text.clear(); layout = module.render(c, renderInput, PlaytimeModule.LIVE, 320, 240);
        eq(layout.text(), "[12:34:56]"); eq(c.text, List.of("[", "12:34:56", "]"));
        module.settings().hud.enabled = false;
        // The HUD lambda ignores editor; metadata preview is a separate method in the source.
        eq(module.render(c, new PlaytimeModule.Input(1000, 1000, Locale.ROOT, true),
            PlaytimeModule.LIVE, 320, 240).text(), "[0:00:00]");
        eq(c.pushes, c.pops);
        module.settings().timeDisplayOption = PlaytimeModule.TimeDisplay.STOPWATCH;
        var saved = module.save();
        PlaytimeModule loaded = new PlaytimeModule(); loaded.load(saved);
        eq(loaded.save(), saved); eq(loaded.settings().timeDisplayOption, PlaytimeModule.TimeDisplay.STOPWATCH);
        eq(saved.toString().contains("sessionStart"), false);
        eq(loaded.value(new PlaytimeModule.Input(1000, 0, Locale.ROOT, false)), "1.000s");
        loaded.load(Map.of("version", 26));
        // A missing persisted offset becomes zero, although construction and resetPosition use (90,46).
        near(loaded.settings().hud.x, 0); near(loaded.settings().hud.y, 0);
        eq(loaded.settings().timeDisplayOption, PlaytimeModule.TimeDisplay.DEFAULT);
        loaded.settings().hud.anchor = Anchor.BOTTOM_RIGHT; loaded.resetPosition();
        near(loaded.settings().hud.x, 90); near(loaded.settings().hud.y, 46);
        eq(loaded.settings().hud.anchor, Anchor.BOTTOM_RIGHT);
        try { loaded.load(Map.of("version", 26, "options", Map.of("textColor", Map.of("chroma", true))));
            throw new AssertionError("host color codec required"); }
        catch (UnsupportedOperationException expected) { checks++; }
        PlaytimeModule frames = new PlaytimeModule(); frames.settings().hud.enabled = true;
        frames.settings().hud.anchor = Anchor.TOP_RIGHT; frames.settings().hud.x = 0;
        near(frames.render(c, renderInput, PlaytimeModule.LIVE, 320, 240).placement().x(), 318);
        near(frames.render(c, renderInput, PlaytimeModule.LIVE, 320, 240).placement().x(), 262);
        var shorter = new PlaytimeModule.Input(0, 0, Locale.ROOT, false);
        layout = frames.render(c, shorter, PlaytimeModule.LIVE, 320, 240);
        near(layout.placement().width(), 50); near(layout.placement().x(), 262);
        near(frames.render(c, shorter, PlaytimeModule.LIVE, 320, 240).placement().x(), 268);
        frames.settings().hud.scale = 2; frames.settings().hud.backgroundWidth = 90;
        frames.load(Map.of("version",26,"options",Map.of("scale",6,"backgroundWidth",121)));
        near(frames.settings().hud.scale,2); eq(frames.settings().hud.backgroundWidth,90);
        frames.load(Map.of("version",26)); near(frames.settings().hud.scale,1);
        eq(frames.settings().hud.backgroundWidth,80);
        geometry();
        System.out.println("PlaytimeModuleTest: " + checks + " checks passed");
    }
    private static void geometry() {
        // Playtime constructor and C_04309/C_04338 offsets, scale, padding and scalar baseline.
        PlaytimeModule module = new PlaytimeModule(); var h = module.settings().hud;
        near(h.x,90); near(h.y,46); near(h.scale,1); eq(h.anchor,Anchor.TOP_LEFT);
        eq(h.textAlignment,TextAlignment.CENTER); eq(h.backgroundWidth,80); eq(h.backgroundHeight,18);
        eq(PlaytimeModule.SIZE.minHeight(),10); eq(PlaytimeModule.SIZE.maxHeight(),22);
        eq(PlaytimeModule.SIZE.minWidth(),60); eq(PlaytimeModule.SIZE.maxWidth(),120);
        eq(h.backgroundSizeRevision(),0L); h.enabled=true;
        var input = new PlaytimeModule.Input(0,0,Locale.ROOT,false); RecordingCanvas c = new RecordingCanvas();
        var l = module.render(c,input,PlaytimeModule.LIVE,320,240);
        near(l.placement().x(),92); near(l.placement().y(),48); near(l.placement().width(),50);
        near(l.textX(),4); near(l.textY(),18f/1.88f-4.5f+0.5f); eq(c.rects.get(0),new Rect(92,48,50,18));
        eq(c.draws.get(0),new Draw("0:00:00",96,48+l.textY()));
        h.scale=2; h.staticBackgroundHeight=false; h.border=true; h.borderThickness=0.75f;
        c.rects.clear(); l = module.render(c,input,PlaytimeModule.LIVE,320,240);
        near(l.placement().x(),47); near(l.placement().y(),25);
        near(l.placement().screenX(),94); near(l.placement().screenY(),50);
        near(c.lastX,0); near(c.lastY,0); near(c.lastScale,2);
        near(l.placement().height(),17); near(l.textY(),17f/1.88f-4.5f+0.5f);
        eq(c.rects,List.of(new Rect(47,25,50,17),new Rect(45.5f,23.5f,53,1.5f),
            new Rect(45.5f,42,53,1.5f),new Rect(45.5f,25,1.5f,17),new Rect(97,25,1.5f,17)));
        eq(c.draws.get(c.draws.size()-1),new Draw("0:00:00",51,25+l.textY()));
        h.anchor=Anchor.BOTTOM_RIGHT; h.x=0; h.y=0;
        h.setBackgroundSize(100,22); l = module.render(c,input,PlaytimeModule.LIVE,320,240);
        near(l.placement().x(),58); near(l.placement().y(),96);
        near(l.placement().width(),50); near(l.placement().height(),17);
        l = module.render(c,input,PlaytimeModule.LIVE,320,240);
        near(l.placement().x(),108); near(l.placement().y(),101);
        h.background=false; h.border=false; c.rects.clear(); c.text.clear();
        l = module.render(c,input,PlaytimeModule.LIVE,320,240);
        near(l.placement().width(),54); near(l.placement().height(),9); near(l.textX(),0);
        near(l.textY(),9f/1.88f-4.5f+0.5f); eq(c.rects.size(),0);
        eq(c.draws.subList(c.draws.size()-3,c.draws.size()),List.of(new Draw("[",108,101+l.textY()),
            new Draw("0:00:00",114,101+l.textY()),new Draw("]",156,101+l.textY())));
        PlaytimeModule loaded = new PlaytimeModule();
        var document = Map.<String,Object>of("version",26,"enabled",true,"position","bottomRight",
            "options",Map.of("backgroundWidth",100,"backgroundHeight",22));
        loaded.load(document); l = loaded.render(c,input,PlaytimeModule.LIVE,320,240);
        near(l.placement().x(),218); near(l.placement().y(),216);
        near(l.placement().width(),50); near(l.placement().height(),22);
        l = loaded.render(c,input,PlaytimeModule.LIVE,320,240);
        near(l.placement().x(),268); near(l.placement().y(),216);
        long revision=loaded.settings().hud.backgroundSizeRevision(); loaded.load(document);
        eq(loaded.settings().hud.backgroundSizeRevision(),revision);
        near(loaded.render(c,input,PlaytimeModule.LIVE,320,240).placement().x(),268);
        PlaytimeModule fractional=new PlaytimeModule(); var q=fractional.settings().hud;
        q.enabled=true; q.x=0.1f; q.y=0.25f; c.draws.clear();
        l=fractional.render(c,input,PlaytimeModule.LIVE,320,240);
        float sourceX=l.placement().x()+l.placement().width()/2f-42f/2f;
        eq(Float.floatToIntBits(c.draws.get(0).x()),Float.floatToIntBits(sourceX));
        eq(Float.floatToIntBits(sourceX)==Float.floatToIntBits(l.placement().x()+l.textX()),false);
        q.background=false; c.draws.clear(); c.quantizeAdvance=true;
        l=fractional.render(c,input,PlaytimeModule.LIVE,320,240);
        sourceX=l.placement().x()+l.placement().width()/2f-54f/2f;
        eq(c.draws,List.of(new Draw("[",sourceX,2.25f+l.textY()),
            new Draw("0:00:00",8,2.25f+l.textY()),new Draw("]",50,2.25f+l.textY())));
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
        final List<String> text = new ArrayList<>(); int pushes, pops;
        final List<Rect> rects = new ArrayList<>(); final List<Draw> draws = new ArrayList<>();
        float lastX,lastY,lastScale;
        boolean quantizeAdvance;
        public float textWidth(String text) { return text.length() * 6f; }
        public float fontHeight() { return 9f; }
        public void push(float x, float y, float scale) { pushes++; lastX=x; lastY=y; lastScale=scale; }
        public void pop() { pops++; }
        public void fill(float x, float y, float w, float h, int color) { rects.add(new Rect(x,y,w,h)); }
        public float drawText(String text,float x,float y,int color,boolean shadow) {
            float end=HudCanvas.super.drawText(text,x,y,color,shadow);
            return quantizeAdvance ? (float)Math.floor(end) : end;
        }
        public void text(String text, float x, float y, int color, boolean shadow) {
            this.text.add(text); draws.add(new Draw(text,x,y));
        }
    }
}
