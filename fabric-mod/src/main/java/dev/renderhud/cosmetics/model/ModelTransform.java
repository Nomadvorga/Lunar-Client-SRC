package dev.renderhud.cosmetics.model;

import dev.renderhud.cosmetics.model.CosmeticModel.Bone;
import dev.renderhud.cosmetics.model.CosmeticModel.Cube;
import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;

/** Column-major affine math; recovered operation order is documented in docs/cosmetics/SOURCE-EVIDENCE.md. */
public final class ModelTransform {
    private final double[] matrix;
    private ModelTransform(double[] matrix) { this.matrix = matrix; }

    public static ModelTransform identity() { return new ModelTransform(new double[]{1,0,0,0, 0,1,0,0, 0,0,1,0, 0,0,0,1}); }
    public static ModelTransform of(double[] columnMajor) {
        if (columnMajor.length != 16) throw new IllegalArgumentException("Expected sixteen matrix components");
        for (double value : columnMajor) if (!Double.isFinite(value)) throw new IllegalArgumentException("Non-finite matrix");
        if (columnMajor[3] != 0 || columnMajor[7] != 0 || columnMajor[11] != 0 || columnMajor[15] != 1)
            throw new IllegalArgumentException("Expected an affine matrix");
        return new ModelTransform(columnMajor.clone());
    }
    public double[] columnMajor() { return matrix.clone(); }

    /** Returns this * right (post-multiplication, matching original JOML calls). */
    public ModelTransform multiply(ModelTransform right) {
        double[] result = new double[16];
        for (int column = 0; column < 4; column++) for (int row = 0; row < 4; row++)
            for (int k = 0; k < 4; k++) result[column * 4 + row] += matrix[k * 4 + row] * right.matrix[column * 4 + k];
        return new ModelTransform(result);
    }
    public ModelTransform translate(double x, double y, double z) {
        double[] result = identity().matrix; result[12] = x; result[13] = y; result[14] = z;
        return multiply(of(result));
    }
    public ModelTransform scale(double x, double y, double z) {
        double[] result = identity().matrix; result[0] = x; result[5] = y; result[10] = z;
        return multiply(of(result));
    }
    public ModelTransform rotateX(double radians) {
        double c = Math.cos(radians), s = Math.sin(radians);
        return multiply(of(new double[]{1,0,0,0, 0,c,s,0, 0,-s,c,0, 0,0,0,1}));
    }
    public ModelTransform rotateY(double radians) {
        double c = Math.cos(radians), s = Math.sin(radians);
        return multiply(of(new double[]{c,0,-s,0, 0,1,0,0, s,0,c,0, 0,0,0,1}));
    }
    public ModelTransform rotateZ(double radians) {
        double c = Math.cos(radians), s = Math.sin(radians);
        return multiply(of(new double[]{c,s,0,0, -s,c,0,0, 0,0,1,0, 0,0,0,1}));
    }
    public ModelTransform rotateZYX(Vec3 radians) { return rotateZ(radians.z()).rotateY(radians.y()).rotateX(radians.x()); }
    public Vec3 position(Vec3 value) {
        return new Vec3(matrix[0]*value.x()+matrix[4]*value.y()+matrix[8]*value.z()+matrix[12],
                matrix[1]*value.x()+matrix[5]*value.y()+matrix[9]*value.z()+matrix[13],
                matrix[2]*value.x()+matrix[6]*value.y()+matrix[10]*value.z()+matrix[14]);
    }
    public Vec3 direction(Vec3 value) { return position(value).subtract(position(Vec3.ZERO)); }

    public static ModelTransform bone(Bone bone) { return bone(bone, Vec3.ZERO, bone.rotationRadians(), Vec3.ONE); }

    /** Rotation is the evaluator's absolute rotation, not an offset to add to the initial rotation. */
    public static ModelTransform bone(Bone bone, Vec3 positionPixels, Vec3 rotationRadians, Vec3 scale) {
        Vec3 pivot = bone.pivotPixels().multiply(1.0 / 16);
        return identity().translate(-positionPixels.x()/16, positionPixels.y()/16, positionPixels.z()/16)
                .translate(pivot.x(), pivot.y(), pivot.z()).rotateZYX(rotationRadians)
                .scale(scale.x(), scale.y(), scale.z()).translate(-pivot.x(), -pivot.y(), -pivot.z());
    }
    public static ModelTransform cube(Cube cube) {
        Vec3 pivot = cube.pivotPixels().multiply(1.0 / 16);
        return identity().translate(pivot.x(), pivot.y(), pivot.z()).rotateZYX(cube.rotationRadians())
                .translate(-pivot.x(), -pivot.y(), -pivot.z());
    }

    /**
     * Original Gecko normal stack applies rotations and scale signs only, not inverse-transpose scale.
     * Supply the original operation list through this helper rather than treating direction() as normal math.
     */
    public static ModelTransform boneNormal(Vec3 rotationRadians, Vec3 scale) {
        return identity().rotateZYX(rotationRadians).scale(scale.x()<0?-1:1, scale.y()<0?-1:1, scale.z()<0?-1:1);
    }
}
