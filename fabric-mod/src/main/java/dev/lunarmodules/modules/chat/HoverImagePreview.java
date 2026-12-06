package dev.lunarmodules.modules.chat;

import java.awt.image.BufferedImage;
import java.io.*;
import java.lang.ref.SoftReference;
import java.net.URL;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.LongSupplier;
import java.util.regex.*;
import javax.imageio.ImageIO;

/** Recovered C_03202: URL selection, bounded async cache, pixel conversion,
 * animation, exact preview quad and texture lifetime. Does not open connections. */
public final class HoverImagePreview {
    public static final String TEXTURE="lunar:hover_image";
    public static final List<String> WHITELIST=List.of("lunr.pics","imgur.com","i.imgur.com","discordapp.com",
        "discordapp.net","media.discordapp.net","hypixel.net","prnt.sc","ibb.co","wixmp.com","fbcdn.net",
        "cdninstagram.com","redd.it","gyazo.com","twimg.com","mcstats.com","lunarclientcdn.com","moonsworth.store");
    private static final Pattern HTTPS=Pattern.compile("https://[^\\s\"']+");
    public record Request(String url,String method,Map<String,String> headers) {
        public Request { headers=Map.copyOf(headers); }
    }
    public interface Services {
        /** Guava InternetDomainName.from(host).topPrivateDomain().toString().
         * Requires the matching public suffix data; a last-two-label heuristic is wrong. */
        String topPrivateDomain(String host) throws Exception;
        /** Must use a single daemon worker, matching the source. Tests execute or queue locally. */
        Future<BufferedImage> submit(Callable<BufferedImage> task);
        /** Injected transport; no built-in implementation opens connections. */
        Connection open(Request request) throws Exception;
        /** Guava cache expiry uses monotonic nanoseconds, separately from wall-clock animation. */
        long cacheNanos();
        Object createNativeTexture(BufferedImage convertedPixels);
        void deleteTexture(String resource);
        void loadTexture(String resource,Object texture);
        void error(Exception exception);
    }
    public interface Connection {
        InputStream input() throws Exception;
        void disconnect();
    }
    public record Pointer(double x,double y) {}
    public enum ReplayAnchor {
        START,CENTER,END;
        public int apply(int offset,int size){return this==START?offset:(this==CENTER?size/2-offset:size-offset);}
    }
    /** GuiScreenContext.m_19470/m_19471, including int anchoring before float interpolation. */
    public record ReplayPointer(int previousX,int x,int previousY,int y,ReplayAnchor xAnchor,
                                ReplayAnchor yAnchor,float partialTicks,int scaledWidth,int scaledHeight) {
        public Pointer position(){int px=xAnchor.apply(previousX,scaledWidth),nx=xAnchor.apply(x,scaledWidth);
            int py=yAnchor.apply(previousY,scaledHeight),ny=yAnchor.apply(y,scaledHeight);
            return new Pointer(Math.round(px+(nx-px)*partialTicks),Math.round(py+(ny-py)*partialTicks));}
    }
    public record Frame(int width,int height,Pointer pointer,ReplayPointer replayPointer,
                        boolean chatOrChatGuiScreen,boolean shiftDown,boolean versionAtLeast6) {}
    public record Vertex(double x,double y,double z,float u,float v,int red,int green,int blue,int alpha) {}
    public interface Canvas {
        /** Exact C_00424.m_01243 native state operation; not a generic preview callback. */
        void stateM01243();
        void color(float r,float g,float b,float a);
        void translate(double x,double y,double z);
        void texturedQuad(String texture,List<Vertex> vertices,boolean batched);
    }
    public record Geometry(double x,double y,double width,double height,List<Vertex> vertices) {
        public Geometry { vertices=List.copyOf(vertices); }
    }
    private static final class Cached {
        final SoftReference<Future<BufferedImage>> future;long lastAccess;
        Cached(Future<BufferedImage> future,long now){this.future=new SoftReference<>(future);lastAccess=now;}
    }
    private final ChatSettings settings;
    private final LongSupplier clock;
    private final Services services;
    private final List<String> custom=new ArrayList<>();
    private final List<String> urls=new ArrayList<>(2);
    private final LinkedHashMap<String,Cached> cache=new LinkedHashMap<>(16,0.75F,true);
    private int urlIndex;
    private boolean active;
    private String selected;
    private Future<BufferedImage> pending;
    private BufferedImage converted;
    private Object texture;
    private long animationStart;
    private boolean animationActive=true,inverted;

