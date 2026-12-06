package dev.lunarmodules.modules.packorganizer;

/** Fixed C_02083/C_02052 search field configuration used by the Pack host.
 * Cursor, selection, focus, truncation and key policy stay local. Font trimming,
 * clipboard and physical key observations are primitives. */
public final class PackSearch extends PackWidget {
    public static final String ICON="lunar:icons/assets/magnifying-glass-12x12.png";
    public interface Clipboard {String get();void set(String text);}
    public interface Primitives {
        String trimSearch(String text,float width,boolean reverse);
        Clipboard clipboard();
        boolean ctrlDown();boolean leftShiftDown();boolean shiftDown();boolean leftAltDown();boolean rightAltDown();
    }
    public enum Key { ESCAPE,BACK,LEFT,RIGHT,HOME,END,DELETE,RETURN,A,C,X,V,OTHER }
    private final Primitives primitives;
    private final Runnable changed;
    private String text="";
    private int cursor,selection,offset,ticks;
    private boolean editing;
    PackSearch(SettingControl.Context context,Primitives primitives,Runnable changed){super(context);this.primitives=primitives;this.changed=changed;}
    public String text(){return text;}public boolean editing(){return editing;}
    public int cursor(){return cursor;}public int selection(){return selection;}public int offset(){return offset;}public int ticks(){return ticks;}
    public float availableWidth(){return width-8.0f-12;}
    public void editing(boolean value){if(value&&!editing)ticks=0;editing=value;}
    public void update(){ticks++;}
    public void text(String value){text=value.length()>256?value.substring(0,256):value;cursor(text.length());}
    public void cursor(int value){cursor=value;if(cursor<0)cursor=0;if(cursor>text.length())cursor=text.length();selection(cursor);changed.run();}
    public void selection(int value){
        int length=text.length();if(value>length)value=length;if(value<0)value=0;selection=value;
        if(offset>length)offset=length;
        float available=availableWidth();String shown=primitives.trimSearch(text.substring(offset),available,false);int end=shown.length()+offset;
        if(value==offset)offset-=primitives.trimSearch(text,available,true).length();
        if(value>end)offset+=value-end;else if(value<=offset)offset-=offset-value;
        if(offset<0)offset=0;if(offset>length)offset=length;
    }
    public String selected(){return text.substring(Math.min(cursor,selection),Math.max(cursor,selection));}
    public boolean mouseDown(float mouseX,float mouseY,int button){
        if(!enabled.getAsBoolean())return false;
        boolean inside=hit(mouseX,mouseY);if(button==1&&inside)text("");editing(inside);
        if(editing&&button==0){float relative=mouseX-x;relative-=4.0f;relative-=12.0f;String shown=primitives.trimSearch(text.substring(offset),availableWidth(),false);cursor(primitives.trimSearch(shown,relative,false).length()+offset);}
        return true;
    }
    public boolean mouseUp(float mouseX,float mouseY,int button){if(!enabled.getAsBoolean())return false;if(editing)editing(false);return false;}
    public void insert(String value){
        String filtered=filter(value),next="";int low=Math.min(cursor,selection),high=Math.max(cursor,selection),room=256-text.length()-(low-selection);
        if(!text.isEmpty())next+=text.substring(0,low);
        int inserted;if(room<filtered.length()){next+=filtered.substring(0,room);inserted=room;}else{next+=filtered;inserted=filtered.length();}
        if(!text.isEmpty()&&high<=text.length())next+=text.substring(high);
        text=next;cursor(selection+(low-selection+inserted));
    }
    /** C_04719.m_25652/53, including acceptance of UTF-16 units above DEL. */
    public static String filter(String value){StringBuilder result=new StringBuilder();for(char character:value.toCharArray())if(character!=167&&character>=' '&&character!=127)result.append(character);return result.toString();}
    public int word(int amount,int from,boolean skipSpaces){
        boolean backwards=amount<0;for(int count=0;count<Math.abs(amount);count++){
            if(!backwards){int length=text.length();from=text.indexOf(32,from);if(from==-1)from=length;else while(skipSpaces&&from<length&&text.charAt(from)==' ')from++;}
            else {while(skipSpaces&&from>0&&text.charAt(from-1)==' ')from--;while(from>0&&text.charAt(from-1)!=' ')from--;}
        }return from;
    }
    public void delete(int amount){
        if(!text.isEmpty()){if(selection!=cursor)insert("");else {boolean backwards=amount<0;int low=backwards?cursor+amount:cursor,high=backwards?cursor:cursor+amount;String next="";if(low>=0)next=text.substring(0,low);if(high<text.length())next+=text.substring(high);text=next;if(backwards)cursor(selection+amount);}}
    }
    public void deleteWord(int amount){if(!text.isEmpty()){if(selection!=cursor)insert("");else delete(word(amount,cursor,true)-cursor);}}
    public boolean key(char character,Key key){
        if(!editing)return false;
        Clipboard clipboard=primitives.clipboard();
        switch(character){
            case '\u0001':cursor(text.length());selection(0);return true;
            case '\u0003':clipboard.set(selected());return true;
            case '\u0016':insert(clipboard.get());return true;
            case '\u0018':clipboard.set(selected());insert("");return true;
            default:break;
        }
        switch(key){
            case BACK:if(primitives.ctrlDown())deleteWord(-1);else delete(-1);return true;
            case HOME:if(primitives.leftShiftDown())selection(0);else cursor(0);return true;
            case LEFT:if(primitives.leftShiftDown()){if(primitives.ctrlDown())selection(word(-1,selection,true));else selection(selection-1);}else if(primitives.ctrlDown())cursor(word(-1,cursor,true));else cursor(selection-1);return true;
            case RIGHT:if(primitives.leftShiftDown()){if(primitives.ctrlDown())selection(word(1,selection,true));else selection(selection+1);}else if(primitives.ctrlDown())cursor(word(1,cursor,true));else cursor(selection+1);return true;
            case END:if(primitives.leftShiftDown())selection(text.length());else cursor(text.length());return true;
            case DELETE:if(primitives.ctrlDown())deleteWord(1);else delete(1);return true;
            case RETURN:return true;
            default:
                boolean alt=primitives.leftAltDown()||primitives.rightAltDown();
                if(primitives.ctrlDown()&&!alt&&!primitives.shiftDown())switch(key){case A:cursor(text.length());selection(0);return true;case C:clipboard.set(selected());return true;case X:clipboard.set(selected());insert("");return true;case V:insert(clipboard.get());return true;default:break;}
                // The configured f_05083 is identity, so its rejection gate is false.
                insert(Character.toString(character));return true;
        }
    }
    public void render(PackSettingsScreen.Canvas c,float mouseX,float mouseY){
        c.searchBackground(x,y,width,height,5.0f,0,553648127,905969663);
        int relative=cursor-offset,selected=selection-offset;String shown=primitives.trimSearch(text.substring(offset),availableWidth(),false);
        boolean cursorVisible=relative>=0&&relative<=shown.length(),blink=editing&&ticks/6%2==0&&cursorVisible;
        float left=x+4.0f+12,top=y+(height-8.0f)/2.0f,pen=left;if(selected>shown.length())selected=shown.length();
        c.icon(ICON,2.75f,x+7.0f,y+4.5f,872415231);
        if(!shown.isEmpty())pen=c.hostText(PackSettingsScreen.Font.SEARCH,cursorVisible?shown.substring(0,relative):shown,left,top,-1862270977);
        else if(!editing)c.hostText(PackSettingsScreen.Font.SEARCH,context.componentText("searchPlaceholder"),left,top,822083583);
        boolean bar=cursor<text.length()||text.length()>=256;float cursorX=pen;
        if(!cursorVisible)cursorX=relative>0?left+width-8.0f:left;else if(bar){cursorX=pen-1.0f;pen--;}
        if(!shown.isEmpty()&&cursorVisible&&relative<shown.length())c.hostText(PackSettingsScreen.Font.SEARCH,shown.substring(relative),pen+2.0f,top,-1862270977);
        if(blink){if(bar)c.cursorRectangle(cursorX+1.5f,top+1.0f,cursorX+2.0f,top+3.0f+c.hostFontHeight(PackSettingsScreen.Font.SEARCH),-3092272);else c.hostText(PackSettingsScreen.Font.SEARCH,"_",cursorX,top,-1862270977);}
        if(selected!=relative){float right=left+c.hostWidth(PackSettingsScreen.Font.SEARCH,shown.substring(0,selected)),a=cursorX,b=top-1.0f+2.0f,d=right-1.0f,e=top+1.0f+c.hostFontHeight(PackSettingsScreen.Font.SEARCH)+2.0f;if(a<d){float swap=a;a=d;d=swap;}if(b<e){float swap=b;b=e;e=swap;}if(d>x+width)d=x+width;if(a>x+width)a=x+width;c.selectionBegin();c.selectionRectangle(a,b,d-a,e-b,-16776961);c.selectionEnd();}
        if(hit(mouseX,mouseY))c.ibeam();
    }
}
