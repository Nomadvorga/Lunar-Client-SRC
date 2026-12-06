package dev.lunarmodules.modules.waila;

import java.util.Objects;

/** C_03326: retained although the current Waila owner constructs no C_03326 elements. */
public final class LivingPreview implements Waila.Element {
    public record Pose(float body,double yaw,double pitch,float previousHead,float head) {}
    public interface EntityAccess {
        Targeting.Box bounds();
        Pose pose();
        void pose(Pose value);
    }
    public interface Canvas extends Waila.Canvas {
        void playerViewY(float value);
        void renderShadow(boolean value);
        void renderLiving(EntityAccess entity,double x,double y,double z,float yaw,float partialTicks);
        void activeTexture(int nativeUnit);
    }
    private final EntityAccess entity;
    private final boolean modernVersionPredicate;
    private final int mcVersion,secondaryTextureUnit,primaryTextureUnit;
    public LivingPreview(EntityAccess entity,boolean version_OIHOHIIHIRICCOIIHICHCHRRHRCIRR,int mcVersion,int secondaryTextureUnit,int primaryTextureUnit){this.entity=Objects.requireNonNull(entity);modernVersionPredicate=version_OIHOHIIHIRICCOIIHICHCHRRHRCIRR;this.mcVersion=mcVersion;this.secondaryTextureUnit=secondaryTextureUnit;this.primaryTextureUnit=primaryTextureUnit;}
    public int width(){return (int)(entity.bounds().maxX()-entity.bounds().minX());}
    public int height(){return (int)(entity.bounds().maxY()-entity.bounds().minY());}
    public void draw(Waila.Canvas canvas,int x,int y,int version,Waila.ModelResources ignored){if(!(canvas instanceof Canvas c))throw new UnsupportedOperationException("C_03326.m_17637 -> C_00401.bridge$renderEntityWithPosYaw native living renderer required");draw(c,x,y,(float)(entity.bounds().maxX()-entity.bounds().minX()),0,-90,-45);draw(c,x,y,height(),0,-90,-45);}
    private void draw(Canvas c,float x,float y,float size,float rotation,float mouseX,float mouseY){
        c.state(Waila.State.M_01259);c.state(Waila.State.M_01252);if(modernVersionPredicate)c.state(Waila.State.M_01263);c.color(-1);c.push(0,0,1);c.translate(x,y,100);c.scale3(-size,size,size);c.rotate(180,0,0,1);
        Pose old=entity.pose();float oldYaw=(float)old.yaw(),oldPitch=(float)old.pitch();c.rotate(135,0,1,0);c.state(Waila.State.LIGHTING_00886);c.rotate(-135,0,1,0);c.rotate(-((float)Math.atan(mouseY/40.0f))*20.0f,1,0,0);
        float body=(float)Math.atan(mouseX/40.0f)*20.0f-rotation,yaw=(float)Math.atan(mouseX/40.0f)*40.0f-rotation;double pitch=old.pitch()-(float)Math.atan(mouseY/40.0f)*20.0f;
        entity.pose(new Pose(body,yaw,pitch,yaw,yaw));c.translate(0,0,0);c.playerViewY(180);if(mcVersion<=32)c.renderShadow(false);c.renderLiving(entity,0,0,0,0,1);if(mcVersion<=32)c.renderShadow(true);
        entity.pose(new Pose(old.body(),oldYaw,oldPitch,old.previousHead(),old.head()));c.pop();c.state(Waila.State.M_01260);c.state(Waila.State.LIGHTING_00888);c.activeTexture(secondaryTextureUnit);c.state(Waila.State.M_01244);c.activeTexture(primaryTextureUnit);
    }
}
