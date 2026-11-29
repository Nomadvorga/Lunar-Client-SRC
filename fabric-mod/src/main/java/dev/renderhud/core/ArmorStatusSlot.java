package dev.renderhud.core;

/** Recovered Armor Status child order and individual-placement offsets. */
public enum ArmorStatusSlot {
    HELD_ITEM("held_item", 0),
    HELMET("helmet", 60),
    CHESTPLATE("chestplate", 45),
    LEGGINGS("leggings", 30),
    BOOTS("boots", 15),
    OFF_HAND_HELD_ITEM("off_hand_held_item", 75);

    private final String id;
    private final int defaultPosOffset;

    ArmorStatusSlot(String id, int defaultPosOffset) {
        this.id = id;
        this.defaultPosOffset = defaultPosOffset;
    }

    public String id() {
        return id;
    }

    public int defaultPosOffset() {
        return defaultPosOffset;
    }

    public static ArmorStatusSlot fromId(String id) {
        for (ArmorStatusSlot slot : values()) {
            if (slot.id.equals(id) || slot.name().equals(id)) return slot;
        }
        return null;
    }
}
