import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.lang.Math;
public class Triangle {
  public static void main(String[] args) throws IOException {
    double p, b, h, area, perimeter;
    InputStreamReader read  = new InputStreamReader(System.in);
    BufferedReader in  = new BufferedReader(read);
    System.out.println("Enter Perpendicular: ");
    p=Double.parseDouble(in.readLine());
    System.out.println("Enter Base: ");
    b=Double.parseDouble(in.readLine());
    System.out.println("Perpendicular: "+p+" units");
    System.out.println("Base: "+b+" units");
    h=Math.sqrt(Math.pow(p,2.0)+Math.pow(b,2));
    System.out.println("Hypotenuse: "+h+" units");
    area=(1.0/2.0)*p*b;
    System.out.println("Area of triangle is "+area+" square units");
    perimeter=p+b+h;
    System.out.println("Perimeter of triangle is "+perimeter+" units");
  }
}
