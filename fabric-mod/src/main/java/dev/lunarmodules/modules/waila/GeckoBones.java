package dev.lunarmodules.modules.waila;

import java.util.List;

/** C_01874.m_08398 and m_08403: copy native biped pose into engine bones before box snapshots. */
public final class GeckoBones {
    private GeckoBones() {}
    public enum Part {HEAD,BODY,RIGHT_ARM,LEFT_ARM,RIGHT_LEG,LEFT_LEG}
    public record Pose(float angleX,float angleY,float angleZ,float pointX,float pointY,float pointZ) {}
    public interface Model {Pose part(Part part);}
    public interface Bone {
        void hidden(boolean value);
        void rotation(float x,float y,float z);
        void position(float x,float y,float z);
    }
    public interface Bones {Bone find(String name);}
    public static void synchronize(Model model,Bones bones,boolean heldItem,boolean mainHandSwapped,boolean flipArm){
        for(String name:List.of("bipedLeftArm","bipedRightArm","bipedHead","bipedBody","bipedLeftLeg","bipedRightLeg")){Bone bone=bones.find(name);if(bone!=null)bone.hidden(false);}
        central(model,bones,"armorHead",Part.HEAD);central(model,bones,"armorBody",Part.BODY);
        boolean flipped=false;
        if(heldItem){Bone right=bones.find("bipedRightArm");if(right!=null)right.hidden(false);flipped=mainHandSwapped;if(flipArm)flipped=!flipped;}
        if(flipped){arm(model,bones,"armorLeftArm",Part.RIGHT_ARM,5,true);arm(model,bones,"armorRightArm",Part.LEFT_ARM,-5,true);}
        else{arm(model,bones,"armorRightArm",Part.RIGHT_ARM,5,false);arm(model,bones,"armorLeftArm",Part.LEFT_ARM,-5,false);}
        leg(model,bones,"armorRightLeg","armorRightBoot",Part.RIGHT_LEG,2);
        leg(model,bones,"armorLeftLeg","armorLeftBoot",Part.LEFT_LEG,-2);
    }
    private static void central(Model model,Bones bones,String name,Part part){Bone bone=bones.find(name);if(bone!=null){Pose p=model.part(part);rotation(bone,p);bone.position(p.pointX(),-p.pointY(),p.pointZ());}}
    private static void arm(Model model,Bones bones,String name,Part part,float offset,boolean mirrored){Bone bone=bones.find(name);if(bone!=null){Pose p=model.part(part);if(mirrored)bone.rotation(-p.angleX(),p.angleY(),-p.angleZ());else rotation(bone,p);bone.position(p.pointX()+offset,2-p.pointY(),p.pointZ());}}
    private static void leg(Model model,Bones bones,String name,String boot,Part part,float offset){Bone bone=bones.find(name);if(bone!=null){Pose p=model.part(part);rotation(bone,p);bone.position(p.pointX()+offset,12-p.pointY(),p.pointZ());Bone foot=bones.find(boot);if(foot!=null){rotation(foot,p);foot.position(p.pointX()+offset,12-p.pointY(),p.pointZ());}}}
    private static void rotation(Bone bone,Pose p){bone.rotation(-p.angleX(),-p.angleY(),p.angleZ());}
}
