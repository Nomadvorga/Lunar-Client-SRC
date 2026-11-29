import java.util.function.IntUnaryOperator;

/** Offline compiler input only. This class is never loaded or executed by tests. */
public final class PureFixture {
    public static IntUnaryOperator value() {
        return x -> {
            int dead = x + 7;
            if (x > 0) return x + 1;
            return x - 1;
        };
    }

    public static final class Marker {
        public static int twice(int x) { return x * 2; }
    }
}
