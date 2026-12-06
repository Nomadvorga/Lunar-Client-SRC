package dev.lunarmodules.modules.inventorymod;

import java.util.List;

/** Portable payloads for the captured event identities. Values are actual native
 * observations; activation, priorities, mutation and rendering stay in Inventory. */
public final class InventoryEvents {
    private InventoryEvents(){}
    public record C04398(){}
    public record C04380(){}
    public record C04386(String channel){}
    public record C04410(){}
    public record C04508(List<? extends InventoryMod.Item> inventory){}
    public record C04411(InventoryMod.Context context,InventoryMod.Click click){}
    public record C04452(InventoryMod.Context context,Input.Key key,Input.Action action,int modifiers){}
    public record C04449(int button,Input.Action action){}
    public record C04424(InventoryMod.Context context,InventoryMod.Canvas canvas,InventoryMod.ColorContext colors,Input.Physical physical,InventoryMod.Mouse mouse){}
    public record C04485(InventoryMod.Context context,InventoryMod.Canvas canvas,InventoryMod.ColorContext colors,int x,int y,boolean offhandIsItem,boolean offhandEmpty){}
    public static final class C04532 {
        public final InventoryMod.Context context;public final InventoryMod.Item item;public boolean cancelled;
        public C04532(InventoryMod.Context context,InventoryMod.Item item){this.context=context;this.item=item;}
    }
    public static final class C04416 {
        public final boolean onSkyblock;public final InventoryMod.Item item;public final InventoryMod.ColorContext colors;public Integer overlay;
        public C04416(boolean onSkyblock,InventoryMod.Item item,InventoryMod.ColorContext colors){this.onSkyblock=onSkyblock;this.item=item;this.colors=colors;}
    }
    public static final class C04434 {
        public final boolean onSkyblock,overlayEligible,press;public final Input.Key key;public final int modifiers;public boolean cancelled;
        public C04434(boolean onSkyblock,boolean overlayEligible,Input.Key key,boolean press,int modifiers){this.onSkyblock=onSkyblock;this.overlayEligible=overlayEligible;this.key=key;this.press=press;this.modifiers=modifiers;}
    }
    public record C04445(Object module,boolean enabled){}
}
