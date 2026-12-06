package dev.lunarmodules.modules.waila;

import java.util.*;

/** C_01848/C_01866 GUI wrappers and their C_02653 consumer closure. No native engine is emulated. */
public final class PreviewRenderer {
    private final Set<String> reportedMissingIndex=new HashSet<>();
    private final MiniMe miniMe=new MiniMe();
    public void playerRemoved(String skinResource){miniMe.playerRemoved(skinResource);}
    public enum Native { SET_UPLOAD_TRUE,SET_TEXTURE_PLAYER,BIND_ANIMATED_TEXTURE,STANDARD_ALPHA_BLEND,
        BIND_TEXTURE,PREPARE_RENDERER,SETUP_PIPELINE,CLEAR_PIPELINE,PREPARE_GLINT,
        PUSH_NATIVE_POSE,POP_NATIVE_POSE,UNBIND_GUI_GRAPHICS,BIND_GUI_GRAPHICS,
        UNWRAP_MULTI_BUFFER,END_BATCH,END_BATCH_PIPELINE }
    public enum Operation {TRANSLATE,SCALE,ROTATE}
    public record Transform(boolean applies,Operation operation,float a,float b,float c,float d) {
        public void draw(Waila.Canvas canvas){if(!applies)return;switch(operation){case TRANSLATE->canvas.translate(a,b,c);case SCALE->canvas.scale3(a,b,c);case ROTATE->canvas.rotate(a,b,c,d);}}
    }
    /** Native texture/image capabilities, including C_00451.m_01539 result. */
    public record Texture(boolean present,boolean imagePresent,boolean uploadable,boolean playerAware,
                          boolean animated,boolean alternateModel) {}
    public record Cloak(Texture texture,boolean in14737,boolean is07731,boolean in14736) {}
    public record Index(String typeName,boolean renderAsHat,boolean dynamic,String model,String texture,
                        boolean hasDynamicOverride,String dynamicOverride,boolean glint,List<Transform> transforms) {}
    /** Only animation/evaluator, mesh, texture and native buffer primitives are implemented by an adapter. */
    public interface Gecko {
        boolean allowed();boolean metadataPresent();boolean modelPresent();
        void obtainSharedEvaluator();void seedCosmeticState();void bindEvaluator();void setLivingAnimations();
        boolean geometryPresent();String texture();List<Transform> transforms();Texture loadedTexture(String resource);
        boolean miniMe();MiniMe.Skin skin();
        void boneHidden(String bone,boolean hidden);
        boolean modernBufferSourcePresent();boolean bufferPresent();boolean unwrapMultiBuffer();boolean canEndBatch();
    }
    public interface Resources {
        Cloak cloak(Waila.Cosmetic cosmetic);
        Index index(Waila.Cosmetic cosmetic);
        boolean meshPresent(String resource,String identifier);
        boolean indexTextureLoaded(String resource);
        Gecko gecko(Waila.Cosmetic cosmetic,Waila.Entity player);
        MiniMe.Backend miniMeBackend();
    }
    public void draw(Waila.Canvas c,Waila.Entity player,Waila.Cosmetic cosmetic,float x,float y,int w,int h,int version,Waila.ModelResources models){
        if(cosmetic.geckolib()){gecko(c,player,cosmetic,x,y,w,h,version,models);return;}
        if(cosmetic.type()==Waila.CosmeticType.CLOAK){cloak(c,player,cosmetic,x,y,w,h,version,models);return;}
        if(cosmetic.type()==Waila.CosmeticType.WINGS)return;
        if(!models.indexPresent(cosmetic)){
            if(reportedMissingIndex.add(cosmetic.equalityIdentity()))models.missingIndex(cosmetic,"No corresponding index type \""+models.indexTypeName(cosmetic)+"\" found for cosmetic: "+cosmetic.name());
            return;
        }
        if(!models.modelLoaded(cosmetic))return;
        Index index=Objects.requireNonNull(models.previewResources().index(cosmetic),"C_02650 index snapshot required");
        if(models.version_OIHOHIIHIRICCOIIHICHCHRRHRCIRR())c.state(Waila.State.M_01263);
        c.push(0,0,1);c.state(Waila.State.M_01248);c.state(Waila.State.M_01245);c.color(-1);c.state(Waila.State.LIGHTING_00887);
        c.translate(x+w/2.0f,y+(h-3.0f),50);c.scale3(-40,40,40);c.rotate(-22.5f,1,0,0);c.rotate(45,0,1,0);c.rotate(180,0,1,0);c.state(Waila.State.M_01252);c.state(Waila.State.LIGHTING_00887);
        boolean modern=models.modernRenderPath();
        if(!modern)c.push(0,0,1);else command(c,Native.SETUP_PIPELINE,cosmetic,cosmetic.texture());
        if(index.renderAsHat())c.rotate(90,0,1,0);
        for(Transform transform:index.transforms())transform.draw(c);
        String model=index.model(),identifier="",texture=index.texture();
        if(modern){texture=cosmetic.texture();if(index.dynamic()&&index.hasDynamicOverride()){model=index.dynamicOverride();identifier=path(cosmetic.texture());}}
        else if(index.dynamic()){
            if(path(cosmetic.texture()).lastIndexOf('.')!=-1)texture=cosmetic.texture();
            if(index.hasDynamicOverride())model=index.dynamicOverride();
            identifier=path(cosmetic.texture());
        }
        if(models.previewResources().meshPresent(model,identifier)&&(modern||models.previewResources().indexTextureLoaded(texture))){
            if(!modern){command(c,Native.BIND_ANIMATED_TEXTURE,cosmetic,texture);command(c,Native.STANDARD_ALPHA_BLEND,cosmetic,texture);command(c,Native.BIND_TEXTURE,cosmetic,texture);}
            command(c,Native.PREPARE_RENDERER,cosmetic,texture);
            Waila.ModelDraw draw=new Waila.ModelDraw(modern?Waila.ModelPass.MODERN_INDEXED:Waila.ModelPass.LEGACY_INDEXED,player,cosmetic,w,h,0,model,texture,identifier,false);
            c.model(draw);
            if(index.glint()){command(c,Native.PREPARE_GLINT,cosmetic,texture);c.model(new Waila.ModelDraw(draw.pass(),player,cosmetic,w,h,0,model,texture,identifier,true));}
        }
        if(!modern)c.pop();else command(c,Native.CLEAR_PIPELINE,cosmetic,cosmetic.texture());
        c.state(Waila.State.M_01247);c.state(Waila.State.M_01249);c.pop();c.state(Waila.State.LIGHTING_00888);c.state(Waila.State.M_01260);c.state(Waila.State.M_01244);c.state(Waila.State.M_01498);
    }
    private void cloak(Waila.Canvas c,Waila.Entity player,Waila.Cosmetic cosmetic,float x,float y,int w,int h,int version,Waila.ModelResources models){
        if(!models.cloakTextureLoaded(cosmetic))return;
        Cloak cloak=Objects.requireNonNull(models.previewResources().cloak(cosmetic),"C_02653.m_12288 texture snapshot required");Texture texture=cloak.texture();
        c.push(0,0,1);c.state(Waila.State.M_01248);c.state(Waila.State.M_01245);c.color(-1);c.translate(x+w/2.0f,y+h/4.0f/2.0f+1,50);c.rotate(-22.5f,1,0,0);c.rotate(-225,0,1,0);float size=h-h/4.0f-1;c.scale3(-size,size,size);
        boolean alternate=false;
        if(texture.present()){
            if(cloak.in14737()||cloak.is07731())alternate=true;
            else if(texture.imagePresent()){
                if(texture.uploadable()){command(c,Native.SET_UPLOAD_TRUE,cosmetic,cosmetic.texture());if(texture.playerAware())command(c,Native.SET_TEXTURE_PLAYER,cosmetic,cosmetic.texture());}
                if(texture.animated()){command(c,Native.BIND_ANIMATED_TEXTURE,cosmetic,cosmetic.texture());alternate=true;}else alternate=texture.uploadable()&&texture.alternateModel();
            }else alternate=cloak.in14736();
        }
        Waila.ModelPass pass=alternate?Waila.ModelPass.CLOAK_07732:version>=6?Waila.ModelPass.CLOAK_00333:Waila.ModelPass.CLOAK_NATIVE_00625;
        c.model(new Waila.ModelDraw(pass,player,cosmetic,w,h,alternate||version>=6?.0315f:.0625f));
        c.state(Waila.State.M_01247);c.state(Waila.State.M_01249);c.pop();c.state(Waila.State.M_01260);c.state(Waila.State.M_01498);
    }
    private void gecko(Waila.Canvas c,Waila.Entity player,Waila.Cosmetic cosmetic,float x,float y,int w,int h,int version,Waila.ModelResources models){
        Gecko g=Objects.requireNonNull(models.previewResources().gecko(cosmetic,player),"C_01866.m_08198 native evaluator required");
        if(!g.allowed())return;boolean present=g.modelPresent();if(!g.metadataPresent()||!present)return;
        g.obtainSharedEvaluator();g.seedCosmeticState();g.bindEvaluator();g.setLivingAnimations();if(!g.geometryPresent())return;String resource=g.texture();if(g.miniMe()&&player!=null){MiniMe.Skin skin=g.skin();if(skin!=null&&skin.uploaded())resource=miniMe.select(resource,skin,models.previewResources().miniMeBackend());}
        c.push(0,0,1);c.translate(x+w/2.0f,y+(h-3.0f),50);c.scale3(-40,40,40);c.translate(0,1.5,0);c.rotate(180,0,0,1);c.rotate(22.5f,1,0,0);c.rotate(-45,0,1,0);c.rotate(180,0,1,0);c.state(Waila.State.M_01248);c.state(Waila.State.M_01245);c.color(-1);c.state(Waila.State.LIGHTING_00886);c.state(Waila.State.M_01259);c.state(Waila.State.M_01263);
        for(Transform transform:g.transforms())transform.draw(c);
        Texture texture=g.loadedTexture(resource);
        // Original C_01866 only pops/restores inside this condition. Preserve its unmatched-push defect.
        if(!texture.present())return;
        if(texture.imagePresent()){if(texture.uploadable())command(c,Native.SET_UPLOAD_TRUE,cosmetic,resource);if(texture.animated())command(c,Native.BIND_ANIMATED_TEXTURE,cosmetic,resource);}
        for(String bone:List.of("bipedLeftArm","bipedRightArm","bipedHead","bipedBody","bipedLeftLeg","bipedRightLeg"))g.boneHidden(bone,false);
        Waila.ModelDraw draw=new Waila.ModelDraw(Waila.ModelPass.GECKO,player,cosmetic,w,h,0,null,resource,"",false);
        if(!models.modernRenderPath())c.model(draw);
        else if(g.modernBufferSourcePresent()){
            c.state(Waila.State.LIGHTING_00887);
            if(g.bufferPresent()){
                command(c,Native.PUSH_NATIVE_POSE,cosmetic,resource);if(version>=30)command(c,Native.UNBIND_GUI_GRAPHICS,cosmetic,resource);c.model(draw);if(version>=30)command(c,Native.BIND_GUI_GRAPHICS,cosmetic,resource);command(c,Native.POP_NATIVE_POSE,cosmetic,resource);
                if(g.unwrapMultiBuffer())command(c,Native.UNWRAP_MULTI_BUFFER,cosmetic,resource);
                if(g.canEndBatch()){command(c,Native.END_BATCH,cosmetic,resource);command(c,Native.END_BATCH_PIPELINE,cosmetic,resource);}
            }
        }
        c.state(Waila.State.LIGHTING_00888);c.state(Waila.State.M_01260);c.state(Waila.State.M_01247);c.state(Waila.State.M_01249);c.state(Waila.State.M_01498);c.pop();
    }
    private static void command(Waila.Canvas c,Native value,Waila.Cosmetic cosmetic,String resource){c.previewNative(value,cosmetic,resource);}
    private static String path(String resource){int colon=resource.indexOf(':');return colon<0?resource:resource.substring(colon+1);}
}
