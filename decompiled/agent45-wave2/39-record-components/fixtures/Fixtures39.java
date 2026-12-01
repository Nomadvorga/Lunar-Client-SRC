import java.lang.annotation.*;
import java.util.List;

enum Choice39 { FIRST, SECOND }
@interface Nested39 { String value(); }

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.RECORD_COMPONENT)
@interface Values39 {
    byte b(); char ch(); double d(); float f(); int i(); long j(); short sh(); boolean z();
    String text(); Choice39 choice(); Class<?> cls(); Nested39 nested(); int[] ints();
    Nested39[] nestedArray(); String[] empty(); Class<?> voidClass();
}

@Retention(RetentionPolicy.CLASS)
@Target(ElementType.RECORD_COMPONENT)
@interface Hidden39 { String value(); }

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.RECORD_COMPONENT)
@interface Source39 {}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.RECORD_COMPONENT)
@Repeatable(Tags39.class)
@interface Tag39 { String value(); }

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.RECORD_COMPONENT)
@interface Tags39 { Tag39[] value(); }

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE_USE)
@interface Path39 { String value(); }

@Retention(RetentionPolicy.CLASS)
@Target(ElementType.TYPE_USE)
@interface HiddenPath39 { String value(); }

class Outer39<T> { class Inner39<U> {} }

record ValuesRecord39(
    @Values39(b=-7, ch='\u20ac', d=-12.5d, f=-0.0f, i=-1234567,
        j=-9223372036854775808L, sh=-1234, z=true,
        text="record-\u0000-\u20ac-\ud83d\ude80", choice=Choice39.SECOND,
        cls=String[][].class, nested=@Nested39("inside"), ints={3,-5,8},
        nestedArray={@Nested39("first"),@Nested39("second")}, empty={}, voidClass=void.class)
    @Hidden39("invisible") @Tag39("alpha") @Tag39("beta") @Source39
    int count,
    String label) {}

record PathsRecord39<T>(
    List<@Path39("argument") @HiddenPath39("hidden-argument") String> arguments,
    List<? extends @Path39("wildcard") Number> wildcard,
    Outer39<String>.@Path39("inner") Inner39<Integer> inner,
    String @Path39("array") [] array,
    @Path39("element") String[] elements,
    @Path39("variable") T variable) {}

record Plain39(int count, String text) {}
record Zero39() {}
