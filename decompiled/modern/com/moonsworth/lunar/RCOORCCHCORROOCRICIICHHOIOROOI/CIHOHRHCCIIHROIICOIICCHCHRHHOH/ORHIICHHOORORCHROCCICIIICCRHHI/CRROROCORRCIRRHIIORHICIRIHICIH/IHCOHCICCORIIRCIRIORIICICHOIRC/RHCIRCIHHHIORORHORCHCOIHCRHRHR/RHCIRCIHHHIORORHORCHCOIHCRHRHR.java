package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({CameraRenderState.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public Vec3 pos;
   @Shadow
   public Quaternionf orientation;

   public double bridge$getPosX() {
      return this.pos.x;
   }

   public double bridge$getPosY() {
      return this.pos.y;
   }

   public double bridge$getPosZ() {
      return this.pos.z;
   }

   public float bridge$getYaw() {
      Vector3f var1 = this.orientation.getEulerAnglesYXZ(new Vector3f());
      return 180.0F + (float)(-Math.toDegrees((double)var1.y));
   }

   public float bridge$getPitch() {
      Vector3f var1 = this.orientation.getEulerAnglesYXZ(new Vector3f());
      return (float)(-Math.toDegrees((double)var1.x));
   }

   public void bridge$setEyeHeight(float var1) {
   }
}
