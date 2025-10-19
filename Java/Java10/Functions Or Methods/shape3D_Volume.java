import java.util.Scanner;
import java.lang.Math;
public class shape3D_Volume {

  static private void Volume(float s){
    System.out.println("\nSide: "+s+" unit");
    float vol = (float)Math.pow(s, 3);
    System.out.println("Volume of Cube: "+vol+" cubic units");
  }

  static private void Volume(double r){
    System.out.println("\nRadius: "+r+" unit");
    float vol = (float)((4.0/3.0)*Math.PI*Math.pow(r, 3));
    System.out.println("Volume of Sphere: "+vol+" cubic units");
  }

  static private void Volume(float l, float b, float h){
    System.out.println("\nLength: "+l+" unit");
    System.out.println("Breadth: "+b+" unit");
    System.out.println("Height: "+h+" unit");
    float vol = l*b*h;
    System.out.println("Volume of Cuboid: "+vol+" cubic units");
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter side for Cube: ");
    float s = sc.nextFloat();
    System.out.println("\nEnter radius for Sphere: ");
    double r = sc.nextDouble();
    System.out.println("\nEnter length, breadth and height for Cuboid: ");
    float l = sc.nextFloat();
    float b = sc.nextFloat();
    float h = sc.nextFloat();
    Volume(s);
    Volume(r);
    Volume(l, b, h);
    sc.close();
  }
}