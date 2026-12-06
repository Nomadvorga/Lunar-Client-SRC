package dev.lunarmodules.modules.twoditems;

import java.util.*;
import java.nio.file.*;
import static dev.lunarmodules.modules.twoditems.TwoDimensionalItems.*;

public final class TwoDimensionalItemsTest {
    private static int checks;
    private static void check(boolean value,String why){checks++;if(!value)throw new AssertionError(why);}
    private static final List<String> calls=new ArrayList<>();
    private record Mat(MatrixPath path) implements Matrix {public void push(){calls.add("push");}public void pop(){calls.add("pop");}}
    private static final ItemEntity ENTITY=new ItemEntity(){};
    private static RenderEvent event(MatrixPath path,boolean skip){return new RenderEvent(new Mat(path),null,ENTITY,1.125,-2.5,3.75,skip,0.625f);}
    public static void main(String[] args)throws Exception{
        TwoDimensionalItems m=new TwoDimensionalItems(new VersionRenderer(){
            public void modern(Matrix matrix,ModernVertexConsumers consumers,ItemEntity e,double x,double y,double z){check(e==ENTITY&&x==1.125&&y==-2.5&&z==3.75&&consumers==null,"modern original arguments");calls.add("modern");}
            public void legacy(ItemEntity e,double x,double y,double z,float partial){check(e==ENTITY&&x==1.125&&y==-2.5&&z==3.75&&partial==0.625f,"legacy original arguments");calls.add("legacy");}
        });
        check(!m.isEnabled()&&m.renderingOptions()==RenderingOptions.SPRITE,"defaults");check(RenderingOptions.SPRITE.id().equals("sprite")&&RenderingOptions.MODEL.displayName().equals("MODEL"),"enum IDs and WordUtils capitalization");
        check(m.available(true)&&!m.available(false),"explicit unknown version capability");
        m.loadOptions(Map.of(OPTION_KEY,"model"));check(m.renderingOptions()==RenderingOptions.MODEL&&m.saveOptions().get(OPTION_KEY).equals("model"),"option persistence");m.loadOptions(Map.of(OPTION_KEY,"sprite"));
        RenderEvent disabled=event(MatrixPath.LEGACY,false);check(!m.render(disabled,false)&&!disabled.cancelled()&&calls.isEmpty(),"disabled");m.setEnabled(true);
        check(!m.render(event(MatrixPath.LEGACY,true),false)&&!m.render(event(MatrixPath.LEGACY,false),true)&&calls.isEmpty(),"skip and ItemPhysics precedence");
        RenderEvent e=event(MatrixPath.LEGACY,false);check(m.render(e,false)&&e.cancelled(),"cancels original before dispatch");check(calls.equals(List.of("push","legacy","pop")),"legacy matrix sequence");calls.clear();
        m.render(event(MatrixPath.MODERN,false),false);check(calls.equals(List.of("modern")),"modern specialized path no added push");calls.clear();m.renderingOptions(RenderingOptions.MODEL);m.render(event(MatrixPath.MODERN,false),false);check(calls.equals(List.of("modern")),"mode not read by recovered hook");
        TwoDimensionalItems missing=new TwoDimensionalItems(new MissingVersionRenderer());missing.setEnabled(true);calls.clear();e=event(MatrixPath.LEGACY,false);try{missing.render(e,false);throw new AssertionError("missing compositor");}catch(UnsupportedOperationException expected){check(expected.getMessage().contains("m_01566/m_01567"),"precise native limit");}check(e.cancelled()&&calls.equals(List.of("push","pop")),"restore legacy matrix on failure");
        try{missing.render(event(MatrixPath.MODERN,false),false);throw new AssertionError("missing modern");}catch(UnsupportedOperationException expected){checks++;}
        String bytecode=Files.readString(Path.of("evidence/bytecode/C_00460.javap.txt"));check(bytecode.split("0: return",-1).length==3,"original bridge defaults both return only");
        System.out.println("TwoDimensionalItemsTest PASS "+checks+" source-derived assertions; native compositor unavailable");
    }
}
