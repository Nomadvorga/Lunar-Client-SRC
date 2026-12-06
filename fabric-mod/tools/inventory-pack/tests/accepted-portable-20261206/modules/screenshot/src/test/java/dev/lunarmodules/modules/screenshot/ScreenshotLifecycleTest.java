package dev.lunarmodules.modules.screenshot;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.time.Instant;
import java.util.*;
import java.util.function.Consumer;
import static dev.lunarmodules.modules.screenshot.ScreenshotTest.*;
import static dev.lunarmodules.modules.screenshot.ScreenshotImages.*;
import static dev.lunarmodules.modules.screenshot.ScreenshotUpload.*;

/** Event/authorization/lifetime fixtures derived from the original dispatchers, without external services. */
public final class ScreenshotLifecycleTest {
    static int localChecks;
    static void verify(boolean value,String message){localChecks++;if(!value)throw new AssertionError(message);}

    static void inputGates(){
        Screenshot module=new Screenshot();
        List<String> calls=new ArrayList<>();
        Directories directories=new Directories(){
            public boolean exists(Path path){return !path.toString().endsWith(".png");}
            public boolean mkdir(Path path){calls.add("mkdir");return true;}
        };
        GameCapture game=new GameCapture(){
            public int displayWidth(){return 5;}public int displayHeight(){return 6;}
            public Target mainTarget(){return new T(5,6,8,8);}public boolean source01544(){return false;}
        };
        StandardCapture capture=new StandardCapture(directories,()->Instant.EPOCH,Locale.ROOT,TimeZone.getTimeZone("UTC"),game,
                options(module.settings),(texture,x,y,width,height,callback)->calls.add("readback:"+width+"x"+height),
                task->{throw new AssertionError("Readback fixture has not completed");},new Fs(),new Fx());
        for(int mask=0;mask<256;mask++){
            module.settings.enabled=(mask&1)!=0;
            boolean down=(mask&2)!=0,mouse=(mask&4)!=0,repeat=(mask&8)!=0;
            boolean replay=(mask&16)!=0,rewind=(mask&32)!=0,matches=(mask&64)!=0,validButton=(mask&128)!=0;
            var input=new Screenshot.CaptureInput(down,mouse,validButton?0:-1,matches,repeat,replay,rewind);
            Screenshot.Event event=new Screenshot.Event();calls.clear();
            module.onInput(input,event,Path.of("generated-data"),capture,message->calls.add(message));
            boolean intercepted=module.settings.enabled&&down&&(!mouse||validButton)&&!replay&&!rewind&&matches;
            verify(event.cancelled==intercepted,"original key/mouse/version gates, mask "+mask);
            boolean saved=intercepted&&(mouse||!repeat);
            verify(calls.equals(saved?List.of("readback:5x6","Screenshot taken"):List.of()),"repeat handling/event order, mask "+mask);
        }
        module.settings.enabled=true;
        Screenshot.ValidationEvent validation=new Screenshot.ValidationEvent();
        module.onCommandValidation(Screenshot.COMMAND+"_copy x.png",validation);
        verify(validation.handled,"validation prefix marked handled");
        validation=new Screenshot.ValidationEvent();module.onCommandValidation("/different",validation);
        verify(!validation.handled,"unrelated validation untouched");
        Screenshot.Event repeated=new Screenshot.Event();
        module.onInput(new Screenshot.CaptureInput(true,false,0,true,true,false,false),repeated,Path.of("generated"),null,null);
        verify(repeated.cancelled,"repeat cancellation requires no capture service");
        fails(NullPointerException.class,()->module.onInput(new Screenshot.CaptureInput(true,false,0,true,false,false,false),new Screenshot.Event(),Path.of("generated"),null,null));
    }

