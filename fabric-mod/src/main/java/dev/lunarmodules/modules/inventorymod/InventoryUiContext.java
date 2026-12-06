package dev.lunarmodules.modules.inventorymod;

/** Optional raw-state control port. Share Feedback over the same UI-support
 * lifetime as original C_02046's static timestamp, including across screens. */
public final class InventoryUiContext {
    private InventoryUiContext(){ }
    public interface Primitives {
        long millis();InventoryUiScale.Source scaleSource();
        boolean modernClickSound();void playClickSound(boolean modern);
    }
    public static final class Feedback {
        private long lastSound;
        public Feedback(Primitives primitives){lastSound=primitives.millis();}
        public void click(Primitives primitives){
            if(primitives.millis()-lastSound>50L){
                primitives.playClickSound(primitives.modernClickSound());
                lastSound=primitives.millis();
            }
        }
    }
    /** Native adapters implement drawing/input and raw state; controls use the
     * inherited scale()/sound() methods without receiving a preselected ratio. */
    public interface Port extends InventoryControls.Port,Primitives {
        Feedback feedback();
        @Override default float scale(){return InventoryUiScale.pixelRatio(scaleSource());}
        @Override default void sound(){feedback().click(this);}
    }
}
