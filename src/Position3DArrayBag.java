import java.util.Random;

class Position3DArrayBag {
    private Position3D[ ] data;
    private int manyItems;

    public Position3DArrayBag( ) {
        final int INITIAL_CAPACITY = 2;
        manyItems = 0;
        data = new Position3D[INITIAL_CAPACITY];
    }

    public void add(Position3D element) {
        if (manyItems == data.length) {
            ensureCapacity((manyItems + 1)*2);
        }
        data[manyItems] = element;
        manyItems++;
    }

    public void ensureCapacity(int minimumCapacity) {
        Position3D[ ] biggerArray;
        if (data.length < minimumCapacity) {
            biggerArray = new Position3D[minimumCapacity];
            System.arraycopy(data, 0, biggerArray, 0, manyItems);
            data = biggerArray;
        }
    }

    public int getCapacity( ) {
        return data.length;
    }

    public static Position3DArrayBag union(Position3DArrayBag bag1, Position3DArrayBag bag2) {
        Position3DArrayBag bag = new Position3DArrayBag();
        for(int i =0; i < bag2.manyItems; i++) {
            bag.add(bag2.data[i]);
        }
        for(int i =0; i < bag1.manyItems; i++) {
            bag.add(bag1.data[i]);
        }
        bag.trimToSize();
        return bag;
    }

    public void trimToSize( ) {
        Position3D[ ] trimmedArray;
        if (data.length != manyItems) {
            trimmedArray = new Position3D[manyItems];
            System.arraycopy(data, 0, trimmedArray, 0, manyItems);
            data = trimmedArray;
        }
    }

    public String toString() {
        for (Position3D item : this.data) {
            System.out.println(item);
        }
        return this.data.toString();
    }
}

class test3d implements Comparable<test3d> {
    public double x;
    public double y;
    public double z;

    public test3d(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public test3d() {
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

    public boolean equals(Position3D other) {
        return this.x == other.getX() && this.y == other.getY() && this.z == other.getZ();
    }

    public Position3D clone() {
        return new Position3D(this.x, this.y, this.z);
    }

    public int compareTo(test3d other) {
        test3d origin = new test3d(0,0,0);
        double d1 = this.distanceTo(origin);
        double d2 = other.distanceTo(origin);
        if (d1 < d2) {
            return -1;
        }
        else if (d1 > d2) {
            return 1;
        }
        else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return String.format("(x=%.2f, y=%.2f, z=%.2f)", x, y, z);
    }
}

class yer{
    public static void main(String[] args) { //without the trim methods i put at the end it gives me nulls.
        Position3DArrayBag bag1 = new Position3DArrayBag();
        System.out.println("Current Capacity of Bag: " + bag1.getCapacity() + "\n");

        Position3D pos1 = new Position3D();
        Position3D pos2 = new Position3D();
        Position3D pos3 = new Position3D();

        bag1.add(pos1);
        bag1.add(pos2);
        bag1.add(pos3);
        System.out.println("Current Capacity of Bag 1: " + bag1.getCapacity() + "\n");
        bag1.trimToSize();
        bag1.toString();

        Position3DArrayBag bag2 = new Position3DArrayBag();

        Position3D pos4 = new Position3D();
        bag2.add(pos4);
        System.out.println("Current Capacity of Bag 2: " + bag2.getCapacity() + "\n");
        bag2.trimToSize();
        bag2.toString();

        Position3DArrayBag bag;
        bag = Position3DArrayBag.union(bag1, bag2);
        bag.toString();
        System.out.println("Current Capacity of Both Bags Total: " + bag.getCapacity() + "\n");
        System.out.println("Current Capacity of Both Bags Total(without the use of making another object to hold the union): " + bag1.getCapacity() + "\n");

    }
}
