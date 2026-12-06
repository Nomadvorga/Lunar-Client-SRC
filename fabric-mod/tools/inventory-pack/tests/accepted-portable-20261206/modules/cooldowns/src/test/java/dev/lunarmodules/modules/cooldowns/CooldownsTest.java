package dev.lunarmodules.modules.cooldowns;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/** Fixtures come from C_03284, C_03286, Cooldowns2 and C_04822.m_26206. */
public final class CooldownsTest {
    private static int assertions;
    private static void check(boolean condition,String label) {assertions++;if(!condition)throw new AssertionError(label);}
    private static void equal(Object actual,Object expected,String label) {check(actual.equals(expected),label+": "+actual+" != "+expected);}
    private static final class Canvas implements HudCanvas {
        int depth; float pushX,pushY,scale,font=9,charWidth=6; List<String> text=new ArrayList<>();
        public float textWidth(String value){return value.length()*charWidth;}
        public float fontHeight(){return font;}
        public void push(float x,float y,float scale){depth++;pushX=x;pushY=y;this.scale=scale;}
        public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int color){throw new AssertionError("ring/item substituted with rectangle");}
        public void text(String value,float x,float y,int color,boolean shadow){text.add(value+"@"+x+","+y+":"+color+":"+shadow);}
    }
    private static final class Services implements Cooldowns.RenderServices,Cooldowns.ItemRegistry {
        List<String> items=new ArrayList<>(),textures=new ArrayList<>();
        List<Integer> triangles=new ArrayList<>(),quads=new ArrayList<>();
        List<double[]> vertices=new ArrayList<>();
        float textureX,textureY;
        public Cooldowns.Item byId(int id){return id==276?new Cooldowns.Item("diamond_sword",null):null;}
        public Cooldowns.Item byName(String name){return new Cooldowns.Item(name,null);}
        public void item(HudCanvas c,Cooldowns.Item item,float x,float y,float scale,float z){items.add(item.identity()+"@"+x+","+y+":"+scale+":"+z);}
        public void texture(HudCanvas c,String resource,float x,float y,float w,float h,float u,float v,float u2,float v2,int color){textureX=x;textureY=y;textures.add(resource+"@"+x+","+y+":"+w+","+h+":"+u+","+v+","+u2+","+v2);}
        public void triangles(HudCanvas c,double[] xy,int color){triangles.add(color);vertices.add(xy);}
        public void quad(HudCanvas c,double[] xy,int color){quads.add(color);}
    }
    public static void main(String[] args) {
        Canvas c=new Canvas();Services s=new Services();Cooldowns module=new Cooldowns(new HashMap<>());
        check(module.settings.enabled,"enabled constructor true");
        equal(module.settings.position,dev.lunarmodules.core.Anchor.BOTTOM_CENTER_L,"anchor");
        check(!module.visible(false)&&module.visible(true),"editor visibility");
        equal(Cooldowns.format(59949),"59.9s","round below 50ms");
        equal(Cooldowns.format(59950),"60.0s","round without switching minute branch");
        equal(Cooldowns.format(60000),"1m0s","minute boundary");
        equal(Cooldowns.format(3599999),"59m59s","hour boundary minus one");
        equal(Cooldowns.format(3600000),"1h0m","hour");
        equal(Cooldowns.format(86400000),"1d0h","day");
        for(Cooldowns.TextPosition position:Cooldowns.TextPosition.values()) {
            Cooldowns.Size size=Cooldowns.entrySize(c,position);
            equal(size,position==Cooldowns.TextPosition.LEFT||position==Cooldowns.TextPosition.RIGHT?
                new Cooldowns.Size(82,42):new Cooldowns.Size(42,55),"entry size "+position);
        }
        module.add("unknown",1000,1,100,s);check(module.activeEntries().isEmpty(),"invalid id ignored");
        module.add("test",1000,276,100,s);
        Cooldowns.Entry entry=module.activeEntries().get("test");
        check(!entry.expired(1100)&&entry.expired(1101),"strict expiry");
        module.render(c,s,s,1100,false,0,0);
        equal(s.items.size(),1,"expired item still renders");equal(c.text.size(),0,"zero no timer");
        equal(s.triangles.size(),0,"zero no ring");
        module.tick(1100);equal(module.activeEntries().size(),1,"equal tick retained");
        module.tick(1101);check(module.activeEntries().isEmpty(),"next ms removed");
        s.items.clear();
        module.add(new Cooldowns.Entry("styled",1000,0,new Cooldowns.ItemVisual(new Cooldowns.Item("diamond_sword",null)),new Cooldowns.Style(11,22,33,44)));
        for(Cooldowns.TextPosition position:Cooldowns.TextPosition.values()) {
            module.settings.cooldownTextPosition=position;c.text.clear();s.items.clear();s.triangles.clear();s.quads.clear();s.vertices.clear();
            module.render(c,s,s,500,false,0,0);
            equal(s.triangles.size(),96,"three rings x32 "+position);
            check(s.triangles.subList(0,32).stream().allMatch(color->color==22),"end ring override");
            check(s.triangles.subList(32,96).stream().allMatch(color->color==33),"edge overrides");
            float centerX=position==Cooldowns.TextPosition.LEFT?61:21;
            float centerY=position==Cooldowns.TextPosition.ABOVE?34:21;
            double[] first=s.vertices.get(0);
            check(first[0]==centerX+16.7 && first[1]==centerY,"first ring inner vertex at angle zero");
            check(first[4]==centerX+20.3 && first[5]==centerY,"first ring outer vertex at angle zero");
            double nextAngle=-11.25*Math.PI/180;
            int cosineIndex=(int)(nextAngle/(Math.PI*2)%1*16384)+16384;
            double cosine=cosineIndex>=8192?-Math.cos((cosineIndex-8192)/8192.0f*Math.PI):Math.cos(cosineIndex/8192.0f*Math.PI);
            check(first[2]==centerX+cosine*16.7,"first segment uses original cosine lookup index");
            check(s.quads.contains(11)&&s.quads.contains(872415231)&&s.quads.contains(855638016),"three partial passes");
            equal(s.quads.size(),540,"500/1000 original degree loop");
            String coords=switch(position){case LEFT->"0.0,16.5";case RIGHT->"46.0,16.5";case ABOVE->"9.0,0.0";case BELOW->"9.0,46.0";};
            equal(c.text.get(0),"0.5s@"+coords+":44:true","text placement "+position);
            check(s.items.get(0).endsWith(":1.4:-200.0"),"actual item render scale/z");
            check(c.depth==0,"balanced push");
        }
        module.clear();module.settings.cooldownTextPosition=Cooldowns.TextPosition.RIGHT;
        s.items.clear();module.render(c,s,s,700,true,0,0);
        check(s.items.stream().anyMatch(value->value.startsWith("golden_sword@")),"CombatTag fallback item");
        check(s.items.stream().anyMatch(value->value.startsWith("ender_pearl@")),"EnderPearl fallback item");
        equal(module.exampleEntries().get("CombatTag").length(),30000L,"fallback 30s");
        equal(module.exampleEntries().get("EnderPearl").length(),12000L,"fallback 12s");
        module.settings.mode=Cooldowns.Mode.HORIZONTAL;
        equal(module.render(c,s,s,701,true,0,0),new Cooldowns.Size(168,42),"horizontal spacing four");
        module.clear();s.textures.clear();
        module.add(new Cooldowns.Entry("icon",10,0,new Cooldowns.TextureVisual(new Cooldowns.AdvancedIcon("lunar:icon.png",12,18,.1f,.2f,.7f,.8f)),null));
        module.render(c,s,s,10,false,0,0);
        equal(s.textures.get(0),"lunar:icon.png@15.0,12.0:12.0,18.0:0.1,0.2,0.7,0.8","advanced UV draw at expired boundary");
        module.clear();module.add(new Cooldowns.Entry("svg",10,0,new Cooldowns.TextureVisual(new Cooldowns.SimpleIcon("lunar:icon.svg",24)),null));
        module.render(c,s,s,10,false,0,0);equal(s.textures.size(),1,"original SVG skip");
        Cooldowns clone=new Cooldowns(new HashMap<>());clone.load(module.save());equal(clone.save(),module.save(),"settings persistence");
        Cooldowns positioned=new Cooldowns(new HashMap<>());
        positioned.add(new Cooldowns.Entry("position",1000,100,new Cooldowns.TextureVisual(new Cooldowns.SimpleIcon("lunar:position.png",40)),null));
        positioned.renderAtViewport(c,s,s,1100,false,800,600,1);
        equal(s.textureX,431f,"first frame bottom center uses width zero plus icon inset1");equal(s.textureY,599f,"first frame height zero plus inset1");
        positioned.renderAtViewport(c,s,s,1100,false,800,600,1);
        equal(s.textureX,349f,"next frame retains 82 width");equal(s.textureY,557f,"next frame retains 42 height");
        positioned.settings.cooldownTextPosition=Cooldowns.TextPosition.ABOVE;
        positioned.renderAtViewport(c,s,s,1100,false,800,600,1);
        equal(s.textureX,349f,"changed option keeps previous placement for frame");
        positioned.renderAtViewport(c,s,s,1100,false,800,600,1);
        equal(s.textureX,389f,"new width applies on following frame");equal(s.textureY,557f,"new height applies next frame plus above icon offset14");
        equal(c.pushX,0f,"dispatcher x push is zero");equal(c.pushY,0f,"dispatcher y push is zero");
        int[] samples={0};
        positioned.settings.textEffect=pos->{check(pos==0,"cooldown color position");samples[0]++;return 0xFF123456;};
        positioned.add("second",1000,276,100,s);
        positioned.render(c,s,s,1100,false,0,0);
        equal(samples[0],1,"default colors sampled once even when every entry is at zero");
        spacingAudit();System.out.println("CooldownsTest PASS "+assertions+" assertions");
    }
    /** C_03284.m_17183..87, C_03286.m_17185 and C_03287.m_17210 literal spacing. */
    private static void spacingAudit() {
        Canvas c=new Canvas();Services s=new Services();Cooldowns m=new Cooldowns(new java.util.LinkedHashMap<>());
        equal(m.settings.x,0f,"constructor x");equal(m.settings.y,0f,"constructor y");equal(m.settings.scale,1f,"constructor scale");
        m.add(new Cooldowns.Entry("one",1000,0,new Cooldowns.ItemVisual(new Cooldowns.Item("diamond_sword",null)),null));
        String[] itemCoords={"49.8,9.8","9.8,9.8","9.8,22.8","9.8,9.8"};
        for(Cooldowns.TextPosition position:Cooldowns.TextPosition.values()) {
            m.settings.cooldownTextPosition=position;s.items.clear();m.render(c,s,s,500,false,0,0);
            equal(s.items.get(0),"diamond_sword@"+itemCoords[position.ordinal()]+":1.4:-200.0","inset1 plus centered22.4 item "+position);
        }
        m.clear();
        m.add(new Cooldowns.Entry("one",1000,0,new Cooldowns.TextureVisual(new Cooldowns.SimpleIcon("lunar:one.png",40)),null));
        m.add(new Cooldowns.Entry("two",1000,0,new Cooldowns.TextureVisual(new Cooldowns.SimpleIcon("lunar:two.png",40)),null));
        m.settings.cooldownTextPosition=Cooldowns.TextPosition.RIGHT;m.settings.mode=Cooldowns.Mode.VERTICAL;
        s.textures.clear();c.text.clear();m.settings.scale=1.5f;
        equal(m.render(c,s,s,500,false,10.25f,20.5f),new Cooldowns.Size(82,88),"vertical two cells plus gap4");
        check(s.textures.get(0).startsWith("lunar:one.png@11.25,21.5:"),"absolute entry origin plus icon inset");
        check(s.textures.get(1).startsWith("lunar:two.png@11.25,67.5:"),"second vertical origin advances42+4");
        equal(c.text.get(0),"0.5s@56.25,37.0:-1:true","absolute text origin plus46, baseline center21-font/2");
        equal(c.pushX,0f,"scale-only source dispatcher x");equal(c.pushY,0f,"scale-only source dispatcher y");equal(c.scale,1.5f,"effective scale forwarded");
        m.settings.mode=Cooldowns.Mode.HORIZONTAL;s.textures.clear();
        equal(m.render(c,s,s,500,false,10.25f,20.5f),new Cooldowns.Size(168,42),"horizontal two cells plus gap4");
        check(s.textures.get(1).startsWith("lunar:two.png@97.25,21.5:"),"second horizontal origin advances82+4");
        c.charWidth=6.25f;c.font=11;m.settings.cooldownTextPosition=Cooldowns.TextPosition.RIGHT;
        equal(m.render(c,s,s,500,false,0,0),new Cooldowns.Size(172,42),"cell width83.5 ceils84 before spacing");
        m.settings.cooldownTextPosition=Cooldowns.TextPosition.BELOW;
        equal(m.render(c,s,s,500,false,0,0),new Cooldowns.Size(88,57),"vertical text keeps source46+fontHeight");
        m.clear();m.add(new Cooldowns.Entry("one",1,0,new Cooldowns.TextureVisual(new Cooldowns.SimpleIcon("lunar:one.png",40)),null));
        m.settings.cooldownTextPosition=Cooldowns.TextPosition.RIGHT;m.settings.position=Anchor.BOTTOM_CENTER_L;
        m.settings.x=10;m.settings.y=-6;m.settings.scale=2;
        m.renderAtViewport(c,s,s,1,false,800,600,2);m.renderAtViewport(c,s,s,1,false,800,600,2);
        equal(s.textureX,152f,"scaled bottom-center-left uses width84, +30, x/2, inset1");
        equal(s.textureY,254f,"scaled bottom edge2 and y/2 precede icon inset1");
        equal(c.depth,0,"spacing audit balances transforms");
    }
}
