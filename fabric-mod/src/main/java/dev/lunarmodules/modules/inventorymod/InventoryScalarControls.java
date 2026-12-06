package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import static dev.lunarmodules.modules.inventorymod.InventoryControls.*;

/** Local numeric C_02094/99, key C_02063 and enum C_02058/59 orchestration. */
public final class InventoryScalarControls {
    private InventoryScalarControls(){}
    static boolean hit(float mx,float my,float x,float y,float w,float h){return mx>x&&mx<x+w&&my>y&&my<y+h;}
    public static final class Slider {
        private final Context context;private final Options.Value<?> value;private final Animation animation;
        private double previous;private Number target;private int oldAlpha,alpha;private boolean dragging;private float x,y,width,height;
        public Slider(Context context,Options.Value<?> value){this.context=context;this.value=value;Objects.requireNonNull(value.range(),"numeric range");animation=new Animation(context.port()::millis,500,1,true);previous=((Number)value.get()).doubleValue();target=(Number)value.get();}
        public void layout(float x,float y,float width,float height){float scale=context.port().scale();this.x=Math.round((x+4)*scale)/scale;scale=context.port().scale();this.y=Math.round(y*scale)/scale;this.width=width-8;this.height=height;}
        public boolean hover(float mx,float my){return hit(mx,my,x,y,width,height);}public boolean press(){dragging=true;return true;}
        public boolean dragging(){return context.port().mouseDown(0)&&dragging;}
        public void update(){oldAlpha=alpha;alpha+=dragging?40:-40;if(alpha<0)alpha=0;if(alpha>255)alpha=255;}
        private float track(){return width-height/3*2;}private float inset(){return (width-track())/2;}
        private void retarget(){float t=animation.value(),oldT=t;if(animation.finished()){animation.start();previous=target.doubleValue();target=(Number)value.get();}else{if(t>0.5F){animation.elapsed(250);t=0.5F;}double interpolated=previous+(target.doubleValue()-previous)*oldT;previous=(interpolated-((Number)value.get()).doubleValue()*t)/(1-t);target=(Number)value.get();}}
        public void paint(float mx,float my){Port p=context.port();boolean held=dragging();float inset=inset();if(!held)dragging=false;else{float min=value.range().min().floatValue(),max=value.range().max().floatValue(),ratio=(mx-x-inset)/track();double step=0.01;float next;if(ratio<=0.01)next=min;else if(ratio>=0.99)next=max;else{next=min+ratio*(max-min);if(p.down(Input.Key.KEY_LSHIFT)||p.down(Input.Key.KEY_RSHIFT)){double magnitude=Math.log10(max-min)+0.001;if(magnitude<0)magnitude=0;step=Math.pow(10,(int)magnitude)/10;}}value.setNumber(Math.round(next/step)*step);}
            if(Math.abs(((Number)value.get()).doubleValue()-target.doubleValue())>0.01F)retarget();
            float min=value.range().min().floatValue(),max=value.range().max().floatValue(),number=((Number)value.get()).floatValue(),ratio=(number-min)/(max-min),position=track()*ratio;
            if(animation.active()){float from=(float)(previous-min)/(max-min),toPosition=track()*ratio,fromPosition=track()*from;position=fromPosition-(fromPosition-toPosition)*animation.value();}
            float thick=height/4;p.rectangle(x+inset,y+height/2-thick/2,track(),thick,-15066341);int fade=(int)(oldAlpha+(alpha-oldAlpha)*p.partialTick());if(fade>50)ticks(fade,min,max);
            float radius=height/3;p.circle(x+position+inset,y+height/2,radius,-11561732);p.ring(x+position+inset,y+height/2,radius,radius-1,1,1,1,620756991);
        }
        private void ticks(int color,float min,float max){int count=1,sub=0;if(Math.round((max-min)*100)%100==0){if(value.range().subdivisions()>=2){count=Math.round(max-min);sub=value.range().subdivisions();}else if(value.integral())count=Math.round(max-min);}if(count>20)count=1;float inset=inset();for(int tick=0;tick<=count;tick++){float step=track()/count,at=inset+tick*step;tick(at,height/4+2,color);for(int small=1;small<sub;small++)tick(at+step*small/sub,height/4,color);}}
        private void tick(float at,float thick,int color){if(!(thick<=0))context.port().rectangle(x+at,y+height/2-thick/2,1,thick,color<<24|3684416);}
    }
    public static final class Numeric extends Control {
        private final Options.Value<?> value;private final Slider slider;private final InventoryTextControl editor;private final boolean hasReset;private final IconButton resetButton;private boolean editable=true;private float editWidth=16,editHeight;
        public Numeric(Context context,Options.Value<?> value,Control parent){this(context,value,parent,true);}
        public Numeric(Context context,Options.Value<?> value,Control parent,boolean hasReset){super(context,value,parent);this.value=value;this.hasReset=hasReset;slider=new Slider(context,value);resetButton=hasReset?new IconButton(context,"resetToDefaults","lunar:icons/settings/reset-18x18.png"):null;editor=new InventoryTextControl(context,value.numberText());editor.current(editor::text);editor.onText(this::changed);editor.onActive(active->{if(!active)commit();});pressAction=this::click;releaseAction=(mx,my,button)->{if(editable&&editor.active()&&!editHover(mx,my)){editor.requested(()->false);editor.notifyActive(false);}return false;};}
        public Slider slider(){return slider;}public InventoryTextControl editor(){return editor;}public String text(){return editor.text();}public void text(String text){editor.text(text);changed(text);}public void editable(boolean value){editable=value;}
        private void changed(String text){int dot=text.indexOf('.');if(dot>=0&&text.indexOf('.',dot+1)>=0)return;String next=(text.startsWith("-")?"-":"")+text.replaceAll("[^0-9.]","");next=trim(context.port(),Font.F07357,next,50);editor.text(next);resize();}
        private void commit(){try{value.setNumber(Double.parseDouble(editor.text()));}catch(NumberFormatException ignored){}}
        private boolean editHover(float mx,float my){return editor.hover(mx,my);}
        private boolean click(float mx,float my,int button){if(slider.hover(mx,my))return slider.press();if(hasReset&&resetButton.hover(mx,my)){reset();return true;}if(editable&&editor.active()){if(editHover(mx,my)){editor.press(mx,my,button);return true;}editor.requested(()->false);editor.notifyActive(false);return true;}if(editable&&editHover(mx,my)&&!editor.active()){editor.text(value.numberText());editor.notifyActive(true);editor.requested(()->true);editor.active(true);return true;}return false;}
        @Override public void layout(float x,float y,float width){super.layout(x,y,width+8);float name=context.port().textWidth(Font.F13898,context.labels().name(option)),sliderWidth=width-width/3,start=x+width/3;if(sliderWidth>width-(name+15)){sliderWidth=width-(name+15);start=x+name+5;}slider.layout(start,y,sliderWidth-(hasReset?10:0),boxHeight);if(hasReset)resetButton.layout(x+width-9,y+3,8,8);editHeight=Math.min((int)boxHeight,12);editor.layout(start-20,y+(boxHeight-editHeight)/2,16,editHeight);resize();}
        private void resize(){editWidth=context.port().textWidth(Font.F07357,editor.text())+12;if(editWidth<16)editWidth=16;if(editWidth>60)editWidth=60;editor.width(editWidth);editor.x(x+width/3-4-editWidth);editor.field().scroll(0);}
        @Override public float height(){return option.hidden()?0:14;}@Override public boolean half(){return false;}
        @Override public void update(){editor.update();slider.update();if(editor.active()&&!editor.requested()){context.port().repeatKeys(false);editor.active(false);}}
        @Override public void key(char character,Input.Key key){editor.key(character,key);}
        @Override public boolean editing(){return editor.active();}
        @Override public void paint(float mx,float my,boolean hovered){Port p=context.port();p.text(Font.F13898,context.labels().name(option),x,y+1.5F,-4079426,false);if(editable&&editor.active())editor.paint(mx,my);else{String text=value.numberText();p.text(Font.F13891,text,x+width/3-8-p.textWidth(Font.F13891,text),y+boxHeight/2-p.fontHeight(Font.F13891)/2-2,-1879048193,false);}slider.paint(mx,my);if(hasReset&&!option.isDefault())resetButton.paint(mx,my,hovered);}
    }
    public static final class Key extends Control {
        private final Options.Value<Input.Binding> value;private final HoverColor buttonFill,buttonBorder;private final IconButton resetButton;private boolean editing;private Input.Key pending;private String name,text;private float buttonX,buttonY;private boolean buttonLaidOut;
        public Key(Context context,Options.Value<Input.Binding> value,Control parent){super(context,value,parent);this.value=value;name=context.labels().name(option);text=bindingText(value.get());buttonFill=new HoverColor(context,1076176165,1076176165);buttonBorder=new HoverColor(context,553648127,1174405119);resetButton=new IconButton(context,"resetToDefaults","lunar:icons/settings/reset-18x18.png");pressAction=this::click;}
        private boolean buttonHover(float mx,float my){return buttonLaidOut&&hit(mx,my,buttonX,buttonY,70,12);}private boolean resetHover(float mx,float my){return resetButton.hover(mx,my);}
        private void set(Input.Key key,boolean shift,boolean alt,boolean ctrl){value.set(new Input.Binding(alt,shift,ctrl,key));}
        private boolean click(float mx,float my,int button){if((button==4||button==5||button==3||button==2)&&editing){editing=false;set(Input.Key.fromMouse(button),false,false,false);text=value.get().key().displayName();return true;}if(resetHover(mx,my)){editing=false;reset();text=bindingText(value.get());return true;}if(!buttonHover(mx,my))return false;if(button==1&&!editing){set(Input.Key.KEY_NONE,false,false,false);text=value.get().key().displayName();}else{editing=!editing;text=editing?"?":bindingText(value.get());}return true;}
        private boolean down(Input.Key key){Port p=context.port();if(p.down(Input.Key.KEY_LSHIFT))return key==Input.Key.KEY_LSHIFT;if(p.control())return key==Input.Key.KEY_LCONTROL;return p.down(Input.Key.KEY_LMENU)?key==Input.Key.KEY_LMENU:p.down(key);}
        @Override public void update(){if(pending!=null&&editing&&!down(pending)){set(pending,false,false,false);editing=false;pending=null;text=value.get().key().displayName();}}
        @Override public void key(char character,Input.Key key){if(editing){if(key==Input.Key.KEY_ESCAPE){set(Input.Key.KEY_NONE,false,false,false);editing=false;pending=null;text=value.get().key().displayName();return;}if(key==Input.Key.KEY_LSHIFT||key==Input.Key.KEY_LCONTROL||key==Input.Key.KEY_LMENU){pending=key;return;}set(key,down(Input.Key.KEY_LSHIFT),down(Input.Key.KEY_LMENU),down(Input.Key.KEY_LCONTROL));editing=false;pending=null;text=bindingText(value.get());}}
        @Override public float height(){return option.hidden()?0:14;}@Override public boolean half(){return false;}@Override public boolean editing(){return editing;}@Override public boolean hover(float mx,float my){return super.hover(mx,my)||editing;}
        @Override public boolean tooltipHover(float mx,float my){return super.tooltipHover(mx,my)&&!buttonHover(mx,my)&&!resetHover(mx,my);}
        public void name(String value){name=value;}public String text(){return text;}
        /** C_01981 observes the inner button, independently of row/editing hover. */
        public boolean clashTooltipHover(float mx,float my){return buttonHover(mx,my);}
        /** Inherited C_02103 tooltip; caller supplies screen-space draw coordinates. */
        public void clashTooltip(float mx,float my){
            if(!value.get().key().equals(Input.Key.KEY_NONE)){
                Set<Input.KeyClash> members=value.keyClashes();
                if(members!=null&&!members.isEmpty()){
                    String label=context.labels().component("clashesWith","\u00a7c"+value.keyClashLabels(members));Port p=context.port();float measured=p.textWidth(Font.F13892,label);
                    p.rounded(mx+8,my+6,measured+10,14,4,-1879048192);p.text(Font.F13892,label,mx+12.5F,my+9,-1,false);
                }
            }
        }
        @Override public void paint(float mx,float my,boolean hovered){Port p=context.port();p.text(Font.F13898,name,x,y+1.5F,-4079426,false);buttonX=snap(x+width-82);buttonY=snap(y+2);buttonLaidOut=true;int fill=buttonFill.value(hovered&&buttonHover(mx,my)),border=buttonBorder.value(hovered&&buttonHover(mx,my));chrome(p,buttonX,buttonY,70,12,4,fill,553648127,border);p.push();p.translate(0,0,10);boolean clipped=p.clipped();int[] clip=null;if(clipped)clip=p.suspendClip();if(clipped)p.restoreClip(clip);p.pop();buttonBorder.value(hovered&&buttonHover(mx,my));float fontHeight=p.fontHeight(Font.F07357);String shown=context.labels().component(text).toUpperCase().replace(""," ").trim();int textFill=!editing&&!value.keyUnique()?-2538942:-4275267;p.textEnd(Font.F07357,shown,buttonX+36-p.textWidth(Font.F07357,shown)/2,buttonY+6-fontHeight+1,536870912);p.textEnd(Font.F07357,shown,buttonX+35-p.textWidth(Font.F07357,shown)/2,buttonY+6-fontHeight,textFill);if(!option.isDefault()){resetButton.layout(x+width-9,y+3,8,8);resetButton.paint(mx,my,hovered);}}
    }
    public static String bindingText(Input.Binding binding){return (binding.control()?"CTRL + ":binding.alt()?"ALT + ":binding.shift()?"SHIFT + ":"")+binding.key().displayName();}
    public static final class Enumeration extends Control {
        private final Options.Value<?> value;private final Object[] constants;private final HoverColor leftColor,rightColor;private final IconButton resetButton;private float leftX,leftY,rightX,rightY;private boolean leftLaidOut,rightLaidOut;
        /** Explicit compact C_02059 path, used inside C_02064. */
        public Enumeration(Context context,Options.Value<?> value,Control parent){this(context,value,parent,false);}
        /** C_02723's factory selects C_02058 irrespective of its uiType metadata. */
        public Enumeration(Context context,Options.Value<?> value,Control parent,boolean hasReset){super(context,value,parent);this.value=value;leftColor=new HoverColor(context,0,-1);rightColor=new HoverColor(context,0,-1);resetButton=hasReset?new IconButton(context,"resetToDefaults","lunar:icons/settings/reset-18x18.png"):null;constants=value.get().getClass().getEnumConstants();int count=constants.length;pressAction=(mx,my,button)->{if(leftLaidOut&&hit(mx,my,leftX,leftY,13,13)){int ordinal=((Enum<?>)value.get()).ordinal();assign(constants[ordinal-1<0?count-1:ordinal-1]);return true;}if(rightLaidOut&&hit(mx,my,rightX,rightY,13,13)){int ordinal=((Enum<?>)value.get()).ordinal();assign(constants[ordinal+1>=count?0:ordinal+1]);return true;}if(resetButton!=null&&resetButton.hover(mx,my)){reset();return true;}return false;};}
        @SuppressWarnings({"rawtypes","unchecked"}) private void assign(Object next){((Options.Value)value).set(next);}
        @Override public void layout(float x,float y,float width){super.layout(x,y,width);leftX=snap(x+width-(resetButton==null?60:115));leftY=snap(y);leftLaidOut=true;rightX=snap(x+width-(resetButton==null?22:30));rightY=snap(y);rightLaidOut=true;if(resetButton!=null)resetButton.layout(x+width-9,y+3,8,8);}
        @Override public float height(){return option.hidden()?0:14;}@Override public boolean half(){return false;}
        @Override public boolean tooltipHover(float mx,float my){return resetButton==null?super.tooltipHover(mx,my):hover(mx,my)&&mx<leftX-5;}
        @Override public void paint(float mx,float my,boolean hovered){Port p=context.port();p.text(resetButton==null?Font.F13896:Font.F13898,context.labels().name(option),x,y+1.5F,-4079426,false);arrow(p,leftX,leftY,"left",leftColor,mx,my,hovered);arrow(p,rightX,rightY,"right",rightColor,mx,my,hovered);if(resetButton!=null&&!option.isDefault())resetButton.paint(mx,my,hovered);p.text(Font.F13901,value.get().toString(),x+width-(resetButton==null?34:64),y+2.5F,-1346256706,true);}
        private void arrow(Port p,float x,float y,String direction,HoverColor color,float mx,float my,boolean hovered){p.rectangle(x,y,13,13,100876083);int alpha=(128+(int)(color.value(hovered&&hit(mx,my,x,y,13,13))*0.5F)&255)<<24;p.texture("lunar:icons/settings/arrow-"+direction+"-18x18.png",x+2.25F,y+2.25F,9,9,alpha|65535);}
    }
    static String trim(Port p,Font font,String text,float width){return trim(p,font,text,width,false);}
    /** C_02042.m_09497's per-character measurements, strict loop bound and
     * formatting-state changes, including reverse traversal. */
    static String trim(Port p,Font font,String text,float width,boolean reverse){StringBuilder result=new StringBuilder();float used=0;int start=reverse?text.length()-1:0,step=reverse?-1:1;boolean format=false,bold=false;for(int at=start;at>=0&&at<text.length()&&used<width;at+=step){char c=text.charAt(at);double measured=p.textWidth(font,String.valueOf(c));if(format){format=false;if(c=='l'||c=='L')bold=true;else if(c=='r'||c=='R')bold=false;}else if(measured<0)format=true;else{used=(float)(used+measured);if(bold)used++;}if(used>width)break;if(reverse)result.insert(0,c);else result.append(c);}return result.toString();}
}
