package dev.lunarmodules.modules.radio;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.security.*;
import java.util.*;
import java.util.function.*;

/** Portable orchestration of Radio and its C_03393 painter. Never opens an audio device. */
public final class Radio implements AutoCloseable {
    public static final String ID = "RADIO", LEDGER_STATUS = "MISMATCH";
    public static final String PLAY = "lunar:icons/assets/play-15x15-other.png";
    public static final String PAUSE = "lunar:icons/assets/pause-16x16.png";
    public static final String MISSING = "lunar:icons/radio/missing.png";
    public static final String IMAGE_FALLBACK = "lunar:backgrounds/dirt_background.png";
    public static final HudSize SIZE = new HudSize(22,24,64,60,140,300);
    public final Settings settings = new Settings();
    public final HudSettings hud = new HudSettings(0,0,Anchor.TOP_LEFT,SIZE);
    public final HudPositionState position = new HudPositionState(hud);

    public static final class Settings {
        public int volume=50;
        public boolean muteRadio, showCoverArt=true, showProgress=true;
        // The typo in boldAristName is an original persisted key.
        public String playPauseKeybind="KEY_NONE",skipTrackKeybind="KEY_NONE",muteSongKeybind="KEY_NONE",openStationListKeybind="KEY_NONE";
        public boolean boldSongName=true,boldAristName,songScrollAnimation=true,showWhenNothingPlaying,showDuration=true,showPlayButton=true;
        public HudColor songNameTextColor=HudColor.constant(-1),artistNameTextColor=HudColor.constant(-1),radioProgressBarColor=HudColor.constant(0xff4f94fc);
    }
    public record Track(String title,List<String> artistNames,String imageUrl,int remainingSkips) {
        public Track { Objects.requireNonNull(title);artistNames=List.copyOf(artistNames);Objects.requireNonNull(imageUrl); }
    }
    public record Controls(boolean muted,float volume,boolean playing) {}
    public record Progress(float duration,float position) {}
    public record State(Track track,Controls controls,Progress progress) {}
    public sealed interface Request permits SetPlaying,SetVolume,SetMuted,NextTrack,OpenSelector {}
    public record SetPlaying(boolean playing) implements Request {}
    public record SetVolume(float volume) implements Request {}
    public record SetMuted(boolean muted) implements Request {}
    public record NextTrack() implements Request {}
    public record OpenSelector() implements Request {}
    /** Exact STYNGR RPC boundary; adapters own connection and external playback implementation. */
    public interface Connection {
        boolean open();
        void listen(Consumer<Track> track,Consumer<Controls> controls,Consumer<Progress> progress);
        void fetchState(Consumer<State> response);
        void send(Request request);
    }
    public interface Hooks {
        void submit(Runnable task);
        UUID localPlayerId();
        Map<UUID,PlayerState> playerStates();
        void notification(boolean error,String translationKey,Object... arguments);
    }
    /** C_03009.C_03010: preserve every field when replacing only f_07781. */
    public interface PlayerData {}
    public record PlayerState(float field07776,float field07777,float field07778,boolean field07779,
                              int field07780,boolean playing,PlayerData field07782) {
        public PlayerState withPlaying(boolean value){return playing==value?this:new PlayerState(field07776,field07777,field07778,field07779,field07780,value,field07782);}
    }
    public record ImageRequest(String resource,String url,String relativeCacheFile,String mime,String fallback) {}
    public interface DownloadTexture {}
    /** Native downloaded-texture implementation owns decoding/network I/O; policy stays here. */
    public interface Images {
        void createCacheDirectory(String relativeDirectory) throws IOException;
        void reportDirectoryFailure(IOException failure,String context);
        DownloadTexture createDownloadedTexture(ImageRequest request) throws Exception;
        void setMimeType(DownloadTexture texture,String mime);
        void loadTexture(String resource,DownloadTexture texture);
        void delete(String resource);
    }
    public enum Font { ROBOTO_LIGHT_18, ROBOTO_BOLD_18, ROBOTO_LIGHT_16, ROBOTO_BOLD_16, ROBOTO_MEDIUM_10 }
    public interface Canvas extends HudCanvas {
        float width(Font font,String text);
        String trim(Font font,String text,float availableWidth);
        float draw(Font font,String text,float x,float y,int argb,boolean shadow);
        void texture(String resource,float x,float y,float width,float height,int argb);
        RadioStencil.Backend stencilBackend();
    }
    public record Frame(double viewportWidth,double viewportHeight,int vanillaFontHeight,long systemTime,long wallTime,
                        float guiScale,float pixelGrid,float mouseX,float mouseY) {}
    public record Render(HudPlacement placement,float width,float height,float textX,float textY,float textWidth,float scroll,float progressWidth) {}
    private record Cached(String resource,long lastAccess) {}
    private final Supplier<Optional<Connection>> connection;
    private final Hooks hooks;
    private final Images images;
    private final Supplier<UUID> uuids;
    private final LongSupplier tickerNanos;
    private final LinkedHashMap<String,Cached> covers=new LinkedHashMap<>(10,0.75f,true);
    private Track track;
    private Controls controls;
    private Progress progress;
    private String artists;
    private long lastFetch,scrollStart;
    private float scroll,width,height,buttonX,buttonY;
    private boolean forward=true;
    private boolean buttonHovered;
    private long buttonHoverStart;
    public final RadioStencil stencil;

