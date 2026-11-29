/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.lunarclient.apollo.event;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.event.Listen;
import com.lunarclient.apollo.event.ReflectiveConsumer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;

public final class EventBus {
    private static final EventBus bus = new EventBus();
    private final Map<Class<? extends Event>, CopyOnWriteArrayList<Consumer<? extends Event>>> events = new ConcurrentHashMap<Class<? extends Event>, CopyOnWriteArrayList<Consumer<? extends Event>>>();

    public void register(@NonNull Object object) {
        if (object == null) {
            throw new NullPointerException("instance is marked non-null but is null");
        }
        for (Method method : this.getEventMethods(object)) {
            this.events.computeIfAbsent(method.getParameterTypes()[0], clazz -> new CopyOnWriteArrayList()).add(new ReflectiveConsumer(object, method));
        }
    }

    public <T extends Event> boolean register(@NonNull Class<T> clazz2, @NonNull Consumer<T> consumer) {
        if (clazz2 == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        return this.events.computeIfAbsent(clazz2, clazz -> new CopyOnWriteArrayList()).add(consumer);
    }

    public void unregister(@NonNull Object object) {
        if (object == null) {
            throw new NullPointerException("instance is marked non-null but is null");
        }
        for (Method method : this.getEventMethods(object)) {
            List list = this.events.get(method.getParameterTypes()[0]);
            if (list == null) continue;
            list.removeIf(consumer -> consumer instanceof ReflectiveConsumer && ((ReflectiveConsumer)consumer).getInstance() == object);
        }
    }

    public <T extends Event> boolean unregister(@NonNull Class<T> clazz, @NonNull Consumer<T> consumer) {
        if (clazz == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        CopyOnWriteArrayList<Consumer<? extends Event>> copyOnWriteArrayList = this.events.get(clazz);
        return copyOnWriteArrayList != null && copyOnWriteArrayList.remove(consumer);
    }

    public <T extends Event> EventResult<T> post(@NonNull T t2) {
        if (t2 == null) {
            throw new NullPointerException("event is marked non-null but is null");
        }
        CopyOnWriteArrayList<Consumer<? extends Event>> copyOnWriteArrayList = this.events.get(t2.getClass());
        ArrayList<Throwable> arrayList = new ArrayList<Throwable>();
        if (copyOnWriteArrayList != null) {
            for (Consumer<? extends Event> consumer : copyOnWriteArrayList) {
                try {
                    consumer.accept(t2);
                }
                catch (Throwable throwable) {
                    arrayList.add(throwable);
                }
            }
        }
        return new EventResult<T>(t2, arrayList);
    }

    private List<Method> getEventMethods(Object object) {
        return Arrays.stream(object.getClass().getDeclaredMethods()).filter(method -> method.isAnnotationPresent(Listen.class) && method.getParameterCount() == 1 && Event.class.isAssignableFrom(method.getParameterTypes()[0])).collect(Collectors.toList());
    }

    @Generated
    private EventBus() {
        super();
    }

    @Generated
    public static EventBus getBus() {
        return bus;
    }

    static {
    }

    public static final class EventResult<T extends Event> {
        private final T event;
        private final List<Throwable> throwing;

        @Generated
        public EventResult(T t2, List<Throwable> list) {
            super();
            this.event = t2;
            this.throwing = list;
        }

        @Generated
        public T getEvent() {
            return this.event;
        }

        @Generated
        public List<Throwable> getThrowing() {
            return this.throwing;
        }

        @Generated
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof EventResult)) {
                return false;
            }
            EventResult eventResult = (EventResult)object;
            T t2 = this.getEvent();
            T t3 = eventResult.getEvent();
            if (t2 == null ? t3 != null : !t2.equals(t3)) {
                return false;
            }
            List<Throwable> list = this.getThrowing();
            List<Throwable> list2 = eventResult.getThrowing();
            return !(list == null ? list2 != null : !((Object)list).equals(list2));
        }

        @Generated
        public int hashCode() {
            int n = 59;
            int n2 = 1;
            T t2 = this.getEvent();
            n2 = n2 * 59 + (t2 == null ? 43 : t2.hashCode());
            List<Throwable> list = this.getThrowing();
            n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
            return n2;
        }

        @Generated
        public String toString() {
            return "EventBus.EventResult(event=" + this.getEvent() + ", throwing=" + this.getThrowing() + ")";
        }
    }
}

