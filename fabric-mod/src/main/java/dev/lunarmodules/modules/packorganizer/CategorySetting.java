package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.Supplier;

/** C_02708's distinct category identity, translated value and no-op profile IO.
 * Its label/group controls live in the Pack-owned settings host. */
public final class CategorySetting extends Setting<String> {
    private static final Codec<String> CODEC=new Codec<>(){
        public Result<String> decode(Object value){return value instanceof String text?Result.success(text):Result.error("String required");}
        public Result<Object> encode(String value){return Result.success(value);}
    };
    private Supplier<String> supplied;
    private boolean heading,spacer;
    private int color=1356059603;
    public CategorySetting(){this("");}
    public CategorySetting(String id){super(id,CODEC,"category",id);hiddenWhen(()->false);}
    public CategorySetting supplied(Supplier<String> value){supplied=value;return this;}
    public CategorySetting heading(){heading=true;return this;}
    public boolean isHeading(){return heading;}
    public CategorySetting spacer(){spacer=true;return this;}
    public boolean isSpacer(){return spacer;}
    public CategorySetting color(int value){color=value;return this;}
    public int color(){return color;}
    @Override public String get(){return supplied!=null?supplied.get():translate(super.get());}
    @Override public String name(){return get();}
    @Override public String languagePath(){return super.languagePath()+".labels";}
    @Override public boolean hidden(){return super.hidden()||get()==null;}
    @Override public void save(Map<String,Object> output){ }
    @Override public void save(Map<String,Object> output,java.util.function.Consumer<String> errors){ }
    @Override public void load(Map<String,?> input,boolean force,java.util.function.Consumer<String> errors){if(force)for(var listener:new ArrayList<>(listeners()))listener.accept(raw());}
}