    public Radio(Supplier<Optional<Connection>> connection,Hooks hooks,Images images,Supplier<UUID> uuids,LongSupplier tickerNanos) {
        this(connection,hooks,images,uuids,tickerNanos,new RadioStencil());
    }
    public Radio(Supplier<Optional<Connection>> connection,Hooks hooks,Images images,Supplier<UUID> uuids,LongSupplier tickerNanos,RadioStencil sharedStencil) {
        this.connection=Objects.requireNonNull(connection);this.hooks=Objects.requireNonNull(hooks);
        this.images=Objects.requireNonNull(images);this.uuids=Objects.requireNonNull(uuids);this.tickerNanos=Objects.requireNonNull(tickerNanos);
        stencil=Objects.requireNonNull(sharedStencil);
        hud.enabled=true;
    }
    public void onConnection(Connection value) { Objects.requireNonNull(value).listen(this::onTrack,this::onControls,this::onProgress); }
    private void setTrack(Track value) { track=value;artists=value==null?null:String.join(", ",value.artistNames()); }
    public void onTrack(Track value) { setTrack(value);hooks.submit(this::publishPlaying); }
    public void onControls(Controls value) { controls=Objects.requireNonNull(value);settings.volume=(int)(value.volume()*100.0f);settings.muteRadio=value.muted();hooks.submit(this::publishPlaying); }
    public void onProgress(Progress value) { progress=value; }
    public boolean playing() { return track!=null&&controls!=null&&controls.playing(); }
    private void publishPlaying() { UUID player=hooks.localPlayerId();if(player!=null)hooks.playerStates().computeIfPresent(player,(id,state)->state.withPlaying(playing())); }
    /** C_04508 cadence: strict >2000, including fetch on a present non-OPEN connection. */
    public void tick(LongSupplier sourceTime) {
        if(sourceTime.getAsLong()-lastFetch>2000L) {
            connection.get().ifPresent(c->{
                if(!c.open()) {setTrack(null);controls=null;progress=null;publishPlaying();}
                c.fetchState(s->{
                    setTrack(s.track());
                    controls=new Controls(s.controls().muted(),s.controls().volume(),track!=null&&s.controls().playing());
                    progress=new Progress(s.progress().duration(),s.progress().position());
                    settings.volume=(int)(controls.volume()*100.0f);settings.muteRadio=controls.muted();
                    hooks.submit(this::publishPlaying);
                });
            });
            lastFetch=sourceTime.getAsLong();
        }
    }
    public void playPauseKey() { if(controls!=null&&track!=null) connection.get().ifPresent(c->{boolean next=!controls.playing();c.send(new SetPlaying(next));hooks.notification(false,next?"radio_resuming":"radio_pausing");}); }
    public void skipKey() {
        if(track==null)return;
        if(track.remainingSkips()<=0&&track.remainingSkips()!=-1)hooks.notification(true,"radio_out_of_skips");
        else connection.get().ifPresent(c->{c.send(new NextTrack());if(track.remainingSkips()==-1)hooks.notification(false,"radio_skipping");else{int left=track.remainingSkips()-1;hooks.notification(false,left==1?"radio_skipping_singular":"radio_skipping_plural",left);}});
    }
    public void muteKey() { setMuted(!settings.muteRadio);hooks.notification(false,settings.muteRadio?"radio_mute":"radio_unmute"); }
    public void stationKey() { connection.get().ifPresent(c->{c.send(new OpenSelector());hooks.notification(false,"radio_open_station_list");}); }
    public void setVolume(int volume) { if(volume<0||volume>100)throw new IllegalArgumentException("volume 0..100");settings.volume=volume;connection.get().ifPresent(c->c.send(new SetVolume(settings.volume/100.0f))); }
    public void setMuted(boolean value) { settings.muteRadio=value;connection.get().ifPresent(c->c.send(new SetMuted(value))); }
    /** Both these source options override load with an empty body. Server updates use silent assignment. */
    public void loadAudioSettings(Map<String,?> ignored) { }
    public boolean containsButton(float x,float y,float guiScale) {
        double bx=buttonX*hud.scale*guiScale,by=buttonY*hud.scale*guiScale,bw=13.0f*hud.scale*guiScale,bh=16.0f*hud.scale*guiScale;
        return x>=bx&&x<=bx+bw&&y>=by&&y<=by+bh;
    }
    public boolean click(int button,boolean clickAction,float x,float y,float guiScale) {
        if(button!=0||!clickAction||track==null||!settings.showPlayButton||!containsButton(x,y,guiScale))return false;
        if(controls!=null)connection.get().ifPresent(c->c.send(new SetPlaying(!controls.playing())));
        return true;
    }
    public String cover(String title,String url) {
        Objects.requireNonNull(title);long now=tickerNanos.getAsLong();Cached entry=covers.get(title);
        if(entry!=null&&now-entry.lastAccess()<1_200_000_000_000L){covers.put(title,new Cached(entry.resource(),now));return entry.resource();}
        if(entry!=null){covers.remove(title);images.delete(entry.resource());}
        // Original m_17915 explicitly invokes String.valueOf(Object) before concat.
        String resource="lunar:styngr_cover_art/"+String.valueOf(uuids.get());
        try{loadCover(resource,url);}
        catch(Exception e){throw new RuntimeException(new java.util.concurrent.ExecutionException(e));}
        covers.put(title,new Cached(resource,tickerNanos.getAsLong()));
        if(covers.size()>60){Iterator<Cached> it=covers.values().iterator();Cached old=it.next();it.remove();images.delete(old.resource());}
        return resource;
    }
    /** C_04879.m_26463: mkdir failure reports and returns, so the resource identity is still cached. */
    private void loadCover(String resource,String url) throws Exception {
        try{images.createCacheDirectory("downloaded-images");}
        catch(IOException failure){images.reportDirectoryFailure(failure,"Loading Downloads");return;}
        DownloadTexture texture=images.createDownloadedTexture(new ImageRequest(resource,url,"downloaded-images/"+md5(url)+".png","image/png",IMAGE_FALLBACK));
        images.setMimeType(texture,"image/png");images.loadTexture(resource,texture);
    }
    public void cleanUpExpiredCovers() {long now=tickerNanos.getAsLong();Iterator<Cached> it=covers.values().iterator();while(it.hasNext()){Cached c=it.next();if(now-c.lastAccess()>=1_200_000_000_000L){it.remove();images.delete(c.resource());}}}
    /** Explicit host disposal; the owner itself has no disable-time invalidation override. */
    @Override public void close(){Iterator<Cached> it=covers.values().iterator();while(it.hasNext()){Cached c=it.next();it.remove();images.delete(c.resource());}}
    private static String md5(String text){try{return HexFormat.of().formatHex(MessageDigest.getInstance("MD5").digest(text.getBytes(StandardCharsets.UTF_8)));}catch(NoSuchAlgorithmException e){throw new AssertionError(e);}}
    public static String truncate(Canvas c,Font font,String value,int width){return value!=null&&!(c.width(font,value)<=width)?c.trim(font,value,width-c.width(font,"..."))+"...":value;}
    public static String duration(float value){int seconds=(int)value;return String.format("%02d:%02d",seconds/60,seconds%60);}
    public static int darken(int argb,int factor){return (argb>>24&255)<<24|((argb>>16&255)*factor/255)<<16|((argb>>8&255)*factor/255)<<8|(argb&255)*factor/255;}
    public void backgroundSizeChanged(int w,int h){hud.setBackgroundSize(w,h);width=w;height=h;}
    public boolean visible(){return settings.showWhenNothingPlaying||track!=null;}
    public boolean sourcePainterFlag(){return !settings.songScrollAnimation;}
    public Track track(){return track;} public Controls controls(){return controls;} public Progress progress(){return progress;}
    public float scroll(){return scroll;} public long scrollStart(){return scrollStart;} public boolean forward(){return forward;}
    public Render render(Canvas c,Frame f){
        Objects.requireNonNull(c);Objects.requireNonNull(f);if(!hud.enabled||!visible())return null;
        HudPlacement p=HudPlacement.calculate(hud.anchor,f.viewportWidth(),f.viewportHeight(),width,height,hud.x,hud.y,hud.scale);
        if(hud.positionGridFactor>0)p=p.pixelAligned(hud.positionGridFactor);
        c.push(0,0,hud.scale);try{return paint(c,p,f);}finally{c.pop();}
    }
    /** Direct C_03393 draw, for a dispatcher that has already pushed the effective scale. */
    public Render paint(Canvas c,HudPlacement p,Frame f){
        float x=p.x(),y=p.y();String title=track==null?"Nothing playing":track.title();
        Font song=settings.boldSongName?Font.ROBOTO_BOLD_18:Font.ROBOTO_LIGHT_18;
        Font artist=settings.boldAristName?Font.ROBOTO_BOLD_16:Font.ROBOTO_LIGHT_16;
        float w=140.0f,fh=f.vanillaFontHeight(),h=Math.max(fh,hud.backgroundHeight)+4.0f,bar=6.0f;
        width=w;height=h;
        float ty=y+(h-fh)/2.0f-8.0f,tx=settings.showCoverArt?x+h:x+2.0f;
        float available=w-(tx-x)-(settings.showPlayButton?15.0f:1.0f),titleWidth=c.width(song,title);
        boolean tooWide=titleWidth>available;
        if(!settings.showProgress){tx+=3.0f;available-=3.0f;ty+=3.0f;}
        if(hud.background){backdrop(c,x,y,w,h,hud.backgroundColorEffect==null?HudColor.constant(hud.backgroundColor):hud.backgroundColorEffect);if(hud.border)border(c,x,y,w,h,hud.borderThickness,hud.borderColorEffect==null?HudColor.constant(hud.borderColor):hud.borderColorEffect);}
        if(settings.showCoverArt){float radius=h/2.0f;if(settings.showProgress)radius-=bar/2.0f;c.texture(track==null?MISSING:cover(track.title(),track.imageUrl()),x,y,radius*2.0f,radius*2.0f,-1);}
        if(tooWide&&settings.songScrollAnimation){if(scrollStart==0L)scrollStart=f.systemTime();long elapsed=f.systemTime()-scrollStart;if(elapsed>2000L){float distance=(float)(elapsed-2000L)/1000.0f*30.0f;if(forward){scroll=Math.min(distance,titleWidth-available);if(scroll>=titleWidth-available){forward=false;scrollStart=f.systemTime();}}else{scroll=Math.max(titleWidth-available-distance,0.0f);if(scroll<=0.0f){forward=true;scrollStart=f.systemTime();}}}}
        else{scroll=0;scrollStart=0;forward=true;}
        if(settings.songScrollAnimation){stencil.begin(c.stencilBackend());stencil.mask(c.stencilBackend(),tx,ty,available,h);}else title=truncate(c,song,title,(int)available);
        String artistText=truncate(c,artist,artists,(int)available);
        if((settings.songNameTextColor.at(0)>>>24)>0)draw(c,song,title,tx-scroll,ty,settings.songNameTextColor);
        if(settings.songScrollAnimation){stencil.end(c.stencilBackend());stencil.composite(c.stencilBackend(),tx,ty,available,h,hud.scale,f.guiScale(),f.viewportWidth(),f.viewportHeight());}
        if((settings.artistNameTextColor.at(0)>>>24)>0)draw(c,artist,artistText,tx,ty+10.0f,settings.artistNameTextColor);
        float progressWidth=0;
        if(settings.showProgress){if(track!=null&&progress!=null)progressWidth=progress.position()/progress.duration()*w;int color=settings.radioProgressBarColor.at(0);c.fill(x,y+h-bar,w,bar,darken(color,180));c.fill(x,y+h-bar,progressWidth,bar,color);if(track!=null&&progress!=null&&settings.showDuration){c.draw(Font.ROBOTO_MEDIUM_10,"§o"+duration(progress.position()),x+1.0f,y+h-bar,-1,false);c.draw(Font.ROBOTO_MEDIUM_10,"§o"+duration(progress.duration()),x+w-15.0f,y+h-bar,-1,false);}}
        if(settings.showPlayButton){float by=(h-(settings.showProgress?bar:0.0f))/2.0f-8.0f;buttonX=Math.round((x+w-14.0f)*f.pixelGrid())/f.pixelGrid();buttonY=Math.round((y+by)*f.pixelGrid())/f.pixelGrid();boolean hover=containsButton(f.mouseX(),f.mouseY(),f.guiScale());float px=f.mouseX()/hud.scale/f.guiScale(),py=f.mouseY()/hud.scale/f.guiScale();boolean inside=px>buttonX&&px<buttonX+13&&py>buttonY&&py<buttonY+16;float ix=buttonX+13.0f/2.0f-7.0f/2.0f,iy=buttonY+16.0f/2.0f-7.0f/2.0f;ix=Math.round(ix*f.pixelGrid())/f.pixelGrid();iy=Math.round(iy*f.pixelGrid())/f.pixelGrid();c.texture(playing()?PAUSE:PLAY,ix,iy,7,7,buttonColor(hover&&inside,f.wallTime()));}
        return new Render(p,w,h,tx,ty,available,scroll,progressWidth);
    }
    private static void draw(Canvas c,Font font,String text,float x,float y,HudColor color){if(text==null)return;if(!color.animated()){c.draw(font,text,x,y,color.at(x+y),false);return;}for(char ch:stripFormatting(text).toCharArray())x=c.draw(font,String.valueOf(ch),x,y,color.at(x+y),false)+1.0f;}
    private static String stripFormatting(String text){return text.replaceAll("(?i)§[0-9A-FK-OR]","");}
    private int buttonColor(boolean hovered,long now){if(hovered!=buttonHovered){buttonHovered=hovered;buttonHoverStart=now;}long remaining=buttonHoverStart+125L-now;if(buttonHoverStart!=0&&remaining>0){float t=(float)(125L-remaining)/125.0f;int from=buttonHovered?1358954495:-1342177281,to=buttonHovered?-1342177281:1358954495,result=0;for(int shift:new int[]{16,8,0,24})result|=((int)Math.abs(t*(to>>shift&255)+(1.0f-t)*(from>>shift&255))&255)<<shift;return result;}return hovered?-1342177281:1358954495;}
    public static void backdrop(HudCanvas c,float x,float y,float w,float h,HudColor color){Decoration.background(c,x,y,w,h,color);}
    public static void border(HudCanvas c,float x,float y,float w,float h,float thickness,HudColor color){Decoration.border(c,x,y,w,h,thickness,color);}
}
