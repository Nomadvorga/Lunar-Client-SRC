package dev.lunarmodules.modules.inventorymod;

import java.util.function.Predicate;

/** C_02303/C_02305 policy. Feature owners use an EnumMap of these slots;
 * each option uses exactly one slot, with no invented option priority map. */
public final class InventoryOverrides {
    private InventoryOverrides(){}
    public enum Reason {
        SERVER(false),CLIENT_INTERNAL(true),CLIENT_REMOTE(true),CLIENT_CRITERIA(true),CLIENT_OVERRIDE(true);
        private final boolean client;
        Reason(boolean client){this.client=client;}public boolean client(){return client;}
    }
    static final class Slot<T> {
        private Reason reason;private T value,conditionalValue;private Predicate<String> predicate;
        Reason reason(){return reason;}T value(){return value;}T conditionalValue(){return conditionalValue;}
        void set(Reason reason,T value){this.reason=reason;this.value=value;}
        void criteria(Predicate<String> added,T value){predicate=predicate==null?added:predicate.or(added);conditionalValue=value;}
        boolean test(String context){return predicate!=null&&predicate.test(context);}
        boolean clear(){value=null;reason=null;return predicate==null;}
    }
}