    static void modal()throws Exception{
        Screenshot module=new Screenshot();
        Screenshot.Modal modal=new Screenshot.Modal("fixture title","visible.png","generated/upload.png",ID_FIXTURE.toString(),false,"private",false);
        Map<String,Object> serialized=Json.object(Json.parse(modal.json()));
        eq(List.of("title","path","toUpload","localId","tweetMessage","privacy","worldDetails"),new ArrayList<>(serialized.keySet()),"browser payload order");
        verify(!Json.object(Json.parse(new Screenshot.Modal("t","p","u","",false,null,true).json())).containsKey("privacy"),"null privacy omitted");
        List<String> order=new ArrayList<>();List<Runnable> workers=new ArrayList<>();
        @SuppressWarnings("unchecked") Consumer<String>[] callback=new Consumer[1];
        UploadProgress.Font font=new UploadProgress.Font(){
            public List<String> wrap(String value,float width){return List.of(value);}
            public float width(String value){return value.length()*4F;}
            public float draw(String value,float x,float y,int color){return x+width(value);}
        };
        UploadProgress progress=new UploadProgress("fixture progress",font,font,()->1000L);
        UploadFx effects=new UploadFx();Request[] request={null};
        fromModal(module,modal,progress,p->{verify(!module.settings.worldDetails,"worldDetails persisted before popup");order.add("popup");},
                (scope,consumer)->{eq("GAME_SCREENSHOT_UPLOAD",scope,"authorization scope");order.add("authorization");callback[0]=consumer;},
                task->{order.add("worker");workers.add(task);},"https://example.invalid",p->{eq(Path.of("generated/upload.png"),p,"toUpload path selected");return new byte[]{1,2};},
                r->{request[0]=r;byte[] buffer=new byte[8192];while(r.body().read(buffer,0,buffer.length)!=-1){}return new Response(200,"{\"link\":\"https://example.invalid/s\"}");},effects);
        eq(Screenshot.Privacy.PRIVATE,module.settings.screenshotPrivacy,"modal privacy selection");
        eq(List.of("popup","authorization"),order,"no worker before authorization callback");
        callback[0].accept("fixture authorization");eq(List.of("popup","authorization","worker"),order,"authorized worker scheduling");
        verify(request[0]==null,"worker is deferred");workers.remove(0).run();
        eq("fixture authorization",request[0].headers().get("Authorization"),"token only handed to captured request");
        eq(100,progress.progress(),"offset stream publishes100");
        Screenshot.Modal invalid=new Screenshot.Modal("t","p","u","invalid",false,"public",true);
        fails(IllegalArgumentException.class,()->fromModal(module,invalid,progress,p->{},(scope,consumer)->consumer.accept(""),workers::add,"https://example.invalid",p->new byte[0],null,effects));
        verify(workers.isEmpty(),"invalid UUID fails before scheduling a worker");
        fails(NullPointerException.class,()->fromModal(module,modal,progress,p->{},null,workers::add,"https://example.invalid",p->new byte[0],null,effects));
        fails(RuntimeException.class,()->upload(FILE,"",null,null,null,null,"https://example.invalid",p->new byte[0],r->{throw new InterruptedException("fixture");},effects));
        verify(!Thread.currentThread().isInterrupted(),"source wraps interruption without inventing reinterrupt");
        List<Integer> doubleProgress=new ArrayList<>();
        upload(FILE,"",null,doubleProgress::add,null,null,"https://example.invalid",p->new byte[1],r->{r.body().read(new byte[8192]);return new Response(200,"{\"link\":\"x\"}");},effects);
        eq(List.of(100,200),doubleProgress,"source double dispatch can publish progress over100");
    }

    static void imageCallbacks(){
        List<Consumer<ByteBuffer>> readbacks=new ArrayList<>();List<Runnable> workers=new ArrayList<>();Fs fs=new Fs();Fx effects=new Fx();
        int[] completed={0};
        for(int i=0;i<2;i++)ScreenshotImages.capture(Path.of("generated","image"+i+".png"),1,1,new T(1,1,1,1),false,false,null,
                ()->completed[0]++,null,(texture,x,y,w,h,callback)->readbacks.add(callback),workers::add,fs,effects);
        readbacks.get(1).accept(pixels(0x00332211));readbacks.get(0).accept(pixels(0x00665544));
        eq(2,workers.size(),"one independent worker per completed readback");
        workers.get(1).run();workers.get(0).run();eq(2,completed[0],"workers do not invent a serialized capture queue");
        Map<Integer,String> catalog=new LinkedHashMap<>();catalog.put(42,"wave");catalog.put(8,"wave");
        eq(OptionalInt.of(42),ScreenshotMetadata.resolveEmote("wave",catalog),"first source catalog match");
        eq(OptionalInt.empty(),ScreenshotMetadata.resolveEmote("missing",catalog),"unknown emote omitted");
        eq(OptionalInt.empty(),ScreenshotMetadata.resolveEmote(null,null),"no controller emote needs no catalog");
    }

