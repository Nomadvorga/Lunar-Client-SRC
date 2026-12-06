package dev.lunarmodules.modules.pvpinfo;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.*;
import java.util.*;
import static dev.lunarmodules.modules.pvpinfo.PvpStatistics.Metric.*;

/** PvpInfo, its three children, C_03222 and the C_04651/52/54 composite painter. */
public final class PvpInfo {
    public static final String ID="PVP_INFO";
    public enum TimePeriod { SESSION("session"), DAY("day"), WEEK("week"), MONTH("month"), YEAR("year"), ALL_TIME("allTime");
        public final String id;TimePeriod(String id){this.id=id;}
    }
    public enum Kind { MELEE, HEALTH, PROJECTILE;
        public String id(){return "PVP_INFO_"+name()+"_CHILD";}
        public String icon(){return "lunar:icons/features/"+id().toLowerCase(Locale.ROOT)+"-18x18.png";}
    }
    public interface Translations {String text(String childId,String key);String timePeriod(TimePeriod period);}
    public record IconVertex(float x,float y,float z,float u,float v) {}
    public record IconQuad(String resource,String renderType,String submission,int argb,List<IconVertex> vertices) {}
    public interface Canvas extends HudCanvas {
        /** Current C_02046.z is a native GUI-depth input. */
        float hudDepth();
        /** Bind source C_00371.f_00749(resource), SMOOTH, and submit these four vertices BATCHED. */
        void icon(IconQuad command);
    }
    public static IconQuad iconGeometry(String resource,float x,float y,float z){
        return new IconQuad(resource,"C_00371.f_00749/lunar_gui_texture_color","BATCHED",-1,List.of(new IconVertex(x,y,z,0,0),new IconVertex(x,y+18.0f,z,0,1),new IconVertex(x+18.0f,y+18.0f,z,1,1),new IconVertex(x+18.0f,y,z,1,0)));
    }
    public static final class Settings {
        public boolean minimizeStats=true,displayIcon=true,textShadow=true,background=true,border,autoAlign=true,boldTitle=true,showTimePeriod=true;
        public float borderThickness=0.5f;
        public TextAlignment alignment=TextAlignment.LEFT;
        public int headingColor=-171,statColor=-1,numberColor=-11141291,backgroundColor=1862270976,borderColor=-1627389952,dividerColor=-8355712;
        public HudColor headingEffect,statEffect,numberEffect,backgroundEffect,borderEffect,dividerEffect;
        public boolean hitAccuracy=true,hitsTaken=true,longestCombo=true,wTapAccuracy=true;
        public boolean lostHealth=true,recoveredHealth=true,gapplesUsed=true,potionsUsed=true;
        public boolean bowAccuracy=true,rodAccuracy=true,eggsAndSnowballsUsed=true,pearlsUsed=true;
        public void borderThickness(float value){if(!Float.isFinite(value)||value<0.5f||value>3.0f)throw new IllegalArgumentException("borderThickness");borderThickness=value;}
        /** Scalar option values, separate from the coordinator's color-effect/profile codec. */
        public Map<String,Object> save(Kind kind){
            Map<String,Object> v=new LinkedHashMap<>();
            v.put("minimizeStats",minimizeStats);v.put("displayIcon",displayIcon);v.put("textShadow",textShadow);v.put("background",background);v.put("border",border);v.put("autoAlign",autoAlign);v.put("boldTitle",boldTitle);v.put("showTimePeriod",showTimePeriod);v.put("borderThickness",borderThickness);v.put("alignment",alignmentId(alignment));
            v.put("headingColor",headingColor);v.put("statColor",statColor);v.put("numberColor",numberColor);v.put("backgroundColor",backgroundColor);v.put("borderColor",borderColor);
            switch(kind){
                case MELEE->{v.put("hitAccuracy",hitAccuracy);v.put("hitsTaken",hitsTaken);v.put("longestCombo",longestCombo);v.put("wTapAccuracy",wTapAccuracy);}
                case HEALTH->{v.put("lostHealth",lostHealth);v.put("recoveredHealth",recoveredHealth);v.put("gapplesUsed",gapplesUsed);v.put("potionsUsed",potionsUsed);}
                case PROJECTILE->{v.put("bowAccuracy",bowAccuracy);v.put("rodAccuracy",rodAccuracy);v.put("eggsAndSnowballsUsed",eggsAndSnowballsUsed);v.put("pearlsUsed",pearlsUsed);v.put("dividerColor",dividerColor);}
            }
            return v;
        }
        public void load(Kind kind,Map<String,?> values){
            // Whitelist this child's keys so an unrelated child's fields cannot be loaded.
            for(String key:save(kind).keySet()){
                Object value=values.get(key);
                if(value instanceof Boolean b)switch(key){
                    case "minimizeStats"->minimizeStats=b;case "displayIcon"->displayIcon=b;case "textShadow"->textShadow=b;case "background"->background=b;case "border"->border=b;case "autoAlign"->autoAlign=b;case "boldTitle"->boldTitle=b;case "showTimePeriod"->showTimePeriod=b;
                    case "hitAccuracy"->hitAccuracy=b;case "hitsTaken"->hitsTaken=b;case "longestCombo"->longestCombo=b;case "wTapAccuracy"->wTapAccuracy=b;
                    case "lostHealth"->lostHealth=b;case "recoveredHealth"->recoveredHealth=b;case "gapplesUsed"->gapplesUsed=b;case "potionsUsed"->potionsUsed=b;
                    case "bowAccuracy"->bowAccuracy=b;case "rodAccuracy"->rodAccuracy=b;case "eggsAndSnowballsUsed"->eggsAndSnowballsUsed=b;case "pearlsUsed"->pearlsUsed=b;
                }
                else if(value instanceof Number n)switch(key){case "borderThickness"->borderThickness(n.floatValue());case "headingColor"->headingColor=n.intValue();case "statColor"->statColor=n.intValue();case "numberColor"->numberColor=n.intValue();case "backgroundColor"->backgroundColor=n.intValue();case "borderColor"->borderColor=n.intValue();case "dividerColor"->dividerColor=n.intValue();}
                else if(key.equals("alignment")&&value instanceof String id)for(TextAlignment a:TextAlignment.values())if(alignmentId(a).equals(id))alignment=a;
            }
        }
        private static String alignmentId(TextAlignment value){return switch(value){case LEFT->"alignLeft";case CENTER->"alignCenter";case RIGHT->"alignRight";};}
    }
    public record Pointer(boolean screenPresent,float x,float y) {}
    /** Unknown source predicates stay explicit: rod rendering and visibility use different tests. */
    public record Version(int sourceVersionCode,boolean sourceRodAccuracyPredicate) {}
    public record Segment(String text,int color,HudColor effect,float width) {}
    public record Row(List<Segment> segments,int padding,float width) {}
    public record Layout(HudPlacement placement,float panelWidth,float panelHeight,boolean minimized,List<Row> rows) {}
    public final class Child {
        public final Kind kind;
        public final Settings settings=new Settings();
        public final HudSettings position=new HudSettings();
        private final HudPositionState positionState;
        private boolean minimized=true;
        private float width,height;
        private float originX,originY;
        private Child(Kind kind){this.kind=kind;position.x=50;position.y=50;position.anchor=Anchor.TOP_RIGHT;positionState=new HudPositionState(position);}
        public Map<String,Object> savePosition(){return positionState.save(position);}
        public void loadPosition(Map<String,?> values){positionState.load(position,values);}
        public Map<String,Object> properties(){return positionState.properties(position);}
        public void resetOffsets(){positionState.resetOffsets(position);}
        public void scale(float scale){if(!Float.isFinite(scale)||scale<0.25f||scale>5.0f)throw new IllegalArgumentException("scale");position.scale=scale;}
        public Map<String,Object> saveOptions(){return settings.save(kind);}
        public void loadOptions(Map<String,?> values){settings.load(kind,values);}
        public boolean minimized(){return minimized;}
        public float width(){return width;}
        public float height(){return height;}
        public TextAlignment alignment(){return settings.autoAlign?switch(position.anchor){case TOP_LEFT,MIDDLE_LEFT,BOTTOM_LEFT->TextAlignment.LEFT;case TOP_RIGHT,MIDDLE_RIGHT,BOTTOM_RIGHT->TextAlignment.RIGHT;default->TextAlignment.CENTER;}:settings.alignment;}
        private boolean valid(Version version){return switch(kind){case MELEE->settings.hitAccuracy||settings.hitsTaken||settings.longestCombo||settings.wTapAccuracy;case HEALTH->settings.lostHealth||settings.recoveredHealth||settings.gapplesUsed||settings.potionsUsed;case PROJECTILE->settings.bowAccuracy||(version.sourceVersionCode()<=1&&settings.rodAccuracy)||settings.eggsAndSnowballsUsed||settings.pearlsUsed;};}
        private void dimensions(float panelWidth,float panelHeight){width=!settings.minimizeStats&&!settings.displayIcon?panelWidth:panelWidth+18.0f;height=panelHeight;}
        public List<Row> rows(Canvas canvas,Translations translations,Version version){
            PvpStatistics.Stats stats=statistics.select(timePeriod);
            List<Row> rows=new ArrayList<>();int headingPadding=alignment()==TextAlignment.RIGHT?4:0;
            String titleKey=switch(kind){case MELEE->"meleeInfo";case HEALTH->"healthInfo";case PROJECTILE->"projectileInfo";};
            String title=(settings.boldTitle?"\u00a7l":"")+translations.text(kind.id(),titleKey);
            if(settings.showTimePeriod)title+=" ("+translations.timePeriod(timePeriod)+")";
            if(kind!=Kind.MELEE||settings.hitAccuracy||settings.hitsTaken||settings.longestCombo||settings.wTapAccuracy)rows.add(row(headingPadding,segment(canvas,title,settings.headingColor,settings.headingEffect)));
            switch(kind){
                case MELEE->{
                    if(settings.hitAccuracy)add(rows,canvas,translations,"meleeAccuracy",stats,MELEE_ACCURACY);
                    if(settings.hitsTaken)add(rows,canvas,translations,"hitsTaken",stats,HITS_TAKEN);
                    if(settings.longestCombo)add(rows,canvas,translations,"longestCombo",stats,LONGEST_COMBO);
                    if(settings.wTapAccuracy)add(rows,canvas,translations,"wTapAccuracy",stats,WTAP_ACCURACY);
                }
                case HEALTH->{
                    if(settings.lostHealth)add(rows,canvas,translations,"lostHealth",stats,LOST_HEALTH);
                    if(settings.recoveredHealth)add(rows,canvas,translations,"regennedHealth",stats,RECOVERED_HEALTH);
                    if(settings.gapplesUsed)add(rows,canvas,translations,"gapplesUsed",stats,GAPPLES_USED);
                    if(settings.potionsUsed)add(rows,canvas,translations,"healthPotionsUsed",stats,POTIONS_USED);
                }
                case PROJECTILE->{
                    if(settings.bowAccuracy)add(rows,canvas,translations,"bowAccuracy",stats,BOW_ACCURACY);
                    if(version.sourceRodAccuracyPredicate()&&settings.rodAccuracy)add(rows,canvas,translations,"rodAccuracy",stats,ROD_ACCURACY);
                    if(settings.eggsAndSnowballsUsed)rows.add(row(0,label(canvas,translations,"eggs"),segment(canvas," / ",settings.dividerColor,settings.dividerEffect),label(canvas,translations,"snowballsUsed"),number(canvas,stats,EGGS_AND_SNOWBALLS_USED)));
                    if(settings.pearlsUsed)add(rows,canvas,translations,"pearlsUsed",stats,PEARLS_USED);
                }
            }
            return List.copyOf(rows);
        }
        private void add(List<Row> rows,Canvas c,Translations t,String key,PvpStatistics.Stats stats,PvpStatistics.Metric metric){rows.add(row(0,label(c,t,key),number(c,stats,metric)));}
        private Segment label(Canvas c,Translations t,String key){return segment(c,t.text(kind.id(),key),settings.statColor,settings.statEffect);}
        private Segment number(Canvas c,PvpStatistics.Stats s,PvpStatistics.Metric m){return segment(c,s.value(m).formatted(),settings.numberColor,settings.numberEffect);}
        public Layout render(Canvas canvas,Translations translations,Version version,Pointer pointer,int viewportWidth,int viewportHeight,HudRenderGate.Frame frame){
            if(!HudRenderGate.moduleAllowed(frame,enabled&&position.enabled,false,false))return null;
            if(!valid(version)){dimensions(0,0);return null;}
            List<Row> rows=rows(canvas,translations,version);
            if(!HudRenderGate.rendererAllowed(frame,true,!rows.isEmpty()))return null;
            HudPlacement placement=HudPlacement.calculate(position.anchor,viewportWidth,viewportHeight,width,height,position.x,position.y,position.scale);
            double storedX=placement.x(),storedY=placement.y();
            if(position.positionGridFactor>0){double factor=position.positionGridFactor;storedX=Math.round(storedX*factor)/factor;storedY=Math.round(storedY*factor)/factor;placement=new HudPlacement((float)storedX,(float)storedY,position.scale,width,height);}
            float panelWidth=6;int panelHeight=6;
            for(Row row:rows){panelHeight+=(int)10.0f;float candidate=6.0f+row.width();if(candidate>panelWidth)panelWidth=candidate;}
            dimensions(panelWidth,panelHeight);
            float x=placement.x(),y=placement.y(),scale=position.scale;originX=x;originY=y;
            // The source stores screen origin as double before casting painter coordinates.
            double sx=storedX*scale,sy=storedY*scale;
            TextAlignment align=alignment();float iconOffset=align==TextAlignment.RIGHT?panelWidth:0;
            boolean onIcon=pointer.screenPresent()&&pointer.x()>sx+iconOffset*scale&&pointer.x()<sx+18.0f*scale+iconOffset*scale&&pointer.y()>sy&&pointer.y()<sy+18.0f*scale;
            if(minimized)minimized=!onIcon;
            else if(!onIcon){
                if((align==TextAlignment.LEFT||align==TextAlignment.CENTER)&&pointer.x()<sx+18.0f*scale)minimized=true;
                else if(align==TextAlignment.RIGHT&&pointer.x()>sx+iconOffset*scale)minimized=true;
                else minimized=!(pointer.screenPresent()&&pointer.x()>sx&&pointer.y()>sy&&pointer.x()<sx+width&&pointer.y()<sy+height);
            }
            if(!settings.minimizeStats)minimized=false;
            canvas.push(0,0,scale);
            try{
                if(settings.minimizeStats||settings.displayIcon){if(settings.background)background(canvas,x+iconOffset,y,18,18);canvas.icon(iconGeometry(kind.icon(),x+iconOffset,y,canvas.hudDepth()));}
                if(!minimized){float panelX=x+((settings.minimizeStats||settings.displayIcon)&&(align==TextAlignment.LEFT||align==TextAlignment.CENTER)?18:0);panel(canvas,panelX,y,panelWidth,panelHeight,align,rows);}
            }finally{canvas.pop();}
            return new Layout(new HudPlacement(x,y,scale,width,height),panelWidth,panelHeight,minimized,rows);
        }
        private void panel(Canvas canvas,float x,float y,float w,float h,TextAlignment align,List<Row> rows){
            if(settings.background){background(canvas,x,y,w,h);if(settings.border)border(canvas,x,y,w,h);}
            float rowY=y+3.0f;
            for(Row row:rows){float rowX=switch(align){case LEFT->x+3.0f+row.padding();case CENTER->x+3.0f+(w-6.0f)/2.0f-row.width()/2.0f+row.padding()/2;case RIGHT->x+3.0f+(w-6.0f)-row.width();};
                for(Segment segment:row.segments()){drawText(canvas,segment,rowX,rowY,settings.textShadow);rowX+=segment.width();}
                rowY+=10.0f;
            }
        }
        private void background(Canvas canvas,float x,float y,float w,float h){int left=sample(settings.backgroundEffect,settings.backgroundColor,(x+w)+y),right=sample(settings.backgroundEffect,settings.backgroundColor,x+(y+w));canvas.gradient(x,y,w,h,left,right,right,left);}
        private void border(Canvas canvas,float x,float y,float w,float h){
            float t=settings.borderThickness*2.0f;
            if(settings.borderEffect==null||!settings.borderEffect.animated()){
                int c=sample(settings.borderEffect,settings.borderColor,x+y);
                canvas.fill(x-t,y-t,w+t*2,t,c);canvas.fill(x-t,y+h,w+t*2,t,c);canvas.fill(x-t,y,t,h,c);canvas.fill(x+w,y,t,h,c);
            }else{
                float b=settings.borderThickness;
                // m_12805 samples the whole child bounds, including the reserved icon width.
                int tl=settings.borderEffect.at((originX-b)+(originY+height+b)),tr=settings.borderEffect.at((originX+width+b)+(originY+height+b)),br=settings.borderEffect.at((originX+width+b)+(originY-b)),bl=settings.borderEffect.at((originX-b)+(originY-b));
                quad(canvas,x-t,y-t,w+t*2,t,x,y,w,h,tl,tr,br,bl);quad(canvas,x-t,y+h,w+t*2,t,x,y,w,h,tl,tr,br,bl);quad(canvas,x-t,y,t,h,x,y,w,h,tl,tr,br,bl);quad(canvas,x+w,y,t,h,x,y,w,h,tl,tr,br,bl);
            }
        }
    }
    private final PvpStatistics statistics;
    private boolean enabled;
    public TimePeriod timePeriod=TimePeriod.SESSION;
    public boolean resetOnWorldChange;
    public final Child melee=new Child(Kind.MELEE),health=new Child(Kind.HEALTH),projectile=new Child(Kind.PROJECTILE);
    public PvpInfo(PvpStatistics statistics){this.statistics=Objects.requireNonNull(statistics);}
    public boolean isEnabled(){return enabled;}
    public void setEnabled(boolean enabled){this.enabled=enabled;}
    public List<Child> children(){return List.of(melee,health,projectile);}
    public PvpStatistics statistics(){return statistics;}
    public boolean resetOnWorldChangeOptionDisabled(){return timePeriod!=TimePeriod.SESSION;}
    public Map<String,Object> saveOptions(){return Map.of("timePeriod",timePeriod.id,"resetOnWorldChange",resetOnWorldChange);}
    public void loadOptions(Map<String,?> values){if(values.get("timePeriod") instanceof String id)for(TimePeriod p:TimePeriod.values())if(p.id.equals(id))timePeriod=p;if(values.get("resetOnWorldChange") instanceof Boolean b)resetOnWorldChange=b;}
    public void worldChanged(){if(enabled&&resetOnWorldChange)statistics.resetSession();}
    public boolean resetSession(){statistics.resetSession();return true;}
    private static Segment segment(Canvas canvas,String text,int color,HudColor effect){return new Segment(text,color,effect,canvas.textWidth(text));}
    private static Row row(int padding,Segment... segments){float width=0;for(Segment s:segments)width+=s.width();return new Row(List.of(segments),padding,width+padding);}
    private static int sample(HudColor effect,int fallback,float coordinate){return effect==null?fallback:effect.at(coordinate);}
    private static int alpha(int color){return (color>>>24)<4?color&0xffffff|4<<24:color;}
    private static void drawText(Canvas canvas,Segment s,float x,float y,boolean shadow){
        if(s.effect()==null||!s.effect().animated()){canvas.drawText(s.text(),x,y,alpha(sample(s.effect(),s.color(),x+y)),shadow);return;}
        String plain=s.text().replaceAll("(?i)§[0-9A-FK-OR]","");
        for(char c:plain.toCharArray()){x=canvas.drawText(String.valueOf(c),x,y,alpha(s.effect().at(x+y)),shadow);if(shadow)x--;}
    }
    private static void quad(Canvas c,float x,float y,float w,float h,float bx,float by,float bw,float bh,int tl,int tr,int br,int bl){c.gradient(x,y,w,h,bilinear(tl,tr,br,bl,(x-bx)/bw,(y-by)/bh),bilinear(tl,tr,br,bl,(x+w-bx)/bw,(y-by)/bh),bilinear(tl,tr,br,bl,(x+w-bx)/bw,(y+h-by)/bh),bilinear(tl,tr,br,bl,(x-bx)/bw,(y+h-by)/bh));}
    private static int bilinear(int tl,int tr,int br,int bl,float x,float y){return lerp(lerp(tl,tr,x),lerp(bl,br,x),y);}
    private static int lerp(int start,int end,float amount){int result=0;for(int shift=0;shift<32;shift+=8){float a=(start>>>shift&255)*0.003921569f,b=(end>>>shift&255)*0.003921569f;float value=amount>=1?b:amount<=0?a:a+(b-a)*amount;result|=((int)(value*255.0f+0.5f)&255)<<shift;}return result;}
}
