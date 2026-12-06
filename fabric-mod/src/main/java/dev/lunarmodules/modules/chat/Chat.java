package dev.lunarmodules.modules.chat;

import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import static dev.lunarmodules.modules.chat.ChatComponent.Decoration.*;

/** Source policy of Chat, stack/filter helpers and component/input consumers.
 * Native chat line wrapping/compositor is absent from this binary; see NativeBoundary. */
public final class Chat {
    public static final String ID="CHAT";
    public boolean enabled=true;
    public final ChatSettings settings=new ChatSettings();
    public final CommandAliases aliases;
    public interface Content {
        /** C_00148 translation uses the version's native formatter; this class strips section codes. */
        String nativeTranslatedText(ChatComponent translatable);
        /** AdventureUtils.toCompactString; developer-copy only. */
        String compactDebug(ChatComponent component);
    }
    public interface Effects extends CommandAliases.Ui {
        void sound(String resource);
        void clipboard(String text);
        void copiedToast(String translationKey,String latin1Preview);
        boolean openFilterFile(File file);
        void filterReloaded(String literalMessage);
        void deleteHistoryMessage(int lunarId,boolean apolloDeletion);
        ChatComponent historyMessage(int lunarId);
        void error(Exception failure,String context);
    }
    public interface FilterStore {
        boolean exists(File filterFile);
        boolean createFile(File filterFile) throws IOException;
        /** Files.readAllLines(Path): UTF-8, no trimming or skipped blank lines. */
        List<String> readAllLines(File filterFile) throws IOException;
    }
    public record FilterCatalog(List<Pattern> normal,Pattern normalExtra,List<Pattern> high,Pattern highExtra){
        public FilterCatalog {normal=List.copyOf(normal);high=List.copyOf(high);}
    }
    public record IncomingContext(boolean playerPresent,boolean hypixel,boolean markerFilterBypass,
                                   String playerName,String nickName,boolean legacySoundPredicate) {}
    public static final class Event {
        public final ChatComponent original;
        public final String originalPlain,originalNativeText;
        public final int lunarId;
        public ChatComponent component;
        public String currentPlain;
        public boolean cancelled,profane,replacePrevious,changed;
        public Event(ChatComponent component,String originalPlain,String originalNativeText,int lunarId){
            this.component=Objects.requireNonNull(component);this.original=component;
            this.currentPlain=this.originalPlain=Objects.requireNonNull(originalPlain);
            this.originalNativeText=Objects.requireNonNull(originalNativeText);this.lunarId=lunarId;
        }
    }
    private static int hoveredMessage=-1;
    private static String pingIgnoredText;
    private final LongSupplier millis;
    private final java.time.Clock localClock;
    private final Supplier<Locale> locales;
    private final Content content;
    private final Effects effects;
    private final FilterCatalog catalog;
    private final Map<ChatComponent,StackEntry> stacks=new HashMap<>();
    private ChatComponent last;
    private int consecutive;
    private Pattern custom=Pattern.compile("");
    private List<Pattern> filters;
    private DateTimeFormatter timestampFormatter;
    private boolean visibilityHidden;
    private final HoverImagePreview preview;
    private String configuredDomains;
    private ChatSettings.Profanity configuredProfanity;
    private boolean configuredTwelve,configuredAmPm,configuredSeconds;

