import java.util.Random;

class Position3DD implements Cloneable {
    private double x;
    private double y;
    private double z;

    public Position3DD(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Position3DD() {
        Random rand = new Random();
        this.x = rand.nextDouble() * 100;
        this.y = rand.nextDouble() * 100;
        this.z = rand.nextDouble() * 100;
    }

    public double getX() { return x; }
    public void setX(double x) {this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
    public double getZ() { return z; }
    public void setZ(double z) { this.z = z; }

    public double distanceTo(test3d other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        double dz = this.z - other.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public boolean equals(Position3D other) { return this.x == other.getX() && this.y == other.getY() && this.z == other.getZ(); }

    public Position3D clone() {
        return new Position3D(this.x, this.y, this.z);
    }

    @Override
    public String toString() {
        return String.format("(x=%.2f, y=%.2f, z=%.2f)", x, y, z);
    }
}


