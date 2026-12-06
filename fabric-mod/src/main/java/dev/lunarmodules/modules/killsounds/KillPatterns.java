package dev.lunarmodules.modules.killsounds;

import java.util.*;
import java.util.function.LongSupplier;
import java.nio.file.Path;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.regex.*;

/** Both source chat parsers, including find semantics and the five-minute compiled-pattern cache. */
public final class KillPatterns {
    public enum ServerType {HYPIXEL,OTHER,ALL}
    public record Rule(String name,List<String> patterns,ServerType type,Set<String> gameTypes){
        public String displayName(){return name==null?"UNKNOWN_FILTER":name;}
        public boolean applies(boolean hypixel,String gameType){boolean server=type==ServerType.ALL||(type==ServerType.HYPIXEL)==hypixel;boolean game=gameType==null||gameTypes.isEmpty()||gameTypes.contains(gameType);return server&&game;}
    }
    /** Argument text is null when the Adventure argument value was not a Component. */
    public record Message(String plain,boolean translatable,String key,List<String> componentArguments) { }
    record Compiled(Pattern pattern,long written){}
    private final List<Rule> rules=new ArrayList<>();private final Map<String,Compiled> cache=new HashMap<>();private final LongSupplier ticker;
    public KillPatterns(LongSupplier nanosecondTicker){ticker=Objects.requireNonNull(nanosecondTicker);}
    public int ruleCount(){return rules.size();}
    public interface PatternFiles {String read(Path file)throws IOException;}
    public static final String FILE_NAME="kill-sound-chat-patterns.json";
    /** C_03031 schedules exactly one initial C_03028 reload on the shared background executor. */
    public void startup(Path commonDirectory,PatternFiles files,Executor background,KillSounds.Diagnostics diagnostics){
        Objects.requireNonNull(background,"background executor").execute(()->load(commonDirectory,files,diagnostics));
    }
    public void load(Path commonDirectory,PatternFiles files,KillSounds.Diagnostics diagnostics){
        rules.clear();
        try{reload(Objects.requireNonNull(files,"pattern filesystem").read(commonDirectory.resolve(FILE_NAME)),diagnostics);}
        catch(Exception e){diagnostics.failure("Loading KillSounds chat patterns",e);}
    }
    public void reload(String json,KillSounds.Diagnostics diagnostics){rules.clear();try{Object root=Json.parse(json);if(!(root instanceof List<?>list))throw new IllegalArgumentException("Expected rule array");List<Rule> parsed=new ArrayList<>();for(Object v:list){Map<String,Object>o=Json.object(v);List<String>patterns=o.get("patterns")instanceof List<?>p?p.stream().map(x->(String)x).toList():null;Set<String>games=o.get("gameTypes")instanceof List<?>g?new HashSet<>(g.stream().map(x->(String)x).toList()):null;ServerType type=null;if(o.get("type")instanceof String s)try{type=ServerType.valueOf(s);}catch(IllegalArgumentException ignored){}parsed.add(new Rule((String)o.get("name"),patterns,type,games));}rules.addAll(parsed);}catch(Exception e){diagnostics.failure("Loading KillSounds chat patterns",e);}}
    public Optional<String> parse(String localName,Message message,boolean hypixel,String gameType){
        if(message.translatable&&message.key.startsWith("death.")&&message.componentArguments.size()>=2){
            String target=message.componentArguments.get(0),killer=message.componentArguments.get(1);
            if(target!=null&&killer!=null&&localName.equals(killer))return Optional.of(target);
        }
        String text=message.plain;
        if(text==null||text.isEmpty()||text.chars().allMatch(c->Character.isWhitespace((char)c)))return Optional.empty();
        for(Rule rule:rules)if(rule.applies(hypixel,gameType))for(String template:rule.patterns){
            String expression=template.replace("<username>",Pattern.quote(localName)).replace("<target>","(?<target>\\b[a-zA-Z0-9_-]{3,16}\\b)");
            long now=ticker.getAsLong();Compiled compiled=cache.get(expression);
            if(compiled==null||now-compiled.written>=300_000_000_000L){
                compiled=new Compiled(Pattern.compile(expression),now);cache.put(expression,compiled);
            }
            Matcher matcher=compiled.pattern.matcher(text);
            if(matcher.find()){
                String target=matcher.group("target");
                if(target!=null)return Optional.of(target);
            }
        }
        return Optional.empty();
    }
}
