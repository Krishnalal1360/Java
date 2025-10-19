import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
public class Trigonometry {
  public static void main(String[] args) throws IOException {
    double A, B, sin01, sin02, cos01, cos02, tan01, tan02;
    InputStreamReader read = new InputStreamReader(System.in);
    BufferedReader in = new BufferedReader(read);
    System.out.println("Enter A degree: ");
    A=Double.parseDouble(in.readLine());
    System.out.println("Enter B degree: ");
    B=Double.parseDouble(in.readLine());
    A=(22.0/(7.0*180.0))*A;
    B=Math.toRadians(B);
    System.out.println("A="+A+" radians");
    System.out.println("B="+B+" radians");
    sin01=Math.sin(A)*Math.cos(B)+Math.cos(A)*Math.sin(B);
    System.out.println("sin(A+B)="+sin01);
    sin02=Math.sin(A)*Math.cos(B)-Math.cos(A)*Math.sin(B);
    System.out.println("sin(A-B)="+sin02);
    cos01=Math.cos(A)*Math.cos(B)-Math.sin(A)*Math.sin(B);
    System.out.println("cos(A+B)="+cos01);
    cos02=Math.cos(A)*Math.cos(B)+Math.sin(A)*Math.sin(B);
    System.out.println("cos(A-B)="+cos02);
    tan01=(Math.tan(A)+Math.tan(B))/(1-Math.tan(A)*Math.tan(B));
    System.out.println("tan(A+B)="+tan01);
    tan02=(Math.tan(A)-Math.tan(B))/(1+Math.tan(A)*Math.tan(B));
    System.out.println("tan(A-B)="+tan02);
  }
}