    public HoverImagePreview(ChatSettings settings,LongSupplier clock,Services services){
        this.settings=Objects.requireNonNull(settings);this.clock=Objects.requireNonNull(clock);this.services=Objects.requireNonNull(services);
    }
    public void setCustomDomains(String[] domains){custom.clear();for(String domain:domains)custom.add(domain.toLowerCase(Locale.ROOT));}
    public List<String> urls(){return List.copyOf(urls);}
    public String selectedUrl(){return selected;}
    public boolean active(){return active;}
    public int cachedCount(){return cache.size();}
    public void clearCache(){cache.clear();} // source invalidation does not cancel futures or reset visible state
    public static String rewrite(String url){
        if(url.startsWith("https://lunr.pics/"))return url.replace("https://lunr.pics/","https://lunr.pics/i/")+".png";
        if(url.startsWith("https://imgur.com/"))return url.replace("https://imgur.com/","https://i.imgur.com/")+".png";
        return url;
    }
    /** Explicit URL is used verbatim; only message-extracted URLs are rewritten. */
    public boolean hover(String explicitUrl,String hoveredMessage,boolean versionAtLeast6){
        if(!settings.hoverImagePreview)return false;
        urls.clear();
        if(explicitUrl!=null)urls.add(explicitUrl);
        else{
            if(hoveredMessage==null)return false;
            String text=Pattern.compile("(?i)\u00a7[0-9A-FK-OR]").matcher(hoveredMessage).replaceAll("");
            Matcher matcher=HTTPS.matcher(text);while(matcher.find())urls.add(rewrite(matcher.group()));
        }
        if(urls.isEmpty())return false;
        String url=urls.get(urlIndex%urls.size()); // preserve signed overflow semantics of source index
        if(active&&url.equals(selected))return true;
        try{
            Future<BufferedImage> future=cached(url,versionAtLeast6);
            if(urls.size()>1&&active&&pending!=null&&pending.isDone()&&!future.isDone())return true;
            pending=future;active=true;selected=url;texture=null;converted=null;return true;
        }catch(RuntimeException ex){services.error(ex);return false;}
    }
    private Future<BufferedImage> cached(String url,boolean versionAtLeast6){
        long now=services.cacheNanos();cache.entrySet().removeIf(e->now-e.getValue().lastAccess>=TimeUnit.MINUTES.toNanos(5)||e.getValue().future.get()==null);
        Cached item=cache.get(url);Future<BufferedImage> future=item==null?null:item.future.get();
        if(future!=null){item.lastAccess=now;return future;}
        future=requestAllowed(url,versionAtLeast6);cache.put(url,new Cached(future,now));
        while(cache.size()>10)cache.remove(cache.keySet().iterator().next());return future;
    }
    private Future<BufferedImage> requestAllowed(String url,boolean versionAtLeast6){
        String domain;
        try{domain=services.topPrivateDomain(new URL(url).getHost());}catch(Exception ex){return CompletableFuture.completedFuture(null);}
        if(!WHITELIST.contains(domain)&&!custom.contains(domain))return CompletableFuture.completedFuture(null);
        Request request=new Request(url,"GET",Map.of("Accept","image/*","User-Agent","LunarClient-Java"));
        return Objects.requireNonNull(services.submit(()->{
            Connection connection=null;
            try {
                connection=services.open(request);
                try(InputStream stream=connection.input()) {
                    BufferedImage image=ImageIO.read(stream);
                    return image==null?null:copyPixels(image,versionAtLeast6);
                }
            }catch(Throwable failure){if(!(failure instanceof IOException))services.error(
                failure instanceof Exception e?e:new RuntimeException(failure));return null;}
            finally{if(connection!=null)connection.disconnect();}
        }),"image executor returned no future");
    }
    public void key(boolean eventFlag,boolean down,String key){if(!eventFlag&&down&&key.equals("KEY_LCONTROL"))urlIndex++;}
    public void reset(){active=false;pending=null;texture=null;converted=null;animationStart=0;animationActive=false;inverted=false;}
    private boolean animating(long now){return animationStart!=0&&animationStart+250L-now>0L;}
    private boolean complete(long now){return animationStart+250L-now<=0L&&animationActive;}
    private float animation(boolean shift){
        long now=clock.getAsLong();
        if(shift&&!animating(now)){
            if(animationStart==0){inverted=false;animationStart=clock.getAsLong();animationActive=true;}
            else if(complete(now)){animationStart=0;animationActive=false;inverted=!inverted;animationStart=clock.getAsLong();animationActive=true;}
        }
        if(animationStart==0)return 0.0F;
        if(complete(clock.getAsLong()))return inverted?0.0F:1.0F;
        if(!animationActive)return 0.0F;
        float elapsed=(float)(250L-(animationStart+250L-clock.getAsLong()))/(float)250L;
        return(float)Math.pow(inverted?1.0F-elapsed:elapsed,2.0F);
    }
    /** Frame receives replay-interpolated pointer from GuiScreenContext; the ordinary
     * pointer must not be substituted when replay is active. */
    public Geometry render(Frame frame,Canvas canvas){
        if(!settings.hoverImagePreview||!active||pending==null||!pending.isDone())return null;
        if(!frame.chatOrChatGuiScreen()){reset();return null;}
        try{
            BufferedImage image=pending.get();if(image==null)return null;
            if(converted==null)converted=image;
            double h=converted.getHeight(),w=converted.getWidth();
            double min=settings.minImageSize,max=settings.maxImageSize;
            if(settings.fullscreenImage&&max<100.0)max+=(100.0-max)*animation(frame.shiftDown());
            double aspect=w/h;
            if(h/frame.height()>w/frame.width()){h=clamp(h,min/100.0*frame.height(),max/100.0*frame.height());w=h*aspect;}
            else{w=clamp(w,min/100.0*frame.width(),max/100.0*frame.width());h=w/aspect;}
            Pointer pointer=frame.replayPointer()!=null?frame.replayPointer().position():frame.pointer();
            double x=pointer.x(),y=frame.versionAtLeast6()?frame.height()-pointer.y()-h:pointer.y()-h;
            if(y<0.0||y+h>frame.height())y=0.0;
            if(x+w>frame.width())x=frame.width()-w;
            if(texture==null){texture=Objects.requireNonNull(services.createNativeTexture(converted),"native texture required");
                services.deleteTexture(TEXTURE);services.loadTexture(TEXTURE,texture);}
            List<Vertex> vertices=List.of(new Vertex(x,y+h,0.0,0,1,255,255,255,255),
                new Vertex(x+w,y+h,0.0,1,1,255,255,255,255),new Vertex(x+w,y,0.0,1,0,255,255,255,255),
                new Vertex(x,y,0.0,0,0,255,255,255,255));
            Objects.requireNonNull(canvas,"preview native primitive canvas required");
            canvas.stateM01243();canvas.color(1.0F,1.0F,1.0F,1.0F);canvas.translate(0.0,0.0,200.0);
            canvas.texturedQuad(TEXTURE,vertices,true);return new Geometry(x,y,w,h,vertices);
        }catch(Exception ex){services.error(ex);return null;}
    }
    private static double clamp(double value,double min,double max){return value<min?min:(value>max?max:value);}
    /** C_04929.m_26607 exchanges red/blue, retaining alpha and green. */
    public static BufferedImage copyPixels(BufferedImage image,boolean versionAtLeast6){
        if(!versionAtLeast6)return image;
        int width=image.getWidth(),height=image.getHeight();int[] pixels=image.getRGB(0,0,width,height,null,0,width);
        for(int i=0;i<pixels.length;i++){int p=pixels[i];pixels[i]=p&0xFF000000|(p&255)<<16|((p>>8)&255)<<8|(p>>16)&255;}
        image.setRGB(0,0,width,height,pixels,0,width);return image;
    }
}
