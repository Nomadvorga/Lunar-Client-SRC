package dev.lunarmodules.modules.autotextactions;

import java.util.*;
import static dev.lunarmodules.modules.autotextactions.AutoTextActions.*;

public final class AutoTextActionsTest {
    private static int checks;
    private static void eq(Object expected,Object actual){checks++;if(!Objects.equals(expected,actual))throw new AssertionError("expected="+expected+", actual="+actual);}
    private static void yes(boolean value){eq(true,value);}
    private static final class Fixture implements Effects,Canvas {
        final List<String> events=new ArrayList<>();
        String drawn;float drawX,drawY;int argb;boolean shadow;
        public void pingSound(String resource){events.add("sound:"+resource);}
        public void desktopInfo(String title,String message){events.add("desktop:"+title+":"+message);}
        public void ingameInfo(String title,String message){events.add("ingame:"+title+":"+message);}
        public void rebuildOptions(){events.add("options");}
        public void refreshScreen(){events.add("screen");}
        public float textWidth(String text){events.add("width:"+text);return 31;}
        public void clearNativeTitle(){events.add("clear-title");}
        public void enableBlend(){events.add("blend-on");}
        public void blendFunction(int a,int b,int c,int d){events.add("blend:"+a+","+b+","+c+","+d);}
        public void push(){events.add("push");}
        public void translate(double x,double y,double z){events.add("translate:"+x+","+y+","+z);}
        public void scale(float x,float y,float z){events.add("scale:"+x+","+y+","+z);}
        public void text(String text,float x,float y,int color,boolean dropShadow){drawn=text;drawX=x;drawY=y;argb=color;shadow=dropShadow;events.add("draw:"+text);}
        public void pop(){events.add("pop");}
        public void disableBlend(){events.add("blend-off");}
    }
    public static void main(String[] args){matching();eventsAndPersistence();rendering();System.out.println("AutoTextActionsTest PASS checks="+checks+"; notifications/audio/render captured; network=0");}
    private static void matching(){
        Action a=new Action();eq(Map.of(),a.save());eq(false,a.matches(""));eq("newTrigger",a.displayName(k->k));
        a.triggerKey=" X ";yes(a.matches(" x "));eq(false,a.matches("x"));a.contains=true;yes(a.matches("p x q"));
        a.caseSensitive=true;eq(false,a.matches("p x q"));yes(a.matches("p X q"));a.active=false;eq(false,a.matches("p X q"));a.active=true;
        a.regex=true;a.triggerKey="X+";yes(a.matches("pXXq"));eq(false,a.matches("xx"));a.caseSensitive=false;eq(false,a.matches("xx"));
        a.triggerKey="[";eq(false,a.matches("["));eq(false,a.validRegex());eq("[ (regexInvalid)",a.displayName(k->k));
        a.triggerKey="(?i)x";yes(a.matches("X"));a.regex=false;a.validate();a.regex=true;yes(a.matches("X"));
        a.regex=false;a.triggerKey="123456789";a.contains=false;a.caseSensitive=true;eq("12345678... (literal, caseSensitive)",a.displayName(k->k));
        a.triggerKey=null;eq(false,a.matches("x"));a.regex=true;a.validate();eq(false,a.validRegex());
        eq("\u00a7AHi \u00a7lB &x &#abcd",formatAmpersands("&AHi &lB &x &#abcd"));eq(null,formatAmpersands(null));
        Locale prior=Locale.getDefault();try{Locale.setDefault(Locale.forLanguageTag("tr-TR"));a=new Action();a.triggerKey="INPUT";yes(a.matches("input"));}finally{Locale.setDefault(prior);}
    }
    private static Action title(AutoTextActions m,String value){Action a=m.add();a.triggerKey="go";a.showTitleAction=true;a.titleText=value;return a;}
    private static void eventsAndPersistence(){
        Fixture f=new Fixture();AutoTextActions m=new AutoTextActions(f);eq(false,m.enabled);eq(-1,m.remainingTicks());eq(Map.of("actions",List.of()),m.save());eq(101,CHAT_EVENT_PRIORITY);
        Action a=title(m," &aFirst ");a.hideMessage=true;a.playSound=true;a.desktopNotification=true;a.ingameNotification=true;
        Action b=title(m,"Second");b.playSound=true;title(m,"&aFirst");f.events.clear();Message event=new Message("GO");
        m.onChat(event,false,true,k->k);eq(false,event.cancelled);eq(List.of(),f.events);m.enabled=true;m.onChat(event,false,true,k->k);
        yes(event.cancelled);eq(List.of("\u00a7aFirst","Second"),m.queuedTitles());
        eq(List.of("sound:minecraft:random.orb","desktop:notificationTitle:GO","ingame:notificationTitle:GO","sound:minecraft:random.orb"),f.events);
        f.events.clear();m.onChat(event,false,false,k->k);eq(List.of(),f.events);
        m.onChat(new Message("go"),true,false,k->k);eq(List.of("sound:minecraft:entity.experience_orb.pickup","sound:minecraft:entity.experience_orb.pickup"),f.events);
        f.events.clear();Action copy=m.cloneAction(a);yes(copy!=a);eq(a.save(),copy.save());eq(false,a.expanded);yes(copy.expanded);eq(List.of("options","screen"),f.events);
        m.remove(copy);m.render(f,800,600,0);eq(60,m.remainingTicks());
        List<String> queue=m.queuedTitles();Map<String,Object> saved=m.save();m.load(saved);eq(saved,m.save());eq(queue,m.queuedTitles());eq(60,m.remainingTicks());
        m.load(Map.of("version",12,"actions",List.of(Map.of("action","hide_and_show_title","triggerKey","go","titleText","Legacy"))));
        eq(true,m.actions().get(0).hideMessage);eq(true,m.actions().get(0).showTitleAction);eq(queue,m.queuedTitles());
        m.load(Map.of("version",13,"actions",List.of(Map.of("action","hide_msg"))));eq(false,m.actions().get(0).hideMessage);
        m.load(Map.of("AUTO_TEXT_ACTIONS_enabled_bl",true));yes(m.enabled);
        m.enabled=true;m.tick(false);eq(List.of(),m.queuedTitles());eq(60,m.remainingTicks());m.render(f,800,600,0);eq(-1,m.remainingTicks());
        title(m,"again");m.onChat(new Message("go"),false,false,k->k);m.render(f,800,600,0);m.reset();eq(60,m.remainingTicks());eq(List.of(),m.actions());eq(List.of(),m.queuedTitles());yes(m.enabled);
    }
    private static void rendering(){
        Fixture f=new Fixture();AutoTextActions m=new AutoTextActions(f);m.enabled=true;title(m,"ONE");title(m,"TWO");m.onChat(new Message("go"),false,false,k->k);f.events.clear();
        m.render(null,801,601,0);eq(60,m.remainingTicks());eq(List.of(),f.events);
        m.render(f,801,601,0.32F);eq(List.of(),f.events);m.render(f,801,601,0.36F);eq(9,f.argb>>>24);
        eq(List.of("clear-title","blend-on","blend:770,771,1,0","push","translate:400.5,300.5,0.0","scale:4.0,4.0,4.0","width:ONE","draw:ONE","pop","blend-off"),f.events);
        eq(-15.5F,f.drawX);eq(-10.0F,f.drawY);yes(f.shadow);eq(0xFFFFFF,f.argb&0xFFFFFF);
        m.tick(true);f.events.clear();m.render(f,801,601,0.5F);eq(38,f.argb>>>24);eq("ONE",f.drawn);
        for(int i=0;i<9;i++)m.tick(true);eq(50,m.remainingTicks());m.render(f,801,601,0);eq(255,f.argb>>>24);
        for(int i=0;i<40;i++)m.tick(true);eq(10,m.remainingTicks());m.render(f,801,601,0.5F);eq(242,f.argb>>>24);
        for(int i=0;i<10;i++)m.tick(true);f.events.clear();m.render(f,801,601,0);eq(60,m.remainingTicks());eq(List.of("TWO"),m.queuedTitles());eq(List.of(),f.events);
        m.tick(true);m.render(f,801,601,0);eq("TWO",f.drawn);
        for(int i=0;i<59;i++)m.tick(true);m.render(f,801,601,0);eq(List.of(),m.queuedTitles());eq(-1,m.remainingTicks());
        title(m,"missing");m.onChat(new Message("go"),false,false,k->k);m.render(null,1,1,0);m.tick(true);
        boolean missing=false;try{m.render(null,1,1,0);}catch(NullPointerException expected){missing=true;}yes(missing);
        int before=m.remainingTicks();m.enabled=false;m.tick(false);m.render(null,1,1,0);eq(before,m.remainingTicks());
    }
}
