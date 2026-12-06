package dev.lunarmodules.modules.inventorymod;

/** C_04695: inclusive edges, overflow-to-MAX width conversion, edge-wise casts. */
public record Rect(int left,int top,int right,int bottom) {
    public Rect {if(left>right||top>bottom)throw new IllegalArgumentException("Invalid rectangle dimensions");}
    public static Rect sized(int x,int y,int width,int height){int r,b;try{r=Math.addExact(x,width);}catch(Exception e){r=Integer.MAX_VALUE;}try{b=Math.addExact(y,height);}catch(Exception e){b=Integer.MAX_VALUE;}return new Rect(x,y,r,b);}
    public int width(){return right-left;}public int height(){return bottom-top;}
    public boolean intersects(Rect r){return left<=r.right&&right>=r.left&&top<=r.bottom&&bottom>=r.top;}
    public boolean contains(Rect r){return r.left>=left&&r.top>=top&&r.right<=right&&r.bottom<=bottom;}
    public boolean contains(int x,int y){return x>=left&&y>=top&&x<=right&&y<=bottom;}
    public Rect scaled(double x,double y){return new Rect((int)(left*x),(int)(top*y),(int)(right*x),(int)(bottom*y));}
    public Rect intersect(Rect r){return !intersects(r)?null:new Rect(Math.max(left,r.left),Math.max(top,r.top),Math.min(right,r.right),Math.min(bottom,r.bottom));}
    public Rect union(Rect r){return new Rect(Math.min(left,r.left),Math.min(top,r.top),Math.max(right,r.right),Math.max(bottom,r.bottom));}
}
