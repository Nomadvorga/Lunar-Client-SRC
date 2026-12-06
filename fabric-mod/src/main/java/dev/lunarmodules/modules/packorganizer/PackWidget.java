package dev.lunarmodules.modules.packorganizer;

import java.util.function.BooleanSupplier;

/** Pack-local C_02028 geometry. Assignment and ratio-observation order matters. */
abstract class PackWidget {
    protected final SettingControl.Context context;
    protected float x,y,width,height;
    protected boolean positioned;
    protected BooleanSupplier enabled=()->true;
    PackWidget(SettingControl.Context context){this.context=context;}
    public float x(){return x;} public float y(){return y;} public float width(){return width;}
    public float boxHeight(){return height;} public boolean positioned(){return positioned;}
    public void enabled(BooleanSupplier value){enabled=value;}
    protected float round(float value){float ratio=context.pixelRatio();return Math.round(value*ratio)/ratio;}
    public void layout(float x,float y,float width,float height){this.x=round(x);this.y=round(y);this.width=width;this.height=height;positioned=true;}
    public boolean hit(float mouseX,float mouseY){return enabled.getAsBoolean()&&mouseX>x&&mouseX<x+width&&mouseY>y&&mouseY<y+height;}
}
