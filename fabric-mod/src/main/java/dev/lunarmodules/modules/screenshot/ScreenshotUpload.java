package dev.lunarmodules.modules.screenshot;

import java.awt.image.BufferedImage;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.*;
import javax.imageio.ImageIO;

/** Request/response and worker/UI state policy, with no installed network, browser or clipboard backend. */
public final class ScreenshotUpload {
    private ScreenshotUpload(){}
    public record Request(URI uri,String method,Map<String,String> headers,ProgressStream body){}
    public record Response(int status,String body){}
    public interface Transport {Response send(Request request)throws IOException,InterruptedException;}
    public interface Storage {byte[] read(Path file)throws IOException;}
    public interface Effects {
        void error(String title,String details);void failure(Exception exception);void clipboard(BufferedImage image);void submit(Runnable action);
        void copiedChat(String literal);void confirmTweet(String url,URI uri,boolean sourceFlag);void openUrl(String url,String initiator);void screenshotOpened(String translationKey);void closeScreen();
    }
    public interface Authorization {void request(String scope,Consumer<String> result);}
    public interface ProgressUi {void add(UploadProgress progress);}
    public static final class ProgressStream extends ByteArrayInputStream {
        private long count;private LongConsumer listener;public ProgressStream(byte[] bytes){super(bytes);}public long count(){return count;}public void listener(LongConsumer l){listener=l;}
        private void add(long n){count+=n;if(listener!=null)listener.accept(count);}
        public synchronized int read(){int n=super.read();if(n!=-1)add(1);return n;}
        /** InputStream.read(byte[]) dispatches to this.read(b,0,len), so source counts that overload twice. */
        public int read(byte[] b)throws IOException{int n=super.read(b);if(n!=-1)add(n);return n;}
        public synchronized int read(byte[] b,int off,int len){int n=super.read(b,off,len);if(n!=-1)add(n);return n;}
    }
    public static String upload(Path file,String authorization,UUID localId,IntConsumer progress,String title,String privacy,String apiBase,Storage storage,Transport transport,Effects effects){try{Map<String,Object> json=new LinkedHashMap<>();json.put("imageBase64",Base64.getEncoder().encodeToString(storage.read(file)));if(localId!=null)json.put("localId",localId.toString());if(title!=null)json.put("title",title);if(privacy!=null)json.put("privacy",privacy);byte[] payload=Json.write(json).getBytes(StandardCharsets.UTF_8);ProgressStream input=new ProgressStream(payload);input.listener(count->{int percent=(int)((float)count/payload.length*100.0F);if(progress!=null)progress.accept(percent);});Map<String,String> headers=new LinkedHashMap<>();headers.put("Content-Type","application/json");headers.put("Authorization",Objects.requireNonNull(authorization));Response response=Objects.requireNonNull(transport,"HTTP transport").send(new Request(URI.create(apiBase+"/game/screenshot/upload"),"POST",headers,input));Map<String,Object> body=Json.object(Json.parse(response.body));if(response.status==200)return Json.primitive(body.get("link"));if(response.status==403){String code=Json.primitive(body.get("code"));effects.error("Error while uploading screenshot",code);throw new RuntimeException("Error code "+code+" from API.");}effects.error("Error while uploading screenshot","HTTP Status "+response.status);throw new RuntimeException("HTTP status "+response.status+" from API.");}catch(IOException|InterruptedException ex){throw new RuntimeException("Failed to upload screenshot to Lunar Client backend",ex);}}
    public static void worker(Path file,UUID localId,boolean tweet,boolean copy,String authorization,IntConsumer progress,String title,String privacy,String apiBase,Storage storage,Transport transport,Effects effects){try{if(copy){BufferedImage image=ImageIO.read(new ByteArrayInputStream(storage.read(file)));effects.clipboard(image);effects.submit(()->effects.copiedChat("Copied screenshot."));return;}String link=upload(file,authorization,localId,progress,title,privacy,apiBase,storage,transport,effects);if(tweet){String message="Look what I am up to %F0%9F%91%80".replace(" ","%20");String url="https://twitter.com/intent/tweet?url="+URLEncoder.encode(link,StandardCharsets.UTF_8)+"&via=LunarClient&text="+message;URI uri=new URI(url);effects.submit(()->effects.confirmTweet(url,uri,false));return;}effects.openUrl(link,"INITIATOR_SCREENSHOT_UPLOAD");effects.screenshotOpened("screenshotOpened");effects.submit(effects::closeScreen);}catch(Exception ex){if(progress!=null)progress.accept(100);effects.failure(ex);}}
    public static void fromModal(Screenshot module,Screenshot.Modal modal,UploadProgress progress,ProgressUi ui,Authorization authorization,Executor workerQueue,String apiBase,Storage storage,Transport transport,Effects effects){for(Screenshot.Privacy p:Screenshot.Privacy.values())if(p.id.equals(modal.privacy()))module.settings.screenshotPrivacy=p;module.settings.worldDetails=modal.worldDetails();ui.add(progress);Objects.requireNonNull(authorization,"screenshot authorization service").request("GAME_SCREENSHOT_UPLOAD",token->{UUID id=!modal.localId().isEmpty()?UUID.fromString(modal.localId()):null;Path path=Path.of(modal.toUpload());workerQueue.execute(()->worker(path,id,modal.tweetMessage(),false,token,progress::setProgress,modal.title(),modal.privacy(),apiBase,storage,transport,effects));});}
}
