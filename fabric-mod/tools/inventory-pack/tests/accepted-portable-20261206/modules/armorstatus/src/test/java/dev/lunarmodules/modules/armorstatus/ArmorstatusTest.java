package dev.lunarmodules.modules.armorstatus;

import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.core.HudColor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import dev.lunarmodules.modules.armorstatus.Armorstatus.*;

public final class ArmorstatusTest {
    private static int assertions;
    private static void check(boolean condition, String message) { assertions++; if (!condition) throw new AssertionError(message); }
    private static void equal(Object expected, Object actual, String message) { check(expected.equals(actual), message + ": expected " + expected + ", got " + actual); }
    private static void near(float expected, float actual, String message) { check(Math.abs(expected-actual)<.0001, message+": expected "+expected+", got "+actual); }
    private record Text(String value, float x, float y, int color, boolean shadow, int depth) {}
    private record Draw(Stack stack, int x, int y) {}
    private record Rect(float x, float y, float w, float h, int color, boolean modern) {}
    private record Gradient(float x, float y, float w, float h, int tl, int tr, int br, int bl) {}
    private static final class Recording implements Canvas {
        final List<Text> text = new ArrayList<>(); final List<Draw> items = new ArrayList<>(); final List<Rect> rects = new ArrayList<>();
        final List<Gradient> gradients = new ArrayList<>();
        int matrices, depth, lighting, legacyTransitions; float itemZ = 7; boolean failItem;
        boolean quantize;
        final List<Integer> depths = new ArrayList<>();
        public float textWidth(String value) { return Armorstatus.stripFormatting(value).length()*6; }
        public float fontHeight() { return 9; }
        public void push(float x,float y,float scale) { matrices++; depths.add(depth); }
        public void pushDepth(float z) { push(0,0,1); depth += (int) z; }
        public void pop() { check(matrices-->0,"balanced matrix pop"); depth = depths.remove(depths.size()-1); }
        public void fill(float x,float y,float w,float h,int color) { rects.add(new Rect(x,y,w,h,color,false)); }
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl) {
            gradients.add(new Gradient(x,y,w,h,tl,tr,br,bl));
            if(tl==tr && tl==br && tl==bl) fill(x,y,w,h,tl);
        }
        public void durabilityFill(float x,float y,float w,float h,int color,boolean modern) { check(depth==500,"durability overlay depth"); rects.add(new Rect(x,y,w,h,color,modern)); }
        public void text(String value,float x,float y,int color,boolean shadow) { text.add(new Text(value,x,y,color,shadow,depth)); }
        public float drawText(String value,float x,float y,int color,boolean shadow) {
            text(value,x,y,color,shadow);
            return (quantize ? (float)Math.floor(x) : x)+textWidth(value)+(shadow?1:0);
        }
        public void colorWhite() { }
        public float itemDepth() { return itemZ; }
        public void itemDepth(float value) { itemZ=value; }
        public void beginItemLighting() { lighting++; }
        public void endItemLighting() { lighting--; }
        public void item(Stack stack,int x,int y) { check(lighting==1,"item lighting active"); items.add(new Draw(stack,x,y)); itemZ=100; if(failItem) throw new IllegalStateException("renderer failure"); }
        public void legacyDurabilityState(boolean entering) { legacyTransitions++; }
    }
    private static final class Provider implements ItemProvider {
        Inventory inventory;
        public Inventory inventory() { return inventory; }
        public Stack previewItem(Slot slot) { return slot==Slot.OFF_HAND_HELD_ITEM ? null : tool(slot.type,0,100,true,true); }
    }
    private static Stack tool(String name,int damage,int max,boolean damageable,boolean noUnbreakable) {
        return new Stack(new Item(name,false,false,false,null),name,1,damage,max,1,noUnbreakable,damageable,damage>0,0,List.of());
    }
    private static Inventory inventory(Stack held,Stack head,Stack chest,Stack legs,Stack boots) {
        return new Inventory(List.of(),Arrays.asList(boots,legs,chest,head),List.of(),held);
    }
    public static void main(String[] args) {
        defaultsAndColors(); durabilityAndSlots(); groupedGeometry(); overlays(); individualAndLifecycle(); protection();
        fractionalPlacement(); colorEffects(); protectionRenderer();
        System.out.println("ArmorstatusTest: "+assertions+" assertions passed");
    }
    private static void defaultsAndColors() {
        Armorstatus m=new Armorstatus(4,false);
        check(m.settings.enabled && !m.settings.itemName && m.settings.itemCount && !m.settings.showWhileTyping,"basic defaults");
        check(m.settings.damageOverlay && m.settings.itemDamage && m.settings.armorDamage && m.settings.hideUnbreakableDurability,"damage defaults");
        equal(5,m.children().size(),"old version has no offhand child"); equal(6,new Armorstatus(5,false).children().size(),"version five adds offhand");
        equal(-60f,m.children().get(Slot.HELMET).placement.y,"individual helmet offset");
        int[] points={10,11,25,26,40,41,60,61,80,81};
        int[] colors={-5636096,-43691,-43691,-22016,-22016,-171,-171,-11141291,-11141291,-1};
        for(int i=0;i<points.length;i++) equal(colors[i],m.damageColor(points[i]),"inclusive damage threshold "+points[i]);
        m.settings.staticDamageColors=true; equal(-1,m.damageColor(0),"static colors selects highest color for all values");
        m.migrateMissingDurabilityPosition(false); equal(DurabilityPosition.LEFT,m.settings.durabilityPosition,"right-anchor migration");
        m.children().get(Slot.HELMET).migrateMissingDurabilityPosition(false);
        equal(DurabilityPosition.LEFT,m.children().get(Slot.HELMET).durabilityPosition,"child right-anchor migration");
        check(!m.protection.settings.enabled && !m.protection.settings.showArmorToughness,"protection defaults disabled");
    }
    private static void durabilityAndSlots() {
        Armorstatus m=new Armorstatus(4,false); Recording c=new Recording(); Provider p=new Provider();
        Stack held=tool("§bSword",27,100,true,true),helmet=tool("Helmet",10,100,true,true);
        p.inventory=inventory(held,helmet,null,null,null); m.onTick(p,c);
        Element element=m.elements().get(Slot.HELD_ITEM);
        equal("73",element.durability,"remaining damage value"); equal(32,element.width,"item16+2+2+two glyphs12"); equal(16,element.height,"single line minimum height");
        m.settings.itemName=true; m.settings.maxDamage=true; m.onTick(p,c); element=m.elements().get(Slot.HELD_ITEM);
        equal("73/100",element.durability,"max damage suffix"); equal(30,element.nameWidth,"format codes excluded from measurement"); equal(18,element.height,"two font lines");
        m.settings.damageDisplay=DamageDisplay.PERCENT; m.onTick(p,c); equal("73%",m.elements().get(Slot.HELD_ITEM).durability,"integer percentage");
        m.settings.damageThreshold=DamageThreshold.VALUE; m.onTick(p,c); equal(-11141291,m.elements().get(Slot.HELD_ITEM).durabilityColor,"registered threshold option is unused");
        p.inventory=inventory(tool("unbreakable",20,100,false,true),null,null,null,null); m.onTick(p,c);
        check(!m.elements().get(Slot.HELD_ITEM).hasDurability(),"unbreakable hidden, value still measured");
        m.settings.hideUnbreakableDurability=false; check(m.elements().get(Slot.HELD_ITEM).hasDurability(),"unbreakable text opt in");
        m.settings.damageDisplay=DamageDisplay.NONE; m.onTick(p,c); equal("",m.elements().get(Slot.HELD_ITEM).durability,"NONE branch");
        Armorstatus modern=new Armorstatus(29,false); p.inventory=new Inventory(List.of(),Arrays.asList(helmet,null,null,held),List.of(),null);
        modern.onTick(p,c); equal(helmet,modern.elements().get(Slot.HELMET).stack,"version 29 reverses raw armor indexing");
        equal(held,modern.elements().get(Slot.BOOTS).stack,"reversed boots index");
    }
    private static void groupedGeometry() {
        Armorstatus m=new Armorstatus(4,false); Provider p=new Provider(); Recording c=new Recording();
        p.inventory=inventory(tool("held",50,100,true,true),tool("head",10,100,true,true),null,null,null); m.onTick(p,c);
        equal(new Size(32,32),m.renderGroupAt(c,p,10,20,false),"vertical item stride sixteen");
        equal(20,c.items.get(0).y,"held before armor"); equal(36,c.items.get(1).y,"helmet second");
        m.settings.listMode=ListMode.HORIZONTAL; c=new Recording();
        equal(new Size(64,16),m.renderGroupAt(c,p,10,20,false),"horizontal widths accumulate");
        equal(24,c.items.get(0).x,"right anchor chooses LEFT and advances before draw");
        equal(56,c.items.get(1).x,"second horizontal item");
        m.settings.listMode=ListMode.VERTICAL; m.settings.durabilityPosition=DurabilityPosition.TOP;
        p.inventory=inventory(null,tool("head",10,100,true,true),null,null,tool("boots",0,0,false,false)); m.onTick(p,c); c=new Recording();
        equal(new Size(1,43),m.renderGroupAt(c,p,0,0,false),"top precedence and reduced-width comparison retained");
        equal(0,c.items.get(0).y,"no leading top offset if held slot absent");
        near(-11,c.text.stream().filter(t->t.value.equals("90")).findFirst().orElseThrow().y,"top durability offset");
        m.settings.durabilityPosition=DurabilityPosition.BOTTOM; c=new Recording();
        equal(new Size(1,43),m.renderGroupAt(c,p,0,0,false),"bottom spacing only for damageable element");
        near(17,c.text.stream().filter(t->t.value.equals("90")).findFirst().orElseThrow().y,"bottom label y");
    }
    private static void overlays() {
        Armorstatus m=new Armorstatus(30,true); Provider p=new Provider(); Recording c=new Recording();
        Stack held=tool("sword",25,100,true,true); p.inventory=new Inventory(List.of(),Arrays.asList(null,null,null,null),List.of(),held); m.onTick(p,c);
        m.renderGroupAt(c,p,0,0,false);
        equal(3,c.rects.size(),"three durability bar quads"); equal(new Rect(2,14,13,2,-16777216,true),c.rects.get(0),"black backing and modern rectangle flag");
        near(10,c.rects.get(2).w,"13*(1-.25) rounds to ten"); equal(0xff40bf00,c.rects.get(2).color,"durability color uses rounded green191");
        equal(2,c.legacyTransitions,"legacy GL transition balanced"); near(7,c.itemZ,"item z restored"); equal(0,c.matrices,"all overlay transforms restored");
        Item blocks=new Item("blocks",false,false,false,null);
        Stack a=new Stack(blocks,"Blocks",4,2,0,64,false,false,false,0,List.of());
        Stack b=new Stack(blocks,"Blocks",7,2,0,64,false,false,false,0,List.of());
        Stack wrong=new Stack(blocks,"Blocks",50,3,0,64,false,false,false,0,List.of());
        p.inventory=new Inventory(List.of(a,wrong),Arrays.asList(b,null,null,null),List.of(b),a); m.onTick(p,c); c=new Recording(); m.renderGroupAt(c,p,0,0,false);
        Text count=c.text.stream().filter(t->t.depth==500).findFirst().orElseThrow(); equal("11",count.value,"counts matching main and first offhand only, not armor/other metadata");
        Item arrow=new Item("arrow",false,true,false,null),bow=new Item("bow",false,false,true,null);
        Stack arrows=new Stack(arrow,"Arrows",12,0,0,64,false,false,false,0,List.of());
        Stack bowStack=new Stack(bow,"Bow",1,0,100,1,true,true,false,0,List.of());
        p.inventory=new Inventory(List.of(arrows),Arrays.asList(null,null,null,null),List.of(),bowStack); m.onTick(p,c); c=new Recording(); m.renderGroupAt(c,p,0,0,false);
        equal("12",c.text.stream().filter(t->t.depth==500).findFirst().orElseThrow().value,"bow overlays arrow count");
        m.settings.itemCount=false; m.settings.damageOverlay=false; c=new Recording(); m.renderGroupAt(c,p,0,0,false);
        check(c.text.stream().noneMatch(t->t.depth==500),"both overlay switches off avoid overlay draws");
    }
    private static void individualAndLifecycle() {
        Armorstatus m=new Armorstatus(5,false); Recording c=new Recording(); Provider p=new Provider();
        p.inventory=inventory(tool("held",0,100,true,true),null,null,null,null); m.onTick(p,c);
        p.inventory=null; m.onTick(p,c); equal(1,m.elements().size(),"null player preserves last tick state");
        m.settings.moveArmorIndividually=true;
        ChildSettings child=m.children().get(Slot.HELD_ITEM); child.durabilityPosition=DurabilityPosition.TOP;
        var result=m.render(c,p,new Frame(false,false),300,200);
        equal(1,result.children().size(),"one independent child"); equal(new Size(38,28),result.children().get(0).size(),"independent top adds twelve pixels");
        check(!m.render(c,p,new Frame(false,true),300,200).visible(),"chat hidden by default");
        m.settings.showWhileTyping=true; check(m.render(c,p,new Frame(true,true),300,200).visible(),"preview provider reconstructs enabled armor and held entries");
        equal(5,m.previewElements().size(),"offhand preview unavailable stays absent");
        p.inventory=inventory(tool("held",0,100,true,true),null,null,null,null); m.onTick(p,c); c=new Recording(); c.failItem=true;
        try { m.render(c,p,new Frame(false,false),300,200); throw new AssertionError("expected renderer failure"); } catch(IllegalStateException expected) { }
        equal(0,c.lighting,"lighting restored after item renderer failure"); equal(0,c.matrices,"matrix restored after item failure"); near(7,c.itemZ,"depth restored after item failure");
    }
    private static void protection() {
        ArmorProtection protection=new ArmorProtection(6); List<Stack> armor=new ArrayList<>();
        for(int i=0;i<4;i++) armor.add(new Stack(new Item("diamond"+i,false,false,false,Material.DIAMOND),"Diamond",1,0,100,1,true,true,false,2,List.of(new Enchantment(true,4))));
        Inventory inventory=new Inventory(List.of(),armor,List.of(),null);
        protection.setShowArmorToughness(true,inventory,Locale.ROOT);
        equal("84.8%",protection.protection(),"20 armor points and four XOR-derived protection coefficients of two");
        equal("+8.0",protection.toughness(),"equipment toughness sum");
        protection.update(inventory,Locale.GERMANY); equal("84,8%",protection.protection(),"explicit locale formatting");
        equal(4,ArmorProtection.armorPoints(Slot.CHESTPLATE,Material.COPPER),"copper chest material table");
        equal(0,ArmorProtection.armorPoints(Slot.BOOTS,Material.TURTLE),"unsupported turtle boots have no points");
        Recording c=new Recording(); equal(new Size(50,20),protection.renderAt(c,true,0,0),"protection fixed background defaults");
        equal("80%",c.text.get(0).value,"source protection preview"); equal("+2.0",c.text.get(1).value,"source toughness preview");
        near(1,c.text.get(0).y,"two lines retain original static height with one pixel centered offset");
        protection.settings.background=false; protection.settings.bracketColor=0xff123456; c=new Recording(); protection.renderAt(c,true,0,0);
        equal("[",c.text.get(0).value,"bracket painting"); equal(0xff123456,c.text.get(0).color,"separate bracket color");
        protection.settings.enabled=true;
        Armorstatus m=new Armorstatus(6,false); m.protection.settings.enabled=true;
        Provider p=new Provider(); p.inventory=inventory;
        m.onInventoryChanged(p,Locale.ROOT); c=new Recording();
        check(m.render(c,p,new Frame(false,true),300,200).visible(),"protection remains visible when item children suppressed by typing");
    }
    private static float sourceX(Anchor a,int viewport,float width,float offset,float scale) {
        double view=(double)viewport/scale;
        float base=switch(a) {
            case TOP_CENTER,MIDDLE_CENTER -> (float)(view/2)-width/2;
            case BOTTOM_CENTER_L -> (float)(view/2)-width+30;
            case BOTTOM_CENTER_R -> (float)(view/2)-30;
            case TOP_RIGHT,MIDDLE_RIGHT,BOTTOM_RIGHT -> (float)(view-width-2);
            default -> 2;
        };
        return base+offset/scale;
    }
    private static float sourceY(Anchor a,int viewport,float height,float offset,float scale) {
        double view=(double)viewport/scale;
        float base=switch(a) {
            case MIDDLE_LEFT,MIDDLE_CENTER,MIDDLE_RIGHT -> (float)(view/2)-height/2;
            case BOTTOM_LEFT,BOTTOM_CENTER_L,BOTTOM_CENTER_R,BOTTOM_RIGHT -> (float)(view-height-2);
            default -> 2;
        };
        return base+offset/scale;
    }
    private static float snap(float value,float grid) { return (float)(Math.round((double)value*grid)/(double)grid); }
    private static void fractionalPlacement() {
        for(Anchor anchor:Anchor.values()) for(float scale:new float[]{.3f,.7f,1.3f,2.25f}) for(float grid:new float[]{1,2,3}) {
            Placement p=new Placement(.25f,-.75f,anchor); p.width=19.75f; p.height=27.125f; p.scale=scale;
            Point actual=p.resolve(615,381,grid);
            equal(snap(sourceX(anchor,615,p.width,p.x,scale),grid),actual.x(),"source double cast x "+anchor+"/"+scale+"/"+grid);
            equal(snap(sourceY(anchor,381,p.height,p.y,scale),grid),actual.y(),"source double cast y "+anchor+"/"+scale+"/"+grid);
        }
        Placement edge=new Placement(.25f,0,Anchor.TOP_RIGHT); edge.width=20; edge.scale=.3f;
        equal(2028.6666f,edge.resolve(615,381,3).x(),"odd viewport near half-grid must not round up to 2029");
    }
    private static HudColor animated(List<Float> positions) {
        return new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { positions.add(position); return 0x01000000|((int)position&0xffffff); }
        };
    }
    private static void colorEffects() {
        Armorstatus m=new Armorstatus(6,false); Provider p=new Provider(); Recording c=new Recording(); c.quantize=true;
        m.settings.itemName=true; m.settings.damageOverlay=false; m.settings.itemCount=false;
        List<Float> nameSamples=new ArrayList<>(),damageSamples=new ArrayList<>();
        m.settings.nameTextColorEffect=animated(nameSamples); m.settings.highColorEffect=animated(damageSamples);
        p.inventory=inventory(tool("§bAB",25,100,true,true),null,null,null,null); m.onTick(p,c);
        Element element=m.elements().get(Slot.HELD_ITEM);
        element.render(c,p.inventory,10.25f,20.75f,DurabilityPosition.RIGHT);
        equal(List.of("A","B","7","5"),c.text.stream().map(Text::value).toList(),"animated names/durability strip formatting and paint each glyph");
        near(28.25f,c.text.get(0).x,"fractional name starts in absolute coordinates");
        near(34,c.text.get(1).x,"chroma advances use quantized bridge return minus shadow");
        equal(List.of(49f,54.75f),nameSamples,"name chroma samples cursor+y");
        equal(List.of(58f,63.75f),damageSamples,"selected durability color remains an animated option");
        check(c.text.stream().allMatch(t->t.color>>>24==4),"color-option text clamps alpha to four");
        // The selected option reference is cached on tick, its color value is sampled on draw.
        m.settings.highColorEffect=null; m.settings.highColor=0x00123456; m.settings.staticDamageColors=true;
        c=new Recording(); element.render(c,p.inventory,0,0,DurabilityPosition.RIGHT);
        equal(0x04123456,c.text.get(c.text.size()-1).color,"cached durability band samples current selected color without reticking");
        m.onTick(p,c); c=new Recording(); m.elements().get(Slot.HELD_ITEM).render(c,p.inventory,0,0,DurabilityPosition.RIGHT);
        equal(-1,c.text.get(c.text.size()-1).color,"static highest-color selection changes on next tick");
    }
    private static void protectionRenderer() {
        ArmorProtection p=new ArmorProtection(6); Recording c=new Recording(); c.quantize=true;
        p.settings.background=false; p.settings.textColor=0x00112233; p.settings.bracketColor=0x01224466;
        p.renderAt(c,true,10.25f,20.75f);
        equal(List.of("[","80%","]"),c.text.stream().map(Text::value).toList(),"scalar delegates bracket segments");
        near(16,c.text.get(1).x,"opening bracket uses bridge-returned advance"); near(34,c.text.get(2).x,"closing bracket uses middle bridge-returned advance");
        equal(0x04112233,c.text.get(1).color,"scalar minimum text alpha"); equal(0x04224466,c.text.get(0).color,"scalar minimum bracket alpha");
        p.settings.showArmorToughness=true; c=new Recording(); c.quantize=true;
        p.renderAt(c,true,10.25f,20.75f); equal(6,c.text.size(),"multiline delegates both bracketed rows");
        near(c.text.get(0).y+10,c.text.get(3).y,"multiline font height plus one");
        p.settings.brackets=false; p.settings.textColorEffect=new ChromaColor(ChromaColor.Type.WAVE,10,.001f,1,1,615,381,()->5_000_000_000L);
        c=new Recording(); c.quantize=true; p.renderAt(c,true,10.25f,20.75f);
        equal(7,c.text.size(),"scalar/list full chroma emits every glyph");
        Text first=c.text.get(0); int expected=p.settings.textColorEffect.at(first.x+first.y);
        equal(expected&0xffffff|4<<24,first.color,"actual shared chroma option propagates with alpha floor");
        p.settings.background=true; p.settings.border=true;
        List<Float> backgrounds=new ArrayList<>(),borders=new ArrayList<>();
        p.settings.backgroundColorEffect=animated(backgrounds); p.settings.borderColorEffect=animated(borders);
        c=new Recording(); p.renderAt(c,true,10,20);
        equal(List.of(80f,80f),backgrounds,"background retains width-based endpoint quirk");
        equal(List.of(50f,101f,80f,29f),borders,"border samples expanded actual component corners");
        equal(5,c.gradients.size(),"background and four gradient border quads");
        check(c.gradients.stream().skip(1).anyMatch(g->g.tl!=g.tr||g.tr!=g.br||g.br!=g.bl),"animated border preserves distinct gradient corners");
        ArmorProtection persistent=new ArmorProtection(6); persistent.settings.enabled=true;
        persistent.settings.placement.scale=.7f; c=new Recording(); persistent.render(c,true,615,381,3);
        float firstX=c.rects.get(0).x; c=new Recording(); persistent.render(c,true,615,381,3);
        equal(snap(sourceX(Anchor.BOTTOM_RIGHT,615,50,0,.7f),3),c.rects.get(0).x,"second frame uses previous width");
        check(firstX!=c.rects.get(0).x,"persistent renderer is not reset each frame");
        persistent.settings.setBackgroundSize(62,28); c=new Recording(); persistent.render(c,true,615,381,3);
        equal(snap(sourceX(Anchor.BOTTOM_RIGHT,615,62,0,.7f),3),c.rects.get(0).x,"size callback updates placement immediately");
        equal(snap(sourceY(Anchor.BOTTOM_RIGHT,381,28,-90,.7f),3),c.rects.get(0).y,"size callback publishes both dimensions");
        persistent.settings.backgroundWidth=60; c=new Recording(); persistent.render(c,true,615,381,3);
        equal(snap(sourceX(Anchor.BOTTOM_RIGHT,615,60,0,.7f),3),c.rects.get(0).x,"direct option change also invokes persistent size callback");
        equal(0,c.matrices,"shared renderer leaves matrices balanced");
    }
}
