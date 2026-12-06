package dev.lunarmodules.modules.potioneffects;

import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import dev.lunarmodules.modules.potioneffects.PotionEffects.*;

public final class PotionEffectsTest {
    private static int assertions;
    private static void check(boolean condition, String message) { assertions++; if (!condition) throw new AssertionError(message); }
    private static void equal(Object expected, Object actual, String message) { check(expected.equals(actual), message + ": expected " + expected + ", got " + actual); }
    private static void near(float expected, float actual, String message) { check(Math.abs(expected - actual) < .0001, message + ": expected " + expected + ", got " + actual); }
    private record Text(String value, float x, float y, int color, boolean shadow) {}
    private record Rect(float x, float y, float w, float h, int color) {}
    private record Gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl) {}
    private record Icon(int id, float x, float y, int u, int v) {}
    private static final class Recording implements Canvas {
        final List<Text> text = new ArrayList<>();
        final List<Rect> rect = new ArrayList<>();
        final List<Icon> icons = new ArrayList<>();
        final List<Gradient> gradients = new ArrayList<>();
        int pushed;
        boolean quantize;
        public float textWidth(String value) { return value.replaceAll("(?i)§[0-9a-fklmnor]","").length() * 6; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { pushed++; }
        public void pop() { check(pushed-- > 0, "balanced matrix pop"); }
        public void fill(float x, float y, float w, float h, int color) { rect.add(new Rect(x,y,w,h,color)); }
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl) {
            gradients.add(new Gradient(x,y,w,h,tl,tr,br,bl));
            if(tl==tr && tl==br && tl==bl) fill(x,y,w,h,tl);
        }
        public void text(String value, float x, float y, int color, boolean shadow) { text.add(new Text(value,x,y,color,shadow)); }
        public float drawText(String value,float x,float y,int color,boolean shadow) {
            text(value,x,y,color,shadow);
            return (quantize?(float)Math.floor(x):x)+textWidth(value)+(shadow?1:0);
        }
        public void texture(String resource, float x, float y, int u, int v, int w, int h, int color) {
            equal(PotionEffects.LEGACY_TEXTURE, resource, "legacy atlas resource"); equal(18, w, "icon width"); equal(18, h, "icon height");
            icons.add(new Icon(-1,x,y,u,v));
        }
        public void effectIcon(Effect effect, float x, float y) { icons.add(new Icon(effect.id(),x,y,0,0)); }
    }
    private static final class Provider implements EffectProvider {
        Collection<Effect> active = List.of(); boolean modern;
        public Collection<Effect> activeEffects() { return active; }
        public String translate(String key) { return key; }
        public String vanillaDuration(Effect e) { return "vanilla:" + e.id(); }
        public boolean usesModernIcons() { return modern; }
        public Effect createPreview(int id, String key, int ticks, int amp) { return effect(id,key,ticks,amp,false); }
    }
    private static Effect effect(int id, String name, float duration, int amp, boolean max) {
        return new Effect(id,name,duration,amp,0x123456,max,true,false,9);
    }
    public static void main(String[] args) {
        defaultsAndVersionOptions(); durationBoundaries(); visibilityAndOrder(); normalGeometry(); minimalGeometry(); blinkAndColor(); fractionalPlacement(); colorEffects();
        System.out.println("PotionEffectsTest: " + assertions + " assertions passed");
    }
    private static void defaultsAndVersionOptions() {
        PotionEffects old = new PotionEffects(4);
        check(old.settings.enabled && old.settings.showInInventory && old.settings.showWhileTyping && old.settings.effectName, "constructor defaults");
        check(old.settings.background && old.settings.hideModernIcons && old.settings.potionBlink && old.settings.textShadow, "render defaults");
        check(!old.settings.excludePerm && !old.settings.formattedDurations && !old.settings.minimalMode && !old.settings.border, "false defaults");
        equal(23, old.settings.exclusions.size(), "pre-1.9 filters");
        equal(27, new PotionEffects(5).settings.exclusions.size(), "1.9 filters");
        equal("excludeBadOmen", new PotionEffects(21).settings.exclusions.get(31).key, "old omen index");
        equal("excludeHeroOfTheVillage", new PotionEffects(22).settings.exclusions.get(31).key, "remapped hero index");
        check(!new PotionEffects(22).settings.exclusions.containsKey(32), "removed old hero index");
        equal("excludeBreathOfTheNautilus", new PotionEffects(35).settings.exclusions.get(40).key, "latest filter");
        check(new PotionEffects(35).settings.exclusions.values().stream().noneMatch(e -> e.excluded), "all exclusion defaults false");
    }
    private static void durationBoundaries() {
        PotionEffects old = new PotionEffects(5), modern = new PotionEffects(6); Provider p = new Provider();
        Effect max = effect(1,"Speed",1200,0,true);
        check(old.permanent(max) && !modern.permanent(max), "legacy max flag only through version five");
        check(modern.permanent(effect(1,"s",-1,0,false)), "minus one is permanent");
        check(!modern.permanent(effect(1,"s",72000,0,false)), "72000 itself is finite");
        check(modern.permanent(effect(1,"s",72000.5f,0,false)), "strictly over 72000 permanent");
        check(!modern.permanent(effect(1,"s",-2,0,false)), "other negative duration is not permanent");
        modern.settings.formattedDurations = true;
        equal("1m 0s", modern.duration(effect(1,"s",1200,0,false),p), "trailing zero fields retained");
        equal("0s", modern.duration(effect(1,"s",19.99f,0,false),p), "truncate fractional seconds");
        equal("**:**", modern.duration(effect(1,"s",-1,0,false),p), "permanent formatted marker");
        equal("1d 0h 0m 0s", PotionEffects.formattedDuration(86400000), "days retain all lower zero fields");
        equal("1h 0m 1s", PotionEffects.formattedDuration(3601000), "hour duration");
        equal("now", PotionEffects.formattedDuration(-1), "negative helper duration");
        modern.settings.formattedDurations = false;
        equal("vanilla:1",modern.duration(max,p),"game duration provider used unchanged");
        equal("",PotionEffects.amplifierSuffix(0),"amplifier one has no suffix");
        equal(" X",PotionEffects.amplifierSuffix(9),"roman ten");
        equal(" 11",PotionEffects.amplifierSuffix(10),"decimal above ten");
    }
    private static void visibilityAndOrder() {
        PotionEffects m = new PotionEffects(6); Provider p = new Provider();
        p.active = List.of(effect(5,"Strength",800,0,false),effect(1,"Speed",1200,0,false));
        check(m.prepare(p,new Frame(false,false)), "active effects visible");
        equal(List.of(5,1),m.effects().stream().map(Effect::id).toList(),"provider order retained, no sort");
        m.settings.exclusions.get(5).excluded = true;
        m.prepare(p,new Frame(false,false)); equal(List.of(1),m.effects().stream().map(Effect::id).toList(),"individual exclusion");
        m.settings.excludePerm = true; p.active = List.of(effect(1,"Speed",-1,0,false));
        check(!m.prepare(p,new Frame(false,false)),"exclude permanent");
        p.active = List.of(); check(m.prepare(p,new Frame(false,true)),"preview uses exact original fixture factory");
        equal(List.of(1,5),m.effects().stream().map(Effect::id).toList(),"preview HashMap ordering");
        equal(1200f,m.effects().get(0).durationTicks(),"preview speed ticks");
        equal(30f,m.effects().get(1).durationTicks(),"preview strength ticks");
        m.settings.showWhileTyping = false; check(!m.prepare(p,new Frame(true,true)),"typing gate applies to preview");
    }
    private static void normalGeometry() {
        PotionEffects m = new PotionEffects(6); Provider p = new Provider(); Recording c = new Recording();
        p.active = List.of(effect(1,"Speed",1200,3,false));
        var first = m.renderAt(c,p,new Frame(false,false),10,20);
        equal(new Size(81,24),first.size(),"widest duration width 54 + icon20 + padding7");
        equal(new Rect(10,20,0,0,1862270976),c.rect.get(0),"background uses previous frame size");
        equal(new Text("Speed IV",33,23,-1,true),c.text.get(0),"left name position");
        equal(new Text("vanilla:1",33,33,-1,true),c.text.get(1),"left duration position");
        equal(new Icon(-1,13,23,18,216),c.icons.get(0),"legacy icon atlas coordinates");
        m.settings.reversedText = true; c = new Recording(); m.renderAt(c,p,new Frame(false,false),10,20);
        near(21,c.text.get(0).x,"reversed left anchor paints right-aligned name");
        near(69,c.icons.get(0).x,"right aligned icon");
        m.settings.anchor = Anchor.MIDDLE_CENTER; m.settings.effectName = false; c = new Recording();
        m.renderAt(c,p,new Frame(false,false),10,20);
        near(33.5f,c.text.get(0).x,"center duration alignment without name");
        near(28,c.text.get(0).y,"duration centered vertically when name disabled");
        near(50.5f,c.icons.get(0).x,"center icon uses zero name width when names disabled");
    }
    private static void minimalGeometry() {
        PotionEffects m = new PotionEffects(6); Provider p = new Provider(); Recording c = new Recording();
        p.active = java.util.stream.IntStream.rangeClosed(1,5).mapToObj(i -> effect(i,"x",800,0,false)).toList();
        m.settings.minimalMode = true;
        var result = m.renderAt(c,p,new Frame(false,false),0,0);
        equal(new Size(85,173),result.size(),"five vertical tiles wrap after four with 44 pixel stride");
        equal(new Rect(44,0,41,41,1862270976),c.rect.get(4),"fifth tile in next column");
        check(c.text.stream().noneMatch(t -> t.value.equals("x")),"minimal names omitted");
        m.settings.minimalModeHorizontal = true; m.settings.anchor = Anchor.BOTTOM_RIGHT; c = new Recording();
        result = m.renderAt(c,p,new Frame(false,false),0,0);
        equal(new Size(173,85),result.size(),"horizontal grid transpose");
        near(44,c.rect.get(0).y,"bottom anchored rows grow upward"); near(0,c.rect.get(4).y,"second row above first");
        m.settings.border = true; m.settings.borderThickness = 3; c = new Recording();
        m.renderAt(c,p,new Frame(false,false),0,0);
        near(-3,c.rect.get(1).x,"border is twice thickness outside padding shift");
        equal(0,c.pushed,"matrix restored");
    }
    private static void blinkAndColor() {
        PotionEffects m = new PotionEffects(6); Provider p = new Provider(); Recording c = new Recording();
        for (int i=0;i<11;i++) m.onTick();
        check(!m.durationVisible(220),"blink threshold uses duration*22 inclusive");
        check(m.durationVisible(221),"above threshold stays visible"); check(m.durationVisible(-1),"negative duration stays visible");
        for (int i=0;i<10;i++) m.onTick();
        check(m.durationVisible(220) && m.blinkTicks()==0,"counter resets only when queried for expiring effect");
        for (int i=0;i<11;i++) m.onTick();
        p.active = List.of(effect(1,"indigo",30,0,false)); m.settings.colorNameBasedOnEffect = true;
        m.settings.uppercasePotionNames = true;
        Locale before = Locale.getDefault();
        try {
            Locale.setDefault(Locale.forLanguageTag("tr")); m.renderAt(c,p,new Frame(false,false),0,0);
        } finally { Locale.setDefault(before); }
        equal(1,c.text.size(),"blink hides duration only"); equal("INDIGO",c.text.get(0).value,"uppercase uses ROOT locale");
        equal(0xff123456,c.text.get(0).color,"modern RGB receives opaque alpha"); equal(1,c.icons.size(),"icons never blink");
        PotionEffects legacy = new PotionEffects(5); legacy.settings.colorNameBasedOnEffect = true;
        c = new Recording(); legacy.renderAt(c,p,new Frame(false,false),0,0);
        equal(-11141121,c.text.get(0).color,"legacy speed palette");
        p.modern = true; c = new Recording(); legacy.renderAt(c,p,new Frame(false,false),0,0);
        equal(1,c.icons.get(0).id,"modern icon path calls effect renderer");
    }
    private static void fractionalPlacement() {
        Provider p=new Provider(); p.modern=true; p.active=List.of(effect(1,"AB",1200,0,false));
        for(Anchor anchor:Anchor.values()) for(float scale:new float[]{.3f,.7f,1.3f}) for(float grid:new float[]{1,2,3}) {
            PotionEffects m=new PotionEffects(6); m.settings.anchor=anchor; m.settings.scale=scale; m.settings.x=.25f; m.settings.y=-.75f;
            m.renderAt(new Recording(),p,new Frame(false,false),0,0);
            HudPlacement expected=HudPlacement.calculate(dev.lunarmodules.core.Anchor.valueOf(anchor.name()),615,381,
                    81,24,.25f,-.75f,scale).pixelAligned(grid);
            var result=m.render(new Recording(),p,new Frame(false,false),615,381,grid);
            equal(expected.x(),result.x(),"all potion anchors use double viewport x"); equal(expected.y(),result.y(),"all potion anchors use double viewport y");
        }
        PotionEffects edge=new PotionEffects(6); edge.settings.anchor=Anchor.TOP_RIGHT; edge.settings.scale=.3f; edge.settings.x=.25f;
        edge.renderAt(new Recording(),p,new Frame(false,false),0,0);
        equal(1967.6666f,edge.render(new Recording(),p,new Frame(false,false),615,381,3).x(),"odd potion viewport must not round up to 1968");
    }
    private static HudColor animated(List<Float> samples) {
        return new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { samples.add(position); return 0x01000000|((int)position&0xffffff); }
        };
    }
    private static void colorEffects() {
        PotionEffects m=new PotionEffects(6); Provider p=new Provider(); p.modern=true;
        p.active=List.of(effect(1,"§bAB",1200,0,false));
        List<Float> names=new ArrayList<>(),durations=new ArrayList<>(),backgrounds=new ArrayList<>(),borders=new ArrayList<>();
        m.settings.textColorEffect=animated(names); m.settings.durationColorEffect=animated(durations);
        Recording c=new Recording(); c.quantize=true; m.renderAt(c,p,new Frame(false,false),10.25f,20.75f);
        equal(11,c.text.size(),"named potion colors render per glyph including duration");
        equal(List.of(57f,62.75f),names,"name uses quantized returned advances for chroma");
        equal(67f,durations.get(0),"duration uses absolute cursor+y"); equal(72.75f,durations.get(1),"duration removes shadow increment after bridge return");
        check(c.text.stream().allMatch(t->t.color>>>24==4),"potion option text clamps alpha to four");
        m.settings.colorNameBasedOnEffect=true; names.clear(); durations.clear(); c=new Recording();
        m.renderAt(c,p,new Frame(false,false),10,20);
        equal("§bAB",c.text.get(0).value,"effect color branch retains native whole-string path");
        equal(0xff123456,c.text.get(0).color,"effect RGB bypasses named text color effect"); check(names.isEmpty(),"effect RGB does not sample configured text chroma");
        equal(9,durations.size(),"effect RGB does not bypass duration chroma");
        m.settings.colorNameBasedOnEffect=false; m.settings.textColorEffect=null; m.settings.durationColorEffect=null;
        m.settings.textColor=0x00112233; m.settings.durationColor=0x01223344;
        m.settings.backgroundColorEffect=animated(backgrounds); m.settings.borderColorEffect=animated(borders); m.settings.border=true;
        c=new Recording(); m.renderAt(c,p,new Frame(false,false),10,20);
        equal(0x04112233,c.text.get(0).color,"static named name alpha floor"); equal(0x04223344,c.text.get(1).color,"static named duration alpha floor");
        equal(List.of(111f,111f),backgrounds,"nonsquare potion background retains width for both endpoints");
        equal(List.of(54f,136f,111f,29f),borders,"normal border samples previous-frame dimensions");
        equal(5,c.gradients.size(),"normal background and border use real gradient quads");
        m.settings.backgroundColorEffect=null; m.settings.borderColorEffect=null; m.settings.border=false; m.settings.minimalMode=true;
        p.active=List.of(effect(1,"AB",1200,0,false),effect(5,"CD",1200,0,false));
        m.renderAt(new Recording(),p,new Frame(false,false),10,20);
        m.settings.border=true; backgrounds.clear(); borders.clear();
        m.settings.backgroundColorEffect=animated(backgrounds); m.settings.borderColorEffect=animated(borders);
        c=new Recording(); m.renderAt(c,p,new Frame(false,false),10,20);
        equal(List.of(71f,71f,116f,116f),backgrounds,"minimal background samples each actual tile position");
        equal(List.of(115f,157f,71f,29f,115f,157f,71f,29f),borders,"minimal tile borders share source component bounds, not each tile bounds");
        equal(10,c.gradients.size(),"each minimal tile has background and four border quads");
        check(c.gradients.stream().skip(1).anyMatch(g->g.tl!=g.tr||g.tr!=g.br||g.br!=g.bl),"potion animated border retains gradients");
        equal(0,c.pushed,"potion chroma rendering restores transforms");
    }
}
