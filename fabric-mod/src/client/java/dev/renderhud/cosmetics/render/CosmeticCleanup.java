package dev.renderhud.cosmetics.render;

/** Release every independent native/browser resource, retaining the first failure and its causes. */
final class CosmeticCleanup {
    private CosmeticCleanup() {}

    static void run(Runnable... actions) {
        Throwable first = null;
        for (Runnable action : actions) {
            try { action.run(); }
            catch (RuntimeException | Error failure) {
                if (first == null) first = failure;
                else if (first != failure) first.addSuppressed(failure);
            }
        }
        if (first instanceof RuntimeException failure) throw failure;
        if (first instanceof Error failure) throw failure;
    }
}
