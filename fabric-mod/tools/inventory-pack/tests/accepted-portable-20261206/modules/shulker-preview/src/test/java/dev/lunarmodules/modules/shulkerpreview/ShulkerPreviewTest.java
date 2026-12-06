package dev.lunarmodules.modules.shulkerpreview;

import java.util.*;
import dev.lunarmodules.modules.shulkerpreview.ShulkerPreview.*;
import dev.lunarmodules.modules.shulkerpreview.ShulkerPreview.Stack;

public final class ShulkerPreviewTest {
    static int checks;
    static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    static final class Name implements Text {}
    static final class Item implements Stack {
        final Name name=new Name();boolean block=true,present=true,shulker=true;int color=0xff000000,reads;List<Stack> items;
        public boolean itemIsBlock(){return block;}public boolean hasBlock(){return present;}public boolean blockIsShulker(){return shulker;}
        public int blockColor(){return color;}public Text displayName(){return name;}public List<? extends Stack> containerItems(){reads++;return items;}
    }
    static final class Event implements Tooltip {
        Stack hovered;boolean cancelled;Event(Stack value){hovered=value;}public Stack hovered(){return hovered;}public int x(){return 40;}public int y(){return 70;}public void cancelled(boolean v){cancelled=v;}
    }
    record Texture(String resource,int x,int y,float[] uv,int color){}
    record DrawItem(Stack item,int x,int y,boolean effects){}
    static final class Capture implements Painter {
        final List<String> calls=new ArrayList<>();final List<Texture> textures=new ArrayList<>();final List<List<TextureVertex>> meshes=new ArrayList<>();final List<DrawItem> items=new ArrayList<>();int depth;float z=12.25f;Text name;int textX,textY;boolean modern;int blits;
        public void native01253(){calls.add("01253");}public void globalTextureZ(double value){calls.add("textureZ:"+value);}
        public void texturedQuad(String resource,List<TextureVertex> vertices){calls.add("texture");meshes.add(vertices);var a=vertices.get(0);var c=vertices.get(2);textures.add(new Texture(resource,(int)a.x(),(int)a.y(),new float[]{a.u()*256,a.v()*256,c.u()*256,c.v()*256},a.argb()));}
        public void modernBlit(String resource,int x,int y,int u,int v,int w,int h,int aw,int ah,int color){blits++;check(aw==256&&ah==256,"modern atlas 256");textures.add(new Texture(resource,x,y,new float[]{u,v,u+w,v+h},color));}
        public void push(){calls.add("push");depth++;}public void pop(){calls.add("pop");depth--;}
        public void native01252(){calls.add("01252");}public void translate(double x,double y,double z){calls.add("translate:"+x+","+y+","+z);}
        public float text(Text t,int x,int y,int c,boolean shadow){name=t;textX=x;textY=y;check(c==-1&&shadow,"header color/shadow");calls.add("legacyText");return x+13.125f;}
        public void modernText(Text t,int x,int y,int c,boolean shadow){modern=true;text(t,x,y,c,shadow);calls.add("modernText");}
        public void native01491Begin(){calls.add("itemBegin");}public void native01491End(){calls.add("itemEnd");}
        public float itemZ(){calls.add("getItemZ");return z;}public void itemZ(float value){z=value;calls.add("itemZ:"+value);}
        public void native01498(){calls.add("01498");}public void item(Stack value,int x,int y,boolean effects){check(z==400,"item native z 400");items.add(new DrawItem(value,x,y,effects));calls.add("item");}
        public void blendSrcAlphaOneMinusSrcAlpha(){calls.add("blend:770,771");}
    }
    public static void main(String[] args){
        ShulkerPreview module=new ShulkerPreview();check(module.settings.enabled&&!module.settings.alwaysPreview&&module.settings.coloredShulkerPreview,"defaults");check(module.settings.previewKey.equals("KEY_TAB"),"TAB default");
        Item box=new Item(),inside=new Item();box.items=new ArrayList<>(Collections.nCopies(28,inside));box.items.set(1,null);
        Event event=new Event(box);check(!module.preview(event,false,true,29,null),"key gate");check(!event.cancelled&&box.reads==0,"no cache before key");
        Capture p=new Capture();check(module.preview(event,true,true,29,p),"hover preview");check(event.cancelled&&module.cachedStacks()==1,"cancel after draws/cache");
        check(p.textures.size()==2&&p.textures.get(0).x==48&&p.textures.get(0).y==62,"tooltip offsets +8,-8");
        check(p.textures.get(0).color==-14342875,"black recolor original replacement");check(p.textures.get(1).y==136,"second strip y+74");
        check(Arrays.equals(p.textures.get(1).uv,new float[]{0,160,256,166}),"second UV strip 160..166");
        check(p.meshes.get(0).get(2).equals(new TextureVertex(304,136,400,1,74f/256f,-14342875)),"legacy textured quad exact corner and z");
        check(p.items.size()==27,"null skipped; no 27-slot clamp");check(p.items.get(0).x==56&&p.items.get(0).y==80,"slot0 +8,+20-2");
        check(p.items.get(8).x==56&&p.items.get(8).y==98,"index9 wraps at nine");check(p.items.get(26).x==56&&p.items.get(26).y==134,"index27 third wrap retained");
        check(p.textX==56&&p.textY==68&&p.name==box.name,"native header component/path exact");
        check(!p.modern&&p.depth==0&&p.z==12.25f,"legacy text matrices and native z restored");
        check(p.calls.subList(0,9).equals(List.of("01253","textureZ:400.0","texture","texture","textureZ:0.0","push","01252","translate:0.0,0.0,400.0","legacyText")),"background command ordering");
        int end=p.calls.indexOf("itemEnd");check(p.calls.get(end-1).equals("itemZ:12.25")&&p.calls.get(end+1).equals("blend:770,771")&&p.calls.get(end+2).equals("01498"),"restoration sequence");
        box.items.clear();Capture cached=new Capture();module.preview(new Event(box),true,true,30,cached);check(box.reads==1&&cached.items.size()==27,"cache snapshots original list structure");check(cached.modern&&cached.blits==2&&cached.meshes.isEmpty(),"version30 native text and texture branches");
        module.onContainerEvent();Capture cleared=new Capture();module.preview(new Event(box),true,true,30,cleared);check(box.reads==2&&cleared.items.isEmpty(),"C04533 cache clear");
        module.settings.coloredShulkerPreview=false;module.settings.alwaysPreview=true;Capture white=new Capture();module.preview(new Event(box),false,true,30,white);check(white.textures.get(0).color==-1,"uncolored white and alwaysPreview");
        box.block=false;check(!module.preview(new Event(box),true,true,30,null),"non-block native gate");box.block=true;box.present=false;check(!module.preview(new Event(box),true,true,30,null),"optional block absent");box.present=true;box.shulker=false;check(!module.preview(new Event(box),true,true,30,null),"non-shulker native gate");box.shulker=true;
        check(!module.preview(new Event(box),true,false,30,null),"version predicate gate");check(!module.preview(new Event(null),true,true,30,null),"no hovered stack");
        try{module.preview(new Event(box),true,true,30,null);throw new AssertionError("native painter absent");}catch(NullPointerException expected){check(expected.getMessage().contains("native"),"explicit missing native service");}
        check(module.settings.previewKeyHidden(),"alwaysPreview hides key setting");module.settings.enabled=false;check(!module.preview(new Event(box),true,true,30,null),"disabled lifecycle gate");module.settings.enabled=true;
        Item absentContainer=new Item();Capture empty=new Capture();Event absentEvent=new Event(absentContainer);module.preview(absentEvent,true,true,29,empty);check(absentEvent.cancelled&&empty.items.isEmpty(),"missing data component still renders and cancels native tooltip");
        absentContainer.items=List.of(inside);Capture stillEmpty=new Capture();module.preview(new Event(absentContainer),true,true,29,stillEmpty);check(absentContainer.reads==1&&stillEmpty.items.isEmpty(),"missing component result is cached");
        module.onContainerEvent();Capture refreshed=new Capture();module.preview(new Event(absentContainer),true,true,29,refreshed);check(refreshed.items.size()==1&&refreshed.items.get(0).item()==inside,"container event clears absent-component cache and retains item references");
        System.out.println("ShulkerPreviewTest PASS: "+checks+" source-derived assertions");
    }
}
