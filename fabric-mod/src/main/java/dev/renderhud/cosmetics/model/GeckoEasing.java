package dev.renderhud.cosmetics.model;

import java.util.List;
import java.util.Locale;

/** Formulas from the embedded Gecko EasingManager, including its float sine argument. */
public final class GeckoEasing {
    private GeckoEasing() {}

    public static void validate(String name) { ease(name, .25, List.of()); }

    public static double ease(String name, double amount, List<Double> args) {
        String key = name.toLowerCase(Locale.ROOT);
        Double arg = args.isEmpty() ? null : args.get(0);
        if (key.equals("none") || key.equals("linear")) return amount;
        if (key.equals("step")) {
            int steps = arg == null ? 2 : arg.intValue();
            if (steps < 2) throw new IllegalArgumentException("Gecko step count must be at least two");
            double spacing = 1.0 / steps;
            if (amount < 0) return 0;
            if (amount > (steps - 1) * spacing) return (steps - 1) * spacing;
            // Preserve findIntervalBorderIndex's exact-last-border behavior as well.
            int low = 0, high = steps - 1;
            while (high - low != 1) {
                int middle = low + (high - low) / 2;
                if (amount >= middle * spacing) low = middle;
                else high = middle;
            }
            return low * spacing;
        }
        boolean out = key.startsWith("easeout"), inOut = key.startsWith("easeinout");
        String shape = inOut ? key.substring(9) : out ? key.substring(7) : key.startsWith("easein") ? key.substring(6) : "";
        if (inOut) return amount < .5 ? base(shape, 2 * amount, arg) / 2 : 1 - base(shape, 2 * (1 - amount), arg) / 2;
        return out ? 1 - base(shape, 1 - amount, arg) : base(shape, amount, arg);
    }

    private static double base(String shape, double x, Double arg) {
        return switch (shape) {
            case "sine" -> 1 - Math.cos((float)(x * Math.PI / 2));
            case "quad" -> x * x;
            case "cubic" -> x * x * x;
            case "quart" -> Math.pow(x, 4);
            case "quint" -> Math.pow(x, 5);
            case "expo" -> Math.pow(2, 10 * (x - 1));
            case "circ" -> 1 - Math.sqrt(1 - x * x);
            case "back" -> { double a = arg == null ? 1.70158 : arg * 1.70158; yield x * x * ((a + 1) * x - a); }
            case "elastic" -> 1 - Math.pow(Math.cos((float)(x * Math.PI / 2)), 3)
                    * Math.cos((float)(x * (arg == null ? 1 : arg) * Math.PI));
            case "bounce" -> {
                double a = arg == null ? .5 : arg;
                yield Math.min(Math.min(7.5625 * x * x, 30.25 * a * Math.pow(x - .5454545454545454, 2) + 1 - a),
                        Math.min(121 * a * a * Math.pow(x - .8181818181818182, 2) + 1 - a * a,
                                484 * a * a * a * Math.pow(x - .9545454545454546, 2) + 1 - a * a * a));
            }
            default -> throw new UnsupportedOperationException("Unsupported Gecko easing: " + shape);
        };
    }
}
