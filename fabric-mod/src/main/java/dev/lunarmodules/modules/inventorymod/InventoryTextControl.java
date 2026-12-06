package dev.lunarmodules.modules.inventorymod;

import java.util.function.*;
import static dev.lunarmodules.modules.inventorymod.InventoryControls.*;

/** C_02081 active/get/set callbacks; keeps display text separate from the field. */
public final class InventoryTextControl {
    private final Context context;private final InventoryTextField field;private BooleanSupplier requested=()->false,allowed=()->true;private Consumer<Boolean> activeChanged=value->{};private Supplier<String> current=()->"";private Consumer<String> changed=value->{};private MouseAction extra;private String text,resetText="/Command";private boolean active;private float x,y,width,height;
    public InventoryTextControl(Context context,String text){this.context=context;this.text=text;field=new InventoryTextField(context,Font.F07357,"",544831865,1081702777);}
    public InventoryTextField field(){return field;}public String text(){return text;}public void text(String value){text=value;}public boolean active(){return active;}public void active(boolean value){field.editing(value);active=value;}public void requested(BooleanSupplier value){requested=value;}public boolean requested(){return requested.getAsBoolean();}public void allowed(BooleanSupplier value){allowed=value;}public void onActive(Consumer<Boolean> value){activeChanged=value;}public void onText(Consumer<String> value){changed=value;}public void current(Supplier<String> value){current=value;}public void resetText(String value){resetText=value;}public void onPress(MouseAction value){extra=value;}public void notifyActive(boolean value){activeChanged.accept(value);}
    public void x(float value){field.x(value);float scale=context.port().scale();x=Math.round(value*scale)/scale;}public void width(float value){field.width(value);width=value;}
    public void layout(float x,float y,float width,float height){float scale=context.port().scale();this.x=Math.round(x*scale)/scale;scale=context.port().scale();this.y=Math.round(y*scale)/scale;this.width=width;this.height=height;field.layout(x,y,width,height);}
    public boolean hover(float mx,float my){return mx>x&&mx<x+width&&my>y&&my<y+height;}
    public float x(){return x;}public float y(){return y;}public float width(){return width;}public float height(){return height;}
    private void focus(float mx,float my,int button,boolean over){if(over)field.press(mx,my,button);else field.editing(false);activeChanged.accept(field.editing());context.port().repeatKeys(requested.getAsBoolean());text=current.get();active(requested.getAsBoolean());}
    public boolean release(float mx,float my,int button){if(active){boolean over=field.hover(mx,my);focus(mx,my,button,over);return over;}return field.release(mx,my,button);}
    public boolean press(float mx,float my,int button){if(hover(mx,my)&&button==1){field.editing(false);activeChanged.accept(false);changed.accept(resetText);text=current.get();active(requested.getAsBoolean());context.port().repeatKeys(requested.getAsBoolean());return true;}if(hover(mx,my)&&allowed.getAsBoolean()){focus(mx,my,button,true);if(extra!=null)extra.accept(mx,my,button);return true;}return false;}
    public void update(){if(active&&!requested.getAsBoolean()){context.port().repeatKeys(false);active(false);}String next=current.get();if(!field.text().equals(next)){field.set(next);field.scroll(0);}field.update();}
    public void key(char character,Input.Key key){if(requested.getAsBoolean()){if(key!=Input.Key.KEY_ESCAPE&&key!=Input.Key.KEY_RETURN){field.key(character,key);changed.accept(field.text());}else{context.port().repeatKeys(false);activeChanged.accept(false);active(false);field.editing(false);}}}
    public void paint(){field.paint();}
    public void paint(float mx,float my){field.paint(mx,my);}
}
