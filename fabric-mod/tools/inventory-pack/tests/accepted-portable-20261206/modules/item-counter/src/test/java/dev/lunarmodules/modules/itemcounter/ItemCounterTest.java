package dev.lunarmodules.modules.itemcounter;

import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import dev.lunarmodules.modules.itemcounter.ItemCounter.*;

public final class ItemCounterTest {
    private static int assertions;
    private static void check(boolean condition,String message) { assertions++; if(!condition) throw new AssertionError(message); }
    private static void equal(Object expected,Object actual,String message) { check(expected.equals(actual),message+": expected "+expected+", got "+actual); }
    private static void near(float expected,float actual,String message) { check(Math.abs(expected-actual)<.0001,message+": expected "+expected+", got "+actual); }
    private record Transform(float x,float y,float scale,int depth) {}
    private record Text(String value,float x,float y,int color,boolean shadow,int depth) {}
    private record Draw(Stack stack,float x,float y) {}
    private record Rect(float x,float y,float w,float h,int color) {}
    private record Gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl) {}
    private static final class Recording implements Canvas {
        final List<Text> text=new ArrayList<>(); final List<Draw> items=new ArrayList<>(); final List<Rect> rects=new ArrayList<>();
        final List<Gradient> gradients=new ArrayList<>();
        final List<Transform> transforms=new ArrayList<>(); Transform transform=new Transform(0,0,1,0);
        float itemZ=7; int lighting; boolean fail;
        public float textWidth(String text) { return text.replaceAll("§.","").length()*6; }
        public float fontHeight() { return 9; }
        public void push(float x,float y,float scale) { transforms.add(transform); transform=new Transform(transform.x+x*transform.scale*scale,transform.y+y*transform.scale*scale,transform.scale*scale,transform.depth); }
        public void pushDepth(float z) { push(0,0,1); transform=new Transform(transform.x,transform.y,transform.scale,transform.depth+(int)z); }
        public void pop() { check(!transforms.isEmpty(),"matrix pop balanced"); transform=transforms.remove(transforms.size()-1); }
        public void fill(float x,float y,float w,float h,int color) { rects.add(new Rect(transform.x+x*transform.scale,transform.y+y*transform.scale,w*transform.scale,h*transform.scale,color)); }
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl) {
            gradients.add(new Gradient(x,y,w,h,tl,tr,br,bl));
            if(tl==tr && tl==br && tl==bl) fill(x,y,w,h,tl);
        }
        public void text(String value,float x,float y,int color,boolean shadow) { text.add(new Text(value,transform.x+x*transform.scale,transform.y+y*transform.scale,color,shadow,transform.depth)); }
        public void colorWhite() { }
        public float itemDepth() { return itemZ; }
        public void itemDepth(float z) { itemZ=z; }
        public void beginItemLighting() { lighting++; }
        public void endItemLighting() { lighting--; }
        public void item(Stack stack,int x,int y) { check(lighting==1,"item lighting active"); items.add(new Draw(stack,transform.x+x*transform.scale,transform.y+y*transform.scale)); itemZ=100; if(fail) throw new IllegalStateException("item failure"); }
    }
    private static final class Registry implements RegistryProvider {
        boolean modern=true,legacyPotions;
        public Collection<Item> items() { return List.of(new Item("minecraft:stone",false),new Item("minecraft:water",false),new Item("minecraft:potion",true)); }
        public Collection<String> potionTypes() { return List.of("minecraft:strong_swiftness"); }
        public Stack createStack(String id,int damage,String potion) { return new Stack(new Item(id,id.endsWith("potion")),damage,1,potion==null?"§b"+id:"Potion",potion); }
        public String translatePotionSuffix(String key) { return key.equals("suffix_strong")?"Strong":"Long"; }
        public boolean modernRegistry() { return modern; }
        public boolean legacyPotionFormat() { return legacyPotions; }
    }
    private static Stack stack(String item,int damage,int count) { return new Stack(new Item(item,item.endsWith("potion")),damage,count,"Test",null); }
    private static ItemCounter one() { Stack icon=stack("minecraft:stone",0,1); return new ItemCounter(Map.of("minecraft:stone",new Descriptor("minecraft:stone","Stone",icon,Match.ITEM))); }
    private static Child enable(ItemCounter m) { m.settings.enabled=true; m.select("minecraft:stone",true); Child c=m.children().get("minecraft:stone"); c.setEnabled(true); return c; }
    public static void main(String[] args) throws Exception {
        defaultsAndLifecycle(); matching(); catalogAndEvidence(); counting(); childGeometry(); grouping(); fractionalPlacementAndGrouping(); colorEffects();
        System.out.println("ItemCounterTest: "+assertions+" assertions passed");
    }
    private static void defaultsAndLifecycle() {
        ItemCounter m=one(); check(!m.settings.enabled && !m.settings.itemCounterGrouped && m.settings.background && !m.settings.border,"parent defaults");
        equal(1862270976,m.settings.borderColor,"parent border matches translucent background");
        m.select("minecraft:stone",true); Child child=m.children().get("minecraft:stone");
        check(!child.settings.enabled && child.settings.renderItemIcon && !child.settings.background,"dynamic children default disabled");
        equal(TextSide.NONE,child.settings.textSide,"default label hidden"); equal(Anchor.TOP_CENTER,child.settings.placement.anchor,"child default anchor");
        equal("ITEM_COUNTER_STONE_CHILD",child.getId(),"dynamic child id");
        m.select("missing",true); equal(1,m.children().size(),"unknown selection has no fabricated descriptor");
        m.select("minecraft:stone",false); equal(0,m.children().size(),"deselect removes child");
        m.select("minecraft:stone",true); m.resetChildren(); equal(0,m.children().size(),"reset removes child component");
        check(m.settings.itemCounterCountedItems().contains("minecraft:stone"),"reset leaves selected-items setting as original");
    }
    private static void matching() {
        Stack icon=stack("minecraft:stone",2,1);
        Descriptor base=new Descriptor("s","Stone",icon,Match.ITEM),variant=new Descriptor("s2","Stone2",icon,Match.DAMAGE);
        check(base.matches(stack("minecraft:stone",9,10)),"base item ignores damage metadata");
        check(variant.matches(icon) && !variant.matches(stack("minecraft:stone",3,1)),"legacy variants require metadata");
        check(!base.matches(null) && !base.matches(stack("minecraft:dirt",2,1)),"null/different item mismatch");
        Stack potion=new Stack(new Item("minecraft:potion",true),0,1,"Potion","minecraft:swiftness");
        Descriptor modern=new Descriptor("p","Potion",potion,Match.MODERN_POTION);
        check(modern.matches(new Stack(potion.item(),99,2,"Potion","minecraft:swiftness")),"modern potion type matches independently of damage");
        check(!modern.matches(new Stack(new Item("minecraft:splash_potion",true),0,1,"Potion","minecraft:swiftness")),"splash is distinct item");
        check(!modern.matches(new Stack(potion.item(),0,1,"Potion","minecraft:long_swiftness")),"extended potion distinct");
        Descriptor legacy=new Descriptor("p","Potion",stack("minecraft:potion",8197,1),Match.LEGACY_POTION);
        check(legacy.matches(stack("minecraft:potion",8261,1)),"legacy instant-heal long flag normalized");
        check(!legacy.matches(stack("minecraft:potion",8229,1)),"legacy strong flag remains distinct");
        check(!legacy.matches(stack("minecraft:potion",16389,1)),"legacy splash flag distinct");
        check(LegacyCatalog.potionFlagsMatch(8204,8268),"legacy instant-damage long flag normalization");
        check(LegacyCatalog.potionFlagsMatch(16389,16453),"splash healing normalization");
    }
    private static void catalogAndEvidence() throws Exception {
        Registry registry=new Registry(); Map<String,Descriptor> catalog=ItemCounter.buildCatalog(registry);
        equal(4,catalog.size(),"one normal item and three modern potion forms"); equal("§bStone",catalog.get("minecraft:stone").label(),"registry-key title and leading formatting prefix");
        check(!catalog.containsKey("minecraft:water"),"water registry item excluded");
        equal("Potion Strong",catalog.get("minecraft:strong_swiftness_splash").label(),"potion suffix localized by provider");
        registry.modern=false; registry.legacyPotions=true; catalog=ItemCounter.buildCatalog(registry);
        check(catalog.containsKey("minecraft:polished_andesite"),"all legacy variants generated");
        check(catalog.containsKey("minecraft:swiftness_splash "),"original splash key trailing space retained");
        equal(Match.DAMAGE,catalog.get("minecraft:granite").match(),"metadata descriptor");
        equal("minecraft:bed",LegacyCatalog.variants("minecraft:bed",true).get(0),"old bed variant");
        equal(16,LegacyCatalog.variants("minecraft:bed",false).size(),"new legacy bed palette");
        // All original literal C_03060 entries, independently read from the captured mapped source.
        String source=Files.readString(reference("C_03060.java.txt"));
        Pattern put=Pattern.compile("f_08092\\.put\\(\"(minecraft:[^\"]+)\\.(\\d+)\", \"(minecraft:[^\"]+)\"\\)");
        Matcher matcher=put.matcher(source); Map<String,Map<Integer,String>> expected=new HashMap<>();
        while(matcher.find()) {
            if(matcher.group(1).equals("minecraft:bed")) continue;
            expected.computeIfAbsent(matcher.group(1),k->new HashMap<>()).put(Integer.parseInt(matcher.group(2)),matcher.group(3));
        }
        check(expected.size()>70,"source fixture includes full variant table");
        for(var entry:expected.entrySet()) equal(entry.getValue(),LegacyCatalog.variants(entry.getKey(),false),"original full variant table "+entry.getKey());
        String potionSource=Files.readString(reference("C_04940.java.txt"));
        String array=potionSource.substring(potionSource.indexOf("new String[]{")+13,potionSource.indexOf("};"));
        Matcher names=Pattern.compile("\"([^\"]+)\"|null").matcher(array); int index=0;
        while(names.find()) {
            String value=names.group(1); String actual=LegacyCatalog.potionName(index++);
            check(java.util.Objects.equals(value,actual),"original potion table index "+(index-1));
        }
        equal(128,index,"all original potion table entries checked");
    }
    private static Path reference(String name) {
        for(Path base=Path.of("").toAbsolutePath();base!=null;base=base.getParent()) {
            Path file=base.resolve("modules-deobf/modules/item-counter/reference/"+name);
            if(Files.isRegularFile(file)) return file;
            file=base.resolve("reference/"+name); if(Files.isRegularFile(file)) return file;
        }
        throw new IllegalStateException("Missing original fixture "+name);
    }
    private static void counting() {
        ItemCounter m=one(); Child child=enable(m);
        Inventory all=new Inventory(Arrays.asList(stack("minecraft:stone",0,Integer.MAX_VALUE),null,stack("minecraft:dirt",0,9)),
                List.of(stack("minecraft:stone",2,10)),List.of(stack("minecraft:stone",0,20),stack("minecraft:stone",1,30)));
        m.onTick(()->all); equal(2147483707L,child.count(),"long sum over main, armor and every offhand slot");
        m.onTick(()->null); equal(2147483707L,child.count(),"clean ticks retain cached counts");
        m.onInventoryChanged(); m.onTick(()->null); equal(0L,child.count(),"null player counts zero on dirty tick");
        child.setEnabled(false); m.onInventoryChanged(); m.onTick(()->all); equal(0L,child.count(),"disabled child not counted");
        child.setEnabled(true); check(m.dirty(),"enabling child marks parent dirty"); m.onTick(()->all); equal(2147483707L,child.count(),"enable refresh");
    }
    private static void childGeometry() {
        ItemCounter m=one(); Child child=enable(m); Recording canvas=new Recording();
        child.settings.placement.anchor=Anchor.TOP_LEFT; child.settings.placement.x=8; child.settings.placement.y=18;
        equal(new Size(20,20),child.measure(canvas),"icon only has four pixels padding");
        m.render(canvas,300,200); equal(new Draw(child.descriptor.icon(),11,21),canvas.items.get(0),"icon padding offset one");
        equal(new Text("0",22,30,-65536,true,500),canvas.text.get(0),"zero count red, shadowed and at depth500");
        near(7,canvas.itemZ,"item z restored"); equal(0,canvas.lighting,"lighting restored");
        for(TextSide side:List.of(TextSide.TOP,TextSide.BOTTOM,TextSide.LEFT,TextSide.RIGHT)) {
            child.settings.textSide=side; canvas=new Recording();
            equal(side==TextSide.TOP||side==TextSide.BOTTOM?new Size(34,29):new Size(54,20),child.measure(canvas),"measurement "+side);
            m.render(canvas,300,200); Text name=canvas.text.get(0); check(!name.shadow,"labels do not use shadow");
            if(side==TextSide.TOP) { near(12,name.x,"top text padding"); near(22,name.y,"top text y"); near(30,canvas.items.get(0).y,"top icon below font"); }
            if(side==TextSide.BOTTOM) near(38,name.y,"bottom text below icon");
            if(side==TextSide.LEFT) { near(43,canvas.items.get(0).x,"left text precedes icon"); near(25.5f,name.y,"left text vertically centered"); }
            if(side==TextSide.RIGHT) { near(30,name.x,"right label x"); near(25.5f,name.y,"right text vertically centered"); }
        }
        child.settings.renderItemIcon=false; child.settings.textSide=TextSide.TOP; canvas=new Recording();
        equal(new Size(46,13),child.measure(canvas),"text only includes count and label"); m.render(canvas,300,200);
        equal("0 Stone",canvas.text.get(0).value,"text only count prefix"); near(13,canvas.text.get(0).x,"text only x+3"); check(canvas.items.isEmpty(),"text only skips real item draw");
        child.settings.textSide=TextSide.NONE; check(!m.render(new Recording(),300,200).visible(),"all visual content disabled hides child");
        child.settings.background=true; child.settings.border=true; canvas=new Recording(); m.render(canvas,300,200); equal(5,canvas.rects.size(),"background-only child still draws fill and border");
        child.settings.renderItemIcon=true; child.settings.background=false; canvas=new Recording(); canvas.fail=true;
        try { m.render(canvas,300,200); throw new AssertionError("expected item failure"); } catch(IllegalStateException expected) { }
        check(canvas.transforms.isEmpty() && canvas.lighting==0,"item failure restores lighting and matrices"); near(7,canvas.itemZ,"item failure restores depth");
    }
    private static void grouping() {
        ItemCounter m=one(); Child child=enable(m); Recording c=new Recording();
        child.settings.placement.anchor=Anchor.TOP_LEFT; child.settings.placement.x=8; child.settings.placement.y=18;
        m.render(c,300,200); m.setGrouped(true); c=new Recording();
        RenderResult capture=m.render(c,300,200); check(capture.capturedBounds(),"first grouped frame captures only");
        check(c.items.isEmpty() && c.rects.isEmpty(),"capture frame draws nothing"); equal(new Bounds(10,20,20,20),m.groupedBounds(),"capture original child bounds");
        c=new Recording(); m.render(c,300,200); equal(new Draw(child.descriptor.icon(),11,21),c.items.get(0),"grouping preserves screen location");
        equal(new Rect(10,20,20,20,1862270976),c.rects.get(0),"group background bounds");
        m.settings.placement.x+=30; c=new Recording(); m.render(c,300,200); near(41,c.items.get(0).x,"moving group moves child");
        m.setGrouped(false); equal(Anchor.TOP_LEFT,child.settings.placement.anchor,"ungroup reanchors child"); near(38,child.settings.placement.x,"ungroup position accounts for group delta and inset");
        c=new Recording(); m.render(c,300,200); near(41,c.items.get(0).x,"ungroup preserves moved position");
        m.settings.childScale=1.5f; near(1.5f,child.scale(),"default child scale inherits parent");
        child.settings.placement.scale=.75f; near(.75f,child.scale(),"explicit child scale wins");
        m.settings.background=false; m.settings.border=true; m.setGrouped(true); m.render(new Recording(),300,200); c=new Recording(); m.render(c,300,200);
        check(c.rects.isEmpty(),"group border requires background");
        ItemCounter empty=one(); empty.settings.enabled=true; empty.setGrouped(true); c=new Recording();
        check(empty.render(c,300,200).capturedBounds(),"empty group keeps original first capture branch");
        equal(new Bounds(2147483648f,2147483648f,-2147483648f,-2147483648f),empty.groupedBounds(),"original Float.MAX_VALUE/Math.round empty bounds arithmetic");
        check(!empty.render(c,300,200).visible(),"zero sum empty bounds hides subsequent grouped frame");
    }
    private static void fractionalPlacementAndGrouping() {
        for(Anchor anchor:Anchor.values()) for(float scale:new float[]{.3f,.7f,1.3f}) for(float grid:new float[]{1,2,3}) {
            Placement p=new Placement(.25f,-.75f,anchor); p.width=20; p.height=27.125f;
            p.resolve(615,381,scale,grid);
            HudPlacement expected=HudPlacement.calculate(dev.lunarmodules.core.Anchor.valueOf(anchor.name()),615,381,
                    20,27.125f,.25f,-.75f,scale).pixelAligned(grid);
            equal(expected.x(),p.absoluteX(),"all child anchors use double viewport x"); equal(expected.y(),p.absoluteY(),"all child anchors use double viewport y");
        }
        Placement edge=new Placement(.25f,0,Anchor.TOP_RIGHT); edge.width=20; edge.resolve(615,381,.3f,3);
        equal(2028.6666f,edge.absoluteX(),"odd fractional child must not round up to 2029");
        ItemCounter m=one(); Child child=enable(m); Placement p=child.settings.placement;
        p.anchor=Anchor.TOP_LEFT; p.x=8; p.y=18; p.scale=.75f;
        m.render(new Recording(),615,381,4); m.setGrouped(true); m.render(new Recording(),615,381,4);
        Bounds saved=m.groupedBounds(); m.settings.placement.scale=1.3f;
        Recording c=new Recording(); m.render(c,615,381,4);
        Placement group=m.settings.placement;
        float sourceX=(p.absoluteX()*.75f-saved.x()+group.absoluteX()+.75f)*1.3f;
        float sourceY=(p.absoluteY()*.75f-saved.y()+group.absoluteY()+.75f)*1.3f;
        near(sourceX,c.items.get(0).x,"group translates child before applying fractional child scale");
        near(sourceY,c.items.get(0).y,"group preserves scaled y and one-pixel item padding");
        check(c.transforms.isEmpty(),"nested group/child transforms balanced");
        // Source ungroup migration retains its own scale arithmetic, including group-scale delta.
        float ungroupX=p.absoluteX()*.75f-saved.x()+group.absoluteX()*1.3f-2*.75f;
        m.setGrouped(false); near(ungroupX,p.x,"fractional group ungroup migration arithmetic");
    }
    private static HudColor animated(List<Float> samples) {
        return new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { samples.add(position); return 0x01000000|((int)position&0xffffff); }
        };
    }
    private static void colorEffects() {
        ItemCounter m=one(); Child child=enable(m); Placement p=child.settings.placement;
        p.anchor=Anchor.TOP_LEFT; p.x=8; p.y=18;
        child.settings.background=true; child.settings.border=true;
        List<Float> backgrounds=new ArrayList<>(),borders=new ArrayList<>();
        child.settings.backgroundColorEffect=animated(backgrounds); child.settings.borderColorEffect=animated(borders);
        Recording c=new Recording(); m.render(c,615,381);
        equal(List.of(50f,50f),backgrounds,"child background samples original width endpoints");
        equal(List.of(50f,71f,50f,29f),borders,"child border samples unscaled component corners");
        equal(5,c.gradients.size(),"child background and four border gradient quads");
        equal(new Gradient(9,19,22,1,0x01000032,0x01000047,0x01000047,0x01000032),c.gradients.get(1),"top border keeps alpha one and source corner order");
        equal(-65536,c.text.get(0).color,"fixed zero count is independent of named color options");
        child.settings.backgroundColorEffect=null; child.settings.borderColorEffect=null;
        child.settings.backgroundColor=0x00112233; child.settings.borderColor=0x00223344;
        c=new Recording(); m.render(c,615,381); equal(0x00112233,c.rects.get(0).color,"background does not clamp text alpha");
        equal(0x00223344,c.rects.get(1).color,"border does not clamp text alpha");
        m.setGrouped(true); m.render(new Recording(),615,381);
        backgrounds.clear(); borders.clear(); m.settings.border=true;
        m.settings.backgroundColorEffect=animated(backgrounds); m.settings.borderColorEffect=animated(borders);
        c=new Recording(); m.render(c,615,381);
        equal(List.of(50f,50f),backgrounds,"group uses parent background effect");
        equal(List.of(50f,71f,50f,29f),borders,"group uses parent border effect");
        equal(5,c.gradients.size(),"group skips child background and border effects");
        check(c.transforms.isEmpty(),"animated grouped rendering restores all matrices");
    }
}
