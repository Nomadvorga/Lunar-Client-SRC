package dev.lunarmodules.modules.inventorymod;

import java.util.List;
import java.util.Objects;

/** Actual game input, item/component and font observations used by the owned UI.
 * No layout, event dispatch, iteration or frame-finalization callback crosses this boundary. */
public final class SearchRuntime {
    public interface Input {
        default boolean mouseButtonDown(int button){throw new UnsupportedOperationException("native mouse button observation");}
        default boolean shiftDown(){throw new UnsupportedOperationException("native shift key observation");}
        default long systemTime(){throw new UnsupportedOperationException("native system-time observation");}
        default Object currentScreen(){throw new UnsupportedOperationException("native current-screen observation");}
    }
    public interface Components {
        List<?> tooltip(Object item);
        String legacy(Object component);
        float width(Object component);
        SearchEvents.TooltipPart tooltipPart(Object component);
    }
    public final int version;
    public final int scaledWidth,scaledHeight;
    public final double screenWidth,screenHeight,guiScale;
    public final Input input;
    public final Components components;
    public final SearchEvents events;
    public SearchRuntime(int version,int scaledWidth,int scaledHeight,double screenWidth,double screenHeight,double guiScale,Input input,Components components,SearchEvents events){
        this.version=version;this.scaledWidth=scaledWidth;this.scaledHeight=scaledHeight;this.screenWidth=screenWidth;this.screenHeight=screenHeight;this.guiScale=guiScale;
        this.input=input;this.components=components;this.events=Objects.requireNonNull(events);
    }
    public boolean pressed(){return input.mouseButtonDown(0)||input.mouseButtonDown(1);}
}
