package dev.lunarmodules.modules.pvpinfo;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.concurrent.ConcurrentHashMap;

/** C_02921..C_02928: daily/session statistics, exact formatting and merge rules. */
public final class PvpStatistics {
    public static final String FILE_NAME="statistics.json";
    /** Coordinator-owned JSON/file transport; payload keys and values are produced here. */
    public interface Persistence {Map<String,?> read(String fileName);void write(String fileName,Map<String,Object> document);}
    public enum Metric {
        MELEE_ACCURACY("melee_accuracy",Kind.ACCURACY), HITS_TAKEN("hits_taken",Kind.COUNT),
        LONGEST_COMBO("longest_combo",Kind.RECORD), WTAP_ACCURACY("wtap_accuracy",Kind.ACCURACY),
        LOST_HEALTH("lost_health",Kind.AMOUNT), RECOVERED_HEALTH("recovered_health",Kind.AMOUNT),
        GAPPLES_USED("gapples_used",Kind.COUNT), POTIONS_USED("potions_used",Kind.COUNT),
        HUNGER_REPLENISHED("hunger_replenished",Kind.AMOUNT), BOW_ACCURACY("bow_accuracy",Kind.ACCURACY),
        ROD_ACCURACY("rod_accuracy",Kind.ACCURACY), EGGS_AND_SNOWBALLS_USED("eggs_and_snowballs_used",Kind.COUNT),
        PEARLS_USED("pearls_used",Kind.COUNT), TOTAL_PEARL_DISTANCE("total_pearl_distance",Kind.AMOUNT);
        public final String key; public final Kind kind;
        Metric(String key,Kind kind){this.key=key;this.kind=kind;}
    }
    public enum Kind { ACCURACY, COUNT, RECORD, AMOUNT }
    public static final class Value {
        private final Kind kind;
        private int successes,failures,integer;
        private float amount;
        Value(Kind kind){this.kind=kind;}
        public void success(){require(Kind.ACCURACY);successes++;}
        public void failure(){require(Kind.ACCURACY);failures++;}
        public void increment(){require(Kind.COUNT);integer++;}
        public void record(int value){require(Kind.RECORD);integer=Math.max(integer,value);}
        public void add(float value){require(Kind.AMOUNT);amount+=value;}
        private void require(Kind expected){if(kind!=expected)throw new IllegalStateException("Expected "+expected+", got "+kind);}
        public int successes(){return successes;}
        public int failures(){return failures;}
        public float get(){return switch(kind){case ACCURACY->failures+successes==0?0.0f:(float)successes/(failures+successes);case COUNT,RECORD->integer;case AMOUNT->amount;};}
        public String formatted(){return switch(kind){case ACCURACY->(int)(get()*100.0f)+"%";case COUNT,RECORD->String.valueOf(integer);case AMOUNT->String.valueOf(amount);};}
        Value merge(Value other){Value result=new Value(kind);result.successes=successes+other.successes;result.failures=failures+other.failures;result.integer=kind==Kind.RECORD?Math.max(integer,other.integer):integer+other.integer;result.amount=amount+other.amount;return result;}
        Map<String,Number> save(){return switch(kind){case ACCURACY->Map.of("successes",successes,"failures",failures);case COUNT->Map.of("count",integer);case RECORD->Map.of("record",integer);case AMOUNT->Map.of("value",amount);};}
        void load(Map<?,?> map){switch(kind){case ACCURACY->{successes=number(map,"successes").intValue();failures=number(map,"failures").intValue();}case COUNT->integer=number(map,"count").intValue();case RECORD->integer=number(map,"record").intValue();case AMOUNT->amount=number(map,"value").floatValue();}}
    }
    public static final class Stats {
        private final EnumMap<Metric,Value> values=new EnumMap<>(Metric.class);
        public Stats(){for(Metric metric:Metric.values())values.put(metric,new Value(metric.kind));}
        public Value value(Metric metric){return values.get(metric);}
        public Stats merge(Stats other){if(other==null)return this;Stats result=new Stats();for(Metric metric:Metric.values())result.values.put(metric,value(metric).merge(other.value(metric)));return result;}
        public Map<String,Object> save(){Map<String,Object> map=new LinkedHashMap<>();for(Metric m:Metric.values())map.put(m.key,value(m).save());return map;}
        public static Stats load(Map<?,?> map){Stats stats=new Stats();for(Metric m:Metric.values())if(map.get(m.key) instanceof Map<?,?> value)stats.value(m).load(value);return stats;}
    }
    private final Supplier<LocalDate> date;
    private final Map<LocalDate,Stats> daily=new ConcurrentHashMap<>();
    private Stats session=new Stats(),month,week,year,allTime;
    public PvpStatistics(Supplier<LocalDate> date){this.date=Objects.requireNonNull(date);initialize(Map.of());}
    /** Equivalent to load + init: existing daily records are not cleared by load. */
    public void initialize(Map<String,?> document){
        load(document);today();session=new Stats();
        month=aggregate(date.get().minusMonths(1),date.get().minusDays(1));
        week=aggregate(date.get().minusWeeks(1),date.get().minusDays(1));
        year=aggregate(date.get().minusYears(1),date.get().minusDays(1));
        allTime=aggregate(null,date.get().minusDays(1));
    }
    public void load(Map<String,?> document){if(document.get("daily_stats") instanceof Iterable<?> list)for(Object entry:list)if(entry instanceof Map<?,?> map){LocalDate day=LocalDate.parse(Objects.toString(map.get("date")));daily.put(day,Stats.load(map));}}
    /** Original statistics.json shape, codec-neutral and requiring no third-party JSON library. */
    public Map<String,Object> save(){List<Map<String,Object>> list=new ArrayList<>();daily.forEach((day,stats)->{Map<String,Object> map=stats.save();map.put("date",day.toString());list.add(map);});return Map.of("daily_stats",list);}
    public void initialize(Persistence persistence){initialize(Objects.requireNonNull(persistence).read(FILE_NAME));}
    /** C_02923.close -> m_13190: caller invokes on application shutdown, not module disable. */
    public void close(Persistence persistence){Objects.requireNonNull(persistence).write(FILE_NAME,save());}
    private static Number number(Map<?,?> map,String key){Object n=map.get(key);return n instanceof Number value?value:0;}
    public Stats today(){return daily.computeIfAbsent(date.get(),day->new Stats());}
    public Stats session(){return session;}
    public void resetSession(){session=new Stats();}
    public Stats aggregate(LocalDate from,LocalDate through){Stats result=null;for(var entry:daily.entrySet()){LocalDate d=entry.getKey();if((from==null||!d.isBefore(from))&&(through==null||!d.isAfter(through)))result=result==null?entry.getValue():result.merge(entry.getValue());}return result==null?new Stats():result;}
    public void update(Consumer<Stats> action){action.accept(session);action.accept(today());}
    public Stats select(PvpInfo.TimePeriod period){return switch(period){case SESSION->session;case DAY->today();case WEEK->today().merge(week);case MONTH->today().merge(month);case YEAR->today().merge(year);case ALL_TIME->today().merge(allTime);};}
}
