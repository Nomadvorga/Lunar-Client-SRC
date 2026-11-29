package com.moonsworth.lunar.modern.optifine.wrapper;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import net.minecraft.world.entity.Entity;
import net.optifine.render.RenderUtils;
import net.optifine.shaders.Program;
import net.optifine.shaders.RenderStage;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements OCHHHRRCORHOOIICIROCOCIORICCOH {
   private int CCCOOORCRROCOHIOICIHCRHIICOHOC = 0;
   private boolean IOOOORIOOHHHRROICORCCHRRRORIII = false;

   public boolean hasShadowPass() {
      return Shaders.isShadowPass;
   }

   public String getShaderPack() {
      return Shaders.getShaderPackName();
   }

   public boolean setShaderPack(String var1) {
      if (!Objects.equals(Shaders.currentShaderName, var1)) {
         Shaders.setShaderPack(var1);
         return true;
      } else {
         return false;
      }
   }

   public String getPackNone() {
      return "OFF";
   }

   public String getPackDefault() {
      return "(internal)";
   }

   public CRRCORCHIOCRROCCCHRORCOORCCRCI getProgramBasic() {
      return (CRRCORCHIOCRROCCCHRORCOORCCRCI)Shaders.ProgramBasic;
   }

   public CRRCORCHIOCRROCCCHRORCOORCCRCI RHCCRICCICIHIHRIRIROCHOICHIIRR() {
      return (CRRCORCHIOCRROCCCHRORCOORCCRCI)Shaders.ProgramLine;
   }

   public void pushUseProgram(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 9 && var1 == Shaders.ProgramLine) {
         Shaders.setRenderStage(RenderStage.OUTLINE);
      }

      Shaders.pushProgram();
      Shaders.useProgram((Program)var1);
   }

   public void popProgram() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 9) {
         Shaders.setRenderStage(RenderStage.NONE);
      }

      Shaders.popProgram();
   }

   public void bindTargetDfb() {
      Shaders.dfb.bindFramebuffer();
   }

   public boolean isRenderingDfb() {
      return Shaders.isRenderingDfb;
   }

   public void restoreViewport() {
      GL11.glViewport(0, 0, Shaders.renderWidth, Shaders.renderHeight);
   }

   public void CRIOROCIIHIOIHICRIOHIRHICRORHC() {
      this.CCCOOORCRROCOHIOICIHCRHIICOHOC = Shaders.activeProgramID;
      Shaders.activeProgramID = 0;
      this.IOOOORIOOHHHRROICORCCHRRRORIII = Shaders.isRenderingWorld;
      Shaders.isRenderingWorld = false;
   }

   public void RRHCOHHHIHHIIRIICOOOCIHCOIHCRI() {
      Shaders.activeProgramID = this.CCCOOORCRROCOHIOICIHCRHIICOHOC;
      Shaders.isRenderingWorld = this.IOOOORIOOHHHRROICORCCHRRRORIII;
      this.IOOOORIOOHHHRROICORCCHRRRORIII = false;
      this.CCCOOORCRROCOHIOICIHCRHIICOHOC = 0;
   }

   public void beginEntitiesGlowing() {
      throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   public void endEntitiesGlowing() {
      throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   public void nextEntity(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      Shaders.nextEntity((Entity)var1);
   }

   public void CRORHCOICCROICICCIOHROHOCIROOR(boolean var1) {
      RenderUtils.setFlushRenderBuffers(var1);
   }

   public boolean CROOORIRHCCIRROCHOOHHHCHIIOOCO() {
      return RenderUtils.isFlushRenderBuffers();
   }
}
