package dev.lunarmodules.modules.pvpinfo;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.List;
import static dev.lunarmodules.modules.pvpinfo.PvpStatistics.Metric.*;

/** Relevant C_02691 / C_02693 consumers; unrelated disconnect/profile/skin hooks excluded. */
public final class PvpStatEvents {
    public enum Hit { NULL, BLOCK, MISS, PLAYER, OTHER_ENTITY }
    private final PvpStatistics statistics;
    private int combo;
    private boolean wTap;
    private final Set<Integer> trackedArrows=new HashSet<>(),ownedProjectiles=new HashSet<>();
    public PvpStatEvents(PvpStatistics statistics){this.statistics=Objects.requireNonNull(statistics);}
    public void wTap(boolean active){wTap=active;}
    public void attack(Hit hit){
        boolean miss=hit==Hit.NULL||hit==Hit.BLOCK||hit==Hit.MISS;
        statistics.update(stats->{if(miss)stats.value(MELEE_ACCURACY).failure();else if(hit==Hit.PLAYER)stats.value(MELEE_ACCURACY).success();if(wTap){if(miss)stats.value(WTAP_ACCURACY).failure();else if(hit==Hit.PLAYER)stats.value(WTAP_ACCURACY).success();}});
        wTap=false;
    }
    public void damage(boolean self,boolean genericOrPlayerAttack){if(self&&genericOrPlayerAttack){statistics.update(s->s.value(HITS_TAKEN).increment());statistics.update(s->s.value(LONGEST_COMBO).record(combo));combo=0;}}
    public void entityFeedback(boolean playerEntity,boolean matchesLastAttacker,int lastAttackerTime,int selfTick){if(playerEntity&&matchesLastAttacker&&Math.abs(lastAttackerTime-selfTick)<=4){combo++;statistics.update(s->s.value(LONGEST_COMBO).record(combo));}}
    public int combo(){return combo;}
    public void health(boolean self,float oldHealth,float newHealth){if(self){if(newHealth<oldHealth)statistics.update(s->s.value(LOST_HEALTH).add(oldHealth-newHealth));else statistics.update(s->s.value(RECOVERED_HEALTH).add(newHealth-oldHealth));}}
    public void usedItem(boolean self,String registryName,boolean creative,boolean sourceCreativePearlPredicate){if(!self||registryName==null)return;if(registryName.equals("minecraft:egg")||registryName.equals("minecraft:snowball"))statistics.update(s->s.value(EGGS_AND_SNOWBALLS_USED).increment());if(registryName.equals("minecraft:ender_pearl")&&(!creative||sourceCreativePearlPredicate))statistics.update(s->s.value(PEARLS_USED).increment());}
    public void finishedFood(boolean clientWorld,boolean self,String registryName,Float healing){if(!clientWorld||!self||registryName==null)return;if(registryName.equals("minecraft:golden_apple")||registryName.equals("minecraft:enchanted_golden_apple"))statistics.update(s->s.value(GAPPLES_USED).increment());if(healing!=null)statistics.update(s->s.value(HUNGER_REPLENISHED).add(healing));}
    public void potion(boolean clientWorld,boolean self,boolean hasStack,boolean potionItem,boolean hasEffect,boolean healingIdAndSourcePredicate){if(clientWorld&&self&&hasStack&&potionItem&&hasEffect&&healingIdAndSourcePredicate)statistics.update(s->s.value(POTIONS_USED).increment());}
    /** C_02693.m_12439: portable anyMatch over native potion IDs and the native item predicate. */
    public void potion(boolean clientWorld,boolean self,boolean hasStack,boolean potionItem,boolean hasEffect,List<Integer> effectIds,int healingPotionId,boolean nativeHealingStackPredicate){
        if(!clientWorld||!self||!hasStack||!potionItem||!hasEffect)return;
        for(int effectId:effectIds)if(effectId==healingPotionId&&nativeHealingStackPredicate){statistics.update(s->s.value(POTIONS_USED).increment());break;}
    }
    public void projectileOwner(int id,boolean arrow,boolean ownerSelf,double projectileX,double projectileZ,double ownerX,double ownerZ){if(Math.abs(projectileX-ownerX)>4.0||Math.abs(projectileZ-ownerZ)>4.0)return;if(ownerSelf&&arrow){trackedArrows.add(id);ownedProjectiles.add(id);}}
    public boolean ownedProjectile(int id){return ownedProjectiles.contains(id);}
    public void projectileHit(int id,boolean excludedSubtype,boolean arrow,boolean hitEntity){ownedProjectiles.remove(id);if(!excludedSubtype&&arrow&&trackedArrows.remove(id)){statistics.update(s->{if(hitEntity)s.value(BOW_ACCURACY).success();else s.value(BOW_ACCURACY).failure();});}}
    public void projectileRemoved(int id,boolean excludedSubtype,boolean arrow){ownedProjectiles.remove(id);if(!excludedSubtype&&arrow)trackedArrows.remove(id);}
}
