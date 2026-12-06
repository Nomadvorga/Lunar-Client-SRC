package dev.lunarmodules.modules.packdisplay;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import dev.lunarmodules.core.HudColor;

public final class PackDisplayModuleTest {
    private static int checks;
    private record Text(String value, float x, float y, int color, boolean shadow) {}
    private record Fill(float x, float y, float w, float h, int color) {}
    private record Gradient(float x, float y, float w, float h, int tl, int tr, int br, int bl) {}
    private static final class Recording implements PackDisplayModule.Canvas {
        final List<Text> texts = new ArrayList<>();
        final List<Fill> fills = new ArrayList<>();
        final List<String> textures = new ArrayList<>();
        final List<Gradient> gradients = new ArrayList<>();
        public float textWidth(String text) { return text.replaceAll("(?i)§[0-9A-FK-OR]", "").length() * 6; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float s) {}
        public void pop() {}
        public void fill(float x,float y,float w,float h,int c) { fills.add(new Fill(x,y,w,h,c)); }
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl) {
            gradients.add(new Gradient(x,y,w,h,tl,tr,br,bl));
            if (tl==tr && tl==br && tl==bl) fill(x,y,w,h,tl);
        }
        public void text(String t,float x,float y,int c,boolean s) { texts.add(new Text(t,x,y,c,s)); }
        public float legacyText(String t,float x,float y,int c,boolean s) { text(t,x,y,c,s); return x + textWidth(t) + (s ? 1 : 0); }
        public void texture(PackDisplayModule.Texture t,float x,float y,float w,float h,int c) { textures.add(t.id()+":"+x+","+y+","+w+","+h); }
    }
    private static final class Services implements PackDisplayModule.Services {
        final List<String> registrations = new ArrayList<>();
        final List<String> warnings = new ArrayList<>();
        public PackDisplayModule.Texture registerDynamicTexture(String name, BufferedImage image) {
            registrations.add(name); return new PackDisplayModule.Texture(name + registrations.size());
        }
        public String translation(String key) { return switch (key) {
            case "default" -> "Default"; case "defaultDescription" -> "Default description";
            case "noShaders" -> "No shaders"; case "shaderPack" -> "Shader pack";
            default -> throw new AssertionError(key);
        }; }
        public void warning(String message) { warnings.add(message); }
    }
    private static final class Pack implements PackDisplayModule.Pack {
        final String name;
        final boolean image, fail;
        final List<String> lines;
        int wrapWidth;
        Pack(String name, boolean image, List<String> lines, boolean fail) { this.name=name; this.image=image; this.lines=lines; this.fail=fail; }
        public String name() { return name; }
        public Optional<BufferedImage> image() { return image ? Optional.of(new BufferedImage(1,1,BufferedImage.TYPE_INT_ARGB)) : Optional.empty(); }
        public List<String> wrappedDescription(int width) throws IOException { wrapWidth=width; if(fail) throw new IOException("fixture"); return lines; }
    }
    private static void check(boolean ok,String message) { checks++; if(!ok) throw new AssertionError(message); }
    private static final class SampledBorderColor implements HudColor {
        final List<Integer> sampleBits = new ArrayList<>();
        public boolean animated() { return true; }
        public int at(float position) {
            int bits = Float.floatToRawIntBits(position);
            sampleBits.add(bits);
            return 0xff000000 | bits & 0xffffff;
        }
    }
    private static void sampledBorderBounds() {
        // C_02748.m_12807 stores float x0=x-b, y0=y-b, x1=x+width+b,
        // y1=y+height+b before m_12803 adds the four pairs. For x=.1f,
        // y=.2f, width=32, height=28, b=.5f, these are the exact IEEE-754
        // sample bits in source order. Reassociating the old chained sums
        // instead produces 0x41e26666 / 0xbf333333 for the first / last.
        List<Integer> expected = List.of(0x41e26667,0x42753333,0x42013333,0xbf333334);
        var services = new Services();
        var settings = new PackDisplayModule.Settings();
        settings.packIcon = false;
        settings.hud.border = true;
        var packColor = new SampledBorderColor();
        settings.hud.borderColorEffect = packColor;
        var module = new PackDisplayModule(settings,services,new Pack("textures",false,null,false));
        module.refresh(new Pack("Pack",false,null,false),List.of());
        var canvas = new Recording();
        var layout = module.renderAt(canvas,0.1f,0.2f);
        check(layout.width()==32 && layout.height()==28,"fractional pack border fixture dimensions");
        check(packColor.sampleBits.equals(expected),"pack animated border uses source intermediate-bound float association");
        check(canvas.gradients.size()==5,"pack background plus all four animated border gradient quads");

        var shader = new ShaderPackDisplay();
        shader.settings().hud.border = true;
        var shaderColor = new SampledBorderColor();
        shader.settings().hud.borderColorEffect = shaderColor;
        canvas = new Recording();
        var shaderLayout = shader.renderAt(canvas,services,
                new ShaderPackDisplay.Input(true,"Pack","none",false,null,false),0.1f,0.2f);
        check(shaderLayout.width()==32 && shaderLayout.height()==28,"fractional shader border fixture dimensions");
        check(shaderColor.sampleBits.equals(expected),"shader child uses corrected shared local border helper");
        check(canvas.gradients.size()==5,"shader background plus all four animated border gradient quads");
    }
    public static void main(String[] args) {
        var settings = new PackDisplayModule.Settings();
        var services = new Services();
        var module = new PackDisplayModule(settings,services,new Pack("textures",true,List.of(),false));
        check(!settings.hud.enabled && settings.packIcon && !settings.packDescription && !settings.packExtension, "source defaults");
        check(settings.packOrder == PackDisplayModule.Order.FIRST && settings.titleReplacement == PackDisplayModule.Replacement.WHITE_ONLY
                && settings.descriptionReplacement == PackDisplayModule.Replacement.NONE && settings.moveTitleDown, "option enum defaults");
        var first = new Pack("First.zip",false,List.of("a","bb"),false);
        var last = new Pack("Last.zip",true,List.of("c"),false);
        module.refresh(first,List.of(first,last));
        check(module.selected() == last, "FIRST takes last all-selected element");
        check(last.wrapWidth == 256, "description wrapping width is 256");
        check(services.registrations.equals(List.of("default-pack-display-thumbnail","pack-display-thumbnail")), "exact dynamic names");
        module.refresh(first,List.of(first,last));
        check(services.registrations.size() == 3, "each refresh registers, no dedup or invented deletion");
        settings.packOrder = PackDisplayModule.Order.LAST;
        module.refresh(first,List.of(first,last));
        check(module.selected() == first && module.thumbnail().id().equals("default-pack-display-thumbnail1"), "LAST uses supplied selection with fallback image");
        var canvas = new Recording();
        var layout = module.renderAt(canvas,10,20);
        check(layout.title().equals("First") && layout.width() == 66 && layout.height() == 28, "title extension stripped, icon square matches full height");
        check(layout.textX() == 42 && layout.textY() == 29.5f, "default centered title origin");
        check(canvas.textures.equals(List.of("default-pack-display-thumbnail1:10.0,20.0,28.0,28.0")), "texture draw dimensions");
        settings.moveTitleDown = false;
        layout = module.measure(canvas,10,20);
        check(!layout.descriptionVisible() && layout.height() == 35 && layout.textY() == 22, "hidden description still reserves two 11px rows");
        settings.packDescription = true;
        layout = module.renderAt(new Recording(),10,20);
        check(layout.descriptionVisible() && layout.height() == 35, "visible description height");
        canvas = new Recording(); module.renderAt(canvas,10,20);
        check(canvas.texts.get(1).y == 33 && canvas.texts.get(2).y == 44, "description line positions");
        module.refresh(new Pack("one.zip.zip.ZIP",false,null,false),List.of());
        check(module.measure(canvas,0,0).title().equals("one.ZIP"), "literal case-sensitive replace removes every .zip");
        settings.keepBold = settings.keepItalic = settings.keepUnderline = settings.keepStrikethrough = settings.keepObfuscated = false;
        settings.titleReplacement = PackDisplayModule.Replacement.FULL;
        check(module.format("§aA§FB§lC§oD§nE§mF§kG§LZ§r!",false).equals("ABCDEFG§LZ§r!"), "FULL strips case-insensitive colors, lowercase style toggles only, reset kept");
        settings.descriptionReplacement = PackDisplayModule.Replacement.WHITE_ONLY;
        check(module.format("§aA§fB",true).equals("§aA§fB"), "WHITE_ONLY leaves legacy colors for renderer");
        settings.hud.background = false;
        module.refresh(new Pack("Title",false,null,false),List.of());
        canvas = new Recording(); layout = module.renderAt(canvas,0,0);
        check(layout.title().equals("[Title]") && canvas.fills.isEmpty(), "brackets only without background");
        check(canvas.texts.get(0).x == 32 && canvas.texts.get(1).x == 38 && canvas.texts.get(2).x == 68, "C_02748 shadow return correction");
        settings.titleReplacement = PackDisplayModule.Replacement.NONE;
        canvas = new Recording(); module.renderAt(canvas,0,0);
        check(canvas.texts.get(1).x == 39 && canvas.texts.get(2).x == 70, "NONE uses raw font return positions");
        settings.titleReplacement = PackDisplayModule.Replacement.WHITE_ONLY;
        module.refresh(new Pack("§a",false,null,false),List.of());
        canvas = new Recording(); module.renderAt(canvas,0,0);
        check(canvas.texts.size()==2 && canvas.texts.get(0).value.equals("[") && canvas.texts.get(1).value.equals("]"),
                "format-only empty title takes source two-character bracket loop");
        module.refresh(new Pack("§aAB",false,null,false),List.of());
        var sampled = new ArrayList<Float>();
        settings.textColorEffect = new dev.lunarmodules.core.HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { sampled.add(position); return 0x01010203; }
        };
        canvas = new Recording(); layout = module.renderAt(canvas,0,0);
        check(canvas.texts.size()==4 && canvas.texts.get(1).value.equals("A") && canvas.texts.get(2).value.equals("B"),
                "animated title draws formatting-stripped glyphs");
        check(sampled.equals(List.of(47.5f,53.5f)) && canvas.texts.get(1).color==0x04010203,
                "per-glyph X+Y color samples and minimum text alpha 4");
        settings.textColorEffect = null;
        settings.hud.background = true; settings.hud.border = true;
        canvas = new Recording(); layout = module.renderAt(canvas,0,0);
        check(canvas.fills.get(1).equals(new Fill(-1,-1,layout.width()+2,1,settings.hud.borderColor)), "border uses twice 0.5px outward");
        module.refresh(new Pack("textures",false,List.of("not used"),false),List.of());
        check(module.description().equals(List.of("Default description")) && module.measure(canvas,0,0).title().equals("Default"), "textures translation fallback");
        module.refresh(new Pack("vanilla",false,List.of("real"),false),List.of());
        check(module.description().equals(List.of("real")) && module.measure(canvas,0,0).title().equals("Default"), "vanilla title only is special");
        module.refresh(new Pack("broken",false,null,true),List.of());
        check(module.description() == null, "IOException gives null description");
        var missingServices = new Services();
        var missing = new PackDisplayModule(new PackDisplayModule.Settings(),missingServices,new Pack("textures",false,null,false));
        missing.refresh(new Pack("missing",false,null,false),List.of());
        check(missing.thumbnail() == null && missingServices.warnings.equals(List.of("Failed to load vanilla pack thumbnail")), "missing default image warning and icon omitted");
        check(!missing.measure(canvas,0,0).iconVisible(), "no fabricated fallback texture");
        settings.descriptionReplacement=PackDisplayModule.Replacement.FULL;
        settings.descriptionReplacementColor=0x03040506;
        module.refresh(new Pack("Description",false,List.of("§aColored"),false),List.of());
        canvas=new Recording(); module.renderAt(canvas,0,0);
        check(canvas.texts.get(1).value.equals("Colored") && canvas.texts.get(1).color==0x03040506,
                "description FULL filters colors but raw base color has no minimum-alpha or chroma sampling");
        check(missing.render(canvas,320,240)==null,"top-level disabled default");
        missing.setEnabled(true,new Pack("Pack",false,null,false),List.of());
        var placement=missing.render(canvas,320,240);
        check(placement.x()==318 && placement.y()==2 && placement.width()==32 && placement.height()==28,
                "top-right first frame uses zero previous dimensions but returns measured dimensions");
        placement=missing.render(canvas,320,240);
        check(placement.x()==286,"top-right next frame uses previous measured width");
        missing.setOrder(PackDisplayModule.Order.FIRST,first,List.of(first,last));
        check(missing.selected()==last,"order change refreshes source selection");
        var shader = new ShaderPackDisplay();
        check(shader.renderAt(canvas,services,new ShaderPackDisplay.Input(false,null,null,false,null,false),0,0) == null, "shader none hidden");
        var sl = shader.renderAt(canvas,services,new ShaderPackDisplay.Input(false,null,null,false,null,true),0,0);
        check(sl.text().equals("No shaders") && sl.height() == 28, "shader preview fallback");
        check(shader.shaderPack(new ShaderPackDisplay.Input(true,"none","none",true,"Secondary",false)) == null, "primary none suppresses secondary");
        check(shader.shaderPack(new ShaderPackDisplay.Input(false,null,null,true,"(off)",false)) == null, "secondary off sentinel");
        shader.settings().showIfNoShaders=true;
        check(shader.renderAt(canvas,services,new ShaderPackDisplay.Input(false,null,null,false,null,false),0,0).text().equals("No shaders"),
                "shader showIfNoShaders setting");
        shader.settings().displayPrefix = true;
        sl = shader.renderAt(canvas,services,new ShaderPackDisplay.Input(true,"Nice+Shader.zip","none",false,null,false),0,0);
        check(sl.text().equals("Shader pack: Nice Shader"), "shader plus/zip/prefix conversion");
        sampledBorderBounds();
        System.out.println("PackDisplayModuleTest: " + checks + " checks passed");
    }
}
