package dev.lunarmodules.modules.scrollabletooltips;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import static dev.lunarmodules.modules.scrollabletooltips.ScrollableTooltips.*;

/** Fixtures follow C_03208/14, C_03211/12/13 and C_04437; no evidence classes are loaded. */
public final class ScrollableTooltipsTest {
    private static int checks;
    private static final View VIEW = new View(320, 240, 1080, 8);
    private static final Keys VERTICAL = new Keys(false, false), HORIZONTAL = new Keys(true, false), SCALE = new Keys(false, true);
    private static final class Fixture {
        long now;
        final ScrollableTooltips tips = new ScrollableTooltips(() -> now);
        final Object item = new Object(), stack = new Object();
        final Hover hover = new Hover(stack, item, false);
        final Screen screen = new Screen(true, false, false, 7, hover);
        Fixture() { tips.settings().enabled = true; tips.beforeLines(hover, screen, new ArrayList<>()); }
    }
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void eq(double expected, double actual, String message) { check(Math.abs(expected-actual)<1e-6, message+": "+actual+" != "+expected); }
    private static void defaultsAndSettings() {
        ScrollableTooltips t = new ScrollableTooltips(() -> 0);
        check(!t.settings().enabled && t.settings().startAtTop && !t.settings().verticalKeybind, "owner defaults");
        check(t.settings().horizontalScrollingKey.equals("KEY_LSHIFT") && t.settings().scaleScrollingKey.equals("KEY_LCONTROL"), "key identities");
        eq(1, t.settings().tooltipScale, "scale default");
        t.settings().setTooltipScale(-3); eq(.25, t.settings().tooltipScale, "scale minimum");
        t.settings().setTooltipScale(9); eq(2.5, t.settings().tooltipScale, "scale maximum");
        t.settings().setTooltipFreeScroll(true); t.settings().setLineShiftMode(true);
        check(!t.settings().tooltipFreeScroll() && t.settings().lineShiftMode(), "line callback disables free scroll");
        t.settings().setTooltipFreeScroll(true); check(!t.settings().lineShiftMode(), "free callback disables line mode");
        check(t.axis(VERTICAL)==Axis.VERTICAL && t.axis(HORIZONTAL)==Axis.HORIZONTAL, "ordinary axis routing");
        t.settings().verticalKeybind=true;
        check(t.axis(VERTICAL)==Axis.HORIZONTAL && t.axis(HORIZONTAL)==Axis.VERTICAL, "inverted axis routing");
        check(t.axis(new Keys(true,true))==Axis.SCALE, "scale key takes priority");
        t.settings().enabled=true; Properties saved=t.save(); ScrollableTooltips restored=new ScrollableTooltips(() -> 0); restored.load(saved);
        check(saved.equals(restored.save()), "portable settings round trip");
        saved.setProperty("lineShiftMode", "true");restored.load(saved);
        check(restored.settings().lineShiftMode()&&!restored.settings().tooltipFreeScroll(), "load callback order");
        restored.resetSettings(); check(!restored.settings().enabled && restored.settings().startAtTop, "reset defaults");
        Layout disabled=t.layout(0,0,20,30,VIEW); // enabled explicitly above
        check(disabled.modified(), "enabled layout event");
        t.settings().enabled=false; Layout unchanged=t.layout(-4,-5,30,40,VIEW);
        check(!unchanged.modified()&&unchanged.x()==-4&&unchanged.y()==-5, "disabled event untouched");
        eq(30,t.bounds().width(),"disabled cache still updated at scale one");
    }
    private static void animationAndIdentity() {
        Fixture f=new Fixture(); ScrollableTooltips t=f.tips; t.settings().setTooltipFreeScroll(true);
        t.layout(20,30,100,50,VIEW); t.wheel(1,false,HORIZONTAL,f.screen,VIEW);
        eq(10,t.targetX(),"displayHeight integer quotient"); f.now=50;
        check(t.layout(20,30,100,50,VIEW).x()==25,"100ms linear half value");
        t.wheel(2,false,HORIZONTAL,f.screen,VIEW); eq(30,t.targetX(),"retarget accumulates target");
        f.now=100; check(t.layout(20,30,100,50,VIEW).x()==37,"retarget starts at current value, offset truncates");
        f.now=150; check(t.layout(20,30,100,50,VIEW).x()==50,"retarget completes");
        Hover sameItem=new Hover(new Object(),f.item,false);
        t.beforeLines(sameItem,new Screen(true,false,false,7,sameItem),new ArrayList<>());eq(30,t.targetX(),"same item same slot retains state");
        t.beforeLines(sameItem,new Screen(true,false,false,8,sameItem),new ArrayList<>());eq(30,t.targetX(),"identical stack wins over changed slot");
        Hover changedStack=new Hover(new Object(),f.item,false);
        t.beforeLines(changedStack,new Screen(true,false,false,9,changedStack),new ArrayList<>());eq(0,t.targetX(),"new stack changed slot resets");
        check(!t.rendered(),"hover reset rendered flag");
        t.settings().setTooltipFreeScroll(true);t.wheel(-.15,false,HORIZONTAL,f.screen,VIEW);f.now=250;
        check(t.layout(20,30,100,50,VIEW).x()==19,"negative offset truncates toward zero");
        check(hoveredItem(f.screen)==f.hover&&hoveredItem(new Screen(false,false,false,-1,f.hover))==null,"rewind-capable hovered lookup");
        t.beforeLines(null,null,new ArrayList<>());eq(0,t.targetX(),"null hover resets");
        check(hoveredItem(null)==null,"no rewind screen");
    }
    private static void routingAndGates() {
        Fixture f=new Fixture();ScrollableTooltips t=f.tips;
        t.layout(20,30,100,50,VIEW);t.wheel(1,false,VERTICAL,f.screen,VIEW);eq(0,t.targetY(),"small tooltip cannot vertical scroll");
        t.wheel(1,false,HORIZONTAL,f.screen,VIEW);eq(0,t.targetX(),"small tooltip cannot horizontal scroll");
        t.wheel(1,true,SCALE,f.screen,VIEW);eq(1,t.targetScale(),"cancelled wheel");
        for(Screen screen:List.of(new Screen(false,false,false,-1,f.hover),new Screen(true,true,false,7,f.hover),new Screen(true,false,true,7,f.hover)))
            t.wheel(1,false,SCALE,screen,VIEW);
        t.wheel(1,false,SCALE,null,VIEW);eq(1,t.targetScale(),"excluded/current screen gate");
        Hover special=new Hover(new Object(),new Object(),true);Screen screen=new Screen(true,false,false,3,special);
        t.beforeLines(special,screen,new ArrayList<>());t.wheel(1,false,SCALE,screen,VIEW);eq(1,t.targetScale(),"numeric >=8 special item gate");
        check(!t.layout(20,30,100,50,VIEW).modified(),"special layout bypass");
        t.wheel(1,false,SCALE,screen,new View(320,240,1080,7));eq(1.05,t.targetScale(),"below gate accepts same item");
        f.now=100;t.wheel(-2,false,SCALE,screen,new View(320,240,1080,7));eq(1.05/1.1,t.targetScale(),"negative scale reciprocal");
        t.wheel(0,false,SCALE,screen,new View(320,240,1080,7));eq(1.05/1.1,t.targetScale(),"zero scale wheel stable");
        Fixture large=new Fixture();large.tips.layout(20,30,400,300,VIEW);
        large.tips.wheel(-1,false,VERTICAL,large.screen,VIEW);eq(-34,large.tips.targetY(),"oversize start-at-top plus wheel");
        large.tips.wheel(-1,false,HORIZONTAL,large.screen,VIEW);eq(-24,large.tips.targetX(),"horizontal oversize allows wheel");
    }
    private static void layoutsLinesAndCache() {
        Fixture f=new Fixture();ScrollableTooltips t=f.tips;
        Layout first=t.layout(50,60,400,300,VIEW);check(first.x()==6&&first.y()==6,"start-at-top transformer before clamp");
        t.settings().tooltipScale=2; t.updateCache(first);eq(800,t.bounds().width(),"cache includes configured base scale");
        Fixture margin=new Fixture();Layout clamped=margin.tips.layout(-50,500,100,50,VIEW);
        check(clamped.x()==6&&clamped.y()==184,"ordinary clamp six-pixel margins");
        Fixture free=new Fixture();free.tips.settings().setTooltipFreeScroll(true);
        free.tips.layout(-50,500,100,50,VIEW);free.tips.wheel(-50,false,HORIZONTAL,free.screen,VIEW);free.now=100;
        check(free.tips.layout(20,30,100,50,VIEW).x()<0,"free scroll skips ordinary clamp after first frame");
        free.tips.wheel(1,false,SCALE,free.screen,VIEW);free.now=150;
        check(free.tips.layout(-50,30,100,50,VIEW).x()==6,"growing scale transformer still clamps free scrolling");
        Fixture lines=new Fixture();t=lines.tips;t.settings().setLineShiftMode(true);
        t.wheel(0,false,VERTICAL,lines.screen,new View(320,240,99,8));check(t.lineOffset()==1,"zero wheel line branch increments");
        List<String> list=new ArrayList<>(List.of("a","b","c"));t.beforeLines(lines.hover,lines.screen,list);
        check(list.equals(List.of("b","c")),"prefix removed in place");
        for(int i=0;i<8;i++)t.wheel(-1,false,VERTICAL,lines.screen,VIEW);
        list=new ArrayList<>(List.of("a","b","c"));t.beforeLines(lines.hover,lines.screen,list);
        check(t.lineOffset()==2&&list.equals(List.of("c")),"line clamp retains final line");
        t.beforeLines(lines.hover,lines.screen,new ArrayList<>());check(t.lineOffset()==2,"empty list keeps offset");
        t.resetController();check(t.lineOffset()==0&&!t.rendered(),"controller reset");
        Layout layout=t.layout(0,0,50,40,VIEW);final int[] applied={0};
        t.apply((geometry,scale)->{check(geometry==layout,"native payload retains layout");eq(1,scale,"native base scale");applied[0]++;},layout);
        check(applied[0]==1,"one native application");
        try{t.apply(null,layout);throw new AssertionError("missing compositor accepted");}catch(NullPointerException expected){checks++;}
        try{new ScrollableTooltips(null);throw new AssertionError("missing clock accepted");}catch(NullPointerException expected){checks++;}
    }
    private static void clockAndResetEdges(){
        Fixture f=new Fixture();ScrollableTooltips t=f.tips;t.settings().setTooltipFreeScroll(true);f.now=100;
        t.layout(20,30,100,50,VIEW);t.wheel(1,false,HORIZONTAL,f.screen,VIEW);f.now=50;
        check(t.layout(20,30,100,50,VIEW).x()==15,"backward bridge time extrapolates the original linear animation");
        t.resetController();t.wheel(1,false,HORIZONTAL,f.screen,VIEW);eq(10,t.targetX(),"reset retains hovered identity for subsequent wheel input");
        f.now=150;t.beforeLines(new Hover(new Object(),f.item,false),new Screen(false,false,false,-1,null),new ArrayList<>());
        eq(0,t.targetX(),"container-to-no-slot change resets identity state");
        t.wheel(1,false,HORIZONTAL,f.screen,VIEW);
        t.beforeLines(new Hover(new Object(),f.item,false),null,new ArrayList<>());eq(10,t.targetX(),"same item with two absent slots retains state across distinct stacks");
        Fixture lines=new Fixture();t=lines.tips;t.settings().startAtTop=false;t.settings().setLineShiftMode(true);
        t.wheel(0,false,VERTICAL,lines.screen,VIEW);t.settings().setTooltipFreeScroll(true);t.resetController();
        Layout layout=t.layout(-40,-20,400,300,VIEW);
        check(layout.x()==6&&layout.y()==6,"reset retains line-shift flag and forces top alignment even when start-at-top is false");
    }
    public static void main(String[] args) {
        defaultsAndSettings();animationAndIdentity();routingAndGates();layoutsLinesAndCache();clockAndResetEdges();
        System.out.println("ScrollableTooltipsTest PASS checks="+checks);
    }
}
