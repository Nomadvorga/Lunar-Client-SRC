import java.lang.annotation.*;
import java.util.*;

@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@interface VisibleUse {
    byte b() default -2;
    char c() default '\u03bb';
    short s() default -1234;
    boolean z() default true;
    int i() default -123456;
    long j() default Long.MIN_VALUE;
    float f() default -0.0f;
    double d() default -0.0;
    String text() default "a\u0000\ud83d\ude80";
    Class<?> type() default void.class;
    RetentionPolicy e() default RetentionPolicy.RUNTIME;
    NestedUse nested() default @NestedUse("inside");
    int[] array() default {1, 2, 3};
}
@interface NestedUse { String value(); }
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@Retention(RetentionPolicy.CLASS)
@interface InvisibleUse {}

/** Synthetic test source only. Real selected Lunar sources are never compiled. */
class JavacTargets<@VisibleUse T extends @VisibleUse Number & @InvisibleUse Runnable>
        extends @VisibleUse ArrayList<@InvisibleUse String> implements @InvisibleUse Runnable {
    @VisibleUse(b=-2,c='\u03bb',s=-1234,z=true,i=-123456,j=Long.MIN_VALUE,f=-0.0f,d=-0.0,
            text="a\u0000\ud83d\ude80",type=String[].class,e=RetentionPolicy.CLASS,
            nested=@NestedUse("inside"),array={1,2,3})
    Map<@VisibleUse String, ? extends @InvisibleUse Number> @InvisibleUse [] field;
    Outer<String>.@VisibleUse Inner<@InvisibleUse String> inner;

    <@VisibleUse U extends @InvisibleUse Object> @VisibleUse String method(
            @VisibleUse JavacTargets<T> this, @InvisibleUse Object arg) throws @VisibleUse Exception {
        @VisibleUse String local = (@VisibleUse String)arg;
        Object fresh = new @VisibleUse String();
        boolean check = arg instanceof @InvisibleUse String;
        try (@InvisibleUse Resource resource = new Resource()) {
            this.<@VisibleUse String>identity();
            new <@InvisibleUse String>Resource();
            java.util.function.Supplier<Resource> cr = @VisibleUse Resource::new;
            java.util.function.Supplier<String> mr = @InvisibleUse String::new;
            java.util.function.Supplier<Resource> cta = Resource::<@VisibleUse String>new;
            java.util.function.Supplier<String> mta = JavacTargets::<@InvisibleUse String>staticIdentity;
            java.util.function.Function<String, String> ref = @VisibleUse String::trim;
            java.util.function.Supplier<String> bound = this::<@VisibleUse String>identity;
            return local;
        } catch (@VisibleUse RuntimeException ex) { throw ex; }
    }
    <U> U identity() { return null; }
    static <U> String staticIdentity() { return ""; }
    public void run() {}
    static class Resource implements AutoCloseable {
        <U> Resource() {}
        public void close() {}
    }
}
class Outer<T> { class Inner<U> {} }
