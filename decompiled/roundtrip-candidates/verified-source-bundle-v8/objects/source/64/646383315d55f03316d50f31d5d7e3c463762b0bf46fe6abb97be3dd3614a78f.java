/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.mods;

import com.lunarclient.apollo.mods.Mods;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.StatusOptionsImpl;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;

public final class ApolloModsManager {
    private final Container container = ApolloModsManager.loadModOptions();
    private final StatusOptionsImpl playerOptions = new StatusOptionsImpl(this.container.getModStatusOptions().values());

    public ApolloModsManager() {
        super();
    }

    public static Container loadModOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        try {
            Field field = Option.class.getDeclaredField("defaultValue");
            field.setAccessible(true);
            for (Class<?> clazz : Mods.ALL_MODS) {
                Field[] fieldArray;
                for (Field field2 : fieldArray = clazz.getDeclaredFields()) {
                    field2.setAccessible(true);
                    Option option = (Option)field2.get(null);
                    if (option == null) continue;
                    linkedHashMap.put(option.getKey(), option);
                    Object object = option.clone();
                    field.set(object, null);
                    arrayList.add((Option<?, ?, ?>)object);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return new Container(linkedHashMap, arrayList);
    }

    @Generated
    public Container getContainer() {
        return this.container;
    }

    @Generated
    public StatusOptionsImpl getPlayerOptions() {
        return this.playerOptions;
    }

    public static class Container {
        private final Map<String, Option<?, ?, ?>> modStatusOptions;
        private final List<Option<?, ?, ?>> modSettingsOptions;

        @Generated
        public Map<String, Option<?, ?, ?>> getModStatusOptions() {
            return this.modStatusOptions;
        }

        @Generated
        public List<Option<?, ?, ?>> getModSettingsOptions() {
            return this.modSettingsOptions;
        }

        @Generated
        public Container(Map<String, Option<?, ?, ?>> map, List<Option<?, ?, ?>> list) {
            super();
            this.modStatusOptions = map;
            this.modSettingsOptions = list;
        }
    }
}

