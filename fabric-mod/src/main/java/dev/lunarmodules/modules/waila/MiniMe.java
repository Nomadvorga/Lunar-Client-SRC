package dev.lunarmodules.modules.waila;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/** C_01874.m_08414/cache removal and C_01871.C_01872.m_08225 pixel construction. */
public final class MiniMe {
    public record Skin(boolean uploaded,String resource) {}
    public interface Texture {boolean uploaded();void upload(boolean value);String resource();void delete();}
    public interface Backend {
        UUID nextUuid();
        /** Native C_01871 loader, FULL area; adapter feeds decoded pixels to compose below. */
        Texture create(String output,String base,String skin);
        void register(String resource,Texture texture);
    }
    public interface SkinImages {
        boolean filePresent();BufferedImage decodeFile() throws IOException;
        boolean nativeImagePresent();BufferedImage convertNativeImage();
    }
    public static BufferedImage loadAndCompose(BufferedImage base,SkinImages source,int mcVersion){
        BufferedImage skin=null;boolean swapped=false;
        try{if(source.filePresent())skin=source.decodeFile();else if(mcVersion>=28&&source.nativeImagePresent()){skin=source.convertNativeImage();swapped=true;}}
        catch(IOException failure){throw new RuntimeException(failure);}
        return compose(base,skin,swapped);
    }
    private final Map<String,Texture> textures=new ConcurrentHashMap<>();
    public String select(String base,Skin skin,Backend backend){
        if(skin==null||!skin.uploaded())return base;
        Texture texture;
        if(textures.containsKey(skin.resource())){texture=textures.get(skin.resource());if(texture==null)return base;}
        else{String output="lunar:"+path(base)+"_minime_"+backend.nextUuid();texture=backend.create(output,base,skin.resource());backend.register(output,texture);textures.put(skin.resource(),texture);}
        if(!texture.uploaded()){texture.upload(true);return base;}return texture.resource();
    }
    public void playerRemoved(String skin){Texture texture=textures.remove(skin);if(texture!=null)texture.delete();}
    public static BufferedImage compose(BufferedImage base,BufferedImage skin,boolean nativeBgra){
        BufferedImage image=new BufferedImage(base.getWidth(),base.getHeight(),BufferedImage.TYPE_INT_ARGB);
        if(skin==null)return image;
        for(int x=0;x<base.getWidth();x++)for(int y=0;y<base.getHeight();y++)image.setRGB(x,y,base.getRGB(x,y));
        for(int x=0;x<64;x++)for(int y=0;y<64;y++)image.setRGB(x,y,0);
        if(skin.getHeight()==64){for(int x=0;x<skin.getWidth();x++)for(int y=0;y<skin.getHeight();y++)if((y>=8||x>=8)&&(x<56||y<16||y>=48))image.setRGB(x,y,pixel(skin.getRGB(x,y),nativeBgra));}
        else if(skin.getHeight()==32){
            for(int x=0;x<skin.getWidth();x++)for(int y=0;y<skin.getHeight();y++)if((y>=16||x<32)&&(y>=8||x>=8)&&x<56)image.setRGB(x,y,pixel(skin.getRGB(x,y),nativeBgra));
            for(int x=0;x<16;x++)for(int y=16;y<32;y++)image.setRGB(x+16,y+32,pixel(skin.getRGB(x,y),nativeBgra));
            for(int x=40;x<56;x++)for(int y=16;y<32;y++)image.setRGB(x-8,y+32,pixel(skin.getRGB(x,y),nativeBgra));
        }
        return image;
    }
    private static int pixel(int color,boolean swap){return swap?(color&0xff000000)|(color&255)<<16|(color&0xff00)|(color>>16&255):color;}
    private static String path(String resource){int colon=resource.indexOf(':');return colon<0?resource:resource.substring(colon+1);}
}
