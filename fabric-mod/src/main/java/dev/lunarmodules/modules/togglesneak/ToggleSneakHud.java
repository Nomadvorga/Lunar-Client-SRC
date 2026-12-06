package dev.lunarmodules.modules.togglesneak;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudPositionState;
import dev.lunarmodules.core.HudRenderGate;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** ToggleSneakHudChild plus C_03071 and its specialized C_03072 painter. */
public final class ToggleSneakHud {
    public static final String ID = "TOGGLE_SNEAK_HUD_CHILD";
    public static final String SPRINT_ICON = "lunar:icons/sprinting.png";
    public static final String SNEAK_ICON = "lunar:icons/sneaking.png";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 50, 56, 80);
    public record Settings(boolean iconMode, String sprintingText, String sneakingText, String flyingText,
                           boolean showRidingText, boolean descendingText) {
        public Settings { Objects.requireNonNull(sprintingText); Objects.requireNonNull(sneakingText); Objects.requireNonNull(flyingText); }
        public static Settings defaults() { return new Settings(false, "", "", "", true, true); }
    }
    @FunctionalInterface public interface Translations { String translate(String path, String key, Object... arguments); }
    public enum TexturePipeline { SOURCE_C00372_F00801, SOURCE_C00372_F00812 }
    public record Vertex(float x,float y,double z,float u,float v,int argb) {}
    public record TexturePass(TexturePipeline pipeline,String renderType,int bufferSize,boolean smoothShading,
                              boolean textureF00701,boolean textureF00702,boolean textureF00703,
                              String shader,String sampler,String blendState,String vertexFormat,String primitive,String drawMode) {
        public String depthTest() { return "NO_DEPTH_TEST"; }
        public List<String> blendFactors() { return List.of("SRC_ALPHA","ONE_MINUS_SRC_ALPHA","ONE","ONE_MINUS_SRC_ALPHA"); }
        public List<String> uniforms() { return List.of("ModelViewMat:MATRIX4X4","ProjMat:MATRIX4X4","ColorModulator:VEC4"); }
    }
    public record TextureQuad(String resource,TexturePass pass,List<Vertex> vertices) {
        public TextureQuad { vertices=List.copyOf(vertices); }
    }
    /** Native bridge receives the already-built original mesh and exact symbolic render state. */
    public interface Canvas extends HudCanvas {
        double sourceTextureZ(); // C_02046.z, mutable global in the source, not assumed zero
        boolean sourceTexturePipelinePredicate(); // CCIHRC...(X_00011.IHIIHIIOOHIHRIOOROIHHROHOCHHII)
        void texturedQuad(TextureQuad quad);
    }
    private enum Status {
        FLYING("flying", null), FLYING_BOOST("flying", "boost"), RIDING("riding", null),
        DESCENDING("descending", null), DISMOUNTING("dismounting", null),
        SNEAKING_TOGGLED("sneaking", "toggled"), SNEAKING_HELD("sneaking", "held"),
        SPRINTING_TOGGLED("sprinting", "toggled"), SPRINTING_HELD("sprinting", "held"),
        SPRINTING_VANILLA("sprinting", "vanilla"), HELD("held", null), TOGGLED("toggled", null), VANILLA("vanilla", null);
        final String main, partition;
        Status(String main, String partition) { this.main = main; this.partition = partition; }
    }
    private final ToggleSneak parent;
    private final HudSettings hud = new HudSettings(10.0F, 10.0F, Anchor.TOP_RIGHT, SIZE);
    private final HudPositionState position = new HudPositionState(hud);
    private final HudConfiguration configuration = new HudConfiguration(hud);
    private final DecimalFormat boostFormat;
    private final TextHudRenderer scalar = new TextHudRenderer();
    private Settings saved = Settings.defaults(), override;
    private List<String> loadErrors = List.of();
    private float previousWidth, previousHeight;
    private long previousRevision;
    private boolean specializedHistory;

    ToggleSneakHud(ToggleSneak parent) { this(parent, Locale.getDefault()); }
    public ToggleSneakHud(ToggleSneak parent, Locale locale) {
        this.parent = Objects.requireNonNull(parent);
        boostFormat = new DecimalFormat("#.00", DecimalFormatSymbols.getInstance(Objects.requireNonNull(locale)));
        hud.enabled = true;
        hud.background = false; // C_03072.m_15371 override
        hud.staticBackgroundWidthOverride = value -> !value.contains(main(Status.DESCENDING, currentTranslations()))
                && !value.contains(main(Status.DISMOUNTING, currentTranslations()));
    }
    // Width policy needs the frame's actual translation provider, never an English fallback.
    private Translations frameTranslations;
    private Translations currentTranslations() {
        if (frameTranslations == null) throw new IllegalStateException("HUD width policy requires source translations");
        return frameTranslations;
    }
    public HudSettings hudSettings() { return hud; }
    public HudConfiguration configuration() { return configuration; }
    public Settings settings() { return saved; }
    public List<String> loadErrors() { return loadErrors; }
    public Settings effectiveSettings() { return override == null ? saved : override; }
    public void updateSettings(Settings settings) { saved = Objects.requireNonNull(settings); }
    public void overrideSettings(Settings settings) { override = settings; }
    public List<String> uiOptionIds() { return List.of("iconMode", "sprintingText", "sneakingText", "flyingText", "showRidingText", "descendingText"); }
    public void setBackgroundSize(int width, int height) {
        if (width < 50 || width > 80 || height < 10 || height > 22) throw new IllegalArgumentException("Outside source HudSize ranges");
        hud.setBackgroundSize(width, height);
    }

    public String text(ToggleSneak.Game game, boolean preview, Translations translations) {
        Objects.requireNonNull(translations);
        ToggleSneak.Player p = game.player();
        if (p == null) return preview ? "Sprinting" : ""; // source's literal, intentionally untranslated
        boolean flying = p.flying(), riding = p.riding();
        boolean physicalSneak = game.physicalDown(game.sneak().key());
        boolean physicalSprint = game.physicalDown(game.sprint().key());
        ToggleSneak.Settings options = parent.effectiveSettings();
        ToggleSneak.State state = parent.state();
        String result = "";
        Status base = null;
        if (flying) {
            if (options.flyBoost() && physicalSprint) {
                base = Status.FLYING_BOOST;
                result += status(base, null, translations, boostFormat.format(options.flyBoostAmount()));
            } else { base = Status.FLYING; result += status(base, null, translations); }
        }
        if (riding && effectiveSettings().showRidingText()) { base = Status.RIDING; result = status(base, null, translations); }
        if (game.sneak().down()) {
            if (flying) result = status(Status.DESCENDING, base, translations);
            else if (riding && base != null) result = status(Status.DISMOUNTING, base, translations);
            else if (physicalSneak && !state.sneakToggled()) result += status(Status.SNEAKING_HELD, null, translations);
            else result += status(Status.SNEAKING_TOGGLED, null, translations);
        } else if (game.sprint().down()) {
            if (!flying && !riding) {
                if (physicalSprint && !state.sprintToggled() || state.sprintHeld()) result += status(Status.SPRINTING_HELD, null, translations);
                else if (!options.toggleSprint()) result += status(Status.SPRINTING_VANILLA, null, translations);
                else result += status(Status.SPRINTING_TOGGLED, null, translations);
            }
        } else if (!flying && p.sprinting()) result += status(Status.SPRINTING_VANILLA, null, translations);
        return preview && result.isEmpty() ? "Sprinting" : result;
    }
    private String main(Status s, Translations t) {
        Settings options = effectiveSettings();
        String custom = switch (s.main) {
            case "sprinting" -> options.sprintingText();
            case "sneaking" -> options.sneakingText();
            case "flying" -> options.flyingText();
            default -> "";
        };
        return !custom.trim().isEmpty() ? custom : Objects.requireNonNull(t.translate("settings", s.main));
    }
    private String status(Status s, Status base, Translations t, Object... args) {
        if (effectiveSettings().iconMode()) s = switch (s) {
            case FLYING_BOOST, SPRINTING_VANILLA -> Status.VANILLA;
            case SNEAKING_TOGGLED, SPRINTING_TOGGLED -> Status.TOGGLED;
            case SNEAKING_HELD, SPRINTING_HELD -> Status.HELD;
            default -> s;
        };
        if (!effectiveSettings().descendingText() && (s == Status.DESCENDING || s == Status.DISMOUNTING))
            return status(Objects.requireNonNull(base), null, t, args);
        if (hud.background) return main(s, t); // deliberately raw option, not policy override
        StringBuilder result = new StringBuilder();
        if (base != null) result.append(status(base, null, t, args)).append(' ');
        result.append(main(s, t));
        if (s.partition != null && (s != Status.FLYING_BOOST || args.length != 0))
            result.append(" (").append(t.translate("settings", s.partition, args)).append(')');
        return result.toString();
    }
    public TextHudRenderer.Layout render(HudCanvas canvas, ToggleSneak.Game game, Translations translations,
                                         HudRenderGate.Frame frame, boolean childDynamicVisible,
                                         int viewportWidth, int viewportHeight) {
        Objects.requireNonNull(frame);
        if (!HudRenderGate.moduleAllowed(frame, parent.enabled() && hud.enabled, false, false)) return null;
        if (!frame.previewContext() && !childDynamicVisible) return null;
        String value = text(game, frame.previewContext(), translations);
        if (!HudRenderGate.rendererAllowed(frame, true, !value.isEmpty())) return null;
        frameTranslations = translations;
        if (!effectiveSettings().iconMode() && !specializedHistory) {
            TextHudRenderer.Layout layout = scalar.render(canvas, hud, value, viewportWidth, viewportHeight);
            previousWidth = layout.placement().width(); previousHeight = layout.placement().height();
            previousRevision = hud.backgroundSizeRevision();
            return layout;
        }
        if (effectiveSettings().iconMode() && !(canvas instanceof Canvas))
            throw new UnsupportedOperationException("ToggleSneak icon mode requires its typed texture canvas");
        // Once the specialized painter has changed dimensions it owns subsequent history too.
        // Shared scalar renderer has no custom-height/paint extension; no settings copies or cache resets.
        specializedHistory = true;
        return renderSpecialized(canvas, game, value, viewportWidth, viewportHeight);
    }
    private TextHudRenderer.Layout renderSpecialized(HudCanvas c, ToggleSneak.Game game, String value, int vw, int vh) {
        boolean icon = effectiveSettings().iconMode(), background = hud.effectiveBackground();
        String displayed = hud.effectiveBrackets() ? "[" + value + "]" : value;
        float measured = c.textWidth(displayed), fontHeight = c.fontHeight();
        float width = background && hud.effectiveStaticWidth(displayed) ? hud.backgroundWidth : measured + (background ? 8.0F : 0.0F);
        float height = (background && hud.effectiveStaticHeight() ? hud.backgroundHeight : fontHeight + (background ? 8.0F : 0.0F)) + (icon ? 24 : 0);
        if (previousRevision != hud.backgroundSizeRevision()) { previousWidth = hud.backgroundWidth; previousHeight = hud.backgroundHeight; }
        HudPlacement origin = HudPlacement.calculate(hud.anchor, vw, vh, previousWidth, previousHeight, hud.x, hud.y, hud.scale);
        if (hud.positionGridFactor > 0) origin = origin.pixelAligned(hud.positionGridFactor);
        HudPlacement p = new HudPlacement(origin.x(), origin.y(), origin.scale(), width, height);
        previousWidth = width; previousHeight = height; previousRevision = hud.backgroundSizeRevision();
        float relativeX = switch (hud.textAlignment) {
            case LEFT -> background ? 4.0F : 0.0F;
            case CENTER -> width / 2.0F - measured / 2.0F;
            case RIGHT -> width - (background ? 4.0F : 0.0F) - measured;
        };
        float absoluteX = switch (hud.textAlignment) {
            case LEFT -> p.x() + (background ? 4.0F : 0.0F);
            case CENTER -> p.x() + width / 2.0F - measured / 2.0F;
            case RIGHT -> p.x() + width - (background ? 4.0F : 0.0F) - measured;
        };
        float baseline = height / 1.88F - fontHeight / 2.0F + 0.5F;
        float absoluteY = p.y() + baseline;
        c.push(0, 0, p.scale());
        try {
            background(c, p);
            if (icon) {
                ToggleSneak.Player player = game.player();
                String asset = player != null && player.sneaking() ? SNEAK_ICON : SPRINT_ICON;
                Canvas textureCanvas=(Canvas)c;
                float x=absoluteX + measured / 2.0F - 12.0F,y=absoluteY - 12.0F;
                double z=textureCanvas.sourceTextureZ();
                TexturePipeline pipeline=textureCanvas.sourceTexturePipelinePredicate()?TexturePipeline.SOURCE_C00372_F00801:TexturePipeline.SOURCE_C00372_F00812;
                TexturePass pass=new TexturePass(pipeline,"lunar_gui_texture_color",256,true,false,false,false,
                        "core/position_tex_color","Sampler0","C_00285.f_00647","C_00353.f_00687","QUADS","BATCHED");
                textureCanvas.texturedQuad(new TextureQuad(asset,pass,List.of(new Vertex(x,y,z,0.0F,0.0F,-1),
                        new Vertex(x,y+24.0F,z,0.0F,1.0F,-1),new Vertex(x+24.0F,y+24.0F,z,1.0F,1.0F,-1),
                        new Vertex(x+24.0F,y,z,1.0F,0.0F,-1))));
            }
            drawText(c, displayed, absoluteX, absoluteY + (icon ? 12.0F : 0.0F));
        } finally { c.pop(); }
        return new TextHudRenderer.Layout(p, displayed, relativeX, baseline);
    }
    private static int sample(HudColor effect, int fallback, float x, float y) { return effect == null ? fallback : effect.at(x + y); }
    private static int alpha(int color) { return (color >>> 24) < 4 ? color & 0xFFFFFF | 4 << 24 : color; }
    private void drawText(HudCanvas c, String displayed, float x, float y) {
        boolean brackets = hud.effectiveBrackets(), animated = hud.textColorEffect != null && hud.textColorEffect.animated();
        if ((!brackets && !animated) || (brackets && hud.textColorEffect != null && hud.textColorEffect == hud.bracketColorEffect)) {
            c.text(displayed, x, y, alpha(sample(hud.textColorEffect, hud.textColor, x, y)), hud.textShadow); return;
        }
        String plain = displayed.replaceAll("(?i)\u00a7[0-9A-FK-OR]", "");
        float cursor = x;
        for (int i = 0; i < plain.length(); i++) {
            boolean bracket = brackets && (i == 0 || i == plain.length() - 1);
            String part;
            if (brackets && !bracket && !animated) { part = displayed.substring(1, displayed.length() - 1); i += plain.length() - 3; }
            else part = String.valueOf(plain.charAt(i));
            int color = bracket ? sample(hud.bracketColorEffect, hud.bracketColor, cursor, y) : sample(hud.textColorEffect, hud.textColor, cursor, y);
            cursor = c.drawText(part, cursor, y, alpha(color), hud.textShadow);
            if (hud.textShadow) cursor--;
        }
    }
    private void background(HudCanvas c, HudPlacement p) {
        if (!hud.effectiveBackground()) return;
        float x = p.x(), y = p.y(), w = p.width(), h = p.height();
        int left = sample(hud.backgroundColorEffect, hud.backgroundColor, x + w, y);
        int right = sample(hud.backgroundColorEffect, hud.backgroundColor, x, y + w);
        c.gradient(x, y, w, h, left, right, right, left);
        if (!hud.border) return;
        float t = hud.borderThickness * 2.0F;
        if (hud.borderColorEffect == null || !hud.borderColorEffect.animated()) {
            int color = sample(hud.borderColorEffect, hud.borderColor, x, y);
            c.fill(x-t,y-t,w+t*2,t,color); c.fill(x-t,y+h,w+t*2,t,color);
            c.fill(x-t,y,t,h,color); c.fill(x+w,y,t,h,color);
        } else {
            float b = hud.borderThickness;
            float x0=x-b,y0=y-b,x1=x+w+b,y1=y+h+b;
            int tl = hud.borderColorEffect.at(x0+y1), tr = hud.borderColorEffect.at(x1+y1);
            int br = hud.borderColorEffect.at(x1+y0), bl = hud.borderColorEffect.at(x0+y0);
            borderQuad(c,x-t,y-t,w+2*t,t,x,y,w,h,tl,tr,br,bl);
            borderQuad(c,x-t,y+h,w+2*t,t,x,y,w,h,tl,tr,br,bl);
            borderQuad(c,x-t,y,t,h,x,y,w,h,tl,tr,br,bl);
            borderQuad(c,x+w,y,t,h,x,y,w,h,tl,tr,br,bl);
        }
    }
    private static void borderQuad(HudCanvas c,float x,float y,float w,float h,float bx,float by,float bw,float bh,int tl,int tr,int br,int bl) {
        c.gradient(x,y,w,h,bilerp(tl,tr,br,bl,(x-bx)/bw,(y-by)/bh),bilerp(tl,tr,br,bl,(x+w-bx)/bw,(y-by)/bh),
                bilerp(tl,tr,br,bl,(x+w-bx)/bw,(y+h-by)/bh),bilerp(tl,tr,br,bl,(x-bx)/bw,(y+h-by)/bh));
    }
    private static int bilerp(int tl,int tr,int br,int bl,float x,float y) { return lerp(lerp(tl,tr,x),lerp(bl,br,x),y); }
    private static int lerp(int start,int end,float amount) {
        int result=0;
        for(int shift=0;shift<32;shift+=8) {
            float a=(start>>>shift&255)*0.003921569F,b=(end>>>shift&255)*0.003921569F;
            float v=amount>=1.0F?b:amount<=0.0F?a:a+(b-a)*amount;
            result|=((int)(v*255.0F+0.5F)&255)<<shift;
        }
        return result;
    }
    public Map<String, Object> saveOptions() {
        Settings s=saved,d=Settings.defaults(); Map<String,Object> m=new LinkedHashMap<>();
        put(m,"iconMode",s.iconMode(),d.iconMode()); put(m,"sprintingText",s.sprintingText(),d.sprintingText());
        put(m,"sneakingText",s.sneakingText(),d.sneakingText()); put(m,"flyingText",s.flyingText(),d.flyingText());
        put(m,"showRidingText",s.showRidingText(),d.showRidingText()); put(m,"descendingText",s.descendingText(),d.descendingText());
        return m;
    }
    public void loadOptions(Map<String,?> m) {
        OptionLoad load = new OptionLoad(); Settings old = saved;
        saved=new Settings(load.read(m,"iconMode",false,old.iconMode(),OptionLoad::bool),
                load.read(m,"sprintingText","",old.sprintingText(),OptionLoad::string),
                load.read(m,"sneakingText","",old.sneakingText(),OptionLoad::string),
                load.read(m,"flyingText","",old.flyingText(),OptionLoad::string),
                load.read(m,"showRidingText",true,old.showRidingText(),OptionLoad::bool),
                load.read(m,"descendingText",true,old.descendingText(),OptionLoad::bool));
        loadErrors=load.errors();
    }
    public void resetOptions() { loadOptions(Map.of()); }
    public Map<String,Object> savePosition() { return position.save(hud); }
    public Map<String,Object> properties() { return position.properties(hud); }
    public void loadPosition(Map<String,?> m) { position.load(hud,m); }
    public void resetOffsets() { position.resetOffsets(hud); }
    private static void put(Map<String,Object> m,String k,Object v,Object d) { if(!v.equals(d))m.put(k,v); }
}
