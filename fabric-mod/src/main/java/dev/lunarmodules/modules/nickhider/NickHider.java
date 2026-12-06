package dev.lunarmodules.modules.nickhider;

import java.util.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Recovered alias, profile observation, local skin-hook, nick detector and cache policy. */
public final class NickHider {
    public static final String ID="NICK_HIDER";
    public static final String STEVE="minecraft:textures/skins/wide/steve.png",ALEX="minecraft:textures/skins/slim/alex.png";
    private static final Pattern NAME=Pattern.compile("([a-zA-Z0-9_]{3,16})");
    private static final Pattern FORMATTING=Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");
    private static final Pattern SEND=Pattern.compile("Sending to server (?<lobbyName>([a-zA-Z0-9])+)(...|!)");
    private static final Pattern JOIN=Pattern.compile("Request join for Hub (\\#[0-9]+ \\()?(mini|mega)[0-9]+[A-Z]\\)?(...|!)");
    private static final Pattern SEND_YOU=Pattern.compile("Sending you to (mini|mega)[0-9]+[A-Z](...|!)");
    private static final Pattern BOOK=Pattern.compile("you will be nicked as ?(?:[\\[\\]a-zA-Z0-9+]+)? (?<name>[a-zA-Z0-9_]{3,16}).");
    private static final Pattern NICKED=Pattern.compile("You are now nicked as (?<name>[a-zA-Z0-9_]{3,16})!");
    public static final class Settings {
        public boolean hideName=true,hideRealName=true,hideOthersNames,hideOwnSkin=true,useRealSkin=true,hideOthersSkin,hideLobbyID,customSuffix;
        public String ownName="You",hiddenPrefix="Player",hiddenSuffix="";
        Settings copy(){Settings s=new Settings();s.hideName=hideName;s.hideRealName=hideRealName;s.hideOthersNames=hideOthersNames;s.hideOwnSkin=hideOwnSkin;s.useRealSkin=useRealSkin;s.hideOthersSkin=hideOthersSkin;s.hideLobbyID=hideLobbyID;s.customSuffix=customSuffix;s.ownName=ownName;s.hiddenPrefix=hiddenPrefix;s.hiddenSuffix=hiddenSuffix;return s;}
    }
    public record Profile(UUID id,String name) {}
    public record Snapshot(String sessionUsername,UUID localId,boolean sendQueuePresent,boolean worldPresent,
                           boolean apolloSelfPresent,boolean suppressProfileObservation,
                           List<Profile> tab,List<Profile> world,String realSkin,String realSkinType) {
        public Snapshot {tab=List.copyOf(tab);world=List.copyOf(world);}
    }
    public interface Environment {
        Snapshot snapshot();
        List<Pattern> prohibitedNames();
        void validationError(String text);
        Optional<Runnable> nativeCacheInvalidator();
    }
    public record Alias(Pattern pattern,String original,String replacement,boolean own) {}
    public enum TextOption { OWN_NAME,PREFIX,SUFFIX }
    private record CacheValue<V>(V value,long accessed) {}
    private final Environment environment;private final LongSupplier clock;private Settings settings=new Settings();
    private boolean enabled;private List<Alias> aliases=List.of();private final AtomicInteger sequence=new AtomicInteger();private String lastNick="";
    private final LinkedHashMap<String,CacheValue<String>> strings=new LinkedHashMap<>(16,0.75F,true);
    private final LinkedHashMap<ComponentText,ComponentText> components=new LinkedHashMap<>(16,0.75F,true);
    public NickHider(Environment environment,LongSupplier clock){this.environment=Objects.requireNonNull(environment,"injected client snapshot service");this.clock=Objects.requireNonNull(clock);}
    public Settings settings(){return settings.copy();}
    public List<Alias> aliases(){return aliases;}
    public int sequence(){return sequence.get();}
    public String lastKnownNick(){return lastNick;}
    public int stringCacheSize(){return strings.size();}
    public int componentCacheSize(){return components.size();}
    public boolean enabled(){return enabled;}
    public static String stripFormatting(String s){return s==null?null:FORMATTING.matcher(s).replaceAll("");}
    public static boolean validName(String s){return NAME.matcher(s).matches()&&s.length()>=3&&s.length()<=16;}
    private Snapshot state(){return Objects.requireNonNull(environment.snapshot());}
    public void setEnabled(boolean value){enabled=value;clean();Snapshot s=state();if(value&&s.localId!=null&&s.sendQueuePresent){refreshOwn();refreshOthers();}}
    public void clean(){aliases=List.of();sequence.set(0);invalidate();}
    public void invalidate(){strings.clear();components.clear();environment.nativeCacheInvalidator().ifPresent(Runnable::run);}
    public void remove(String name){Optional<Alias> alias=find(name);if(alias.isPresent()){List<Alias> next=new ArrayList<>(aliases);next.remove(alias.get());aliases=List.copyOf(next);invalidate();}}
    private Optional<Alias> find(String name){return aliases.stream().filter(a->a.original.equalsIgnoreCase(name)).findFirst();}
    public void add(String name,boolean own){
        if(!enabled||name==null||find(name).isPresent()||!validName(name))return;
        String replacement=own?(settings.hideRealName?settings.ownName:state().sessionUsername):settings.customSuffix?settings.hiddenPrefix+settings.hiddenSuffix:settings.hiddenPrefix+"-"+sequence.incrementAndGet();
        List<Alias> next=new ArrayList<>(aliases);next.add(new Alias(Pattern.compile(Pattern.quote(name),Pattern.CASE_INSENSITIVE),name,replacement,own));next.sort(Comparator.comparingInt((Alias a)->a.original.length()).reversed());aliases=List.copyOf(next);invalidate();
    }
    public void observe(Profile profile){Snapshot s=state();if(s.suppressProfileObservation||profile==null||!s.apolloSelfPresent)return;String name=stripFormatting(profile.name);boolean real=name.equals(s.sessionUsername),nick=name.equals(lastNick);boolean other=!real&&!nick&&settings.hideOthersNames;if(real&&settings.hideRealName||nick&&settings.hideName||other)add(name,real||nick);}
    private void refreshOwn(){Snapshot s=state();if(s.sessionUsername!=null){if(settings.hideRealName){remove(s.sessionUsername);add(s.sessionUsername,true);}if(settings.hideName)applyKnownNick();}}
    private void refreshOthers(){Snapshot s=state();if(settings.hideOthersNames&&s.localId!=null){if(!s.sendQueuePresent)throw new IllegalStateException("C_00489 player-info queue unavailable");for(Profile p:s.tab)if(p!=null&&!p.name.equals(s.sessionUsername)&&!p.name.equals(lastNick))observe(p);}}
    private void rebuildWorld(){clean();Snapshot s=state();if(s.worldPresent)for(Profile p:s.world)observe(p);}
    /** C_04404 event clears all aliases, then refreshes own identities only. */
    public void worldReset(){clean();refreshOwn();}
    private boolean active(Alias a){return a.own?(settings.hideName||settings.hideRealName):settings.hideOthersNames;}
    public void forEachReplacement(BiConsumer<Pattern,String> consumer){if(settings.hideName||settings.hideOthersNames||settings.hideRealName)for(Alias a:aliases)if(active(a))consumer.accept(a.pattern,a.replacement);}
    /** Direct m_15924 intentionally uses Matcher replacement syntax; inputs are not quoteReplacement'd. */
    public String replaceRaw(String s){String out=s;if(settings.hideName||settings.hideOthersNames||settings.hideRealName)for(Alias a:aliases)if(active(a))out=a.pattern.matcher(out).replaceAll(a.replacement);return out;}
    /** Cached legacy hook: reserializes formatting even when no alias matches. */
    public String transform(String input){
        if(input==null||!enabled)return input;long now=clock.getAsLong();CacheValue<String> cached=strings.get(input);if(cached!=null&&now-cached.accessed<300000){strings.put(input,new CacheValue<>(cached.value,now));return cached.value;}
        try{StyledText text=StyledText.parse(input);forEachReplacement(text::replace);String value=text.legacy();strings.put(input,new CacheValue<>(value,now));while(strings.size()>2500)strings.remove(strings.keySet().iterator().next());return value;}catch(RuntimeException e){throw new IllegalStateException(e);}
    }
    public ComponentText replaceComponent(ComponentText input){ComponentText out=input;if(settings.hideName||settings.hideOthersNames||settings.hideRealName)for(Alias a:aliases)if(active(a))out=out.replace(a.pattern,a.replacement);return out;}
    /** Component loader failure returns the original, unlike the string loader. */
    public ComponentText transform(ComponentText input){if(input==null||!enabled)return input;ComponentText cached=components.get(input);if(cached!=null)return cached;try{ComponentText value=Objects.requireNonNull(replaceComponent(input));components.put(input,value);while(components.size()>5000)components.remove(components.keySet().iterator().next());return value;}catch(RuntimeException e){return input;}}
    public String skin(UUID id,String skinType,String original){Snapshot s=state();if(!enabled||s.localId==null)return original;boolean self=s.localId.equals(id);if(self){if(settings.useRealSkin&&s.realSkin!=null)return s.realSkin;if(settings.hideOwnSkin)return defaultSkin(skinType);}else if(settings.hideOthersSkin)return defaultSkin(skinType);return original;}
    public String skinType(UUID id,String original){Snapshot s=state();return enabled&&s.localId!=null&&s.localId.equals(id)&&settings.useRealSkin?s.realSkinType:original;}
    public static String defaultSkin(String type){return type!=null&&!type.equals("default")?ALEX:STEVE;}
    public static boolean isDefaultSkin(String resource){return STEVE.equals(resource)||ALEX.equals(resource);}
    /** Event dispatch owns module enablement; this source callback itself only checks hideLobbyID. */
    public boolean cancelLobbyMessage(String formatted){String s=stripFormatting(formatted);return settings.hideLobbyID&&(SEND.matcher(s).matches()||SEND_YOU.matcher(s).matches()||JOIN.matcher(s).matches());}
    public static boolean lobbyTabEntry(boolean sourcePredicate23931,String plainFormattedName){return sourcePredicate23931&&plainFormattedName.contains("Server: ");}
    public void observeChat(boolean hypixel,String unformatted){if(!hypixel)return;if(unformatted.equalsIgnoreCase("Your nick has been reset!"))removeKnownNick(true);else{Matcher m=NICKED.matcher(unformatted);if(m.find())setKnownNick(m.group("name"));}}
    /** Book branch is not Hypixel-gated in C_03141. Current page only. */
    public void observeBook(String currentPage){Matcher m=BOOK.matcher(stripFormatting(currentPage));if(m.find())setKnownNick(m.group("name"));}
    /** Called on null-screen event with the previous sign screen's four lines. */
    public void observeSign(List<String> lines){if((lines.get(2)+" "+lines.get(3)).equalsIgnoreCase("Enter your desired username here"))setKnownNick(lines.get(0));}
    public void setKnownNick(String nick){removeKnownNick(true);lastNick=Objects.requireNonNull(nick);applyKnownNick();}
    public void applyKnownNick(){if(!lastNick.isEmpty())add(lastNick,true);}
    public void removeKnownNick(boolean forget){if(!lastNick.isEmpty()){remove(lastNick);if(forget)lastNick="";}}
    public void setHideName(boolean value){settings.hideName=value;if(value)refreshOwn();else removeKnownNick(false);}
    public void setHideRealName(boolean value){settings.hideRealName=value;if(value){removeKnownNick(false);refreshOwn();}else{remove(state().sessionUsername);removeKnownNick(false);if(settings.hideName)applyKnownNick();}}
    public void setHideOthersNames(boolean value){settings.hideOthersNames=value;if(value)refreshOthers();else{
        // Preserve original counterintuitive filter: !m_15960 retains OTHER aliases and removes OWN aliases.
        aliases=aliases.stream().filter(a->!a.own).toList();invalidate();}}
    public void setCustomSuffix(boolean value){settings.customSuffix=value;rebuildWorld();}
    public void setSkinOptions(boolean own,boolean real,boolean others){settings.hideOwnSkin=own;settings.useRealSkin=real;settings.hideOthersSkin=others;}
    public void setHideLobbyID(boolean value){settings.hideLobbyID=value;}
    public static Character filterCharacter(TextOption option,String current,char c){if(current.length()>=16&&(option==TextOption.OWN_NAME?c!='\b'&&c!=0:c!='\b'))return null;if(c==' ')return '_';return "abcdefghijklmnopqrstuvwxyz0123456789_\b".contains(String.valueOf(c).toLowerCase(Locale.ROOT))?c:null;}
    /** Finishing an edit validates and rolls back to the previous value without rebuilding on rejection. */
    public boolean editText(TextOption option,String value){
        Objects.requireNonNull(value);String label=switch(option){case OWN_NAME->"Nickname";case PREFIX->"Prefix";case SUFFIX->"Suffix";};
        if(value.isBlank()&&option!=TextOption.SUFFIX){environment.validationError(label+" cannot be empty!");return false;}
        for(Pattern p:environment.prohibitedNames())if(p.matcher(value).find())return false;
        switch(option){case OWN_NAME->{settings.ownName=value;refreshOwn();}case PREFIX->{settings.hiddenPrefix=value;rebuildWorld();}case SUFFIX->{settings.hiddenSuffix=value;rebuildWorld();}}
        return true;
    }
    public Map<String,Object> save(){Map<String,Object> m=new LinkedHashMap<>();m.put("hideName",settings.hideName);m.put("hideRealName",settings.hideRealName);m.put("hideOthersNames",settings.hideOthersNames);m.put("hideOwnSkin",settings.hideOwnSkin);m.put("useRealSkin",settings.useRealSkin);m.put("hideOthersSkin",settings.hideOthersSkin);m.put("hideLobbyID",settings.hideLobbyID);m.put("ownName",settings.ownName);m.put("hiddenPrefix",settings.hiddenPrefix);m.put("customSuffix",settings.customSuffix);m.put("hiddenSuffix",settings.hiddenSuffix);if(!lastNick.isEmpty())m.put("lastKnownHypixelNick",lastNick);return m;}
    /** Original order: load base values, invalidate, refresh, THEN restore the saved known nick. */
    public void load(Map<String,Object> m){
        if(m.containsKey("hideName"))settings.hideName=bool(m.get("hideName"));if(m.containsKey("hideRealName"))settings.hideRealName=bool(m.get("hideRealName"));if(m.containsKey("hideOthersNames"))settings.hideOthersNames=bool(m.get("hideOthersNames"));if(m.containsKey("hideOwnSkin"))settings.hideOwnSkin=bool(m.get("hideOwnSkin"));if(m.containsKey("useRealSkin"))settings.useRealSkin=bool(m.get("useRealSkin"));if(m.containsKey("hideOthersSkin"))settings.hideOthersSkin=bool(m.get("hideOthersSkin"));if(m.containsKey("hideLobbyID"))settings.hideLobbyID=bool(m.get("hideLobbyID"));if(m.containsKey("customSuffix"))settings.customSuffix=bool(m.get("customSuffix"));if(m.containsKey("ownName"))settings.ownName=String.valueOf(m.get("ownName"));if(m.containsKey("hiddenPrefix"))settings.hiddenPrefix=String.valueOf(m.get("hiddenPrefix"));if(m.containsKey("hiddenSuffix"))settings.hiddenSuffix=String.valueOf(m.get("hiddenSuffix"));
        invalidate();Snapshot s=state();if(s.localId!=null&&s.sendQueuePresent&&enabled){refreshOwn();refreshOthers();}
        if(m.containsKey("lastKnownHypixelNick"))lastNick=Objects.requireNonNull(m.get("lastKnownHypixelNick")).toString();
    }
    private static boolean bool(Object o){return o instanceof Boolean b?b:Boolean.parseBoolean(Objects.requireNonNull(o).toString());}
}
