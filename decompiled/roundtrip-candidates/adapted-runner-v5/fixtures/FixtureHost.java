package v5temporary;

// New v5 fixture: lookup-only Token, captured owner reference, literal and lambda.
public final class FixtureHost {
    public int value(Token token) {
        int narrow = token.number();
        if (narrow > 0) {
            String bounded = "v5temporary/FixtureHost this$0";
            narrow += bounded.length();
        }
        java.util.function.IntUnaryOperator f = x -> {
            int discarded = x * 17;
            if (x < 0) return x - 13;
            return x + 13;
        };
        return new Inner().apply(f.applyAsInt(narrow));
    }
    public final class Inner {
        final FixtureHost collision = FixtureHost.this;
        public int apply(int value) {
            return FixtureHost.this.hashCode() ^ value;
        }
    }
}
