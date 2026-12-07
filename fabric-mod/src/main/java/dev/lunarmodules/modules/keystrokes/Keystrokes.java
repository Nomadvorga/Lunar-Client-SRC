package dev.lunarmodules.modules.keystrokes;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.awt.Color;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.random.RandomGenerator;

public final class Keystrokes {
    public static final String ID = "KEYSTROKES";
    public enum Mode { GROUPED, INDIVIDUAL }
    public enum AnimationType { SYNCED, STACKED }
    public enum Key {
        W, A, S, D, SPACE, MOUSE1, MOUSE2;
        public boolean movement() { return ordinal() < 4; }
        public boolean mouse() { return this == MOUSE1 || this == MOUSE2; }
    }
    public static class KeyOptions {
        public boolean showCps, textShadow, border;
        public int borderColor = -1, textColor = -1, textPressedColor = -16777216;
        public int backgroundColor = 1862270976, backgroundPressedColor = 1879048191;
        public float boxSize = 18, borderThickness = 1;
        public long keyFadeDelay = 75;
        public boolean animate = true;
        public AnimationType animationType = AnimationType.STACKED;
        public KeyTimer.Kind timerType = KeyTimer.Kind.HALF;
        public KeyAnimations.Animation animation = KeyAnimations.Animation.RIPPLE;
        public boolean animateColor;
        public int animationStartColor = -1056964609, animationCenterColor = 1879048191, animationEndColor = 1879048191;
        public float duration = .5f;
        public KeyAnimations.Timing timingFunction = KeyAnimations.Timing.LINEAR;
        /** Runtime samplers may be shared ChromaColor instances; keys are original option IDs. */
        public final Map<String,HudColor> colorEffects = new LinkedHashMap<>();
    }
    public static final class Settings extends KeyOptions {
        public boolean enabled;
        public float x = 10, y = 46, scale = 1;
        public Anchor position = Anchor.TOP_LEFT;
        public Mode keystrokesMode = Mode.GROUPED;
        public boolean keyStrokesClicks = true, leftCPS, rightCPS;
        public boolean keyStrokesMovement = true, keyStrokesSpacebar = true, useArrows, innerBorder;
        public float spacebarThickness = 1;
        public Settings() { animate = false; }
    }
    public record Range(double defaultValue, double min, double max) {}
    public static final Map<String,Range> RANGES = Map.of(
        "boxSize",new Range(18,10,32), "borderThickness",new Range(1,.5,3),
        "keyFadeDelay",new Range(75,0,500), "spacebarThickness",new Range(1,1,4.25),
        "duration",new Range(.5,.1,1));
    public record Binding(String physicalKey, String keyName, String untranslatedDescription) {}
    public interface Input {
        Binding binding(Key originalKey);
        /** customKey is the serialized original enum name, initially KEY_NONE. */
        Binding customBinding(String customKey);
        boolean physicalPressed(String physicalKey);
        boolean screenOpen();
        boolean interceptPressed(String description, boolean physicalValue);
        int clicksPerSecond(boolean left);
        String translatedMouseLabel(boolean left);
        String cpsLabel();
    }
    /** Supplies C_02748 colors, including optional chroma at the original sample position. */
    @FunctionalInterface public interface Colors {
        int sample(KeyOptions options, String option, int configuredArgb, float position);
        default boolean chroma(KeyOptions options,String option) { return false; }
    }
    public static final Colors STATIC_COLORS = (options, name, value, position) -> value;
    public static final Colors HUD_COLORS = new Colors() {
        @Override public int sample(KeyOptions options,String name,int value,float position) {
            HudColor effect=options.colorEffects.get(name);
            return effect==null?value:effect.at(position);
        }
        @Override public boolean chroma(KeyOptions options,String name) {
            HudColor effect=options.colorEffects.get(name);
            return effect!=null && effect.animated();
        }
    };
    public record Box(String id, float x, float y, float width, float height, boolean visible) {}
    public record Layout(float width, float height, List<Box> boxes) {}
    public final Settings settings = new Settings();
    private final EnumMap<Key,Child> builtins = new EnumMap<>(Key.class);
    private final List<Child> custom = new ArrayList<>();
    private float previousWidth, previousHeight, resolvedX, resolvedY;
    private HudPlacement lastParentPlacement;
    public Keystrokes() {
        for (Key key : Key.values()) builtins.put(key, new Child(key,0));
        resetBuiltinPositions();
    }
    public final class Child {
        public final Key key;
        public final int number;
        public final KeyOptions options = new KeyOptions();
        public boolean enabled;
        public float x = 10, y = 10, scale = 1;
        public Anchor position = Anchor.TOP_LEFT;
        public String customKey = "KEY_NONE", customText = "";
        private boolean pressed;
        private boolean fadePressed;
        private long fadeStart;
        private KeyTimer synced;
        private KeyAnimations syncedAnimation;
        private final List<ActiveAnimation> stacked = new ArrayList<>();
        private float previousWidth, previousHeight, resolvedX, resolvedY;
        private Child(Key key,int number) { this.key=key;this.number=number;enabled=key!=null; }
        public String id() { return "KEYSTROKE_KEY_" + (key == null ? number + "_CUSTOM" : key.name()); }
        public Binding binding(Input input) { return key == null ? input.customBinding(customKey) : input.binding(key); }
        public String label(Input input) {
            Binding binding=binding(input);
            if(key == null) {
                if(customText != null && !customText.trim().isEmpty()) return customText;
                return binding == null ? "NONE" : binding.keyName().toUpperCase(Locale.ROOT);
            }
            String label=binding == null ? "NONE" : binding.keyName().toUpperCase(Locale.ROOT);
            if(key.mouse()) label=input.translatedMouseLabel(key == Key.MOUSE1);
            if(key.movement() && settings.useArrows) label=switch(key) {
                case W -> "▲"; case A -> "◀"; case S -> "▼"; case D -> "▶";
                default -> throw new AssertionError(key);
            };
            return label;
        }
        public boolean pressed() { return pressed; }
        public int activeAnimations() { return stacked.size(); }
        public void reset() {
            enabled=key!=null; x=10;y=10;scale=1;position=Anchor.TOP_LEFT;
            loadOptions(saveOptions(new KeyOptions()),options);
            options.colorEffects.clear();
            customKey="KEY_NONE";customText="";
            pressed=false;fadePressed=false;fadeStart=0;synced=null;syncedAnimation=null;stacked.clear();
            if(key!=null) {x=defaultX(key);y=defaultY(key,false);}
        }
    }
    private record ActiveAnimation(KeyTimer timer, KeyAnimations geometry, KeyAnimations.Timing timing) {}
    public Child child(Key key) { return builtins.get(key); }
    public List<Child> customChildren() { return List.copyOf(custom); }
    public Child addCustom() {
        int next=custom.stream().mapToInt(child->child.number).max().orElse(0)+1;
        Child child=new Child(null,next);custom.add(child);return child;
    }
    public void removeCustom(Child child) { custom.remove(child); }
    public void resetBuiltinPositions() {
        for(Key key : Key.values()) {
            Child child=builtins.get(key);
            child.x=defaultX(key);child.y=defaultY(key,false);child.position=Anchor.TOP_LEFT;
        }
    }
    private float width(Key key,boolean grouped) {
        float size=grouped?settings.boxSize:child(key).options.boxSize;
        return key == Key.SPACE ? size*3+2 : key.mouse() ? (size*3+1)/2 : size;
    }
    private boolean groupEnabled(Key key) {
        return key.movement()?settings.keyStrokesMovement:key.mouse()?settings.keyStrokesClicks:settings.keyStrokesSpacebar;
    }
    private float height(Key key,boolean grouped) {
        if(!(grouped?groupEnabled(key):child(key).enabled)) return 0;
        float size=grouped?settings.boxSize:child(key).options.boxSize;
        return key == Key.SPACE ? size/2 : size;
    }
    private float defaultX(Key key) {
        float x=10;
        if(key == Key.W || key == Key.S || key == Key.D) x+=width(Key.A,false)+1;
        if(key == Key.D) x+=width(Key.S,false)+1;
        if(key == Key.MOUSE2) {
            // Position uses the space child's size; mouse dimensions use its own boxSize.
            float spaceWidth=width(Key.SPACE,false);
            x+=(spaceWidth-1)/2+1;
        }
        return x;
    }
    private float defaultY(Key key,boolean grouped) {
        float y=46;
        if(key != Key.W) {
            y+=height(Key.W,grouped)+1;
            if(key == Key.SPACE || key.mouse()) {
                y+=Math.max(height(Key.A,grouped),Math.max(height(Key.S,grouped),height(Key.D,grouped)))+1;
                if(key.mouse()) y+=height(Key.SPACE,grouped)+1;
            }
        }
        return y;
    }
    public Layout measure(HudCanvas canvas,Input input) {
        if(settings.keystrokesMode == Mode.GROUPED) {
            List<Box> boxes=new ArrayList<>();
            float right=0,bottom=0;
            for(Key key:Key.values()) {
                float x=key==Key.W||key==Key.S?settings.boxSize+1:key==Key.D?2*(settings.boxSize+1):
                    key==Key.MOUSE2?(settings.boxSize*3+1)/2+1:0;
                float y=defaultY(key,true)-46,w=width(key,true),h=height(key,true);
                boxes.add(new Box(child(key).id(),x,y,w,h,groupEnabled(key)));
                right=Math.max(right,x+w);bottom=Math.max(bottom,y+h);
            }
            return new Layout(right,bottom,List.copyOf(boxes));
        }
        List<Box> boxes=new ArrayList<>();float right=0,bottom=0;
        for(Child child:allChildren()) {
            float w,h;
            if(child.key != null) {w=width(child.key,false);h=height(child.key,false);}
            else {
                float text=canvas.textWidth(child.label(input)),size=child.options.boxSize;
                w=text+4<size?size:text+size;h=size;
            }
            boxes.add(new Box(child.id(),child.x,child.y,w,h,child.enabled));
            if(child.enabled) {right=Math.max(right,child.x+w);bottom=Math.max(bottom,child.y+h);}
        }
        return new Layout(right,bottom,List.copyOf(boxes));
    }
    private List<Child> allChildren() {
        List<Child> children=new ArrayList<>(builtins.values());children.addAll(custom);return children;
    }
    /** Resolve anchors before updating dimensions, retaining C_04309's frame ordering. */
    public Layout renderAtViewport(HudCanvas canvas,KeyAnimations.RenderServices services,Input input,Colors colors,
                                     long wallMillis,long nanoTime,RandomGenerator random,
                                     double viewportWidth,double viewportHeight,double pixelGridFactor) {
        Layout layout=measure(canvas,input);
        boolean grouped=settings.keystrokesMode==Mode.GROUPED;
        if(!grouped) {previousWidth=0;previousHeight=0;}
        HudPlacement parent=HudPlacement.calculate(settings.position,viewportWidth,viewportHeight,
            previousWidth,previousHeight,settings.x,settings.y,settings.scale).pixelAligned(pixelGridFactor);
        lastParentPlacement=parent;
        if(!grouped) {
            List<Box> boxes=new ArrayList<>();
            List<Child> children=allChildren();
            for(int i=0;i<children.size();i++) {
                Child child=children.get(i);Box box=layout.boxes().get(i);
                HudPlacement p=HudPlacement.calculate(child.position,viewportWidth,viewportHeight,
                    child.previousWidth,child.previousHeight,child.x,child.y,child.scale).pixelAligned(pixelGridFactor);
                boxes.add(new Box(box.id(),p.x(),p.y(),box.width(),box.height(),box.visible()));
            }
            layout=new Layout(layout.width(),layout.height(),List.copyOf(boxes));
        }
        return renderLayout(canvas,services,input,colors,wallMillis,nanoTime,random,parent.x(),parent.y(),layout);
    }
    /** Anchor-resolved origin from the most recent viewport render, for the live HUD editor. */
    public HudPlacement lastParentPlacement() { return lastParentPlacement; }
    /** x/y are resolved parent coordinates; individual child x/y are used directly in this low-level entry. */
    public Layout render(HudCanvas canvas,KeyAnimations.RenderServices services,Input input,Colors colors,
                         long wallMillis,long nanoTime,RandomGenerator random,float x,float y) {
        return renderLayout(canvas,services,input,colors,wallMillis,nanoTime,random,x,y,measure(canvas,input));
    }
    private Layout renderLayout(HudCanvas canvas,KeyAnimations.RenderServices services,Input input,Colors colors,
                                 long wallMillis,long nanoTime,RandomGenerator random,float x,float y,Layout layout) {
        Objects.requireNonNull(services);Objects.requireNonNull(input);Objects.requireNonNull(colors);Objects.requireNonNull(random);
        if(!settings.enabled) return layout;
        boolean grouped=settings.keystrokesMode == Mode.GROUPED;
        // C_03390.m_15193 clears every child, including custom/hidden ones, before the parent draw.
        if(grouped) for(Child child:allChildren()) {child.previousWidth=0;child.previousHeight=0;}
        if(grouped && !settings.keyStrokesMovement && !settings.keyStrokesClicks && !settings.keyStrokesSpacebar) return layout;
        if(grouped) {resolvedX=x;resolvedY=y;canvas.push(x,y,settings.scale);}
        try {
            List<Child> children=grouped?new ArrayList<>(builtins.values()):allChildren();
            for(int i=0;i<children.size();i++) {
                Child child=children.get(i);Box box=layout.boxes().get(i);
                if(!box.visible()) {child.previousWidth=0;child.previousHeight=0;continue;}
                if(!grouped) {child.resolvedX=box.x();child.resolvedY=box.y();}
                KeyOptions options=grouped?settings:child.options;
                boolean cps=grouped?(child.key==Key.MOUSE1?settings.leftCPS:
                    child.key==Key.MOUSE2?settings.rightCPS:child.options.showCps):options.showCps;
                canvas.push(box.x(),box.y(),grouped?1:child.scale);
                try {drawKey(canvas,services,input,colors,child,options,cps,box.width(),box.height(),
                    grouped?box.x()+10:child.x,grouped?box.y()+46:child.y,wallMillis,nanoTime,random,grouped);}
                finally {canvas.pop();}
                child.previousWidth=grouped?0:box.width();child.previousHeight=grouped?0:box.height();
            }
            if(grouped && settings.border) groupedBorder(canvas,colors,layout);
            previousWidth=grouped?layout.width():0;previousHeight=grouped?layout.height():0;
        } finally {if(grouped) canvas.pop();}
        return layout;
    }
    private void drawKey(HudCanvas c,KeyAnimations.RenderServices services,Input input,Colors colors,
                         Child child,KeyOptions options,boolean cps,float w,float h,float x,float y,
                         long wall,long now,RandomGenerator random,boolean grouped) {
        Binding binding=child.binding(input);
        boolean pressed=binding!=null && input.interceptPressed(child.key==null?"custom:"+child.number:binding.untranslatedDescription(),
            input.physicalPressed(binding.physicalKey()) && !input.screenOpen());
        if(child.pressed!=pressed) {
            child.pressed=pressed;
            if(options.animate) {
                if(options.animationType==AnimationType.SYNCED) {
                    if(child.synced==null || child.synced.done(now)) {
                        child.synced=new KeyTimer(KeyTimer.Kind.SYNCED,options.duration,now);
                        child.syncedAnimation=new KeyAnimations(options.animation,now);
                    }
                    if(pressed) child.synced.press(now);else child.synced.release(now);
                } else if(pressed) child.stacked.add(new ActiveAnimation(
                    new KeyTimer(options.timerType,options.duration,now),new KeyAnimations(options.animation,now),options.timingFunction));
            }
        }
        if(options.animate) fill(c,colors,options,"backgroundColor",options.backgroundColor,0,0,w,h);
        else {
            if(child.fadePressed!=pressed) {child.fadePressed=pressed;child.fadeStart=wall;}
            int background=color(colors,options,"backgroundColor",options.backgroundColor,x+y);
            int active=color(colors,options,"backgroundPressedColor",options.backgroundPressedColor,x+y);
            if(child.fadeStart!=0 && child.fadeStart+options.keyFadeDelay-wall>0) {
                float progress=(float)(options.keyFadeDelay-(child.fadeStart+options.keyFadeDelay-wall))/options.keyFadeDelay;
                c.fill(0,0,w,h,rgba(pressed?background:active,pressed?active:background,progress));
            } else c.fill(0,0,w,h,pressed?active:background);
        }
        var iterator=child.stacked.iterator();
        while(iterator.hasNext()) {
            ActiveAnimation animation=iterator.next();
            if(animation.timer().done(now)) iterator.remove();
            else animation.geometry().render(c,services,w,h,animation.timing().compute(KeyTimer.clamp(animation.timer().value(now),0,1)),
                animationColor(colors,options,animation.timer().phase(now),x+y),now,random);
        }
        if(options.animationType==AnimationType.SYNCED && child.synced!=null && child.syncedAnimation!=null) {
            float progress=KeyTimer.clamp(child.synced.value(now),0,1);
            if(progress!=0) child.syncedAnimation.render(c,services,w,h,progress,
                animationColor(colors,options,child.synced.phase(now),x+y),now,random);
        }
        String textOption=pressed?"textPressedColor":"textColor";
        int configured=pressed?options.textPressedColor:options.textColor;
        Binding jump=input.binding(Key.SPACE);
        if(child.key!=null && binding!=null && jump!=null && binding.physicalKey().equals(jump.physicalKey())) {
            float sx=w/2-w/6;
            if(options.textShadow) fillBar(c,colors,options,textOption,configured,sx+1,4,w/3,settings.spacebarThickness,true);
            fillBar(c,colors,options,textOption,configured,sx,3,w/3,settings.spacebarThickness,false);
        } else {
            float textY;
            if(cps) {
                float cpsY=h-c.fontHeight()+2;
                String value=(child.key==null?0:input.clicksPerSecond(child.key==Key.MOUSE1))+" "+input.cpsLabel();
                c.push(0,0,.6f);
                try {
                    int valueColor=color(colors,options,textOption,configured,w/2+cpsY);
                    if((valueColor>>>24)<4)valueColor=valueColor&0xFFFFFF|4<<24;
                    c.text(value,w/2/.6f-c.textWidth(value)/2,cpsY/.6f,valueColor,options.textShadow);
                } finally {c.pop();}
                textY=h/4-c.fontHeight()/4;
            } else textY=h/2-c.fontHeight()/2+1;
            String label=child.label(input);
            if(options.boxSize<14 && child.key!=null) label=label.substring(0,1);
            drawLabel(c,colors,options,textOption,configured,label,w/2-c.textWidth(label)/2,textY);
        }
        if(!grouped && options.border) border(c,colors,options,0,0,w,h,options.borderThickness,child.resolvedX,child.resolvedY,w,h);
    }
    private static int color(Colors colors,KeyOptions options,String name,int configured,float position) {
        return colors.sample(options,name,configured,position);
    }
    private static int animationColor(Colors colors,KeyOptions options,float phase,float pos) {
        if(!options.animateColor)return color(colors,options,"backgroundPressedColor",options.backgroundPressedColor,pos);
        int start=phase<1?color(colors,options,"animationStartColor",options.animationStartColor,pos):
            color(colors,options,"animationCenterColor",options.animationCenterColor,pos);
        int end=phase<1?color(colors,options,"animationCenterColor",options.animationCenterColor,pos):
            color(colors,options,"animationEndColor",options.animationEndColor,pos);
        return hsb(start,end,KeyTimer.clamp(phase<1?phase:phase-1,0,1));
    }
    public static int hsb(int start,int end,float progress) {
        float[] a=Color.RGBtoHSB(start>>16&255,start>>8&255,start&255,null);
        float[] b=Color.RGBtoHSB(end>>16&255,end>>8&255,end&255,null);
        if(b[0]-a[0]>.5f)a[0]++;else if(b[0]-a[0]<-.5f)b[0]++;
        int rgb=Color.HSBtoRGB((a[0]+(b[0]-a[0])*progress)%1,a[1]+(b[1]-a[1])*progress,a[2]+(b[2]-a[2])*progress);
        int alpha=Math.round((start>>>24)+((end>>>24)-(start>>>24))*progress);
        return alpha<<24|rgb&0xFFFFFF;
    }
    private static int rgba(int start,int end,float t) {
        int result=0;
        for(int shift=0;shift<=24;shift+=8) {
            float a=(start>>>shift&255)*.003921569f,b=(end>>>shift&255)*.003921569f;
            result|=((int)(Math.abs(t*b+(1-t)*a)*255+.5f)&255)<<shift;
        }
        return result;
    }
    private static int shadow(int color) {return color&0xFF000000|(color&0xFCFCFC)>>2;}
    private static int textAlpha(int color) {return (color>>>24)<4?color&0xFFFFFF|4<<24:color;}
    private static void drawLabel(HudCanvas c,Colors colors,KeyOptions options,String option,int configured,
                                  String text,float x,float y) {
        if(colors.chroma(options,option)) {
            String plain=text.replaceAll("(?i)§[0-9A-FK-OR]","");
            for(char ch:plain.toCharArray()) {
                x=c.drawText(String.valueOf(ch),x,y,textAlpha(color(colors,options,option,configured,x+y)),options.textShadow);
                if(options.textShadow)x--;
            }
        } else c.text(text,x,y,textAlpha(color(colors,options,option,configured,x+y)),options.textShadow);
    }
    private static void fill(HudCanvas c,Colors colors,KeyOptions options,String name,int configured,
                             float x,float y,float w,float h) {fill(c,colors,options,name,configured,x,y,w,h,false);}
    private static void fill(HudCanvas c,Colors colors,KeyOptions options,String name,int configured,
                             float x,float y,float w,float h,boolean shadow) {
        // m_12801's second sample uses y+width, including its original width/height quirk.
        int a=color(colors,options,name,configured,x+w+y),b=color(colors,options,name,configured,x+y+(shadow?h:w));
        if(shadow) {a=shadow(a);b=shadow(b);}
        c.gradient(x,y,w,h,a,b,b,a);
    }
    private static void fillBar(HudCanvas c,Colors colors,KeyOptions options,String name,int configured,
                                float x,float y,float w,float h,boolean shadow) {
        int a=color(colors,options,name,configured,x+w+y),b=color(colors,options,name,configured,x+y+h);
        c.gradient(x,y,w,h,shadow?shadow(a):a,shadow?shadow(b):b,shadow?shadow(b):b,shadow?shadow(a):a);
    }
    private static void border(HudCanvas c,Colors colors,KeyOptions options,float x,float y,float w,float h,float t,
                                float sourceX,float sourceY,float sourceW,float sourceH) {
        float thick=t*2;
        float[][] rects={{x-thick,y-thick,w+2*thick,thick},{x-thick,y+h,w+2*thick,thick},
            {x-thick,y,thick,h},{x+w,y,thick,h}};
        int[] corners;
        if(colors.chroma(options,"borderColor"))corners=new int[]{
            color(colors,options,"borderColor",options.borderColor,sourceX-t+sourceY+sourceH+t),
            color(colors,options,"borderColor",options.borderColor,sourceX+sourceW+t+sourceY+sourceH+t),
            color(colors,options,"borderColor",options.borderColor,sourceX+sourceW+t+sourceY-t),
            color(colors,options,"borderColor",options.borderColor,sourceX-t+sourceY-t)};
        else corners=new int[]{options.borderColor,options.borderColor,options.borderColor,options.borderColor};
        for(float[] r:rects)c.gradient(r[0],r[1],r[2],r[3],
            borderColor(corners,(r[0]-x)/w,(r[1]-y)/h),borderColor(corners,(r[0]+r[2]-x)/w,(r[1]-y)/h),
            borderColor(corners,(r[0]+r[2]-x)/w,(r[1]+r[3]-y)/h),borderColor(corners,(r[0]-x)/w,(r[1]+r[3]-y)/h));
    }
    private static int borderColor(int[] colors,float x,float y) {
        return lerp(lerp(colors[0],colors[1],x),lerp(colors[3],colors[2],x),y);
    }
    private static int lerp(int a,int b,float t) {
        int result=0;
        for(int shift=0;shift<=24;shift+=8) {
            float av=(a>>>shift&255)*.003921569f,bv=(b>>>shift&255)*.003921569f;
            int component=(int)((av+(bv-av)*t)*255+.5f);
            result|=(component&255)<<shift;
        }
        return result;
    }
    private void groupedBorder(HudCanvas c,Colors colors,Layout layout) {
        float t=settings.borderThickness,size=settings.boxSize;
        if(settings.innerBorder) {
            for(Key key:Key.values()) {
                Box box=layout.boxes().get(key.ordinal());Child child=child(key);
                if(box.visible())border(c,colors,settings,box.x(),box.y(),box.width(),box.height(),t,
                    child.resolvedX,child.resolvedY,box.width(),box.height());
            }
            return;
        }
        float y=0,h=layout.height();
        boolean movement=settings.keyStrokesMovement,clicks=settings.keyStrokesClicks,space=settings.keyStrokesSpacebar;
        boolean both=clicks&&space;
        if(movement) {
            if(!clicks&&!space)h-=2;else if(!clicks)h--;
            y+=size+1;h-=size+1;
        } else {y+=!both&&!space?3:2;h-=both?2:3;}
        if(!movement)border(c,colors,settings,0,y,layout.width(),h,t,resolvedX,resolvedY,previousWidth,previousHeight);
        else {
            fill(c,colors,settings,"borderColor",settings.borderColor,-t,y,t,h);
            fill(c,colors,settings,"borderColor",settings.borderColor,layout.width(),y,t,h);
            // This bottom edge's source color samples use the top-left shoulder coordinates.
            float sx=-t,sy=y-t,sw=size+t/2+1;
            int a=color(colors,settings,"borderColor",settings.borderColor,-(sx+sw)+sy);
            int b=color(colors,settings,"borderColor",settings.borderColor,sx-(sy+t));
            c.gradient(-t,y+h,layout.width()+2*t,t,a,b,b,a);
            fill(c,colors,settings,"borderColor",settings.borderColor,-t,y-t,size+t/2+1,t);
            fill(c,colors,settings,"borderColor",settings.borderColor,layout.width()-size-1,y-t,size+t+1,t);
            fill(c,colors,settings,"borderColor",settings.borderColor,size-t+1,-t,t,size+1+t);
            fill(c,colors,settings,"borderColor",settings.borderColor,size*2+1,-t,t,size+1+t);
            fill(c,colors,settings,"borderColor",settings.borderColor,size+1,-t,size+1,t);
        }
    }
    /** m_17838 deliberately does not copy boxSize, innerBorder or position. */
    public void copyOptions(Child child) {
        KeyOptions target=child.options;
        Map<String,Object> values=saveOptions(settings);values.remove("showCps");values.remove("boxSize");
        loadOptions(values,target);
        target.colorEffects.clear();target.colorEffects.putAll(settings.colorEffects);
        if(child.key!=null) {
            child.enabled=groupEnabled(child.key);
            if(child.key==Key.MOUSE1)target.showCps=settings.leftCPS;
            if(child.key==Key.MOUSE2)target.showCps=settings.rightCPS;
        }
    }
    /** The original m_17837 obtains both source and target from each target child. */
    public void applyToAll(Child source,List<String> optionKeys) {
        for(Child target:allChildren())if(target!=source) {
            Map<String,Object> snapshot=saveOptions(target.options);
            Map<String,Object> selected=new LinkedHashMap<>();
            for(String key:optionKeys)if(snapshot.containsKey(key))selected.put(key,snapshot.get(key));
            loadOptions(selected,target.options);
        }
    }
    public Map<String,Object> save() {
        Map<String,Object> config=saveOptions(settings);config.remove("showCps");
        for(Child child:allChildren()) {
            Map<String,Object> values=saveOptions(child.options);
            values.put("enabled",child.enabled);values.put("x",child.x);values.put("y",child.y);values.put("scale",child.scale);
            values.put("position",child.position.id());
            if(child.key==null) {values.put("customKey",child.customKey);values.put("customText",child.customText);}
            config.put(child.id(),values);
        }
        return config;
    }
    public void load(Map<String,?> config) {
        custom.clear();
        for(String key:config.keySet())if(key.endsWith("_CUSTOM"))try {
            int number=Integer.parseInt(key.replaceAll("[^0-9]",""));custom.add(new Child(null,number));
        } catch(RuntimeException ignored) { /* Original logs malformed custom names and continues. */ }
        loadOptions(config,settings);
        List<Child> needsPosition=new ArrayList<>();
        for(Child child:allChildren())if(config.get(child.id()) instanceof Map<?,?> values) {
            Map<String,Object> typed=new LinkedHashMap<>();values.forEach((key,value)->typed.put(key.toString(),value));
            loadOptions(typed,child.options);
            if(typed.get("enabled") instanceof Boolean enabled)child.enabled=enabled;
            if(typed.get("x") instanceof Number x)child.x=x.floatValue();
            if(typed.get("y") instanceof Number y)child.y=y.floatValue();
            if(typed.get("scale") instanceof Number scale)child.scale=scale.floatValue();
            if(typed.get("position") instanceof String id) {Anchor anchor=Anchor.fromId(id);if(anchor!=null)child.position=anchor;}
            if(child.key!=null && (!typed.containsKey("x")||!typed.containsKey("y")))needsPosition.add(child);
            if(typed.get("customKey") instanceof String key)child.customKey=key;
            if(typed.get("customText") instanceof String text)child.customText=text;
        }
        for(Child child:needsPosition) {child.x=defaultX(child.key);child.y=defaultY(child.key,false);}
    }
    private static Map<String,Object> saveOptions(KeyOptions options) {
        Map<String,Object> values=new LinkedHashMap<>();
        for(Field field:options.getClass().getFields())try {
            if(Map.class.isAssignableFrom(field.getType()))continue;
            Object value=field.get(options);
            if(value instanceof Anchor anchor)value=anchor.id();
            else if(value instanceof KeyAnimations.Animation animation)value=animation.id;
            else if(value instanceof KeyAnimations.Timing timing)value=timing.id;
            else if(value instanceof KeyTimer.Kind timer)value=timer.id;
            else if(value instanceof Enum<?> option)value=option.name().toLowerCase(Locale.ROOT);
            values.put(field.getName(),value);
        } catch(IllegalAccessException error) {throw new AssertionError(error);}
        return values;
    }
    private static void loadOptions(Map<String,?> config,KeyOptions options) {
        for(Field field:options.getClass().getFields())if(config.containsKey(field.getName()))try {
            if(Map.class.isAssignableFrom(field.getType()))continue;
            Object value=config.get(field.getName());Class<?> type=field.getType();
            if(type==Anchor.class) {
                Anchor anchor=Anchor.fromId(value.toString());if(anchor!=null)field.set(options,anchor);
            } else if(type.isEnum()) {
                for(Object candidate:type.getEnumConstants()) {
                    String id=candidate instanceof KeyAnimations.Animation animation?animation.id:
                        candidate instanceof KeyAnimations.Timing timing?timing.id:
                        candidate instanceof KeyTimer.Kind timer?timer.id:((Enum<?>)candidate).name().toLowerCase(Locale.ROOT);
                    if(id.equals(value)||((Enum<?>)candidate).name().equals(value))field.set(options,candidate);
                }
            } else if(type==float.class)field.setFloat(options,((Number)value).floatValue());
            else if(type==long.class)field.setLong(options,((Number)value).longValue());
            else if(type==int.class)field.setInt(options,((Number)value).intValue());
            else field.set(options,value);
        } catch(ReflectiveOperationException error) {throw new IllegalArgumentException(field.getName(),error);}
    }
}
