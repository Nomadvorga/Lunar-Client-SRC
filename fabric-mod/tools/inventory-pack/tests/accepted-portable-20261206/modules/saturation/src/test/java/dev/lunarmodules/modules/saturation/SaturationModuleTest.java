package dev.lunarmodules.modules.saturation;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class SaturationModuleTest {
    private static int checks;
    private record Icon(String resource,float x,float y,float u,float v,float w,float h,float tw,float th,int color) {}
    private record Text(String text,float x,float y,int color,boolean shadow) {}
    private static final class Recording implements SaturationModule.Canvas {
        final List<Icon> icons = new ArrayList<>();
        final List<Text> texts = new ArrayList<>();
        final List<String> calls = new ArrayList<>();
        public float textWidth(String text) { return text.length()*6; }
        public float fontHeight() { return 9; }
        public void push(float x,float y,float scale) { calls.add("hudPush"); }
        public void pop() { calls.add("pop"); }
        public void fill(float x,float y,float w,float h,int c) { calls.add("fill"); }
        public void text(String t,float x,float y,int c,boolean s) { texts.add(new Text(t,x,y,c,s)); }
        public void texture(String r,float x,float y,float u,float v,float w,float h,float tw,float th,int c) { icons.add(new Icon(r,x,y,u,v,w,h,tw,th,c)); }
        public void beginOverlay() { calls.add("begin"); }
        public void endOverlay() { calls.add("end"); }
        public void flush() { calls.add("flush"); }
        public void bindTexture(String r) { calls.add("bind:"+r); }
        public void beginTooltip() { calls.add("beginTooltip"); }
        public void endTooltip() { calls.add("endTooltip"); }
        public void pushTooltip(float x,float y,float scale) { calls.add("tooltipPush:"+x+","+y+","+scale); }
    }
    private static final class Services implements SaturationModule.Services {
        boolean apollo, cancelled;
        int overrides, events;
        public boolean apolloSaturationModuleLoaded() { return apollo; }
        public void saturationOverrideUsed() { overrides++; }
        public boolean saturationOverlayCancelled() { events++; return cancelled; }
    }
    private static final class FixedRandom extends Random {
        private static final long serialVersionUID = 1L;
        int calls;
        public int nextInt(int bound) { check(bound==3,"jitter bound"); calls++; return 2; }
    }
    private static void check(boolean ok,String msg) { checks++; if(!ok) throw new AssertionError(msg); }
    private static SaturationModule.Item food(int hunger,float saturation,boolean bad) {
        return new SaturationModule.Item(false,false,new SaturationModule.FoodComponent(
                new SaturationModule.FoodValues(hunger,saturation),false,bad),null,null,null);
    }
    private static SaturationModule.Player player(float hunger,float saturation,boolean riding,boolean eat) {
        return new SaturationModule.Player(hunger,saturation,riding,eat,eat);
    }
    private static SaturationModule.Input input(int version,SaturationModule.Player player,SaturationModule.Item held) {
        return new SaturationModule.Input(version,320,240,0,player,held,false,false,false);
    }
    public static void main(String[] args) {
        var module = new SaturationModule(); var services = new Services();
        check(module.settings().enabled && module.settings().showSaturationOverlay && module.settings().showAppleskinTooltip
                && module.settings().showHeldItemHunger && module.settings().showHeldItemSaturation, "all parent defaults true");
        check(!module.settings().numberHud.enabled && module.settings().numberHud.brackets && !module.settings().numberHud.bracketsOverride
                && module.settings().numberHud.x == -10 && module.settings().numberHud.y == 70, "numeric child source defaults");
        check(module.numberValue(true,null).equals("0") && module.numberValue(false,null)==null, "numeric preview/null player");
        check(module.numberValue(false,player(20,3.01f,false,true)).equals("4")
                && module.numberValue(false,player(20,-0.2f,false,true)).equals("0"), "numeric ceiling, including negative fractional");
        for(int i=0;i<12;i++) module.tick();
        check(module.pulse()==1.5f && module.heldAlpha()==0.65f,"pulse upper turn");
        for(int i=0;i<16;i++) module.tick();
        check(module.pulse()==-0.5f && module.heldAlpha()==0,"pulse lower turn");
        module.tick(); check(module.pulse()==-0.375f,"pulse direction flips");
        var canvas = new Recording(); var random = new FixedRandom();
        module.render(canvas,input(18,player(10,0.5f,false,true),null),services,random);
        check(canvas.icons.size()==1 && canvas.icons.get(0).equals(new Icon(SaturationModule.APPLESKIN,242,201,0,0,9,9,256,256,-1)),"quarter saturation icon geometry");
        check(module.pulse()==0 && module.heldAlpha()==0,"no edible held item resets pulse");
        check(canvas.calls.equals(List.of("begin","flush","end")),"source overlay state sequence");
        float[] levels={1,1.01f,2,2.01f,20,21};
        int[] expectedU={9,18,27,27,27,27};
        int[] expectedCount={1,1,1,2,10,10};
        for(int i=0;i<levels.length;i++) {
            canvas=new Recording(); module.render(canvas,input(18,player(10,levels[i],false,true),null),services,random);
            check(canvas.icons.size()==expectedCount[i] && canvas.icons.get(0).u==expectedU[i],"source saturation threshold "+levels[i]);
        }
        canvas=new Recording(); services.cancelled=true;
        module.render(canvas,input(18,player(10,5,false,true),null),services,random);
        check(canvas.icons.isEmpty() && canvas.calls.isEmpty(),"C_04500 cancellation before render state");
        services.cancelled=false;
        int before=services.events;
        module.render(canvas,input(18,player(10,-1,false,true),null),services,random);
        check(services.events==before,"negative total skips event dispatch");
        canvas=new Recording();
        module.render(canvas,input(18,player(10,5,true,true),food(4,2,false)),services,random);
        check(canvas.icons.isEmpty() && canvas.calls.equals(List.of("bind:"+SaturationModule.ICONS)),"riding skips overlays, still legacy bind");
        canvas=new Recording();
        module.render(canvas,new SaturationModule.Input(18,320,240,0,player(10,5,false,true),null,true,true,true),services,random);
        check(canvas.icons.isEmpty(),"all three Skyblock conditions hide base overlay");
        canvas=new Recording();
        module.render(canvas,new SaturationModule.Input(18,320,240,0,player(10,5,false,true),food(4,2,false),true,true,true),services,random);
        check(!canvas.icons.isEmpty(),"Skyblock gate does not hide held previews");
        module.settings().showSaturationOverlay=false;
        module.settings().showHeldItemSaturation=false;
        for(int i=0;i<8;i++) module.tick();
        canvas=new Recording();
        module.render(canvas,input(18,player(9,1,false,true),food(4,2,false)),services,random);
        check(canvas.icons.size()==6,"odd existing hunger starts at integer food/2 and draws 3 pairs");
        check(canvas.icons.get(0).u==25 && canvas.icons.get(0).color==0x29ffffff
                && canvas.icons.get(1).u==52 && canvas.icons.get(1).color==0xa5ffffff,"legacy outline/full and quarter alpha");
        check(canvas.icons.get(5).u==61 && canvas.icons.get(5).x==194,"half last hunger icon UV and spacing");
        canvas=new Recording();
        module.render(canvas,input(18,player(19,1,false,true),food(10,2,true)),services,random);
        check(canvas.icons.size()==2 && canvas.icons.get(0).u==133 && canvas.icons.get(1).u==88,"bad-effect atlas and clamp to 20");
        canvas=new Recording();
        module.render(canvas,input(19,player(9,1,false,true),food(4,2,true)),services,random);
        check(canvas.icons.get(5).resource.endsWith("food_half_hunger.png") && canvas.icons.get(5).tw==9 && canvas.icons.get(5).u==0,"version19 sprite hunger");
        canvas=new Recording(); random=new FixedRandom();
        module.render(canvas,input(19,player(0,0,false,true),food(3,2,false)),services,random);
        check(random.calls==2 && canvas.icons.get(0).y==202 && canvas.icons.get(2).y==202,"jitter per icon only at source tick modulus");
        canvas=new Recording(); random=new FixedRandom();
        module.render(canvas,new SaturationModule.Input(19,320,240,1,player(10,0,false,true),food(2,2,false),false,false,false),services,random);
        check(random.calls==0,"jitter tick gate");
        canvas=new Recording();
        module.render(canvas,input(19,player(9,1,false,false),food(4,2,false)),services,random);
        check(canvas.icons.isEmpty() && module.heldAlpha()==0,"bridge canEat gate resets pulse");
        module.settings().showHeldItemHunger=false; module.settings().showHeldItemSaturation=true;
        canvas=new Recording();
        module.render(canvas,input(19,player(1,0,false,true),food(1,20,false)),services,new FixedRandom());
        check(canvas.icons.size()==1 && canvas.icons.get(0).u==27,"held saturation capped by future food, not only 20");
        canvas=new Recording();
        module.render(canvas,input(19,player(10,3.5f,false,true),food(2,1,false)),services,new FixedRandom());
        check(canvas.icons.size()==2 && canvas.icons.get(0).x==234 && canvas.icons.get(1).u==0,"held preview starts at floor(current/2)");
        var overridden=new SaturationModule.Item(false,false,new SaturationModule.FoodComponent(new SaturationModule.FoodValues(2,1),false,true),
                new SaturationModule.FoodValues(6,7),new SaturationModule.FoodValues(8,9),false);
        check(module.foodValues(overridden,21,services).hunger()==2,"override needs Apollo module");
        services.apollo=true;
        check(module.foodValues(overridden,21,services).hunger()==6 && module.foodValues(overridden,22,services).hunger()==8,"version22 component override boundary");
        check(module.badEffect(overridden,25) && !module.badEffect(overridden,26),"version26 consumable bad-effect boundary");
        check(!module.badEffect(new SaturationModule.Item(false,false,null,null,null,true),26),"consumable alone is not food");
        var alwaysFood=new SaturationModule.Item(false,false,new SaturationModule.FoodComponent(new SaturationModule.FoodValues(2,1),true,false),null,null,null);
        check(module.canEat(alwaysFood,new SaturationModule.Player(20,5,false,false,true)),"food canEatWhenFull selects true bridge result");
        check(!module.canEat(new SaturationModule.Item(true,false,alwaysFood.food(),null,null,null),player(10,5,false,true)),"empty held food is excluded");
        canvas=new Recording();
        var tooltip=module.tooltip(canvas,food(3,0,false),18,services);
        check(tooltip.width()==22 && tooltip.height()==20 && tooltip.hungerIcons()==2 && tooltip.saturationIcons()==0
                && tooltip.saturationMultiplier().equals("x0"),"zero saturation multiplier affects width");
        module.renderTooltip(canvas,tooltip);
        check(canvas.icons.size()==6 && canvas.icons.get(0).u==16 && canvas.icons.get(1).u==70
                && canvas.icons.get(2).u==52 && canvas.icons.get(5).u==61,"legacy tooltip three layers and odd hunger");
        check(canvas.calls.contains("tooltipPush:7.0,10.0,0.75") && canvas.texts.get(0).text.equals("x0"),"zero saturation text origin retains negative starting x");
        canvas=new Recording(); tooltip=module.tooltip(canvas,food(-22,-24,true),19,services);
        check(tooltip.hungerMultiplier().equals("x-11") && tooltip.saturationMultiplier().equals("x-12")
                && tooltip.hungerIcons()==1 && tooltip.saturationIcons()==1 && tooltip.width()==34,"negative oversized tooltip multipliers");
        module.renderTooltip(canvas,tooltip);
        check(canvas.icons.get(0).resource.endsWith("food_empty_hunger.png") && canvas.icons.size()==2
                && canvas.icons.get(1).u==21 && canvas.icons.get(1).v==34,"negative modern tooltip textures");
        canvas=new Recording(); tooltip=module.tooltip(canvas,food(2,0.5f,false),19,services); module.renderTooltip(canvas,tooltip);
        check(canvas.icons.get(2).u==0 && canvas.icons.get(2).w==7 && canvas.icons.get(2).y==10,"tooltip small saturation quarter and geometry");
        float[] tooltipLevels={1,1.5f,2}; int[] tooltipU={7,14,21};
        for(int i=0;i<tooltipLevels.length;i++) {
            canvas=new Recording(); tooltip=module.tooltip(canvas,food(2,tooltipLevels[i],false),19,services); module.renderTooltip(canvas,tooltip);
            check(canvas.icons.get(2).u==tooltipU[i],"tooltip threshold "+tooltipLevels[i]);
        }
        check(module.tooltip(canvas,food(0,20,false),19,services)==null,"no hunger means no tooltip even with saturation");
        check(module.tooltip(canvas,new SaturationModule.Item(false,true,overridden.food(),null,null,null),19,services)==null,"custom lore blocks tooltip");
        before=services.overrides; module.tooltip(canvas,overridden,22,services);
        check(services.overrides==before+2,"base/current helper each reports override");
        var lines=new ArrayList<>(List.of("title","lore")); module.insertTooltip(lines,"component");
        check(lines.equals(List.of("title","component","lore")),"tooltip insertion index1");
        lines.clear(); module.insertTooltip(lines,"component"); check(lines.isEmpty(),"empty tooltip list unchanged");
        module.settings().showAppleskinTooltip=false;
        check(module.tooltip(canvas,food(2,2,false),19,services)==null,"tooltip setting gate");
        module.settings().numberHud.enabled=true;
        canvas=new Recording();
        var number=module.renderNumber(canvas,false,player(10,3.01f,false,true),320,240);
        check(number.text().equals("4") && number.placement().width()==56 && number.placement().height()==18,
                "actual shared renderer numeric layout");
        check(number.placement().x()==308,"numeric first frame places using original zero previous dimensions");
        module.settings().numberHud.background=false;
        module.settings().numberHud.bracketsOverride=true;
        number=module.renderNumber(canvas,false,player(10,3.01f,false,true),320,240);
        check(number.text().equals("4") && number.placement().width()==6,"numeric source policy overrides mutable bracket options");
        check(number.placement().x()==252,"numeric second frame uses previous 56px width");
        number=module.renderNumber(canvas,false,player(10,3.01f,false,true),320,240);
        check(number.placement().x()==302,"numeric persistent state advances to previous 6px width");
        module.settings().enabled=false; module.tick();
        check(module.renderNumber(canvas,true,null,320,240)==null,"numeric child obeys disabled parent");
        System.out.println("SaturationModuleTest: " + checks + " checks passed");
    }
}
