package dev.renderhud.cosmetics.bobj;

import java.util.Arrays;

/** Immutable row-major 4x4 matrix, column vectors and right-multiplied transforms. */
public final class BobjMatrix {
    private final float[] values;

    public BobjMatrix(float... rowMajor) {
        if (rowMajor.length != 16) throw new IllegalArgumentException("Expected sixteen matrix values");
        values = rowMajor.clone();
        for (float value : values) if (!Float.isFinite(value)) throw new IllegalArgumentException("Nonfinite matrix");
    }

    public static BobjMatrix identity() { return new BobjMatrix(1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1); }
    public float get(int row, int column) {
        if (row < 0 || row > 3 || column < 0 || column > 3) throw new IndexOutOfBoundsException();
        return values[row * 4 + column];
    }
    public float[] rowMajor() { return values.clone(); }
    public BobjMatrix multiply(BobjMatrix right) {
        float[] result = new float[16];
        for (int row = 0; row < 4; row++) for (int column = 0; column < 4; column++) {
            result[row * 4 + column] = get(row, 0) * right.get(0, column) + get(row, 1) * right.get(1, column)
                    + get(row, 2) * right.get(2, column) + get(row, 3) * right.get(3, column);
        }
        return new BobjMatrix(result);
    }

    public BobjMatrix inverse() {
        double[][] augmented = new double[4][8];
        for (int row = 0; row < 4; row++) for (int column = 0; column < 4; column++) {
            augmented[row][column] = get(row, column); augmented[row][column + 4] = row == column ? 1 : 0;
        }
        for (int column = 0; column < 4; column++) {
            int pivot = column;
            for (int row = column + 1; row < 4; row++) if (Math.abs(augmented[row][column]) > Math.abs(augmented[pivot][column])) pivot = row;
            if (augmented[pivot][column] == 0) throw new IllegalArgumentException("Singular BOBJ bind matrix");
            double[] swap = augmented[column]; augmented[column] = augmented[pivot]; augmented[pivot] = swap;
            double divisor = augmented[column][column];
            for (int i = 0; i < 8; i++) augmented[column][i] /= divisor;
            for (int row = 0; row < 4; row++) if (row != column) {
                double factor = augmented[row][column];
                for (int i = 0; i < 8; i++) augmented[row][i] -= factor * augmented[column][i];
            }
        }
        float[] result = new float[16];
        for (int row = 0; row < 4; row++) for (int column = 0; column < 4; column++) result[row * 4 + column] = (float) augmented[row][column + 4];
        return new BobjMatrix(result);
    }

    public BobjModel.Vec3 position(BobjModel.Vec3 point) { return transform(point, 1); }
    public BobjModel.Vec3 direction(BobjModel.Vec3 direction) { return transform(direction, 0); }
    private BobjModel.Vec3 transform(BobjModel.Vec3 v, float w) {
        return new BobjModel.Vec3(values[0] * v.x() + values[1] * v.y() + values[2] * v.z() + values[3] * w,
                values[4] * v.x() + values[5] * v.y() + values[6] * v.z() + values[7] * w,
                values[8] * v.x() + values[9] * v.y() + values[10] * v.z() + values[11] * w);
    }

    static BobjMatrix transform(BobjAnimation.Transform t) {
        BobjModel.Vec3 p = t.location(), s = t.scale(), r = t.rotation();
        BobjMatrix result = new BobjMatrix(1, 0, 0, p.x(), 0, 1, 0, p.y(), 0, 0, 1, p.z(), 0, 0, 0, 1)
                .multiply(new BobjMatrix(s.x(), 0, 0, 0, 0, s.y(), 0, 0, 0, 0, s.z(), 0, 0, 0, 0, 1));
        float c = (float) Math.cos(r.z()), n = (float) Math.sin(r.z());
        if (r.z() != 0) result = result.multiply(new BobjMatrix(c, -n, 0, 0, n, c, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1));
        c = (float) Math.cos(r.y()); n = (float) Math.sin(r.y());
        if (r.y() != 0) result = result.multiply(new BobjMatrix(c, 0, n, 0, 0, 1, 0, 0, -n, 0, c, 0, 0, 0, 0, 1));
        c = (float) Math.cos(r.x()); n = (float) Math.sin(r.x());
        if (r.x() != 0) result = result.multiply(new BobjMatrix(1, 0, 0, 0, 0, c, -n, 0, 0, n, c, 0, 0, 0, 0, 1));
        return result;
    }

    @Override public boolean equals(Object object) { return object instanceof BobjMatrix other && Arrays.equals(values, other.values); }
    @Override public int hashCode() { return Arrays.hashCode(values); }
}
