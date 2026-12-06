package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** C_02046.m_09618/19/20. Share this local stack with the enclosing UI. */
public final class PackClipStack {
    public interface Primitives {
        boolean needsFlush(); void flush();
        void scissorEnabled(boolean value); void scissor(int x,int y,int width,int height);
        int version(); void endBatch();
    }
    private final List<int[]> stack=new ArrayList<>();
    public boolean active(){return !stack.isEmpty();}
    public int depth(){return stack.size();}
    public int[] current(){return stack.isEmpty()?null:stack.get(stack.size()-1).clone();}
    public void push(Primitives p,int left,int top,int right,int bottom,float ratio,int screenHeight){
        if(p.needsFlush())p.flush();
        int h=bottom-top,w=right-left,fromBottom=screenHeight-bottom;
        int x=(int)(left*ratio),y=(int)(fromBottom*ratio),width=(int)(w*ratio),height=(int)(h*ratio);
        if(stack.isEmpty())p.scissorEnabled(true);
        else {int[] previous=stack.get(stack.size()-1);int minX=Math.max(previous[0],x),maxX=Math.min(previous[0]+previous[2],x+width);x=minX;width=maxX-minX;int minY=Math.max(previous[1],y),maxY=Math.min(previous[1]+previous[3],y+height);y=minY;height=maxY-minY;}
        stack.add(new int[]{x,y,width,height});p.scissor(x,y,width,height);
    }
    public int[] pop(Primitives p){
        if(p.needsFlush())p.flush();
        int[] removed=stack.remove(stack.size()-1);
        if(stack.isEmpty())p.scissorEnabled(false);else {int[] previous=stack.get(stack.size()-1);p.scissor(previous[0],previous[1],previous[2],previous[3]);}
        return removed;
    }
    public void restore(Primitives p,int[] rectangle){
        if(p.version()>=29)p.endBatch();
        if(stack.isEmpty())p.scissorEnabled(true);
        stack.add(rectangle);p.scissor(rectangle[0],rectangle[1],rectangle[2],rectangle[3]);
    }
}
