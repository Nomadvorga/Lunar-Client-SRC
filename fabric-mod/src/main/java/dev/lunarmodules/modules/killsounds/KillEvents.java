package dev.lunarmodules.modules.killsounds;

import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

/** C_03031's hit classification and delayed chat correlation, independent of a game client. */
public final class KillEvents {
    public enum Weapon {MELEE,ARROW,ROD,THROWABLE}
    public record Vec(double x,double y,double z){}
    public record Box(double minX,double minY,double minZ,double maxX,double maxY,double maxZ){
        public Box encompass(float x,float y,float z){return new Box(Math.min(minX,(double)x),Math.min(minY,(double)y),Math.min(minZ,(double)z),Math.max(maxX,(double)x),Math.max(maxY,(double)y),Math.max(maxZ,(double)z));}
    }
    /** Native bridge expand/intersection semantics must be supplied for the actual version. */
    public interface Geometry {Box expand(Box box,double x,double y,double z);boolean intersects(Box a,Box b);double jomlDistanceSquared(Vec a,Vec b);}
    public record Player(UUID id,String tabDisplayName,String tabProfileName,String entityDisplayName,int hurtTime,Box box){}
    public record Projectile(int id,Weapon type,Vec position,Vec motion,Box box){}
    record Hit(Weapon type,long written){}
    private final Set<Integer> tracked=new HashSet<>();private final Map<String,Hit> hits=new HashMap<>();
    private final KillSounds module;private final KillPatterns patterns;private final LongSupplier ticker;private final Executor executor;private final Geometry geometry;
    public KillEvents(KillSounds module,KillPatterns patterns,LongSupplier ticker,Executor chatExecutor,Geometry geometry){this.module=Objects.requireNonNull(module);this.patterns=Objects.requireNonNull(patterns);this.ticker=Objects.requireNonNull(ticker);executor=Objects.requireNonNull(chatExecutor);this.geometry=Objects.requireNonNull(geometry);}
    public static List<String> names(Player player){if(player==null)return List.of();List<String> names=new ArrayList<>();if(player.tabDisplayName!=null){String name=player.tabDisplayName.isEmpty()?player.tabProfileName:player.tabDisplayName;names.add(name);}names.add(player.entityDisplayName);return names;}
    public void onWorldChange(){hits.clear();tracked.clear();}
    public void onProjectileAdded(Projectile projectile,boolean shooterIsLocal,Vec localPosition){if(shooterIsLocal||geometry.jomlDistanceSquared(Objects.requireNonNull(localPosition),projectile.position)<=3.0*3.0)tracked.add(projectile.id);}
    public void onProjectileEntityHit(Projectile p,Player hitPlayer,List<Player> worldPlayers){if(tracked.remove(p.id)){if(hitPlayer!=null)remember(hitPlayer,Weapon.ARROW);else vicinity(p,worldPlayers);}}
    public void onProjectileRemoved(Projectile p,List<Player> worldPlayers){if(tracked.remove(p.id))vicinity(p,worldPlayers);}
    private void vicinity(Projectile p,List<Player> players){Vec position=p.position,motion=p.motion;float x=(float)(position.x+motion.x),y=(float)(position.y+motion.y),z=(float)(position.z+motion.z);Box box=geometry.expand(p.box.encompass(x,y,z),1.0,1.0,1.0);Weapon type=p.type==Weapon.ARROW?Weapon.ARROW:p.type==Weapon.ROD?Weapon.ROD:Weapon.THROWABLE;for(Player player:players)if(geometry.intersects(box,geometry.expand(player.box,1.0,1.0,1.0)))remember(player,type);}
    public void onMelee(boolean entityHit,Player target){if(entityHit&&target!=null&&target.hurtTime==0)remember(target,Weapon.MELEE);}
    public void remember(Player target,Weapon weapon){Objects.requireNonNull(target,"target is marked non-null but is null");for(String name:names(target))hits.put(name,new Hit(weapon,ticker.getAsLong()));}
    public void onChat(Supplier<Player> currentPlayer,KillPatterns.Message message,boolean hypixel,String gameType){executor.execute(()->{for(String local:names(currentPlayer.get()))patterns.parse(local,message,hypixel,gameType).ifPresent(this::confirmed);});}
    private void confirmed(String target){Hit hit=hits.remove(target);if(hit!=null&&ticker.getAsLong()-hit.written>=15_000_000_000L)hit=null;if(hit==null){module.play(KillSounds.Type.PLAYER_KILL);return;}KillSounds.Type type=switch(hit.type){case MELEE->KillSounds.Type.MELEE_KILL;case ARROW->KillSounds.Type.BOW_KILL;case ROD->KillSounds.Type.ROD_KILL;case THROWABLE->KillSounds.Type.THROWABLE_KILL;};if(!module.play(type))module.play(KillSounds.Type.PLAYER_KILL);}
    public void onTitle(String plainTitle,String gameType){boolean bedwars=Objects.requireNonNull(gameType).equals("BEDWARS");if(bedwars&&plainTitle.contains("VICTORY!"))module.play(KillSounds.Type.BEDWARS_WIN);}
    public int trackedProjectiles(){return tracked.size();}
}
