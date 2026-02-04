import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

class Position3D implements Comparable<Position3D> {
  private double x;
  private double y;
  private double z;
  
  public Position3D(double x, double y, double z) {
    this.x = x;
    this.y = y;
    this.z = z;
  }
  
  public Position3D() {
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
  
  public double distanceTo(Position3D other) {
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
  
  public int compareTo(Position3D other) {
    Position3D origin = new Position3D(0,0,0);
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

public class Main{
  public static void main(String[] args) {
    ArrayList<Position3D> positions = new ArrayList<>();
    
    positions.add(new Position3D());
    positions.add(new Position3D(1, 2, 3));
    positions.add(new Position3D(4,5,6));
    positions.add(new Position3D(7, 8, 9));
    positions.add(new Position3D(10,11,12));

    System.out.println("First Element: " + positions.get(0).toString());
    System.out.println("Last Element: " + positions.get(positions.size() - 1).toString());
    positions.remove(1);

    Position3D origin = new Position3D(0, 0, 0);
    boolean hasOrigin = positions.contains(origin);
    System.out.println("Has origin? " + hasOrigin);

    if (!hasOrigin) {positions.add(1, origin);}

    int size = positions.size();
    System.out.println("Size of the list: " + size);
    
    System.out.println("Ordered: ");
    Collections.sort(positions);
    System.out.println(positions.toString());
    /* 
    Collections.sort(positions, );
    for (Position3D pos : positions) {
      System.out.println("Number: " + pos);
    }*/
  }
}