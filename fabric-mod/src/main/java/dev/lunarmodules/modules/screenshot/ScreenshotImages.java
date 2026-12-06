package dev.lunarmodules.modules.screenshot;

import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.*;
import javax.imageio.*;
import javax.imageio.metadata.*;
import javax.imageio.stream.MemoryCacheImageOutputStream;

/** Screenshot readback dispatch, RGB conversion, vertical flip, padded-target crop and PNG metadata. */
public final class ScreenshotImages {
    private ScreenshotImages(){}
    public interface Texture{}
    public interface Target {int width();int height();int textureWidth();int textureHeight();Texture colorTexture(boolean depth);}
    public interface Readback {void rgba8(Texture texture,int x,int y,int width,int height,Consumer<ByteBuffer> callback);}
    public interface Directories extends Screenshot.Existing {boolean mkdir(Path directory);}
    public interface GameCapture {int displayWidth();int displayHeight();Target mainTarget();boolean source01544();}
    public interface Storage {void mkdirs(Path parent)throws IOException;void write(Path file,byte[] bytes)throws IOException;}
    public interface CanonicalPath {String resolve(Path file)throws IOException;}
    public interface Effects {
        void clipboard(BufferedImage image);void submit(Runnable task);void chat(List<Screenshot.ChatPart> parts);
        boolean recordServiceAvailable();void recordScreenshot(byte[] request);void failure(String operation,Exception exception);
    }
    public record CaptureOptions(Screenshot.Settings settings,boolean suppressCopyButton,Function<String,String> translate,Supplier<UUID> randomId,Supplier<ScreenshotMetadata.Snapshot> metadata,BooleanSupplier metadataWorldDetails,CanonicalPath canonicalPath){}
    public record StandardCapture(Directories directories,Supplier<java.time.Instant> time,Locale locale,TimeZone timezone,GameCapture game,CaptureOptions options,Readback readback,Executor workers,Storage storage,Effects effects) {
        public void capture(Screenshot module,Path dataDirectory){Path dir=dataDirectory.resolve("screenshots");if(!directories.exists(dir))directories.mkdir(dir);Path file=Screenshot.nextFile(dir,time.get(),locale,timezone,directories);CaptureOptions bound=new CaptureOptions(module==null?null:module.settings,options.suppressCopyButton,options.translate,options.randomId,options.metadata,options.metadataWorldDetails,options.canonicalPath);ScreenshotImages.capture(file,game.displayWidth(),game.displayHeight(),game.mainTarget(),game.source01544(),true,null,()->{},bound,readback,workers,storage,effects);}
    }
    public static void flipRows(int[] pixels,int width,int height){int[] temp=new int[width];for(int y=0;y<height/2;y++){System.arraycopy(pixels,y*width,temp,0,width);System.arraycopy(pixels,(height-1-y)*width,pixels,y*width,width);System.arraycopy(temp,0,pixels,(height-1-y)*width,width);}}
    /** Mutates the supplied readback exactly once, dropping alpha and swapping R/B before vertical flip. */
    public static BufferedImage compose(int[] pixels,int width,int height,Target target,boolean source01544,Function<int[],BufferedImage> custom){for(int i=0;i<pixels.length;i++){int color=pixels[i];int red=color&255,green=color&0xff00,blue=color&0xff0000;pixels[i]=red<<16|green|blue>>16;}flipRows(pixels,width,height);if(custom!=null)return custom.apply(pixels);BufferedImage image;if(source01544){image=new BufferedImage(target.width(),target.height(),BufferedImage.TYPE_INT_RGB);int offset=target.textureHeight()-target.height();for(int y=offset;y<target.textureHeight();y++)for(int x=0;x<target.width();x++)image.setRGB(x,y-offset,pixels[y*target.textureWidth()+x]);}else{image=new BufferedImage(width,height,BufferedImage.TYPE_INT_RGB);image.setRGB(0,0,width,height,pixels,0,width);}return image;}
    public static void capture(Path file,int width,int height,Target target,boolean source01544,boolean withMetadata,Function<int[],BufferedImage> custom,Runnable completion,CaptureOptions options,Readback readback,Executor imageWorkers,Storage storage,Effects effects){
        if(source01544){width=target.textureWidth();height=target.textureHeight();}
        int capturedWidth=width,capturedHeight=height;
        Objects.requireNonNull(readback,"native RGBA8 readback").rgba8(target.colorTexture(false),0,0,width,height,bytes->{
            int[] pixels=new int[bytes.remaining()/4];bytes.asIntBuffer().get(pixels);
            Objects.requireNonNull(imageWorkers).execute(()->{
                BufferedImage image=compose(pixels,capturedWidth,capturedHeight,target,source01544,custom);
                try {
                    if(!withMetadata){storage.mkdirs(file.getParent());storage.write(file,png(image,null));completion.run();return;}
                    UUID id=Objects.requireNonNull(options).randomId.get();
                    try {
                        ScreenshotMetadata.Message data=ScreenshotMetadata.build(options.metadata.get(),id,options.metadataWorldDetails.getAsBoolean(),image.getWidth(),image.getHeight());
                        byte[] encoded=png(image,data,()->{if(effects.recordServiceAvailable())effects.recordScreenshot(data.recordScreenshotRequest());});
                        storage.write(file,encoded);
                    }catch(Exception e){effects.failure("Save Screenshot with Metadata",e);storage.write(file,png(image,null));}
                    if(options.settings!=null){
                        String saved;if(options.settings.copyAutomatically){saved=options.translate.apply("savedAndCopiedScreenshot");effects.clipboard(image);}else saved=options.translate.apply("savedScreenshot");
                        List<Screenshot.ChatPart> parts=Screenshot.savedChat(file,id,options.settings,options.suppressCopyButton,options.translate,options.canonicalPath.resolve(file),saved);effects.submit(()->effects.chat(parts));
                    }
                    completion.run();
                }catch(IOException e){effects.failure("Couldn't save screenshot",e);}
            });
        });
    }
    public static byte[] png(BufferedImage image,ScreenshotMetadata.Message data)throws IOException{
        return png(image,data,()->{});
    }
    private static byte[] png(BufferedImage image,ScreenshotMetadata.Message data,Runnable metadataPrepared)throws IOException{
        ByteArrayOutputStream bytes=new ByteArrayOutputStream();
        if(data==null){ImageIO.write(image,"png",bytes);return bytes.toByteArray();}
        ImageWriter writer=ImageIO.getImageWritersByFormatName("png").next();
        try {
            ImageWriteParam param=writer.getDefaultWriteParam();
            IIOMetadata metadata=writer.getDefaultImageMetadata(ImageTypeSpecifier.createFromBufferedImageType(BufferedImage.TYPE_INT_RGB),param);
            if(metadata.isReadOnly()||!metadata.isStandardMetadataFormatSupported())throw new IllegalArgumentException("The writer does not support metadata!");
            IIOMetadataNode root=new IIOMetadataNode("javax_imageio_png_1.0"),text=new IIOMetadataNode("tEXt");
            for(var entry:List.of(Map.entry("lc_1",data.screenshot()),Map.entry("lc_2",data.extra()))){
                IIOMetadataNode n=new IIOMetadataNode("tEXtEntry");n.setAttribute("keyword",entry.getKey());
                n.setAttribute("value",Base64.getEncoder().encodeToString(entry.getValue()));text.appendChild(n);
            }
            root.appendChild(text);metadata.mergeTree("javax_imageio_png_1.0",root);
            metadataPrepared.run();
            try(MemoryCacheImageOutputStream stream=new MemoryCacheImageOutputStream(bytes)){
                writer.setOutput(stream);writer.write(metadata,new IIOImage(image,null,metadata),param);
            }
            return bytes.toByteArray();
        }finally{writer.dispose();}
    }
}