    static void animation(){
        long[] clock={1000};
        UploadProgress.Font font=new UploadProgress.Font(){
            public List<String> wrap(String value,float max){return List.of(value);}
            public float width(String value){return 3;}
            public float draw(String value,float x,float y,int color){return x+3;}
        };
        UploadProgress progress=new UploadProgress("x",font,font,()->clock[0]);
        eq(135F,progress.horizontalAnimation(),"entry offset10+width");
        clock[0]+=125;eq(67.5F,progress.horizontalAnimation(),"quadratic entry midpoint");
        clock[0]+=125;eq(0F,progress.horizontalAnimation(),"entry complete");
        progress.setProgress(100);clock[0]+=2250;eq(0F,progress.horizontalAnimation(),"exit begins at remaining250");
        clock[0]+=125;eq(67.5F,progress.horizontalAnimation(),"quadratic exit midpoint");
        clock[0]+=125;verify(progress.isDead(),"popup expires2500ms after last incomplete refresh");
    }

    static void saveFailures(){
        Screenshot.Settings settings=new Screenshot.Settings();settings.copyAutomatically=true;
        List<String> order=new ArrayList<>();int[] completed={0};
        ScreenshotImages.Storage storage=new ScreenshotImages.Storage(){
            public void mkdirs(Path path){order.add("mkdirs");}
            public void write(Path file,byte[] png){order.add("write");}
        };
        ScreenshotImages.Effects effects=new ScreenshotImages.Effects(){
            public void clipboard(BufferedImage image){order.add("clipboard");}
            public void submit(Runnable action){order.add("submit");}
            public void chat(List<Screenshot.ChatPart> parts){throw new AssertionError("Not submitted");}
            public boolean recordServiceAvailable(){return true;}
            public void recordScreenshot(byte[] request){order.add("record");}
            public void failure(String operation,Exception error){order.add(operation);}
        };
        CaptureOptions options=new CaptureOptions(settings,false,java.util.function.Function.identity(),()->ID_FIXTURE,
                ScreenshotTest::empty,()->true,file->{order.add("canonical");throw new IOException("fixture canonical path");});
        ScreenshotImages.capture(FILE,1,1,new T(1,1,1,1),false,true,null,()->completed[0]++,options,
                (texture,x,y,w,h,callback)->callback.accept(pixels(1)),Runnable::run,storage,effects);
        eq(List.of("record","write","clipboard","canonical","Couldn't save screenshot"),order,
                "canonical failure follows write and clipboard, prevents chat and completion");
        eq(0,completed[0],"checked canonical failure skips source completion");
        Fs broken=new Fs();broken.failWrites=2;Fx fallback=new Fx();fallback.hasRecord=true;
        ScreenshotImages.capture(FILE,1,1,new T(1,1,1,1),false,true,null,()->completed[0]++,ScreenshotTest.options(null),
                (texture,x,y,w,h,callback)->callback.accept(pixels(1)),Runnable::run,broken,fallback);
        eq(List.of("record","failure:Save Screenshot with Metadata","failure:Couldn't save screenshot"),fallback.calls,
                "metadata write failure retries plain PNG, then outer warning");
        eq(0,completed[0],"failed fallback also skips completion");
        fails(NullPointerException.class,()->ScreenshotImages.capture(FILE,1,1,new T(1,1,1,1),false,false,null,
                ()->{},null,null,Runnable::run,storage,effects));
    }

    public static void main(String[] args)throws Exception{
        int before=ScreenshotTest.checks;
        inputGates();modal();imageCallbacks();animation();saveFailures();
        System.out.println("ScreenshotLifecycleTest PASS: "+(localChecks+ScreenshotTest.checks-before)+" checks; deferred generated fixtures only.");
    }
}
