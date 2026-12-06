package dev.lunarmodules.modules.onesevenvisuals;

/** Required native matrix boundary. No approximate matrix or default no-op operations. */
public interface RenderMatrix {
    void push(); void pop();
    void translate(double x, double y, double z);
    void scale(float x, float y, float z);
    void rotate(float degrees, float x, float y, float z);
    /** C_00355.m_01268 converts ALL four operands, including axes; do not normalize them. */
    default void rotateSourceM01268(float angle, float x, float y, float z) {
        rotate((float) Math.toDegrees(angle), (float) Math.toDegrees(x),
               (float) Math.toDegrees(y), (float) Math.toDegrees(z));
    }
    /** Keep the source's specialized Euler operation separate from arbitrary axis rotation. */
    void euler(float x, float y, float z);
    void quaternion(float x, float y, float z, float w);
}
