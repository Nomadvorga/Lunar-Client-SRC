package dev.lunarmodules.modules.packorganizer;

import java.util.Map;

/** C_04294: transient scroll/reset state and sparse panelIndex profile value. */
public final class PanelState implements ProfileLifecycle.Component {
    private float firstScroll,secondScroll;
    private int index;
    private boolean reset;
    public float firstScroll(){return firstScroll;}
    public void firstScroll(float value){firstScroll=value;}
    public float secondScroll(){return secondScroll;}
    public void secondScroll(float value){secondScroll=value;}
    public int index(){return index;}
    public void index(int value){index=value;}
    public boolean reset(){return reset;}
    public void reset(boolean value){reset=value;}
    public int priority(){return 1000;}
    public void load(Map<String,?> input){Object value=input.get("panelIndex");index=value==null?0:ProfileValues.intValue(value);}
    public void save(Map<String,Object> output){if(index!=0)output.put("panelIndex",index);}
}
