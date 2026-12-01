import java.lang.annotation.*;
import java.util.List;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.RECORD_COMPONENT, ElementType.TYPE_USE})
@interface Visible { String text() default "record"; int[] numbers() default {1, 2}; }

@Retention(RetentionPolicy.CLASS)
@Target({ElementType.RECORD_COMPONENT, ElementType.TYPE_USE})
@interface Invisible { Class<?> type() default String.class; }

record Normal(int count, String text) {}
record Zero() {}
class Fixtures {
    record Generic<T extends Number>(
        @Visible(text="generic", numbers={3,5}) @Invisible(type=Number.class)
        List<@Visible(text="argument") @Invisible T> values,
        T value) {}
}
