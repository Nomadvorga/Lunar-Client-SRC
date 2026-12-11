package dev.renderhud.cosmetics.particle;

/** The owner supplies all random draws, including Molang's optional Java-Random seed path. */
public interface ParticleRandom {
    float nextFloat();
    double nextDouble();
    /** Original math.random(..., seed) uses new java.util.Random((long) seed).nextDouble(). */
    double seededDouble(long seed);
}
