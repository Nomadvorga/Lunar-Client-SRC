package dev.renderhud.modules.freelook;

/**
 * Camera perspective choices recovered from the native Freelook owner enum
 * ({@code CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC}).
 */
public enum FreelookMode {
    FIRST("firstPerson", 0),
    THIRD("thirdPerson", 1),
    FORWARD("forward", 2);

    /** Apollo/owner option id. */
    public final String id;
    /** Value the owner writes into the game renderer's third-person view field. */
    public final int perspective;

    FreelookMode(String id, int perspective) {
        this.id = id;
        this.perspective = perspective;
    }

    /** Parses an option id; the owner default is {@link #THIRD}. */
    public static FreelookMode parse(String id) {
        for (FreelookMode mode : values()) {
            if (mode.id.equals(id)) return mode;
        }
        return THIRD;
    }
}
