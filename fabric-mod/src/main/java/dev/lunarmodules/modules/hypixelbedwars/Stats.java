package dev.lunarmodules.modules.hypixelbedwars;

import dev.lunarmodules.core.*;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.*;
import java.util.regex.*;
import static dev.lunarmodules.modules.hypixelbedwars.Hud.*;

/** C_03291/2 and StatsChild; unusual partial resets are intentional. */
public final class Stats {
    public static final String ID="HYPIXEL_BEDWARS_STATS_CHILD";
    public enum Event { RESET_GAME,FINAL_KILL,KILL,BED_BREAK,WIN,FINAL_DEATH,DEATH,BED_LOSS,LOSS,NONE }
    public static final class Counts {public int finals,kills,beds,wins,finalDeaths,deaths,bedLosses,losses;}
    public static final class Settings extends Options {
        public boolean showGame=true,bedwarsSession=true,total,winstreak=true,sessionGames=true,sessionTime=true,gameTime=true,avgGameTime,finals=true,finalsRatio=true,bedwarsBeds=true,bedsRatio=true,kills=true,killsRatio=true,wins=true,winsRatio=true;
        public int headingColor=-171,statColor=-1;
    }
    public record Snapshot(boolean playerPresent,boolean worldPresent,boolean hasArmor,String playerName,String alias,List<String> roster){}
    public final Settings options=new Settings();
    public final Position position=new Position(0,0,Anchor.TOP_RIGHT);
    public Counts game=new Counts(),session=new Counts(),total=new Counts();
    public int winstreak,games;
    public boolean bedLost,active,finished;
    public String currentServer,candidateServer,playerName;
    public long accumulated,gameElapsed,lastStart=-1,lastUpdate,resetAt;
    public final List<String> opponents=new ArrayList<>();
    private final List<String> previousRoster=new ArrayList<>(),departed=new ArrayList<>();
    private final LinkedHashMap<Pattern,Event> patterns=new LinkedHashMap<>();
    private boolean readWinstreak=true;
    private int scoreboardBedwars=-1;
    private final HypixelBedwars parent;
    Stats(HypixelBedwars parent){this.parent=parent;}
    public void resetSession(long now){session=new Counts();accumulated=0;if(lastStart>0){gameElapsed+=now-lastStart;lastStart=now;}games=0;resetAt=now;}
    public long sessionTime(long now){return accumulated+(lastStart>0?now-lastStart:0);}
    public long gameTime(long now){return gameElapsed+(lastStart>0?now-lastStart:0);}
    public long averageTime(long now){return games==0?gameTime(now):accumulated/games;}
    public void joined(){if(finished){finished=false;game=new Counts();gameElapsed=0;}bedLost=false;scoreboardBedwars=-1;readWinstreak=true;}
    public void server(String server,long now){if(server==null){if(lastStart>0){accumulated+=now-lastStart;gameElapsed+=now-lastStart;}lastStart=-1;active=false;}else{active=true;candidateServer=server;if(currentServer!=null&&!currentServer.equals(candidateServer)){currentServer=null;lossReset();}}}
    public void disconnect(long now){if(currentServer!=null){currentServer=null;lossReset();}if(lastStart>0){accumulated+=now-lastStart;gameElapsed+=now-lastStart;}lastStart=-1;candidateServer=null;active=false;}
    private void lossReset(){game=new Counts();gameElapsed=0;session.losses++;total.losses++;winstreak=0;games++;}
    private void armor(Snapshot snapshot){if(candidateServer!=null&&currentServer==null&&snapshot.hasArmor)currentServer=candidateServer;}
    public void tick(Snapshot snapshot,long now){if(snapshot.playerPresent){armor(snapshot);if(snapshot.worldPresent&&active&&currentServer!=null){if(lastStart<=0)lastStart=now;}else if(lastStart>0){accumulated+=now-lastStart;lastStart=-1;}}}
    public void location(HypixelBedwars.Location value,long now){if(!parent.hypixel)disconnect(now);else{HypixelBedwars.Location l=value==null?parent.location:value;if(l==null||l.lobbyname()!=null||l.server().contains("lobby"))server(null,now);else if(parent.bedwars)server(l.server(),now);else disconnect(now);}}
    public boolean scoreboard(String objective){if(scoreboardBedwars>=0)return scoreboardBedwars==1;if(objective!=null){boolean result=objective.trim().equalsIgnoreCase("BED WARS");scoreboardBedwars=result?1:0;return result;}readWinstreak=false;scoreboardBedwars=0;return false;}
    public void armorStand(String displayName,boolean textComponent,String objective){if(readWinstreak&&parent.location!=null&&(parent.location.empty()||parent.lobby)&&(parent.bedwars||scoreboard(objective))&&textComponent){Matcher m=Pattern.compile("^Current Winstreak: ([0-9,]+)$").matcher(displayName);if(m.find())try{winstreak=Integer.parseInt(m.group(1).replace(",",""));readWinstreak=false;}catch(NumberFormatException ignored){}}}
    private void roster(List<String> roster){departed.clear();departed.addAll(previousRoster);previousRoster.clear();for(String name:roster)if(!name.equalsIgnoreCase(playerName))previousRoster.add(name);departed.removeAll(previousRoster);opponents.addAll(departed);opponents.addAll(previousRoster);}
    public void update(String alias){String self=playerName;if(alias.length()>1)self="(?:"+playerName+"|"+alias+")";String team="(?:Red|Blue|Green|Yellow|Aqua|White|Pink|Gray)",me=self+"[^A-Za-z0-9_]",others="(?:"+String.join("|",opponents)+")";patterns.clear();put("^ {2}.*"+team+" - .*[^A-Za-z0-9_]."+self+"[^A-Za-z0-9_].*",Event.WIN);put("^ {2}.*"+team+" - .*",Event.LOSS);put("^"+others+"[^A-Za-z0-9_].*"+me+".*FINAL KILL!",Event.FINAL_KILL);put("^"+self+"[^A-Za-z0-9_].*FINAL KILL!",Event.FINAL_DEATH);put("^"+others+"[^A-Za-z0-9_].*"+me+".*",Event.KILL);put("^"+self+"[^A-Za-z0-9_].*",Event.DEATH);put("^BED DESTRUCTION > Your Bed .*",Event.BED_LOSS);put("^BED DESTRUCTION > .*"+me+".*",Event.BED_BREAK);}
    private void put(String regex,Event event){patterns.put(Pattern.compile(regex),event);}
    public Event classify(String text){if(text.contains(":"))return Event.NONE;String input=text.replace("\n","");for(var e:patterns.entrySet())if(e.getKey().matcher(input).matches()){if(e.getValue()==Event.BED_LOSS)bedLost=true;return e.getValue();}return Event.NONE;}
    public void chat(String message,Supplier<Snapshot> snapshot,LongSupplier clock,Executor executor){if(active){armor(snapshot.get());if(currentServer!=null)executor.execute(()->{long now=clock.getAsLong();if(now-lastUpdate>1000){lastUpdate=now;Snapshot s=snapshot.get();roster(s.roster);playerName=s.playerName;update(s.alias);}apply(classify(message));});}}
    private void apply(Event e){switch(e){case FINAL_KILL->{game.finals++;session.finals++;total.finals++;}case FINAL_DEATH->{session.finalDeaths++;total.finalDeaths++;}case KILL->{game.kills++;session.kills++;total.kills++;}case DEATH->{game.deaths++;session.deaths++;total.deaths++;}case BED_BREAK->{game.beds++;session.beds++;total.beds++;}case BED_LOSS->{game.bedLosses++;session.bedLosses++;total.bedLosses++;}case WIN->{finished=true;session.wins++;total.wins++;winstreak++;games++;currentServer=candidateServer=null;}case LOSS->{finished=true;session.losses++;total.losses++;winstreak=0;games++;currentServer=candidateServer=null;}default->{}}}
    public static String duration(long value,Locale locale){long h=value/1000/60/60,m=value/1000/60%60,s=value/1000%60;return h==0?String.format(locale,"%02d:%02d",m,s):String.format(locale,"%d:%02d:%02d",h,m,s);}
    private Part label(String value){return text(value,"statColor",options.statColor,options);}
    private Part number(String value){return text(value,"numberColor",options.numberColor,options);}
    private Line heading(int pad,String value){return new Line(pad,text("§l"+value,"headingColor",options.headingColor,options));}
    private Line value(int pad,String label,String value){return new Line(pad,label(label+": "),number(value));}
    private void stat(List<Line> out,int pad,String name,String ratio,int n,int d,boolean show,boolean showRatio,Locale locale){if(show&&showRatio)out.add(new Line(pad,label(name+": "),number(""+n),text(" / ","dividerColor",options.dividerColor,options),label(ratio+": "),number(String.format(locale,"%.2f",(float)n/Math.max(1,d)))));else if(show)out.add(value(pad,name,""+n));else if(showRatio)out.add(value(pad,ratio,String.format(locale,"%.2f",(float)n/Math.max(1,d))));}
    private void group(List<Line> out,String heading,int titlePad,int bodyPad,Counts c,Locale locale){out.add(heading(titlePad,heading));stat(out,bodyPad,"Finals","FKDR",c.finals,c.finalDeaths,options.finals,options.finalsRatio,locale);stat(out,bodyPad,"Beds","BBLR",c.beds,c.bedLosses,options.bedwarsBeds,options.bedsRatio,locale);stat(out,bodyPad,"Kills","KDR",c.kills,c.deaths,options.kills,options.killsRatio,locale);stat(out,bodyPad,"Wins","WLR",c.wins,c.losses,options.wins,options.winsRatio,locale);}
    public List<Line> lines(long now,Locale locale){Align align=alignment(options,position);int titlePad=align==Align.RIGHT?4:0,bodyPad=align==Align.LEFT?4:0;List<Line> out=new ArrayList<>();boolean any=options.finals||options.finalsRatio||options.kills||options.killsRatio||options.wins||options.winsRatio;
        if(options.showGame&&(options.finals||options.kills)){out.add(heading(titlePad,"Game"));if(options.finals)out.add(value(bodyPad,"Finals",""+game.finals));if(options.bedwarsBeds)out.add(value(bodyPad,"Beds",""+game.beds));if(options.kills)out.add(value(bodyPad,"Kills",""+game.kills));}
        if(any){if(options.bedwarsSession){if(now-resetAt<600){out.add(heading(titlePad,"Session"));out.add(new Line(bodyPad,label(now-resetAt<200?"Resetting.":now-resetAt<400?"Resetting..":"Resetting...")));int blanks=-1;if(options.finals||options.finalsRatio)blanks++;if(options.bedwarsBeds||options.bedsRatio)blanks++;if(options.kills||options.killsRatio)blanks++;if(options.wins||options.winsRatio)blanks++;for(int i=0;i<blanks;i++)out.add(new Line(bodyPad,label("")));}else group(out,"Session",titlePad,bodyPad,session,locale);}if(options.total)group(out,"Total",titlePad,bodyPad,total,locale);}
        if(options.winstreak||options.sessionGames||options.sessionTime||options.gameTime||options.avgGameTime){out.add(new Line(0,label("")));if(options.winstreak)out.add(value(0,"Winstreak",""+winstreak));if(options.sessionGames)out.add(value(0,"Session Games",""+games));if(options.sessionTime)out.add(value(0,"Session Time",duration(sessionTime(now),locale)));if(options.gameTime)out.add(value(0,"Game Time",duration(gameTime(now),locale)));if(options.avgGameTime)out.add(value(0,"AVG Game Time",duration(averageTime(now),locale)));}return out;
    }
    public HudPlacement render(Canvas c,int width,int height,long now,Locale locale,boolean dispatcherGate){if(!parent.gate(options.enabled,dispatcherGate))return null;if(!parent.bedwars){position.size(0,0);return null;}return composite(c,options,position,lines(now,locale),width,height);}
}
