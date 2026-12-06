package dev.lunarmodules.modules.hypixelbedwars;

import dev.lunarmodules.core.*;
import java.util.*;
import static dev.lunarmodules.modules.hypixelbedwars.Hud.*;

/** HeightLimitChild including bytecode-recovered callback receiver. */
public final class Height {
    public static final String ID="HYPIXEL_BEDWARS_HEIGHT_LIMIT_CHILD";
    public enum Style { CLASSIC, COMPACT }
    public static final class Settings extends Options {
        public boolean darkenBlocksAtLimit=true,heightLimitOverlay=true,showTitle=true,mapName=true,heightLimit=true,distanceToHeightLimit=true,autoColorDistance=true;
        public Style style=Style.CLASSIC;
        public int red=-43691,gold=-22016,yellow=-22016;
    }
    public final Settings options=new Settings();
    public final Position position=new Position(0,140,Anchor.TOP_RIGHT);
    private final HypixelBedwars parent;
    public String mapName;
    public int buildHeight=-1;
    Height(HypixelBedwars parent){this.parent=parent;}
    public int limit(){return options.darkenBlocksAtLimit?buildHeight:-1;}
    public void darken(boolean value){options.darkenBlocksAtLimit=value;parent.settingsChanged();}
    public void enabled(boolean value){options.enabled=value;parent.settingsChanged();}
    public void location(HypixelBedwars.Location location){mapName=null;buildHeight=-1;if(parent.hypixel){if(location!=null&&location.gametype().equalsIgnoreCase("BEDWARS")&&location.map()!=null){String key=location.map().toLowerCase(Locale.ROOT).replace(" ","_");if(parent.buildHeights!=null&&parent.buildHeights.containsKey(key)){String s=key.replace('_',' ').toLowerCase(Locale.getDefault());StringBuilder out=new StringBuilder();boolean start=true;for(char c:s.toCharArray()){out.append(start?Character.toTitleCase(c):c);start=Character.isWhitespace(c);}mapName=out.toString();buildHeight=(int)Json.number(parent.buildHeights.get(key));}}if(buildHeight<=0)buildHeight=-1;}}
    public List<Line> lines(boolean preview,Double playerY){if(playerY==null)return null;String name=mapName;int max=buildHeight,distance=max-playerY.intValue();if(distance<0)distance=0;if(preview&&name==null)name="Lighthouse";if(preview&&max<=0){max=110;distance=27;}boolean map=options.mapName&&name!=null,height=options.heightLimit&&max>0,dist=options.distanceToHeightLimit&&max>0;if(!map&&!height&&!dist)return null;int color=options.numberColor;String key="numberColor";if(options.autoColorDistance){if(distance<=5){color=options.red;key="red";}else if(distance<=10){color=options.gold;key="gold";}else if(distance<=15){color=options.yellow;key="yellow";}}
        Align align=alignment(options,position);int titlePad=align==Align.RIGHT?4:0,bodyPad=align==Align.LEFT?4:0;List<Line> out=new ArrayList<>();
        if(options.style==Style.CLASSIC){if(options.showTitle)out.add(new Line(titlePad,text("\u00a7lHeight Limit","titleColor",options.titleColor,options)));if(map)out.add(line(bodyPad,"Map: ",name));if(height)out.add(line(bodyPad,"Height Limit: ",""+max));if(dist)out.add(new Line(bodyPad,text("Distance: ","textColor",options.textColor,options),text(""+distance,key,color,options)));}
        else{if(map)out.add(new Line(bodyPad,text("\u00a7l"+name,"titleColor",options.titleColor,options)));if(height&&dist)out.add(new Line(titlePad,text("Y: ","textColor",options.textColor,options),text(""+max,"numberColor",options.numberColor,options),text(" \u00a77(\u00a7r"+distance+"\u00a77)",key,color,options)));else if(height)out.add(line(titlePad,"Y: ",""+max));else out.add(new Line(titlePad,text("Dist: ","textColor",options.textColor,options),text(""+distance,key,color,options)));}
        return out;
    }
    private Line line(int pad,String label,String value){return new Line(pad,text(label,"textColor",options.textColor,options),text(value,"numberColor",options.numberColor,options));}
    public HudPlacement render(Canvas c,int width,int height,boolean preview,Double playerY,boolean dispatcherGate){if(!parent.gate(options.enabled,dispatcherGate))return null;if(!parent.bedwars||!options.heightLimitOverlay){position.size(0,0);return null;}return composite(c,options,position,lines(preview,playerY),width,height);}
}
