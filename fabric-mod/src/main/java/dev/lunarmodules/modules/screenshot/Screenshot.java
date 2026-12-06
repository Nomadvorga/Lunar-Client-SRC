package dev.lunarmodules.modules.screenshot;

import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.*;
import java.util.function.*;

/** Original screenshot module dispatch, settings, chat actions, naming and browser payloads. */
public final class Screenshot implements AutoCloseable {
    public static final String ID="SCREENSHOT",COMMAND="/lc_upload_screenshot";
    public enum Privacy {PUBLIC("public","privacyPublic"),UNLISTED("unlisted","privacyUnlisted"),PRIVATE("private","privacyPrivate");public final String id,descriptionKey;Privacy(String id,String key){this.id=id;descriptionKey=key;}}
    public static final class Settings {
        public boolean enabled=true,copyAutomatically,uploadOption=true,tweetOption=true,copyOption=true,worldDetails=true;public Privacy screenshotPrivacy=Privacy.UNLISTED;
        public void reset(){enabled=true;copyAutomatically=false;uploadOption=tweetOption=copyOption=worldDetails=true;screenshotPrivacy=Privacy.UNLISTED;}
        public Map<String,Object> save(){Map<String,Object> m=new LinkedHashMap<>();m.put("enabled",enabled);m.put("copyAutomatically",copyAutomatically);m.put("uploadOption",uploadOption);m.put("tweetOption",tweetOption);m.put("copyOption",copyOption);m.put("screenshotPrivacy",screenshotPrivacy.id);m.put("worldDetails",worldDetails);return m;}
        public void load(Map<String,Object> m){reset();if(m.get("enabled")instanceof Boolean b)enabled=b;if(m.get("copyAutomatically")instanceof Boolean b)copyAutomatically=b;if(m.get("uploadOption")instanceof Boolean b)uploadOption=b;if(m.get("tweetOption")instanceof Boolean b)tweetOption=b;if(m.get("copyOption")instanceof Boolean b)copyOption=b;if(m.get("worldDetails")instanceof Boolean b)worldDetails=b;if(m.get("screenshotPrivacy")instanceof String s)for(Privacy p:Privacy.values())if(p.id.equals(s))screenshotPrivacy=p;}
    }
    public static final Map<String,List<String>> OPTION_GROUPS;
    static {Map<String,List<String>> m=new LinkedHashMap<>();m.put("screenshotOptions",List.of("copyAutomatically"));m.put("screenshotChatOptions",List.of("uploadOption","tweetOption","copyOption"));m.put("screenshotUploadOptions",List.of("screenshotPrivacy","worldDetails"));OPTION_GROUPS=Collections.unmodifiableMap(m);}
    public record CaptureInput(boolean down,boolean mouse,int mouseButton,boolean nativeScreenshotKeyMatches,boolean repeat,boolean replay15429,boolean rewind19063){}
    public static final class Event {public boolean cancelled;public void cancel(){cancelled=true;}}
    public static final class ValidationEvent {public boolean handled;}
    public interface Diagnostics {void screenshotTaken(String message);}
    public interface Existing {boolean exists(Path path);}
    public interface CommandEffects {void copyJob(Path path,UUID id,boolean tweet,boolean copy,String authorization);void showUpload(Modal modal);}
    public interface Installer {AutoCloseable install(Screenshot module);}
    public final Settings settings=new Settings();private AutoCloseable registration;
    /** Additional source server/parent eligibility belongs to event installation. */
    public void onInput(CaptureInput in,Event event,Path dataDirectory,ScreenshotImages.StandardCapture capture,Diagnostics diagnostics){if(!settings.enabled||!in.down||in.mouse&&in.mouseButton<0)return;if(!in.replay15429&&!in.rewind19063&&in.nativeScreenshotKeyMatches){event.cancel();if(in.mouse||!in.repeat){Objects.requireNonNull(capture).capture(this,dataDirectory);Objects.requireNonNull(diagnostics).screenshotTaken("Screenshot taken");}}}
    public boolean acceptsCommand(String command){return settings.enabled&&command.startsWith(COMMAND);}
    /** m_19849 marks the command-validation event handled before ordinary command dispatch. */
    public void onCommandValidation(String command,ValidationEvent event){if(acceptsCommand(command))event.handled=true;}
    public void onCommand(String command,Event event,Path dataDirectory,String playerName,Existing files,CommandEffects effects){if(!acceptsCommand(command))return;event.cancel();int space=command.indexOf(32);String head=space>2?command.substring(0,space):command;String prefix=Objects.requireNonNull(this).commandPrefix();boolean tweet=head.equals(prefix+"_tweet"),copy=head.equals(Objects.requireNonNull(this).commandPrefix()+"_copy");String[] split=command.split(" ");String[] args=Arrays.copyOfRange(split,1,split.length);String file=args.length>0?args[0]:"",local=args.length>1?args[1]:"";if(file.isEmpty())return;UUID id=local.isEmpty()?null:UUID.fromString(local);Path path=Path.of(dataDirectory.toAbsolutePath().toString(),"screenshots",file);if(files.exists(path)){if(copy)effects.copyJob(path,id,tweet,true,"");else effects.showUpload(new Modal(playerName==null?file:playerName+"'s screenshot",file,path.toString(),local,tweet,settings.screenshotPrivacy.id,settings.worldDetails));}}
    public String commandPrefix(){return COMMAND;}
    /** Source intentionally does not sanitize filenames or reserve them; the injected filesystem owns actual permissions. */
    public static Path nextFile(Path directory,Instant now,Locale locale,TimeZone timezone,Existing existing){SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss",locale);format.setTimeZone(timezone);String stem=format.format(Date.from(now));int index=1;while(true){Path candidate=directory.resolve(stem+(index==1?"":"_"+index)+".png");if(!existing.exists(candidate))return candidate;index++;}}
    public record Modal(String title,String path,String toUpload,String localId,boolean tweetMessage,String privacy,boolean worldDetails){
        public String json(){Map<String,Object> m=new LinkedHashMap<>();m.put("title",title);m.put("path",path);m.put("toUpload",toUpload);m.put("localId",localId);m.put("tweetMessage",tweetMessage);if(privacy!=null)m.put("privacy",privacy);m.put("worldDetails",worldDetails);return Json.write(m);}
    }
    public enum Click {NONE,OPEN_FILE,RUN_COMMAND}
    public record ChatPart(String text,String color,boolean bold,boolean underlined,Click click,String value,List<ChatPart> hover){}
    private static ChatPart text(String value,String color){return new ChatPart(value,color,false,false,Click.NONE,null,List.of());}
    public static List<ChatPart> savedChat(Path path,UUID localId,Settings settings,boolean suppressCopy,Function<String,String> tr,String canonicalPath,String saved){String file=path.getFileName().toString();List<ChatPart> p=new ArrayList<>();p.add(new ChatPart(saved,null,false,true,Click.NONE,null,List.of()));p.add(new ChatPart(" ["+tr.apply("open")+"]","GOLD",true,false,Click.OPEN_FILE,canonicalPath,List.of(text(file,null))));if(!suppressCopy&&settings.copyOption)p.add(new ChatPart(" ["+tr.apply("copy")+"]","BLUE",true,false,Click.RUN_COMMAND,COMMAND+"_copy "+file,List.of(text(tr.apply("copyTheScreenshot"),null))));if(settings.uploadOption)p.add(new ChatPart(" ["+tr.apply("upload")+"]","GREEN",true,false,Click.RUN_COMMAND,COMMAND+" "+file+" "+localId,List.of(text(tr.apply("uploadTo"),null),text("Lunar Screenshots & open","GREEN"))));if(settings.tweetOption)p.add(new ChatPart(" ["+tr.apply("tweet")+"]","AQUA",true,false,Click.RUN_COMMAND,COMMAND+"_tweet "+file,List.of(text(tr.apply("uploadTo"),null),text("Lunar Screenshots & Tweet","AQUA"))));return List.copyOf(p);}
    public boolean source16532(){return false;}
    public void attach(Installer installer){if(registration!=null)throw new IllegalStateException("Already attached");registration=Objects.requireNonNull(Objects.requireNonNull(installer).install(this));}
    public void close()throws Exception{if(registration!=null){AutoCloseable r=registration;registration=null;r.close();}}
}
