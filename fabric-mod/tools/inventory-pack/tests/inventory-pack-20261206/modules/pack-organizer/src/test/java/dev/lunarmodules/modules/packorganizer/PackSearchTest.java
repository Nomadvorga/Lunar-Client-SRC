package dev.lunarmodules.modules.packorganizer;

import java.util.*;

public final class PackSearchTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    public static void state(){
        PackHostFixture f=new PackHostFixture();int[] changes={0};PackSearch q=new PackSearch(f,f,()->{f.event("changed");changes[0]++;});q.layout(10,20,100,14);
        check(!q.key('a',PackSearch.Key.OTHER)&&f.events.stream().noneMatch(e->e.equals("clipboard")),"unfocused key does not sample clipboard");q.text("abc");check(q.cursor()==3&&q.selection()==3&&changes[0]==1,"set text publishes cursor then callback");
        q.text("a".repeat(300));check(q.text().length()==256&&q.cursor()==256,"set truncates to 256");q.text("alpha beta  gamma");check(q.word(-1,16,true)==12&&q.word(1,0,true)==6,"word scanning spaces");
        q.cursor(2);q.selection(5);q.insert("XY");check(q.text().equals("alXY beta  gamma")&&q.cursor()==4&&q.selection()==4,"replace forward selection");q.cursor(4);q.selection(2);q.insert("Z");check(q.text().equals("alZ beta  gamma")&&q.cursor()==3,"replace reversed selection");
        q.editing(true);q.key('\u0001',PackSearch.Key.OTHER);check(q.selected().equals(q.text()),"control-character select all");q.key('\u0003',PackSearch.Key.OTHER);check(f.clipboard.equals(q.text()),"copy selected");q.key('\u0018',PackSearch.Key.OTHER);check(q.text().isEmpty(),"cut");f.clipboard="a\nb";q.key('\u0016',PackSearch.Key.OTHER);check(q.text().equals("ab"),"paste uses local character policy");check(PackSearch.filter("\u001f a\u00a7\u007fb\u0080").equals(" ab\u0080"),"source section-sign and DEL rejection; higher UTF-16 units retained");
        q.text("abc def");f.ctrl=true;q.key('\0',PackSearch.Key.BACK);check(q.text().equals("abc "),"ctrl back word delete");f.ctrl=false;q.key('\0',PackSearch.Key.BACK);check(q.text().equals("abc"),"back char delete");q.cursor(0);q.key('\0',PackSearch.Key.DELETE);check(q.text().equals("bc"),"forward delete");
        f.shift=true;q.key('\0',PackSearch.Key.END);check(q.cursor()==0&&q.selection()==2,"shift end only moves selection");q.key('\0',PackSearch.Key.HOME);check(q.selection()==0,"shift home");f.shift=false;q.key('\0',PackSearch.Key.RIGHT);check(q.cursor()==1,"right from selection");q.key('\0',PackSearch.Key.LEFT);check(q.cursor()==0,"left");
        f.ctrl=true;q.key('\0',PackSearch.Key.A);check(q.selected().equals("bc"),"physical ctrl A");q.key('\0',PackSearch.Key.X);check(q.text().isEmpty()&&f.clipboard.equals("bc"),"physical ctrl X");q.key('\0',PackSearch.Key.V);check(q.text().equals("bc"),"physical ctrl V");f.ctrl=false;
        q.update();q.editing(true);check(q.ticks()==1,"already focused does not reset blink");q.editing(false);q.editing(true);check(q.ticks()==0,"focus transition resets blink");
        int previous=changes[0];q.cursor(q.cursor());check(changes[0]==previous+1,"unchanged cursor still triggers tree callback");q.mouseUp(500,500,0);check(!q.editing(),"outside release clears focus");
        q.text("abcdefghij");q.mouseDown(30,22,0);check(q.editing()&&q.cursor()==1,"mouse cursor subtracts background and icon insets");q.mouseDown(30,22,1);check(q.text().isEmpty()&&q.editing(),"field right clear (host handles it separately)");
    }
    public static void failures(){
        PackHostFixture f=new PackHostFixture();PackSearch q=new PackSearch(f,f,()->f.event("changed"));q.layout(0,0,100,14);q.text("abc");f.fail="trim";try{q.text("longer");throw new AssertionError();}catch(IllegalStateException expected){checks++;}check(q.text().equals("longer")&&q.cursor()==6&&q.selection()==6,"trim error follows text/cursor/selection publication");
        f.fail="changed";try{q.text("x");throw new AssertionError();}catch(IllegalStateException expected){checks++;}check(q.text().equals("x")&&q.cursor()==1,"callback failure preserves new text and cursor");
        f.fail="";q.text("a".repeat(256));q.cursor(256);q.selection(0);q.insert("x");check(q.text().isEmpty(),"original room arithmetic gives no replacement capacity when selection is behind cursor");q.text("a".repeat(256));q.cursor(0);q.selection(256);q.insert("x");check(q.text().equals("x"),"forward selection frees replacement capacity");
    }
    public static void main(String[] args){state();failures();System.out.println("PackSearchTest: "+checks+" checks passed");}
}
