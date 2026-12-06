package dev.lunarmodules.modules.twoditems;

import java.util.Locale;
import java.util.Objects;

/** C_03317 event dispatch. The supplied client JAR has no version item compositor. */
public final class TwoDimensionalItems {
    public static final String ID="2D_ITEMS", OPTION_KEY="renderingOptions";
    public enum RenderingOptions { SPRITE, MODEL;
        public String id(){return name().toLowerCase(Locale.ROOT);}
        // WordUtils.capitalize(name()) does not lowercase the remaining uppercase letters.
        public String displayName(){return name();}
    }
    /** Exactly C_00424.m_01393, rather than an inferred Minecraft version label. */
    public enum MatrixPath { MODERN, LEGACY }
    public interface ItemEntity {}
    public interface ModernVertexConsumers {}
    public interface Matrix {
        MatrixPath path();
        void push();
        void pop();
    }
    /** Required implementations of C_00460.m_01567 (modern) and m_01566 (legacy).
     * No geometry, shader, lighting, or billboard algorithm is present in those defaults.
     * Mode is exposed for a real version implementation; C_03317 itself never reads it.
     */
    public interface VersionRenderer {
        void modern(Matrix matrix,ModernVertexConsumers consumers,ItemEntity entity,double x,double y,double z);
        void legacy(ItemEntity entity,double x,double y,double z,float sourcePartialTicks);
    }
    public static final class MissingVersionRenderer implements VersionRenderer {
        private UnsupportedOperationException missing(){return new UnsupportedOperationException("Missing external C_00460 2D item renderer: m_01566/m_01567 have empty original defaults; geometry cannot be recovered from this JAR");}
        @Override public void modern(Matrix matrix,ModernVertexConsumers consumers,ItemEntity entity,double x,double y,double z){throw missing();}
        @Override public void legacy(ItemEntity entity,double x,double y,double z,float partialTicks){throw missing();}
    }
    public static final class RenderEvent {
        public final Matrix matrix;
        public final ModernVertexConsumers consumers;
        public final ItemEntity entity;
        public final double x,y,z;
        public final boolean sourceSkipFlag;
        public final float partialTicks;
        private boolean cancelled;
        public RenderEvent(Matrix matrix,ModernVertexConsumers consumers,ItemEntity entity,double x,double y,double z,boolean sourceSkipFlag,float partialTicks){
            this.matrix=Objects.requireNonNull(matrix);this.consumers=consumers;this.entity=Objects.requireNonNull(entity);
            this.x=x;this.y=y;this.z=z;this.sourceSkipFlag=sourceSkipFlag;this.partialTicks=partialTicks;
        }
        public boolean cancelled(){return cancelled;}
    }
    private boolean enabled;
    private RenderingOptions renderingOptions=RenderingOptions.SPRITE;
    private final VersionRenderer renderer;
    public TwoDimensionalItems(VersionRenderer renderer){this.renderer=Objects.requireNonNull(renderer);}
    public boolean isEnabled(){return enabled;}
    public void setEnabled(boolean enabled){this.enabled=enabled;}
    /** C_03317's X_00011.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH capability, supplied without guessing a version label. */
    public boolean available(boolean sourceVersionPredicate){return sourceVersionPredicate;}
    public RenderingOptions renderingOptions(){return renderingOptions;}
    public void renderingOptions(RenderingOptions option){renderingOptions=Objects.requireNonNull(option);}
    public java.util.Map<String,Object> saveOptions(){return java.util.Map.of(OPTION_KEY,renderingOptions.id());}
    public void loadOptions(java.util.Map<String,?> values){
        if(values.get(OPTION_KEY) instanceof String id)for(RenderingOptions option:RenderingOptions.values())if(option.id().equals(id)){renderingOptions(option);break;}
    }
    /** The event listener only runs while enabled; ItemPhysics takes precedence. */
    public boolean render(RenderEvent event,boolean itemPhysicsEnabled){
        Objects.requireNonNull(event);
        if(!enabled||event.sourceSkipFlag||itemPhysicsEnabled)return false;
        event.cancelled=true;
        if(event.matrix.path()==MatrixPath.MODERN){
            renderer.modern(event.matrix,event.consumers,event.entity,event.x,event.y,event.z);
        }else{
            event.matrix.push();
            try{renderer.legacy(event.entity,event.x,event.y,event.z,event.partialTicks);}
            finally{event.matrix.pop();}
        }
        return true;
    }
}
