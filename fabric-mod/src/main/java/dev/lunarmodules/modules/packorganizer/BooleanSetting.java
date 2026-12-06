package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;

/** C_02725's Boolean codec, source-OR, checkbox/tree choice and UI state. */
public final class BooleanSetting extends Setting<Boolean> {
    public interface Effects {
        default boolean worldPresent(){return true;}
        default boolean replaying(){return false;}
        default void broadcast(BooleanSetting setting,Boolean value){ }
        default void dirty(BooleanSetting setting){ }
        default void caught(Throwable error){ }
        default void hiddenLayoutChanged(){ }
        default void codecError(String error){ }
    }
    private static final Codec<Boolean> CODEC=new Codec<>(){
        public Result<Boolean> decode(Object input){return input instanceof Boolean value?Result.success(value):Result.error("Boolean required");}
        public Result<Object> encode(Boolean value){return Result.success(value.booleanValue());}
    };
    private BooleanSupplier or;
    private boolean spacing=true,expanded;
    public BooleanSetting(String id,boolean initial){this(id,initial,new Effects(){ });}
    public BooleanSetting(String id,boolean initial,Effects effects){
        super(id,CODEC,"checkbox",initial,new Setting.Effects(){
            public boolean worldPresent(){return effects.worldPresent();}
            public boolean replaying(){return effects.replaying();}
            public void broadcast(Setting<?> setting,Object value){effects.broadcast((BooleanSetting)setting,(Boolean)value);}
            public void dirty(Setting<?> setting){effects.dirty((BooleanSetting)setting);}
            public void caught(Throwable error){effects.caught(error);}
            public void hiddenLayoutChanged(){effects.hiddenLayoutChanged();}
            public void codecError(String error){effects.codecError(error);}
        });
    }
    @Override public Boolean get(){DependencyReads.read(this);return or!=null?or.getAsBoolean()||super.get():super.get();}
    public void sourceOr(BooleanSupplier predicate){or=predicate;}
    public void parse(String text){set(Boolean.parseBoolean(text));}
    public Optional<Boolean> parseValue(String text){return Optional.of(Boolean.parseBoolean(text));}
    @Override public BooleanSetting listen(Consumer<Boolean> listener){super.listen(listener);return this;}
    @Override public BooleanSetting listenNow(Consumer<Boolean> listener){super.listenNow(listener);return this;}
    public boolean spacing(){return spacing;}
    public BooleanSetting withoutSpacing(){spacing=false;return this;}
    public boolean expanded(){return expanded;}
    public void expanded(boolean value){expanded=value;}
    public SettingControl control(SettingControl.Context context){return SettingControl.create(this,context);}
    @Override public BooleanSetting clone(){return (BooleanSetting)super.clone();}
}
