package dev.lunarmodules.modules.itemcustomizer;

import java.util.Objects;
import java.util.function.Function;
import dev.lunarmodules.modules.itemcustomizer.ItemCustomizer.Transform;
import dev.lunarmodules.modules.itemcustomizer.ItemRegistry.Stack;

/** Recovered C_01874.m_08427 customization branch and C_00719.m_02064..66. */
public final class AttachmentTransforms {
    private AttachmentTransforms() {}
    public record Quaternion(float x,float y,float z,float w) {}
    public interface Pose {
        void translate(float x,float y,float z);
        void quaternion(Quaternion quaternion);
        void scale(float x,float y,float z);
    }
    public static Quaternion quaternion(double x,double y,double z){float sx=(float)Math.sin(.5*x),cx=(float)Math.cos(.5*x),sy=(float)Math.sin(.5*y),cy=(float)Math.cos(.5*y),sz=(float)Math.sin(.5*z),cz=(float)Math.cos(.5*z);return new Quaternion(sx*cy*cz+cx*sy*sz,cx*sy*cz-sx*cy*sz,sx*sy*cz+cx*cy*sz,cx*cy*cz-sx*sy*sz);}
    public static void apply(Transform transform,boolean left,Pose pose){Objects.requireNonNull(transform);Objects.requireNonNull(pose,"native pose/quaternion multiplication");float rx=transform.xRotation(),ry=transform.yRotation(),rz=transform.zRotation();if(left){ry=-ry;rz=-rz;}int sign=left?-1:1;pose.translate(sign*transform.x(),transform.y(),transform.z());pose.quaternion(quaternion(Math.toRadians(rx),Math.toRadians(ry),Math.toRadians(rz)));pose.scale(transform.scale(),transform.scale(),transform.scale());}
    public record Eligibility(boolean firstPerson,boolean attachmentOwnerIsLocalPlayer,boolean itemCustomizerEnabled,
                              boolean heldChildEnabled,boolean hasItem,boolean emptyItem,int versionIndex) {
        public Eligibility(boolean firstPerson,boolean local,boolean root,boolean child,boolean item,boolean empty){this(firstPerson,local,root,child,item,empty,6);}
    }
    public enum Slot {MAINHAND,OFFHAND}
    /** C_01874 selects equipment only if the attachment payload did not already carry a stack. */
    public static Stack stack(Stack explicit,int version,boolean left,boolean swapped,Function<Slot,Stack> equipment){if(explicit!=null||version<5)return explicit;Slot slot=left?(!swapped?Slot.OFFHAND:Slot.MAINHAND):(!swapped?Slot.MAINHAND:Slot.OFFHAND);return Objects.requireNonNull(equipment,"native equipment snapshot").apply(slot);}
    /** Caller supplies native equipment selection, local-player identity and the optional item transform. */
    public static boolean applyAttachment(Eligibility e,Transform transform,boolean left,Pose pose){if(!e.firstPerson||!e.attachmentOwnerIsLocalPlayer||!e.itemCustomizerEnabled||!e.heldChildEnabled||!e.hasItem||(e.versionIndex>=5&&e.emptyItem)||transform==null)return false;apply(transform,left,pose);return true;}
    /** C_03150.m_16102: recovered drink motion consumer; OneSeven's surrounding hook stays external. */
    public static void drink(ItemCustomizer.Matrix pose,int remainingUse,int maximumUse,float partialTicks,boolean rotationless){Objects.requireNonNull(pose,"native drink matrix");float time=remainingUse-partialTicks+1f,progress=1f-time/maximumUse,power=1f-progress;power=power*power*power;power=power*power*power;power=power*power*power;float amount=1f-power;pose.translate(0,(float)Math.abs(Math.cos(time/4f*(float)Math.PI)*.1f)*(progress>.2?1:0),0);if(!rotationless){pose.translate(amount*.6f,-amount*.5f,0);pose.rotate(amount*90f,0,1,0);pose.rotate(amount*10f,1,0,0);pose.rotate(amount*30f,0,0,1);}}
}
