package dev.lunarmodules.modules.waila;

import java.util.*;

/** Recoverable C_04863/C_04866 ray math; no invented vanilla ray tracing. */
public final class Targeting {
    private Targeting() {}
    public record Vec(double x,double y,double z) {
        public Vec add(Vec v){return new Vec(x+v.x,y+v.y,z+v.z);}public Vec sub(Vec v){return new Vec(x-v.x,y-v.y,z-v.z);}
        public Vec mul(double n){return new Vec(x*n,y*n,z*n);}public double length(){return Math.sqrt(x*x+y*y+z*z);}public Vec normalize(){double n=length();return new Vec(x/n,y/n,z/n);}
    }
    public record Ray(Vec start,Vec end) {
        public Ray{Objects.requireNonNull(start);Objects.requireNonNull(end);}
        public static Ray fromView(Vec eye,Vec view){return new Ray(eye,new Vec(eye.x+view.x*5.0,eye.y+view.y*5.0,eye.z+view.z*5.0));}
        public double length(){return end.sub(start).length();}public Vec direction(){return end.sub(start).normalize();}public boolean empty(){return start.equals(end);}
    }
    public record Box(double minX,double minY,double minZ,double maxX,double maxY,double maxZ) {
        public Box grow(float amount){return new Box(minX-amount,minY-amount,minZ-amount,maxX+amount,maxY+amount,maxZ+amount);}
    }
    /** Float-affine model transform. Native model evaluators can supply their actual column-major matrix. */
    public static final class Transform {
        private final float[] m;
        public Transform(float[] columnMajor){if(columnMajor.length!=16)throw new IllegalArgumentException("4x4 matrix");m=columnMajor.clone();}
        public static Transform identity(){return new Transform(new float[]{1,0,0,0,0,1,0,0,0,0,1,0,0,0,0,1});}
        public float[] values(){return m.clone();}
        public Transform multiply(Transform right){float[] r=new float[16];for(int col=0;col<4;col++)for(int row=0;row<4;row++)r[col*4+row]=m[row]*right.m[col*4]+m[4+row]*right.m[col*4+1]+m[8+row]*right.m[col*4+2]+m[12+row]*right.m[col*4+3];return new Transform(r);}
        public Transform translate(float x,float y,float z){float[] t=identity().m;t[12]=x;t[13]=y;t[14]=z;return multiply(new Transform(t));}
        public Transform scale(float x,float y,float z){float[] t=identity().m;t[0]=x;t[5]=y;t[10]=z;return multiply(new Transform(t));}
        public Transform rotate(float degrees,int axis){return rotateRadians((float)Math.toRadians(degrees),axis);}
        public Transform rotateRadians(float r,int axis){float s=(float)Math.sin(r),c=(float)Math.cos(r);float[] t=identity().m;if(axis==0){t[5]=c;t[6]=s;t[9]=-s;t[10]=c;}else if(axis==1){t[0]=c;t[2]=-s;t[8]=s;t[10]=c;}else{t[0]=c;t[1]=s;t[4]=-s;t[5]=c;}return multiply(new Transform(t));}
        public Vec transform(Vec v,double w){return new Vec(m[0]*v.x+m[4]*v.y+m[8]*v.z+m[12]*w,m[1]*v.x+m[5]*v.y+m[9]*v.z+m[13]*w,m[2]*v.x+m[6]*v.y+m[10]*v.z+m[14]*w);}
        public Transform inverseAffine(){
            if(m[3]!=0||m[7]!=0||m[11]!=0||m[15]!=1)throw new UnsupportedOperationException("C_04866.m_26403 requires affine model matrix; supply a native affine transform");
            float a=m[0],b=m[4],c=m[8],d=m[1],e=m[5],f=m[9],g=m[2],h=m[6],i=m[10];
            float det=a*(e*i-f*h)-b*(d*i-f*g)+c*(d*h-e*g), inv=1.0f/det;
            float[] r=identity().m;r[0]=(e*i-f*h)*inv;r[4]=(c*h-b*i)*inv;r[8]=(b*f-c*e)*inv;r[1]=(f*g-d*i)*inv;r[5]=(a*i-c*g)*inv;r[9]=(c*d-a*f)*inv;r[2]=(d*h-e*g)*inv;r[6]=(b*g-a*h)*inv;r[10]=(a*e-b*d)*inv;
            r[12]=-(r[0]*m[12]+r[4]*m[13]+r[8]*m[14]);r[13]=-(r[1]*m[12]+r[5]*m[13]+r[9]*m[14]);r[14]=-(r[2]*m[12]+r[6]*m[13]+r[10]*m[14]);return new Transform(r);
        }
    }
    /** Exact operand order and float result of m_26401, including IEEE infinities/NaNs. */
    public static float slab(Vec origin,Vec direction,Box b){
        double ix=1.0/direction.x,iy=1.0/direction.y,iz=1.0/direction.z;
        double x0=(b.minX-origin.x)*ix,x1=(b.maxX-origin.x)*ix,y0=(b.minY-origin.y)*iy,y1=(b.maxY-origin.y)*iy,z0=(b.minZ-origin.z)*iz,z1=(b.maxZ-origin.z)*iz;
        double far=Math.min(Math.min(Math.max(x0,x1),Math.max(y0,y1)),Math.max(z0,z1));if(far<0)return -1.0f;
        double near=Math.max(Math.max(Math.min(x0,x1),Math.min(y0,y1)),Math.min(z0,z1));return near>far?-1.0f:(float)(near<0?far:near);
    }
    public static Vec intersect(Ray ray,Box box,Transform transform){Transform inverse=transform.inverseAffine();Vec localOrigin=inverse.transform(ray.start,1),localDirection=inverse.transform(ray.direction(),0).normalize();float distance=slab(localOrigin,localDirection,box);if(distance==-1.0f)return null;return transform.transform(localDirection.mul(distance).add(localOrigin),1);}
    public static Waila.Companion nearestCompanion(List<Waila.Companion> values,Ray ray){
        if(ray.empty()||values.isEmpty())return null;Waila.Companion nearest=null;double best=Double.MAX_VALUE,range=ray.length();Vec direction=ray.direction();
        for(Waila.Companion value:values){float halfWidth=value.width()*.5f,halfHeight=value.height()*.5f;Box box=new Box(value.x()-halfWidth,value.y(),value.z()-halfWidth,value.x()+halfWidth,value.y()+halfHeight,value.z()+halfWidth).grow(.2f);float distance=slab(ray.start,direction,box);if(distance!=-1.0f&&distance<=range&&!value.invisible()&&(nearest==null||distance<best)){nearest=value;best=distance;}}
        return nearest;
    }
    public static Waila.Spray nearestSpray(List<Waila.Spray> values,Ray ray){
        if(ray.empty())return null;Waila.Spray nearest=null;double best=0,range=ray.length();for(Waila.Spray value:values){Vec hit=intersect(ray,value.box(),value.transform());if(hit!=null){double distance=hit.sub(ray.start).length();if(!(distance>range)&&(nearest==null||distance<best)){nearest=value;best=distance;}}}return nearest;
    }
    public enum ModelKind {GECKO,LEGACY}
    public enum Attachment {NONE,HEAD,BODY,RIGHT_ARM,LEFT_ARM,RIGHT_LEG,LEFT_LEG,SHOULDER}
    /** Native biped/emote matrices are inputs; C_01874 wrapper transforms remain portable. */
    public record GeckoPose(boolean sneakLower125,boolean sneakLower20,boolean modernContext,boolean emoting,
                            boolean animatorPresent,Attachment attachment,boolean heldItem,boolean mainHandSwapped,
                            boolean flipArm,Map<Attachment,Transform> nativeAttachments,
                            List<Transform> conditionalTransforms,Transform nativeHeldItemTransform) {}
    /** Only native pose/evaluator output is supplied; visibility, armor gates and traversal stay here. */
    public record GeckoSnapshot(Waila.Cosmetic cosmetic,boolean metadataPresent,boolean canShow,
                                boolean modelPresent,boolean animationPresent,boolean geometryPresent,
                                Box broad,List<Box> bones,GeckoPose pose) {}
    public record LegacySnapshot(Waila.Cosmetic cosmetic,boolean canShow,boolean indexPresent,
                                 boolean renderOverArmor,boolean hasArmorSlot,boolean armorEquipped,
                                 boolean geometryPresent,Box broad,List<Box> subBoxes,
                                 Transform nativeBodyPartTransform,boolean head,float hatOffset,
                                 List<Transform> applicableIndexTransforms,float indexScale) {}
    public record Scene(boolean blocked,boolean sneaking,boolean excludedSneakVersion,
                        double x,double y,double z,float bodyRotation,boolean invertHatOffset,
                        boolean wearingElytra,List<GeckoSnapshot> gecko,List<LegacySnapshot> legacy,
                        Waila.Cosmetic vanillaCape) {}
    /** Model/evaluator-produced boxes are data. The legacy path intentionally returns the broad-box point. */
    public record CosmeticCandidate(Waila.Cosmetic cosmetic,Box broad,List<Box> exactBoxes,Transform transform,ModelKind kind,boolean eligible,boolean exact) {
        public CosmeticCandidate {exactBoxes=List.copyOf(exactBoxes);}
        public Vec intersection(Ray ray){if(!eligible||broad==null)return null;Vec hit=intersect(ray,broad,transform);if(hit==null||!exact)return hit;for(Box box:exactBoxes){Vec detail=intersect(ray,box,transform);if(detail!=null)return kind==ModelKind.LEGACY?hit:detail;}return null;}
        public Box selectedBox(Ray ray){if(!exact)return broad;for(Box box:exactBoxes)if(intersect(ray,box,transform)!=null)return box;return null;}
    }
    public static CosmeticCandidate nearestCosmetic(List<CosmeticCandidate> values,Ray ray){if(ray.empty())return null;CosmeticCandidate nearest=null;double best=0,range=ray.length();for(CosmeticCandidate value:values){Vec hit=value.intersection(ray);if(hit!=null){double distance=hit.sub(ray.start).length();if(distance<=range&&(nearest==null||distance<best)){nearest=value;best=distance;}}}return nearest;}
    @FunctionalInterface public interface SkinModel {void setSneaking(boolean value);}
    public static CosmeticCandidate selectCosmetic(Scene scene,Ray ray,boolean exact){return selectCosmetic(scene,ray,exact,26,null);}
    public static CosmeticCandidate selectCosmetic(Scene scene,Ray ray,boolean exact,int mcVersion,SkinModel skin){
        if(ray.empty()||scene.blocked())return null;
        List<CosmeticCandidate> candidates=new ArrayList<>();
        for(GeckoSnapshot value:scene.gecko())if(value.metadataPresent()&&value.canShow()&&value.modelPresent()&&value.animationPresent()&&value.geometryPresent())candidates.add(new CosmeticCandidate(value.cosmetic(),value.broad(),value.bones(),geckoTransform(scene,value.pose(),value.cosmetic().type()==Waila.CosmeticType.PET),ModelKind.GECKO,true,exact));
        // This mutation occurs after Gecko traversal and before legacy traversal in m_26386.
        if(mcVersion<=25)Objects.requireNonNull(skin,"native skin model required").setSneaking(scene.sneaking());
        Transform player=playerTransform(scene.sneaking(),scene.excludedSneakVersion(),scene.x(),scene.y(),scene.z(),scene.bodyRotation());boolean cloak=false;
        if(scene.legacy()!=null)for(LegacySnapshot value:scene.legacy()){
            if(value==null||!value.canShow())continue;
            Waila.CosmeticType type=value.cosmetic().type();Box box;List<Box> subBoxes;Transform transform;
            if(type==Waila.CosmeticType.WINGS){if(scene.wearingElytra())continue;box=wingsBox();subBoxes=List.of();transform=legacyWingsTransform(player);}
            else if(type==Waila.CosmeticType.CLOAK){if(scene.wearingElytra())continue;cloak=true;box=cloakBox();subBoxes=List.of();transform=player;}
            else{
                if(!value.indexPresent()||!value.renderOverArmor()&&value.hasArmorSlot()&&value.armorEquipped()||!value.geometryPresent())continue;
                box=value.broad();subBoxes=value.subBoxes();transform=player.multiply(value.nativeBodyPartTransform());
                if(value.head()){float hat=value.hatOffset();if(scene.invertHatOffset())hat*=-1.0f;transform=transform.rotateRadians(1.5708f,1).translate(0,hat*.1f,0);}
                for(Transform conditional:value.applicableIndexTransforms())transform=transform.multiply(conditional);
                transform=transform.scale(value.indexScale(),value.indexScale(),value.indexScale());
            }
            boolean subSelection=exact&&type!=Waila.CosmeticType.WINGS&&type!=Waila.CosmeticType.CLOAK;
            candidates.add(new CosmeticCandidate(value.cosmetic(),box,subBoxes,transform,ModelKind.LEGACY,true,subSelection));
        }
        if(!scene.wearingElytra()&&!cloak&&scene.vanillaCape()!=null)candidates.add(new CosmeticCandidate(scene.vanillaCape(),cloakBox(),List.of(),player,ModelKind.LEGACY,true,false));
        return nearestCosmetic(candidates,ray);
    }
    /** C_04866.m_26392; all unknown version predicates remain explicit inputs. */
    public static Transform playerTransform(boolean sneaking,boolean excludedVersion,double x,double y,double z,float bodyRotation){Transform result=Transform.identity();if(sneaking&&!excludedVersion)result=result.translate(0,.2f,0);return result.translate((float)x,(float)y,(float)z).rotate(180.0f-bodyRotation,1).scale(-1,-1,1).translate(0,-1.501f,0);}
    public static Transform legacyWingsTransform(Transform player){return player.scale(.13f,.13f,.13f).translate(0,.75f,1);}
    public static Box wingsBox(){return new Box(-5.6,-2.4,-.4,5.6,2.4,5.8);}public static Box cloakBox(){return new Box(-.3,.1,.15,.3,1,.2);}
    /** C_01874.m_08395, m_08396(false,0,false,false), m_08397, m_08401/2. */
    public static Transform geckoTransform(Scene scene,GeckoPose pose,boolean pet){
        Transform t=Transform.identity();
        if(scene.sneaking()){if(pose.sneakLower125())t=t.translate(0,-.125f,0);else if(pose.sneakLower20())t=t.translate(0,-.2f,0);}
        t=t.translate((float)scene.x(),(float)scene.y(),(float)scene.z()).rotate(180-scene.bodyRotation(),1).scale(-1,-1,1).scale(.9375f,.9375f,.9375f).translate(0,-1.501f,0);
        Attachment part=pose.attachment();boolean flip=pose.heldItem()&&pose.mainHandSwapped();if(pose.flipArm())flip=!flip;
        if(pose.heldItem()&&pose.mainHandSwapped()){if(part==Attachment.RIGHT_ARM)part=Attachment.LEFT_ARM;else if(part==Attachment.LEFT_ARM)part=Attachment.RIGHT_ARM;}
        if(pose.emoting()){
            if(!pose.modernContext()||pose.animatorPresent()){
                if(part!=Attachment.NONE)t=t.multiply(Objects.requireNonNull(pose.nativeAttachments().get(part),"native emote bone matrix required"));
                if(pose.modernContext()){if(part==Attachment.SHOULDER)t=t.rotate(180,2).translate(0,-.3f,0);else t=t.rotate(180,1).rotate(180,2);}
            }
        }else if(part!=Attachment.NONE)t=t.multiply(Objects.requireNonNull(pose.nativeAttachments().get(part),"native biped attachment matrix required"));
        t=t.translate(0,1.51f,0).rotate(180,2);
        for(Transform conditional:pose.conditionalTransforms())t=t.multiply(conditional);
        if(pose.heldItem())t=t.multiply(Objects.requireNonNull(pose.nativeHeldItemTransform(),"native third-person item transform required"));
        if((pose.heldItem()||pet)&&flip)t=t.scale(-1,1,1);
        return t;
    }
    /** C_02894.m_13546; toYRot and direction offset come from the native face enum. */
    public static Transform sprayTransform(float x,float y,float z,int faceX,int faceY,int faceZ,boolean horizontal,float toYRot,int directionOffset,float rotation){Transform result=Transform.identity().translate(x-.995f*faceX+.5f,y-.995f*faceY+.5f,z-.995f*faceZ+.5f);if(horizontal)result=result.rotate(180.0f-toYRot,1).rotate(180.0f+rotation,2);else result=result.rotate(-90*directionOffset,0).rotate(180,1).rotate(rotation,2);return result.translate(-.5f,-.5f,-.5f);}
}
