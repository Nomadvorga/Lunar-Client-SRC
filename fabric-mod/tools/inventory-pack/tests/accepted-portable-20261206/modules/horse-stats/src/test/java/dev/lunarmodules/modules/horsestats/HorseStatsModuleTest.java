package dev.lunarmodules.modules.horsestats;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HorseStatsModuleTest {
    private static int checks;
    private record Fill(float x, float y, float w, float h, int color) {}
    private record Text(String value, float x, float y, int color, boolean shadow) {}
    private record Icon(String resource, int x, int y, int w, int h, int color) {}
    private static final class Recording implements HorseStatsModule.Canvas {
        final List<Fill> fills = new ArrayList<>();
        final List<Text> texts = new ArrayList<>();
        final List<Icon> icons = new ArrayList<>();
        final List<String> order = new ArrayList<>();
        public float textWidth(String text) { return text.length() * 6; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { order.add("push"); }
        public void pop() { order.add("pop"); }
        public void fill(float x, float y, float w, float h, int color) { fills.add(new Fill(x,y,w,h,color)); order.add("fill"); }
        public void text(String s, float x, float y, int c, boolean shadow) { texts.add(new Text(s,x,y,c,shadow)); order.add("text"); }
        public void prepareHorseStats() { order.add("prepare"); }
        public void texture(String r, int x, int y, int w, int h, int c) { icons.add(new Icon(r,x,y,w,h,c)); order.add("texture"); }
    }
    private static void check(boolean condition, String message) {
        checks++;
        if (!condition) throw new AssertionError(message);
    }
    private static HorseStatsModule.Input input(HorseStatsModule.Horse horse, Locale locale) {
        return new HorseStatsModule.Input(true, 400, 300, horse, locale);
    }
    public static void main(String[] args) {
        HorseStatsModule module = new HorseStatsModule();
        check(module.settings().enabled, "super(true) default");
        check(module.settings().textColor == -12566464 && module.settings().speedColor == -13801265
                && module.settings().jumpColor == -15552755 && module.settings().healthColor == -3199699, "source colors");
        check(HorseStatsModule.fraction(15,15,30) == 0, "health minimum");
        check(HorseStatsModule.fraction(30,15,30) == 1, "health maximum");
        check(HorseStatsModule.fraction(0.4,0.4,1) == 0, "jump minimum");
        check(HorseStatsModule.fraction(1,0.4,1) == 1, "jump maximum");
        check(HorseStatsModule.fraction(0.1125,0.1125,0.3375) == 0, "speed minimum");
        check(HorseStatsModule.fraction(0.3375,0.1125,0.3375) == 1, "speed maximum");
        check(HorseStatsModule.fraction(-100,15,30) == 0 && HorseStatsModule.fraction(100,15,30) == 1, "clamp");
        check(Float.isNaN(HorseStatsModule.fraction(Double.NaN,15,30)), "source NaN preserved");
        HorseStatsModule.Translations translations = key -> key + " %.1f";
        var horse = new HorseStatsModule.Horse(30, 5.7f, 0.7, 12.34f, 0.225, false);
        Recording canvas = new Recording();
        var layout = module.render(canvas, input(horse, Locale.US), translations);
        check(layout.score().equals("Score: 66.7%"), "raw fractions average, converted values only for display");
        check(layout.scoreX() == 200 && layout.scoreY() == 73, "source score int truncation");
        check(canvas.order.get(0).equals("prepare"), "context prepared before geometry");
        check(canvas.fills.get(0).equals(new Fill(194,131,84,2,-1340071904)), "health row background");
        check(canvas.fills.get(1).w == 84 && canvas.fills.get(3).w == 42 && canvas.fills.get(5).w == 42, "84-pixel full/half bars");
        check(canvas.texts.get(0).value.equals("health 15.0") && canvas.texts.get(1).value.equals("jump 5.7")
                && canvas.texts.get(2).value.equals("speed 12.3"), "health hearts and provider conversion");
        check(canvas.icons.isEmpty(), "unchested source draws no textures");
        check(canvas.texts.stream().noneMatch(Text::shadow), "all horse text has shadow=false");
        canvas = new Recording();
        var chest = new HorseStatsModule.Horse(30, 5.7f, 0.7, 12.34f, 0.225, true);
        layout = module.render(canvas, input(chest, Locale.US), translations);
        check(layout.score().equals("66.7%") && layout.scoreX() == 139, "chest score precedes accumulated 111 pixels");
        check(canvas.fills.get(0).equals(new Fill(244,82,36,1,-12566464)), "chest health compact geometry");
        check(canvas.icons.get(0).equals(new Icon("lunar:horse_stats/health_boost.png",244,70,12,12,-1)), "actual icon at text x");
        check(canvas.order.subList(1,5).equals(List.of("fill","fill","text","texture")), "source texture drawn after text");
        check(canvas.icons.get(1).resource.endsWith("jump_boost.png") && canvas.icons.get(2).resource.endsWith("speed.png"), "health/jump/speed call order");
        canvas = new Recording();
        check(module.render(canvas, input(chest, Locale.GERMANY), translations).score().equals("66,7%"), "deterministic supplied locale");
        var samples = new ArrayList<Float>();
        module.settings().textColorEffect = position -> { samples.add(position); return 0x03010203; };
        canvas = new Recording();
        module.render(canvas,input(chest,Locale.US),translations);
        check(samples.equals(List.of(0f,0f,0f,0f)) && canvas.texts.get(0).color==0x03010203,
                "source horse colors sample at zero without text alpha clamping");
        canvas = new Recording();
        check(module.render(canvas, new HorseStatsModule.Input(false,400,300,null,Locale.US), translations) == null
                && canvas.order.isEmpty(), "only horse inventory screen; no guessed rider requirement");
        module.settings().enabled = false;
        check(module.render(canvas, input(chest, Locale.US), translations) == null, "disabled gate");
        System.out.println("HorseStatsModuleTest: " + checks + " checks passed");
    }
}
