package fixture;

import java.util.List;
import java.util.function.Function;

@Mark(type=Beta.class, text="fixture/Alpha", types={Alpha.class, Beta[].class})
public class Alpha<T extends Beta> {
    public static final String INTERNAL = "fixture/Alpha";
    public static final String DESCRIPTOR = "Lfixture/Beta;";
    public List<? extends Beta[]> generic;
    public Beta[][] arrays;

    public Beta overload(Alpha<?> a) { return a == null ? null : new Beta(); }
    public Alpha<?> overload(Beta b) { return b == null ? null : new Alpha<Beta>(); }
    public Beta[] overload(Beta[] a) { return a; }
    public Function<Beta, Alpha<Beta>> handles() { return Alpha::factory; }
    public static Alpha<Beta> factory(Beta b) { return new Alpha<Beta>(); }
    public static Object bootstrap(java.lang.invoke.MethodHandles.Lookup lookup, String name,
            Class<?> type, Class<?> requested, java.lang.invoke.MethodHandle factory, String text) {
        return requested;
    }
    // The fixture builder sets only this method's ACC_SYNTHETIC bit.
    public Beta exposed(Alpha<?> a) { return overload(a); }
    public static class Nested { public Alpha<?> outer; }
}
