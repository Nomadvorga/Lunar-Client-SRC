import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
@interface Visible40 {}

@Retention(RetentionPolicy.CLASS)
@Target(ElementType.PARAMETER)
@interface Invisible40 {}

// Compiled and inspected as data only. No fixture method is executed.
public class ParameterFixtures {
    private int sink;

    enum EnumCase {
        ONLY("", 1);
        EnumCase(@Visible40 @Invisible40 String label, @Invisible40 int value) {}
    }

    class InnerCase {
        InnerCase(@Visible40 @Invisible40 String label, long wide, @Invisible40 String tail) {}
    }

    static class Plain {
        Plain(@Visible40 @Invisible40 String first, int middle, @Visible40 @Invisible40 String last) {}
    }

    public static void wide(@Visible40 long first, @Invisible40 double second, @Visible40 String third) {}

    private Class<?> captured(String captured) {
        class LocalCase {
            private final int sum;
            LocalCase(@Visible40 @Invisible40 String explicit) {
                sum = ParameterFixtures.this.sink + captured.length() + explicit.length();
            }
        }
        return LocalCase.class;
    }
}
