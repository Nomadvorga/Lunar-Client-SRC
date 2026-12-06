package dev.lunarmodules.modules.inventorymod;

import java.util.Map;

/** Raw recording/configuration reads and effects. All guards, snapshots and order
 * belong to Inventory; this boundary does not reconstruct a Rewind feature. */
public final class InventoryPolicy {
    private InventoryPolicy(){}
    public record KeyAction(String ownerId,String settingId,boolean press,boolean shortRelease){}
    public interface KeyActions {void append(KeyAction action,int tick)throws Exception;}
    public interface Session {Map<String,Map<String,Object>> configurations();KeyActions keyActions();int tick();}
    public interface Recorder {boolean recording();Session session();}
    public interface Host {
        boolean clientPresent();boolean managerPresent();boolean rewinding();Recorder recorder();
        void configurationChanged(Options.Setting setting);
    }
    static final Host DISCONNECTED=new Host(){public boolean clientPresent(){return false;}public boolean managerPresent(){return false;}public boolean rewinding(){return false;}public Recorder recorder(){return null;}public void configurationChanged(Options.Setting setting){}};
}
