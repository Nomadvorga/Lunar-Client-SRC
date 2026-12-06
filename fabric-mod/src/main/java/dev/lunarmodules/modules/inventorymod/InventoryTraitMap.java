package dev.lunarmodules.modules.inventorymod;

import java.util.ArrayList;
import java.util.List;

/** Integer storage for the C_04617 attachment path. Zero is visited first,
 * followed by occupied hash slots in reverse order; null values remain keys.
 * This is a local JDK-only implementation, not execution of the library. */
final class InventoryTraitMap implements InventoryTraits.Backend {
    private int[] keys=new int[5];private Object[] values=new Object[5];
    private int capacity=4,size;private boolean zero;
    private static int mix(int key){int h=key*0x9E3779B9;return h^(h>>>16);}
    private int find(int key){if(key==0)return zero?capacity:-(capacity+1);int at=mix(key)&(capacity-1);while(keys[at]!=0){if(keys[at]==key)return at;at=(at+1)&(capacity-1);}return -(at+1);}
    public Object get(int key){int at=find(key);return at<0?null:values[at];}
    public int size(){return size;}
    public void put(int key,Object value){int at=find(key);if(at>=0){values[at]=value;return;}at=-at-1;if(key==0)zero=true;else keys[at]=key;values[at]=value;int before=size++;if(before>=Math.min(capacity-1,(int)Math.ceil(capacity*0.75)))rehash(capacity*2);}
    public Object remove(int key){int at=find(key);if(at<0)return null;Object previous=values[at];if(key==0){zero=false;values[capacity]=null;}else shift(at);size--;if(capacity>16&&size<Math.min(capacity-1,(int)Math.ceil(capacity*0.75))/4)rehash(capacity/2);return previous;}
    public Object computeIfPresent(int key,java.util.function.IntFunction<Object> factory){if(get(key)==null)return null;Object next=factory.apply(key);if(next==null)remove(key);else put(key,next);return next;}
    public Object computeIfAbsent(int key,java.util.function.IntFunction<Object> factory){Object value=get(key);if(value==null){value=factory.apply(key);if(value!=null)put(key,value);}return value;}
    private void shift(int at){int last;for(;;){at=((last=at)+1)&(capacity-1);int key;while((key=keys[at])!=0){int slot=mix(key)&(capacity-1);if(last<=at?last>=slot||slot>at:last>=slot&&slot>at)break;at=(at+1)&(capacity-1);}if(key==0){keys[last]=0;values[last]=null;return;}keys[last]=key;values[last]=values[at];}}
    private void rehash(int next){int[] oldKeys=keys;Object[] oldValues=values;int oldCapacity=capacity;keys=new int[next+1];values=new Object[next+1];capacity=next;for(int i=oldCapacity;i--!=0;){int key=oldKeys[i];if(key!=0){int at=mix(key)&(next-1);while(keys[at]!=0)at=(at+1)&(next-1);keys[at]=key;values[at]=oldValues[i];}}values[next]=oldValues[oldCapacity];}
    public List<Integer> ids(){List<Integer> result=new ArrayList<>(size);if(zero)result.add(0);for(int i=capacity;i--!=0;)if(keys[i]!=0)result.add(keys[i]);return result;}
    public List<Object> values(){List<Object> result=new ArrayList<>(size);for(int id:ids())result.add(get(id));return result;}
}
