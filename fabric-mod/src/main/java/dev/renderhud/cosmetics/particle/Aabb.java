package dev.renderhud.cosmetics.particle;

/** Immutable world-space native box bounds. Directional expansion and strict overlap preserve
 * the original bridge's axis-offset contract; touching faces are not overlapping on other axes. */
public record Aabb(double minX,double minY,double minZ,double maxX,double maxY,double maxZ) {
    public Aabb {
        if(!Double.isFinite(minX)||!Double.isFinite(minY)||!Double.isFinite(minZ)
                ||!Double.isFinite(maxX)||!Double.isFinite(maxY)||!Double.isFinite(maxZ))
            throw new IllegalArgumentException("Particle collision requires finite native bounds");
        double x=minX,y=minY,z=minZ;
        minX=Math.min(x,maxX);minY=Math.min(y,maxY);minZ=Math.min(z,maxZ);
        maxX=Math.max(x,maxX);maxY=Math.max(y,maxY);maxZ=Math.max(z,maxZ);
    }
    public Aabb expand(double x,double y,double z) {
        return new Aabb(x<0?minX+x:minX,y<0?minY+y:minY,z<0?minZ+z:minZ,
                x>0?maxX+x:maxX,y>0?maxY+y:maxY,z>0?maxZ+z:maxZ);
    }
    public Aabb offset(double x,double y,double z) {
        return new Aabb(minX+x,minY+y,minZ+z,maxX+x,maxY+y,maxZ+z);
    }
    public double calculateXOffset(Aabb moving,double amount) {
        if(moving.maxY>minY&&moving.minY<maxY&&moving.maxZ>minZ&&moving.minZ<maxZ) {
            if(amount>0&&moving.maxX<=minX) { double gap=minX-moving.maxX;if(gap<amount)amount=gap; }
            else if(amount<0&&moving.minX>=maxX) { double gap=maxX-moving.minX;if(gap>amount)amount=gap; }
        }
        return amount;
    }
    public double calculateYOffset(Aabb moving,double amount) {
        if(moving.maxX>minX&&moving.minX<maxX&&moving.maxZ>minZ&&moving.minZ<maxZ) {
            if(amount>0&&moving.maxY<=minY) { double gap=minY-moving.maxY;if(gap<amount)amount=gap; }
            else if(amount<0&&moving.minY>=maxY) { double gap=maxY-moving.minY;if(gap>amount)amount=gap; }
        }
        return amount;
    }
    public double calculateZOffset(Aabb moving,double amount) {
        if(moving.maxX>minX&&moving.minX<maxX&&moving.maxY>minY&&moving.minY<maxY) {
            if(amount>0&&moving.maxZ<=minZ) { double gap=minZ-moving.maxZ;if(gap<amount)amount=gap; }
            else if(amount<0&&moving.minZ>=maxZ) { double gap=maxZ-moving.minZ;if(gap>amount)amount=gap; }
        }
        return amount;
    }
}
