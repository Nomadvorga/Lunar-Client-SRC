package dev.lunarmodules.modules.waila;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.*;
import java.util.*;

/** Waila target policy and the original element/row/layout arithmetic. */
public final class Waila {
    public static final String ID="WAILA",LEDGER_STATUS="VERIFIED";
    public final Settings settings=new Settings();
    public final HudSettings hud=new HudSettings();
    public final HudPositionState position;
    private final Metrics font;
    private final Translations translations;
    private Layout layout;
    private int cosmeticCounter;
    private CachedCosmetic cached;
    private float width,height;
    private final PreviewRenderer previews;
    public static final class Settings {
        public boolean showBlockCoords=true,showCorrectTool=true,showBreakTime,showLightLevel,alwaysShow;
        public boolean showEntities=true,showCosmetics=true,showSprays=true,showCompanions=true;
        public boolean background=true,textShadow=true,border;
        public float borderThickness=0.5f;
        public int verticalSpacing=3,horizontalSpacing=3;
        public HudColor blockCoordsColor=HudColor.constant(-1),correctToolColor=HudColor.constant(-1),breakTimeColor=HudColor.constant(-1),lightLevelColor=HudColor.constant(-1);
        public HudColor backgroundColor=HudColor.constant(Integer.MIN_VALUE),textColor=HudColor.constant(-1),borderColor=HudColor.constant(-1627389952);
        public void spacing(int vertical,int horizontal){if(vertical<1||vertical>10||horizontal<1||horizontal>10)throw new IllegalArgumentException("spacing 1..10");verticalSpacing=vertical;horizontalSpacing=horizontal;}
        public void thickness(float value){if(!(value>=0.5f&&value<=3.0f))throw new IllegalArgumentException("borderThickness .5..3");borderThickness=value;}
    }
    /** Preserve native rich components through an adapter-owned value; no flattening for normal draws. */
    public interface Component { String plainText(); }
    public record Literal(String plainText) implements Component {public Literal{Objects.requireNonNull(plainText);}}
    public record Joined(Component left,Component right) implements Component {public String plainText(){return left.plainText()+right.plainText();}}
    public interface Metrics {float width(String value);float width(Component value);int height();}
    public interface Translations {
        String text(String group,String key,Object... args);
        /** Source gui.waila.baby translatable, argument component, fallback "Baby $0". */
        Component baby(Component name,String key,String fallback);
    }
    public record Item(String identity,boolean itemPresent,boolean empty,String displayName) {}
    public record BlockPos(int x,int y,int z) {public BlockPos above(){return new BlockPos(x,y+1,z);}}
    public record Block(String name,Item stack,float destroySpeed,boolean hoe,boolean shears,boolean axe,boolean shovel,boolean pickaxe) {}
    public enum Kind {PLAYER,LIVING,OTHER,EXCLUDED_C_00766}
    public record Entity(String identity,Kind kind,boolean invisible,boolean hypixelNpc,boolean baby,Component name,String typeName,Item pick,Item carried) {}
    public enum HitType {BLOCK,ENTITY,MISS}
    public record Hit(HitType type,BlockPos position,Entity entity) {}
    public interface World {
        Block block(BlockPos position);
        int light(BlockPos position,boolean sky,boolean block);
        Component playerName(UUID uuid);
    }
    public enum CosmeticType {CLOAK,SUITS,BACKPACK,SHOES,WINGS,BELTS,NECKWEAR,BODYWEAR,MASK,GLASSES,BANDANNA,HAT,PET,COMPANION,OTHER}
    public record Cosmetic(String equalityIdentity,String name,CosmeticType type,String typeDisplayName,boolean geckolib,String texture,Component brandedName) {}
    public record CosmeticHit(Entity player,Cosmetic cosmetic,Targeting.Box box) {}
    public record Companion(String identity,float width,float height,double x,double y,double z,boolean invisible,boolean specialCompanion,Entity owner,Cosmetic cosmetic,Component customName) {}
    public record Spray(String identity,String name,String texture,UUID owner,Targeting.Box box,Targeting.Transform transform) {}
    /** Native evaluator and model/skin bounds are inputs; portable code performs intersection and nearest selection. */
    public interface CosmeticGeometry {
        Targeting.Scene scene(Entity player);
        /** C_00480.bridge$setSneak, before legacy traversal for MC_VERSION <=25. */
        void setSkinModelSneaking(Entity player,boolean value);
    }
    public record Input(boolean editor,World world,Hit hit,boolean creative,int mcVersion,boolean excludedLivingPickVersion,
                        boolean suppressCosmeticTypeRow,boolean spraysEnabled,boolean companionsAllowed,
                        Targeting.Ray ray,List<Companion> companions,List<Spray> sprays,CosmeticGeometry cosmetics,Item editorItem) {}
    public interface Canvas extends HudCanvas {
        float vanilla(String text,float x,float y,int argb,boolean shadow);
        float component(Component text,Integer explicitRgb,float x,float y,int argb,boolean shadow);
        void texture(String resource,float x,float y,float width,float height,int argb);
        /** Named native state commands retain the source method order, even where old GL names are unknown. */
        void state(State command);
        boolean guiFlushRequired();
        void item(Item stack,int x,int y);
        void scale3(float x,float y,float z);
        void translate(double x,double y,double z);
        void rotate(float degrees,float x,float y,float z);
        void color(int argb);
        /** Actual mesh/texture/Gecko engine boundary, not a replacement for layout or preview transforms. */
        void model(ModelDraw draw);
        void previewNative(PreviewRenderer.Native command,Cosmetic cosmetic,String resource);
    }
    public enum State {M_01259,M_01260,M_01247,M_01243,M_01248,M_01249,M_01245,M_01252,M_01263,M_01244,M_01498,
        LIGHTING_00886,LIGHTING_00887,LIGHTING_00888,VERSION_GUI_ITEM_FLUSH}
    public enum ModelPass {CLOAK_00333,CLOAK_NATIVE_00625,CLOAK_07732,LEGACY_INDEXED,MODERN_INDEXED,GECKO}
    public record ModelDraw(ModelPass pass,Entity player,Cosmetic cosmetic,int width,int height,float nativeScale,String model,String texture,String identifier,boolean glint) {
        public ModelDraw(ModelPass pass,Entity player,Cosmetic cosmetic,int width,int height,float nativeScale){this(pass,player,cosmetic,width,height,nativeScale,null,cosmetic.texture(),"",false);}
    }
    /** Availability inputs belong to actual native textures/model/evaluator state; absence must be explicit. */
    public interface ModelResources {
        boolean cloakTextureLoaded(Cosmetic value);
        boolean indexPresent(Cosmetic value);
        String indexTypeName(Cosmetic value);
        boolean modelLoaded(Cosmetic value);
        boolean modernRenderPath();
        boolean version_OIHOHIIHIRICCOIIHICHCHRRHRCIRR();
        void missingIndex(Cosmetic value,String message);
        PreviewRenderer.Resources previewResources();
    }
    public Waila(Metrics metrics,Translations translations){this(metrics,translations,new PreviewRenderer());}
    public Waila(Metrics metrics,Translations translations,PreviewRenderer sharedPreviews){font=Objects.requireNonNull(metrics);this.translations=Objects.requireNonNull(translations);previews=Objects.requireNonNull(sharedPreviews);hud.enabled=false;position=new HudPositionState(hud);}
    public Layout layout(){return layout;} public int cosmeticCounter(){return cosmeticCounter;} public CosmeticHit cachedCosmetic(){return cached==null?null:cached.hit();}
    public void playerRemoved(String skinResource){previews.playerRemoved(skinResource);}
    public void tick(Input in){
        Objects.requireNonNull(in);layout=null;
        if(in.editor()){publish(new Layout(new Row(new Spacer(settings.horizontalSpacing,16),new ItemElement(in.editorItem()),new Spacer(3),new Text("WAILA"),new Spacer(settings.horizontalSpacing,16))));return;}
        if(in.world()==null)return;
        Hit hit=in.hit();
        if(hit!=null&&hit.type()==HitType.BLOCK){
            decayCosmetic();Element companion=companion(in);if(companion!=null){publish(wrapped(companion));return;}
            Block block=in.world().block(hit.position());Item stack=block.stack();boolean coords=settings.showBlockCoords;
            String coordinates="("+hit.position().x()+", "+hit.position().y()+", "+hit.position().z()+")";
            boolean missing=stack==null||!stack.itemPresent();Element content;
            if(!missing&&!stack.empty()&&!stack.displayName().equalsIgnoreCase("air")){
                String tool=settings.showCorrectTool?tr("gui.waila","tool",correctTool(block)):null;
                String time=settings.showBreakTime?tr("gui.waila","breakTime",breakTime(block,in.creative())):null;
                String light=settings.showLightLevel?tr("gui.waila","light",in.world().light(hit.position().above(),true,true)):null;
                content=new Horizontal(new ItemElement(stack),new Spacer(3),new Vertical(new Rich(new Literal(stack.displayName())).compact(),coords?new Text(coordinates).compact().color(settings.blockCoordsColor):null,tool==null?null:new Text(tool).compact().color(settings.correctToolColor),time==null?null:new Text(time).compact().color(settings.breakTimeColor),light==null?null:new Text(light).compact().color(settings.lightLevelColor)));
            }else content=new Horizontal(new Vertical(new Spacer(0,4),new Rich(new Literal(missing?block.name():stack.displayName())).compact(),coords?new Text(coordinates).compact().color(settings.blockCoordsColor):null,new Spacer(0,3)));
            if(settings.showSprays&&in.spraysEnabled()){
                Spray spray=Targeting.nearestSpray(in.sprays(),in.ray());
                if(spray!=null){Component owner=in.world().playerName(spray.owner());Element sprayContent=new Horizontal(new TextureElement(16,0,spray.texture()),new Spacer(3),new Vertical(new Rich(new Literal(spray.name())).compact(),owner==null?null:new Rich(new Joined(new Literal(tr("gui.waila","placedBy")),owner)).compact()));content=new Vertical(content,new Spacer(0,3),sprayContent);}
            }
            publish(wrapped(content));
        }else if(hit!=null&&settings.showEntities&&hit.type()==HitType.ENTITY){
            Entity entity=Objects.requireNonNull(hit.entity());
            if(entity.kind()==Kind.PLAYER||entity.kind()==Kind.LIVING){
                if(entity.invisible()){decayCosmetic();return;}
                if(entity.kind()==Kind.PLAYER){
                    boolean npc=entity.hypixelNpc();
                    if(!npc&&settings.showCosmetics){
                        if(cosmeticCounter<=-20)cosmeticCounter=0;
                        cosmeticCounter++;
                        if(cosmeticCounter>10)cosmeticCounter=0;
                        else if(cosmeticCounter==10){if(in.cosmetics()==null)throw new UnsupportedOperationException("C_04866.m_26386(C_00555,C_00675,C_00675,C_04862,BiFunction,Supplier): native model/evaluator geometry required");CosmeticGeometry geometry=in.cosmetics();Targeting.Scene scene=geometry.scene(entity);Targeting.CosmeticCandidate selected=Targeting.selectCosmetic(scene,in.ray(),true,in.mcVersion(),value->geometry.setSkinModelSneaking(entity,value));if(selected==null){cached=null;cosmeticCounter=0;}else cacheCosmetic(new CosmeticHit(entity,selected.cosmetic(),selected.selectedBox(in.ray())));}
                    }
                    Row player=new Row(new Spacer(settings.horizontalSpacing,16),new Rich(npc?new Literal("NPC"):entity.name()),new Spacer(settings.horizontalSpacing,16));
                    if(cached!=null){if(in.suppressCosmeticTypeRow())publish(new Layout(player,cached.row()));else{String type=cached.hit().cosmetic().typeDisplayName();if(cached.hit().cosmetic().geckolib())type+=" (Geckolib)";publish(new Layout(player,cached.row(),new Row(new Spacer(settings.horizontalSpacing,16),new Text(type),new Spacer(settings.horizontalSpacing,16))));}}
                    else publish(new Layout(player));
                }else{
                    decayCosmetic();Component name=entity.baby()?translations.baby(entity.name(),"gui.waila.baby","Baby $0"):entity.name();
                    publish(entity.pick()!=null&&!in.excludedLivingPickVersion()?new Layout(new Row(new Spacer(settings.horizontalSpacing,16),new ItemElement(entity.pick()),new Spacer(6),new Rich(name),new Spacer(settings.horizontalSpacing,16))):new Layout(new Row(new Spacer(settings.horizontalSpacing,16),new Rich(name),new Spacer(settings.horizontalSpacing,16))));
                }
            }else if(entity.kind()!=Kind.EXCLUDED_C_00766){
                decayCosmetic();List<Row> rows=new ArrayList<>();Item picked=entity.pick();
                rows.add(picked!=null?new Row(new Spacer(settings.horizontalSpacing,16),new ItemElement(picked),new Spacer(8),new Rich(new Literal(picked.displayName())),new Spacer(settings.horizontalSpacing,16)):new Row(new Spacer(settings.horizontalSpacing,16),new Rich(new Literal(entity.typeName())),new Spacer(settings.horizontalSpacing,16)));
                Item carried=entity.carried();if(carried!=null&&!carried.empty()&&!carried.displayName().equalsIgnoreCase("air"))rows.add(new Row(0.7f,new Spacer(settings.horizontalSpacing+6),new ItemElement(carried),new Spacer(12),new Text(carried.displayName()),new Spacer(settings.horizontalSpacing)));
                publish(new Layout(rows));
            }else decayCosmetic();
        }else{Element companion=companion(in);if(companion!=null){decayCosmetic();publish(wrapped(companion));}}
    }
    /** C_04582 runs separately after the target update, and does not decay cosmetic state. */
    public void lateTick(Item versionSelectedNoTargetItem){if(settings.alwaysShow&&layout==null)publish(new Layout(new Row(new Spacer(settings.horizontalSpacing),new ItemElement(versionSelectedNoTargetItem),new Spacer(3),new Text("No target"),new Spacer(settings.horizontalSpacing))));}
    private Element companion(Input in){
        if(!settings.showCompanions||!in.companionsAllowed()||in.companions().isEmpty())return null;
        Companion value=Targeting.nearestCompanion(in.companions(),in.ray());if(value==null)return null;
        if(value.specialCompanion())return new Horizontal(new Spacer(4),new CosmeticElement(value.owner(),value.cosmetic(),null,40),new Spacer(14),new Vertical(new Rich(new Literal(value.cosmetic().name())).compact(),value.owner()==null||value.owner().name()==null?null:new Rich(new Joined(new Literal(tr("gui.waila","owner")),value.owner().name())).compact()));
        String label=tr("gui.waila","lunarEntity");return value.customName()!=null?new Vertical(new Rich(new Literal(label)).compact(),new Rich(value.customName()).compact()):new Rich(new Literal(label)).compact();
    }
    private String tr(String group,String key,Object... args){return translations.text(group,key,args);}
    public String breakTime(Block block,boolean creative){float seconds=(int)Math.ceil(block.destroySpeed()*20.0f)/20.0f;if(seconds==0.0f||creative)return tr("gui.waila","instant");return seconds<0?tr("gui.waila","unbreakable"):seconds+"s";}
    public String correctTool(Block block){if(block.destroySpeed()<0)return tr("gui.components","none");return tr("gui.waila",block.hoe()?"hoe":block.shears()?"shears":block.axe()?"axe":block.shovel()?"shovel":block.pickaxe()?"pickaxe":"hand");}
    private void decayCosmetic(){if(cosmeticCounter<=-20)cached=null;else if(cosmeticCounter<=0)cosmeticCounter--;else cosmeticCounter=0;}
    private void cacheCosmetic(CosmeticHit value){
        if(cached!=null&&cached.hit().cosmetic().equalityIdentity().equals(value.cosmetic().equalityIdentity()))return;
        Cosmetic cosmetic=value.cosmetic();Row row;
        if(cosmetic.type()==CosmeticType.CLOAK){String icon;Component label;if(cosmetic.name().contains("Optifine")){icon="lunar:icons/waila/optifine-32x32.png";label=new Literal(cosmetic.name());}else if(cosmetic.brandedName()!=null){icon="lunar:icons/icon_32x32.png";label=cosmetic.brandedName();}else{icon="lunar:logo/logo-32x32.png";label=new Literal(cosmetic.name());}row=new Row(new Spacer(settings.horizontalSpacing,16),new CosmeticElement(value.player(),cosmetic,value.box(),20),new Spacer(8),new TextureElement(16,4,icon),new Rich(label),new Spacer(settings.horizontalSpacing,16));}
        else row=new Row(new Spacer(settings.horizontalSpacing,16),new CosmeticElement(value.player(),cosmetic,value.box(),20),new Spacer(8),new Rich(new Literal(cosmetic.name())),new Spacer(settings.horizontalSpacing,16));
        cached=new CachedCosmetic(row,value);
    }
    private record CachedCosmetic(Row row,CosmeticHit hit) {}
    private Layout wrapped(Element e){return new Layout(new Row(new Spacer(settings.horizontalSpacing),e,new Spacer(settings.horizontalSpacing)));}
    public void publish(Layout value){layout=Objects.requireNonNull(value);width=value.width();height=value.height();}
    public HudPlacement render(Canvas canvas,double viewportWidth,double viewportHeight,int mcVersion,ModelResources models){
        if(!hud.enabled||layout==null)return null;
        HudPlacement p=HudPlacement.calculate(hud.anchor,viewportWidth,viewportHeight,width,height,hud.x,hud.y,hud.scale);if(hud.positionGridFactor>0)p=p.pixelAligned(hud.positionGridFactor);
        canvas.push(0,0,hud.scale);try{paint(canvas,p.x(),p.y(),mcVersion,models);}finally{canvas.pop();}return p;
    }
    public void paint(Canvas c,float x,float y,int mcVersion,ModelResources models){if(layout==null)throw new IllegalStateException("No target layout");if(settings.background)backdrop(c,x,y,width,height,settings.backgroundColor);if(settings.border)border(c,x,y,width,height,settings.borderThickness,settings.borderColor);layout.draw(c,(int)x,(int)y,mcVersion,models);}
    public interface Element {int width();int height();void draw(Canvas c,int x,int y,int version,ModelResources models);}
    public record Spacer(int width,int height) implements Element {public Spacer(int w){this(w,0);}public void draw(Canvas c,int x,int y,int version,ModelResources models){}}
    public final class Text implements Element {
        private final String value;private boolean padded=true;private HudColor override;
        public Text(String value){this.value=value;}public Text compact(){padded=false;return this;}public Text color(HudColor color){override=color;return this;}
        public int width(){return (int)font.width(value);}public int height(){return font.height();}
        public void draw(Canvas c,int x,int y,int version,ModelResources models){drawVanilla(c,value,x+1,(float)y+(padded?5:1),override==null?settings.textColor:override);}
    }
    public final class Rich implements Element {
        private final Component value;private boolean padded=true;private HudColor override;
        public Rich(Component value){this.value=Objects.requireNonNull(value);}public Rich compact(){padded=false;return this;}public Rich color(HudColor color){override=color;return this;}
        public int width(){return (int)font.width(value);}public int height(){return font.height();}
        public void draw(Canvas c,int x,int y,int version,ModelResources models){HudColor color=override==null?settings.textColor:override;float tx=x+1,ty=(float)y+(padded?5:1);if(color.animated())drawVanilla(c,value.plainText(),tx,ty,color);else c.component(value,version>=6?color.at(x+y)&0xffffff:null,tx,ty,alpha4(color.at(tx+ty)),settings.textShadow);}
    }
    private void drawVanilla(Canvas c,String value,float x,float y,HudColor color){if(value==null)return;if(color.animated()){for(char ch:value.replaceAll("(?i)§[0-9A-FK-OR]","").toCharArray()){x=c.vanilla(String.valueOf(ch),x,y,alpha4(color.at(x+y)),settings.textShadow);if(settings.textShadow)x--;}}else c.vanilla(value,x,y,alpha4(color.at(x+y)),settings.textShadow);}
    private static int alpha4(int color){return (color>>>24)<4?(color&0xffffff)|0x04000000:color;}
    public record ItemElement(Item stack) implements Element {
        public ItemElement{Objects.requireNonNull(stack);}public int width(){return 16;}public int height(){return 16;}
        public void draw(Canvas c,int x,int y,int version,ModelResources models){c.state(State.M_01259);c.state(State.LIGHTING_00887);if(c.guiFlushRequired())c.state(State.VERSION_GUI_ITEM_FLUSH);c.item(stack,x,y+1);c.state(State.LIGHTING_00888);c.state(State.M_01260);c.state(State.M_01247);}
    }
    public record TextureElement(int width,int spacing,String resource) implements Element {public TextureElement{Objects.requireNonNull(resource);}public int height(){return width;}public void draw(Canvas c,int x,int y,int version,ModelResources models){c.texture(resource,x+spacing+1,y+spacing+1,width-spacing*2-1,width-spacing*2-1,-1);}}
    public final class Horizontal implements Element {
        private final List<Element> children;private int w=-1,h=-1;
        public Horizontal(Element... children){this.children=children==null||children.length==0?new ArrayList<>():Arrays.asList(children);}public void add(Element... values){Collections.addAll(children,values);}
        public int width(){if(w==-1){w=0;for(Element e:children)w+=e.width();}return w;}public int height(){if(h==-1){h=0;for(Element e:children)h=Math.max(h,e.height());}return h;}
        public void draw(Canvas c,int x,int y,int v,ModelResources models){y+=height()/2;for(Element e:children){e.draw(c,x,y-e.height()/2,v,models);x+=e.width();}}
    }
    public final class Vertical implements Element {
        private final List<Element> children=new ArrayList<>();private int w=-1,h=-1;
        public Vertical(Element... elements){for(Element e:elements)if(e!=null)children.add(e);}
        public int width(){if(w==-1){w=0;for(Element e:children)w=Math.max(w,e.width());}return w;}public int height(){if(h==-1){h=0;for(Element e:children)h+=e.height()+1;}return h;}
        public void draw(Canvas c,int x,int y,int v,ModelResources models){y++;for(Element e:children){e.draw(c,x,y,v,models);y+=e.height()+1;}}
    }
    public final class Row {
        private final List<Element> elements;private final float scale;
        public Row(Element... elements){this(1.0f,elements);}public Row(float scale,Element... elements){this.scale=scale;this.elements=List.of(elements);}
        public int width(){int n=0;for(Element e:elements)n+=e.width();return (int)(n*scale);}public int height(){if(elements.isEmpty())return 0;int n=Integer.MIN_VALUE;for(Element e:elements)n=Math.max(n,e.height());return (int)(n*scale);}
        public void draw(Canvas c,int x,int y,int version,ModelResources models){int offset=0;c.push(0,0,scale);for(Element e:elements){e.draw(c,(int)(x/scale)+offset,(int)(y/scale),version,models);offset=(int)(offset+e.width()*scale);}c.pop();}
        public float scale(){return scale;}public List<Element> elements(){return elements;}
    }
    public final class Layout {
        private final List<Row> rows;private int w=-1,h=-1;
        public Layout(Row... rows){this.rows=List.of(rows);}public Layout(List<Row> rows){this.rows=rows;}
        public int width(){if(w==-1){w=rows.isEmpty()?-1:Integer.MIN_VALUE;for(Row row:rows)w=Math.max(w,row.width());}return w;}public int height(){if(h==-1){h=settings.verticalSpacing;for(Row row:rows)h+=row.height();}return h;}
        public void draw(Canvas c,int x,int y,int v,ModelResources models){int offset=settings.verticalSpacing/2;for(Row row:rows){row.draw(c,x,y+offset,v,models);offset+=row.height();}}
        public List<Row> rows(){return rows;}public void width(int value){w=value;}public void height(int value){h=value;}
    }
    public record Preview(float x,float y,float scale) {}
    public static Preview preview(Cosmetic cosmetic,Targeting.Box box,int width,int x,int y){
        float s=1;boolean normalize=false;
        switch(cosmetic.type()){
            case CLOAK->{x++;y-=5;s=1.6f;}case SUITS->{x+=7;y+=12;s=.65f;}case BACKPACK->{x+=5;y+=10;s=.65f;}case SHOES->{x+=3;y+=9;s=.9f;}
            case WINGS->{if(cosmetic.geckolib()){x+=4;y+=20;s=.5f;}else{x-=6;y-=12;s=2.1f;}}
            case BELTS->{x+=4;y+=9;s=.9f;}case NECKWEAR->{x+=5;y+=11;s=.75f;}case BODYWEAR->{x+=3;y+=10;s=.9f;}case MASK->{x+=3;y+=8;}
            case GLASSES->{y+=9;x+=4;s=.9f;}case BANDANNA->{x+=3;y+=6;s=.9f;}case HAT->{x+=4;y+=10;s=.75f;normalize=true;}case PET->{x+=5;y+=10;s=.65f;normalize=true;}case COMPANION->{x+=9;y-=18;s=.55f;}default->{}
        }
        if(normalize&&box!=null){float bx=(float)(box.maxX()-box.minX()),by=(float)(box.maxY()-box.minY()),bz=(float)(box.maxZ()-box.minZ());float inv=1.0f/(float)Math.sqrt(bx*bx+by*by+bz*bz);bx*=inv;by*=inv;bz*=inv;if(by>Math.max(bx,bz)){s=by;x+=(int)((width-width*s)/2.0f);y+=(int)((width-width*s)/3.0f);}}
        return new Preview(x/s,y/s,s);
    }
    public final class CosmeticElement implements Element {
        private final Entity player;private final Cosmetic cosmetic;private final Targeting.Box box;private final int width;
        public CosmeticElement(Entity player,Cosmetic cosmetic,Targeting.Box box,int width){this.player=player;this.cosmetic=cosmetic;this.box=box;this.width=width;}
        public int width(){return width;}
        public int height(){return width+4;}
        public void draw(Canvas c,int x,int y,int version,ModelResources models){Preview p=preview(cosmetic,box,width,x,y);c.push(0,0,p.scale());previews.draw(c,player,cosmetic,p.x(),p.y(),width,width,version,Objects.requireNonNull(models,"cosmetic native model resources required"));c.state(State.M_01243);c.pop();}
    }
    private static void backdrop(HudCanvas c,float x,float y,float w,float h,HudColor color){Decoration.background(c,x,y,w,h,color);}
    private static void border(HudCanvas c,float x,float y,float w,float h,float thickness,HudColor color){Decoration.border(c,x,y,w,h,thickness,color);}
}