    public Chat(LongSupplier millis,java.time.Clock localClock,Content content,Effects effects,
                FilterCatalog catalog,HoverImagePreview.Services previewServices){
        this(millis,localClock,()->Locale.getDefault(Locale.Category.FORMAT),content,effects,catalog,previewServices);
    }
    public Chat(LongSupplier millis,java.time.Clock localClock,Supplier<Locale> locales,Content content,Effects effects,
                FilterCatalog catalog,HoverImagePreview.Services previewServices){
        this.millis=Objects.requireNonNull(millis);this.localClock=Objects.requireNonNull(localClock);
        this.locales=Objects.requireNonNull(locales);
        this.content=Objects.requireNonNull(content);this.effects=Objects.requireNonNull(effects);
        this.aliases=new CommandAliases(effects);
        this.catalog=Objects.requireNonNull(catalog);
        this.preview=new HoverImagePreview(settings,millis,Objects.requireNonNull(previewServices));
        optionsChanged();
    }
    public HoverImagePreview preview(){return preview;}
    public DateTimeFormatter timestampFormatter(){return timestampFormatter;}
    /** Corresponds to immediate UI callbacks registered in m_14855. */
    public void optionsChanged(){
        if(timestampFormatter==null||configuredTwelve!=settings.twelveHourClock||configuredAmPm!=settings.showAmPm||configuredSeconds!=settings.showSeconds){
            String pattern=settings.twelveHourClock?"h":"HH";pattern+=":mm";
            if(settings.showSeconds)pattern+=":ss";if(settings.showAmPm)pattern+=" a";
            timestampFormatter=DateTimeFormatter.ofPattern(pattern,locales.get());
            configuredTwelve=settings.twelveHourClock;configuredAmPm=settings.showAmPm;configuredSeconds=settings.showSeconds;
        }
        if(configuredProfanity!=settings.profanity){rebuildFilters();configuredProfanity=settings.profanity;}
        if(!Objects.equals(configuredDomains,settings.customWhitelistedDomains)){
            preview.clearCache();preview.setCustomDomains(settings.customWhitelistedDomains.split("[ ,]+"));
            configuredDomains=settings.customWhitelistedDomains;
        }
    }
    public void incoming(Event event,IncomingContext context){
        if(!enabled||event.cancelled||!context.playerPresent())return;
        if(context.hypixel()&&event.originalPlain.startsWith("{"))return;
        if(context.markerFilterBypass()||!filter(event,context.playerName())){
            if(settings.disableChat)event.cancelled=true;
            else{
                if(!context.markerFilterBypass()&&settings.chatPingSound)ping(event,context);
                if(settings.chatTimestamps)timestamp(event);
                if(settings.stackMessages)stack(event);
            }
        }
    }
    public void outgoingFilter(Event event,boolean playerPresent,String playerName){
        if(enabled&&!event.cancelled&&playerPresent)filter(event,playerName);
    }
    private void replace(Event event,ChatComponent component){event.changed=true;event.component=component;event.currentPlain=plain(component);}
    private String plain(ChatComponent c){return c.plainText();}
    public String textContent(ChatComponent c){return c==null?"":c.textContent(
        translated->stripFormatting(content.nativeTranslatedText(translated)));}
    public static String stripFormatting(String text){return Pattern.compile("(?i)\u00a7[0-9A-FK-OR]").matcher(text).replaceAll("");}
    private boolean filter(Event event,String playerName){
        if(settings.chatNameColor!=ChatSettings.Color.OFF||settings.chatNameBold||settings.chatNameItalic
            ||settings.chatNameUnderline||settings.chatNameStrikethrough||settings.chatNameObfuscated){
            ChatComponent.Style style=ChatComponent.Style.empty().color(settings.chatNameColor.rgb);
            if(settings.chatNameBold)style=style.decorate(BOLD);if(settings.chatNameItalic)style=style.decorate(ITALIC);
            if(settings.chatNameUnderline)style=style.decorate(UNDERLINED);if(settings.chatNameStrikethrough)style=style.decorate(STRIKETHROUGH);
            if(settings.chatNameObfuscated)style=style.decorate(OBFUSCATED);
            ChatComponent name=ChatComponent.text(playerName).style(style);
            ChatComponent result=event.component.transform(Pattern.compile(playerName,Pattern.LITERAL),ignored->name);
            if(!result.equals(event.component))replace(event,result);
        }
        if(filters!=null){
            ChatComponent original=event.component,result=original;
            for(Pattern p:filters)result=result.transform(p,match->ChatComponent.text("*".repeat(match.value().length())).style(match.style()));
            if(!original.equals(result)){event.profane=true;replace(event,result);}
        }
        if(event.profane&&settings.stopProfaneMessages){event.cancelled=true;return true;}return false;
    }
    private void ping(Event event,IncomingContext context){
        boolean match=false;
        for(String name:new String[]{context.playerName(),context.nickName()})if(name!=null&&!name.isEmpty()){
            Pattern p=settings.chatPingExactMatch?Pattern.compile("(^|\\W)"+Pattern.quote(name)+"(\\W|$)"):Pattern.compile(name,Pattern.LITERAL);
            if(event.component.contains(p)){match=true;break;}
        }
        if(match&&!event.component.containsLiteral(pingIgnoredText)&&!event.component.containsLiteral("spooked into the lobby!")
            &&!event.component.containsLiteral("joined the lobby!")&&!event.component.containsLiteral("has joined"))
            effects.sound(context.legacySoundPredicate()?"minecraft:random.orb":"minecraft:entity.experience_orb.pickup");
    }
    private void timestamp(Event event){
        ChatComponent time=ChatComponent.text(LocalTime.now(localClock).format(timestampFormatter))
            .style(ChatComponent.Style.empty().color(settings.timestampColor.rgb));
        ChatComponent prefix=time;
        if(settings.showBrackets){ChatComponent.Style bracket=ChatComponent.Style.empty().color(settings.bracketsColor.rgb);
            prefix=ChatComponent.text("").append(ChatComponent.text("[").style(bracket)).append(time).append(ChatComponent.text("]").style(bracket));}
        prefix=prefix.append(ChatComponent.text(" "));
        ChatComponent.Style style=prefix.style();if(settings.timestampItalics)style=style.decorate(ITALIC);if(settings.timestampBold)style=style.decorate(BOLD);
        prefix=prefix.style(style);replace(event,ChatComponent.text("").append(prefix).append(event.component));
    }
    private static final class StackEntry {
        int count=1,id;long timestamp;
        StackEntry(int id,long now){this.id=id;timestamp=now;}
        int increment(int newId,long now){timestamp=now;id=newId;return ++count;}
    }
    private void stack(Event event){
        ChatComponent message=event.component;int id=event.lunarId;
        long timeframe=settings.timeBasedStackMessagesTimeframe*1000;
        stacks.entrySet().removeIf(entry->millis.getAsLong()>entry.getValue().timestamp+timeframe);
        if(settings.chatStackIgnoreBlank||settings.chatStackIgnoreBreak){String text=textContent(message);
            if(settings.chatStackIgnoreBlank&&text.isEmpty())return;
            if(settings.chatStackIgnoreBreak&&isBreakLine(text))return;
        }
        StackEntry previous=stacks.get(message);
        if(message.equals(last)){
            int count;if(previous!=null)consecutive=count=previous.increment(id,millis.getAsLong());else count=++consecutive;
            replace(event,stackSuffix(message,count));event.replacePrevious=true;
        }else{
            last=message;consecutive=1;
            if(settings.stackMessagesTimeBased){
                if(previous!=null){effects.deleteHistoryMessage(previous.id,false);
                    int count=previous.increment(id,millis.getAsLong())+(consecutive-1);
                    replace(event,stackSuffix(message,count));stacks.put(message,previous);
                }else stacks.put(message,new StackEntry(id,millis.getAsLong()));
            }
        }
    }
    public static boolean isBreakLine(String text){char selected=' ';
        for(char c:text.toCharArray()){if(selected==' '){if(c!='-'&&c!=9644)return false;selected=c;}if(c!=selected)return false;}return true;}
    private static ChatComponent stackSuffix(ChatComponent c,int count){
        return c.append(ChatComponent.text(" [x"+count+"]").style(ChatComponent.Style.empty().color(0xAAAAAA)));
    }
    public void worldChanged(){last=null;consecutive=0;stacks.clear();}
    public int trackedStackCount(){return stacks.size();}
    public void reloadFilter(File directory,String profileName,FilterStore store){
        try{Objects.requireNonNull(store,"filter filesystem service required");File path=filterPath(directory,profileName);
            if(!store.exists(path))store.createFile(path);
            List<String> lines=store.readAllLines(path);
            custom=Pattern.compile("("+customAlternatives(lines)+")",Pattern.CASE_INSENSITIVE);
        }catch(IOException ex){effects.error(ex,"Loading ChatMod");}
        rebuildFilters();
    }
    /** Explicit String.valueOf is the authoritative differing original instruction in m_16633. */
    public static File filterPath(File directory,String profileName){
        return new File(String.valueOf(directory)+File.separator+profileName,"profanity_filter.txt");
    }
    public static String customAlternatives(List<String> lines){
        StringBuilder out=new StringBuilder();for(int i=0;i<lines.size();i++){
            String line=lines.get(i);if(!line.isBlank()){out.append('(').append(Pattern.quote(line)).append(')');if(i!=lines.size()-1)out.append('|');}}
        return out.toString();
    }
    public Pattern customPattern(){return custom;}
    public boolean openFilter(File directory,String profileName){return effects.openFilterFile(filterPath(directory,profileName));}
    public boolean reloadFilterButton(File directory,String profileName,FilterStore store){
        reloadFilter(directory,profileName,store);effects.filterReloaded("Reloaded custom filter!");return true;
    }
    private void rebuildFilters(){
        if(settings.profanity==ChatSettings.Profanity.OFF){filters=null;return;}
        List<Pattern> list=new ArrayList<>();
        if(settings.profanity==ChatSettings.Profanity.NORMAL){list.addAll(catalog.normal());if(catalog.normalExtra()!=null)list.add(catalog.normalExtra());}
        if(settings.profanity==ChatSettings.Profanity.HIGH){list.addAll(catalog.high());if(catalog.highExtra()!=null)list.add(catalog.highExtra());}
        list.add(custom);list.removeIf(p->p.toString().isEmpty()||p.toString().contains("()"));filters=List.copyOf(list);
    }
    public static void hoveredMessage(int id){hoveredMessage=id;}
    public static int hoveredMessage(){return hoveredMessage;}
    public static void pingIgnoredText(String text){pingIgnoredText=text;}
    public boolean copy(boolean primaryKeyDown,boolean debugKeyDown,boolean productionFlag){
        return enabled&&settings.copyChat&&(primaryKeyDown||!productionFlag&&debugKeyDown)&&copyHovered(debugKeyDown,productionFlag);
    }
    public boolean rightClick(int mouseButton,boolean click,boolean chatScreen,boolean debugKeyDown,boolean productionFlag){
        return enabled&&settings.copyChat&&settings.copyChatRightClick&&mouseButton==1&&click&&chatScreen&&copyHovered(debugKeyDown,productionFlag);
    }
    private boolean copyHovered(boolean debugKeyDown,boolean productionFlag){
        if(hoveredMessage==-1)return false;
        ChatComponent component=effects.historyMessage(hoveredMessage);String text=textContent(component);
        effects.clipboard(!productionFlag&&debugKeyDown?content.compactDebug(component):text);
        effects.copiedToast("copiedMessage",latin1Preview(text));return true;
    }
    public static String latin1Preview(String text){StringBuilder out=new StringBuilder();for(char c:text.toCharArray())if(c<256)out.append(c);return out.toString();}
    public boolean smooth(){return enabled&&settings.smoothChat;}
    public float smoothSpeed(){return(settings.smoothChatSpeed-1.0F)/(10.0F-1.0F)*(0.01F-0.001F)+0.001F;}
    public float inputOpacity(){return enabled?(settings.inputFieldOpacity-0.0F)/(10.0F-0.0F)*(2.0F-0.0F)+0.0F:1.0F;}
    public boolean hidden(){return enabled&&visibilityHidden;}
    public void visibilityKey(){visibilityHidden=!visibilityHidden;}
    public int inputLength(boolean singleplayer,boolean hypixelBrand,int vanillaLength){
        if(!enabled)return vanillaLength;if(settings.longChatSingleplayer&&singleplayer)return 10000;
        return settings.modernChatLengthHypixel&&hypixelBrand?256:vanillaLength;
    }
    public boolean bypassHudCache(){return enabled&&(smooth()||hidden());}
    public String outgoingAlias(String message,boolean cancelled,boolean playerPresent){return enabled?aliases.outgoing(message,cancelled,playerPresent):message;}
    public record NativeBoundary(String owner,String method,String descriptor,String missingImplementation) {}
    public static final List<NativeBoundary> NATIVE_BOUNDARIES=List.of(
        new NativeBoundary("com/moonsworth/lunar/p_23/p_45/p_66/C_00505","bridge$addMessageWithLunarId","(Lcom/moonsworth/lunar/p_23/p_49/p_10/C_00617;IZ)V","version chat line wrapping/history/scroll/compositor implementation absent"),
        new NativeBoundary("com/moonsworth/lunar/p_23/p_45/p_66/C_00505","bridge$getMessageContentByLunarId","(I)Lnet/kyori/adventure/text/Component;","version hovered-line layout and ID hit test absent"),
        new NativeBoundary("com/moonsworth/lunar/p_23/p_45/p_66/C_00540","bridge$getInitialText","()Ljava/lang/String;","version chat input field/close/offset compositor implementation absent"));
    public static void requireNativeLayout(){throw new UnsupportedOperationException("Missing version chat GUI layout implementation; see NATIVE_BOUNDARIES and evidence/CLOSURE.md");}
    public Map<String,Object> save(){Map<String,Object> root=new LinkedHashMap<>();if(!enabled)root.put("enabled",false);
        Map<String,Object> options=settings.saveOptions();if(!options.isEmpty())root.put("options",options);
        if(!aliases.save().isEmpty())root.put("CHAT_COMMAND_ALIASES_CHILD",aliases.save());return root;}
    @SuppressWarnings("unchecked") public void load(Map<String,Object> root,File directory,String profileName,FilterStore store){
        int version=((Number)root.getOrDefault("version",0)).intValue();
        enabled=(Boolean)root.getOrDefault(version==0&&root.containsKey("chat_enabled_bl")?"chat_enabled_bl":"enabled",true);
        settings.loadOptions(ChatSettings.migrateOptions((Map<String,Object>)root.getOrDefault("options",Map.of()),version),
            (key,error)->effects.error(error,"Loading Chat option "+key));optionsChanged();
        Map<String,Object> child=new LinkedHashMap<>((Map<String,Object>)root.getOrDefault("CHAT_COMMAND_ALIASES_CHILD",Map.of()));
        child.put("version",version);aliases.load(child);
        reloadFilter(directory,profileName,store);
    }
}
