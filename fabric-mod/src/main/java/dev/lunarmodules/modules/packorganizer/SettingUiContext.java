package dev.lunarmodules.modules.packorganizer;

/** Source-state adapter for the used Boolean controls. Share Feedback wherever
 * the original static C_02046 click-sound timestamp would have been shared. */
public final class SettingUiContext implements SettingControl.Context {
    public interface Primitives {
        long nowMillis();
        SettingScale.Source scaleSource();
        String componentText(String key);
        /** Compatibility name only: return the original version-trait boolean
         * RHIIHRCRCOIOROOIHHROHOORHIOOIH(), without inversion or a guessed era. */
        boolean modernClickSound();
        /** C_02046.m_09534: true selects f_04709 = gui.button.press;
         * false selects f_04710 = ui.button.click. */
        void playClickSound(boolean originalVersionTrait);
        boolean resettableScreen();
        void initializeScreen();
    }
    public static final class Feedback {
        private long lastSound;
        public Feedback(Primitives primitives){lastSound=primitives.nowMillis();}
        public void click(Primitives primitives){
            if(primitives.nowMillis()-lastSound>50L){
                primitives.playClickSound(primitives.modernClickSound());
                lastSound=primitives.nowMillis();
            }
        }
    }
    private final Primitives primitives;
    private final Feedback feedback;
    public SettingUiContext(Primitives primitives,Feedback feedback){this.primitives=primitives;this.feedback=feedback;}
    public long nowMillis(){return primitives.nowMillis();}
    public float pixelRatio(){return SettingScale.pixelRatio(primitives.scaleSource());}
    public String componentText(String key){return primitives.componentText(key);}
    public void clickSound(){feedback.click(primitives);}
    public void reinitializeScreen(){if(primitives.resettableScreen())primitives.initializeScreen();}
}
