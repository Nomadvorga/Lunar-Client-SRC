package dev.lunarmodules.modules.threedskins;

/** C_03405; declaration order is both pixel traversal and polygon emission order. */
public enum Direction {
    DOWN(Axis.Y, -1), UP(Axis.Y, 1), NORTH(Axis.Z, -1), SOUTH(Axis.Z, 1), WEST(Axis.X, -1), EAST(Axis.X, 1);
    public final Axis axis;
    public final int sign;
    Direction(Axis axis, int sign) { this.axis = axis; this.sign = sign; }
    public int stepX() { return axis == Axis.X ? sign : 0; }
    public int stepY() { return axis == Axis.Y ? sign : 0; }
    public int stepZ() { return axis == Axis.Z ? sign : 0; }
    public Direction opposite() {
        return switch (this) { case DOWN -> UP; case UP -> DOWN; case NORTH -> SOUTH; case SOUTH -> NORTH; case WEST -> EAST; case EAST -> WEST; };
    }
    public enum Axis {
        X, Y, Z;
        public double choose(double x, double y, double z) { return switch (this) { case X -> x; case Y -> y; case Z -> z; }; }
    }
}
