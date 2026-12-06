package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.Predicate;

/** C_04281 override precedence, previous-value restoration and criteria state. */
public final class AllowedState {
    private static final class Value {
        private BooleanSetting.OverrideKind kind;
        private Boolean value,criteriaValue;
        private Predicate<String> criteria;
        boolean clear(){value=null;kind=null;return criteria==null;}
    }
    private Boolean savedEnabled;
    private EnumMap<BooleanSetting.OverrideKind,Value> values;
    public Optional<Boolean> value(){Value first=first();return first==null?Optional.empty():Optional.ofNullable(first.value);}
    public BooleanSetting.OverrideKind kind(){Value first=first();return first==null?null:first.kind;}
    public Boolean savedEnabled(){return savedEnabled;}
    private Value first(){if(values!=null)for(Value candidate:values.values())if(candidate.value!=null)return candidate;return null;}
    public boolean override(OwnerLifecycle owner,BooleanSetting.OverrideKind kind,Boolean next){
        OwnerLifecycle.EnabledState enabled;
        if(values==null){if(next==null)return false;enabled=owner.traits().get(OwnerTraits.ENABLED);if(enabled==null)return false;values=new EnumMap<>(BooleanSetting.OverrideKind.class);}
        else {enabled=owner.traits().get(OwnerTraits.ENABLED);if(enabled==null)return false;}
        Boolean previous=value().orElse(null);boolean before=enabled.setting().get();
        if(next==null){Value old=values.get(kind);if(old==null)return false;if(old.clear()){values.remove(kind);if(values.isEmpty())values=null;}}
        else {if(savedEnabled==null)savedEnabled=before;Value changed=values.computeIfAbsent(kind,ignored->new Value());changed.kind=kind;changed.value=next;}
        owner.broadcastAllowed(next!=null?next:before);
        Boolean effective=value().orElse(null);
        if(previous!=effective){
            if(effective==null){if(savedEnabled==null)return false;enabled.setting().set(savedEnabled);savedEnabled=null;}
            else enabled.setting().set(effective);
            owner.updateEnabled();return true;
        }
        return false;
    }
    public void criteria(Predicate<String> predicate,Boolean value){
        if(values==null)values=new EnumMap<>(BooleanSetting.OverrideKind.class);
        Value target=values.computeIfAbsent(BooleanSetting.OverrideKind.CLIENT_CRITERIA,ignored->new Value());
        target.criteria=target.criteria==null?predicate:target.criteria.or(predicate);target.criteriaValue=value;
    }
    public void applyCriteria(OwnerLifecycle owner,String context){
        SettingsRegistry settings=owner.traits().get(OwnerTraits.OPTIONS);
        if(settings!=null)for(Setting<?> setting:settings.all())setting.applyCriteria(context);
        if(values!=null){Value criteria=values.get(BooleanSetting.OverrideKind.CLIENT_CRITERIA);if(criteria!=null&&criteria.criteria!=null&&criteria.criteria.test(context))override(owner,BooleanSetting.OverrideKind.CLIENT_CRITERIA,criteria.criteriaValue);}
    }
    public void clearCriteria(OwnerLifecycle owner){
        SettingsRegistry settings=owner.traits().get(OwnerTraits.OPTIONS);
        if(settings!=null)for(Setting<?> setting:settings.all())setting.clearCriteriaOverride();
        if(values!=null&&values.containsKey(BooleanSetting.OverrideKind.CLIENT_CRITERIA))override(owner,BooleanSetting.OverrideKind.CLIENT_CRITERIA,null);
    }
}
