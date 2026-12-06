package dev.lunarmodules.modules.inventorymod;

import java.util.regex.*;

/** UI-local C_04778.m_26077 argument substitution after the label data lookup. */
final class InventoryUiLocalization {
    private InventoryUiLocalization(){}
    private static final Pattern ARGUMENT=Pattern.compile("(?<raw>[$%](?<id>\\d+)?(?<i18n>\\$[sdf])?(\\{(?<name>[a-zA-Z0-9]+)})?)");
    static String format(String template,Object... arguments){
        String result=template;
        if(result.contains("$")){
            Matcher matcher=ARGUMENT.matcher(result);
            while(matcher.find()){
                String raw=matcher.group("raw"),id=matcher.group("id"),name=matcher.group("name"),i18n=matcher.group("i18n");
                // C_02301 declares no constants, so every named replacement is null.
                if(name!=null)throw new NullPointerException();
                else if(id!=null)try{int index=Integer.parseInt(id)-(i18n!=null?1:0);result=result.replace(raw,arguments[index].toString());}catch(Exception ignored){}
            }
        }
        return result;
    }
}
