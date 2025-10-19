import java.util.Scanner;
import java.lang.Math;
public class Angles {
  public static void main(String[] args) {
    int a, b;
    char choice='\u0000';
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first angle: ");
    a=sc.nextInt();
    System.out.println("Enter second angle:");
    b=sc.nextInt();
    System.out.println("First angle: "+a+"\nSecond angle: "+b);
    System.out.println("Enter c for Complementary Angles");
    System.out.println("Enter s for Supplementary Angles");
    System.out.println("Enter your choice: ");
    choice=sc.next().charAt(0);
    int s=a+b;
    switch(choice){
      case 'c':
                if(s==90){
                  System.out.println("Complementary Angles!");
                  double sin01=0.0d, sin02=0.0d, rad1=0.0d, rad2=0.0d;
                  rad1=(22.0/(7.0*180.0))*a;
                  rad2=Math.toRadians(b);
                  sin01=Math.sin(rad1);
                  sin02=Math.sin(rad2);
                  System.out.println("sin01="+sin01);
                  System.out.println("sin02="+sin02);
                }else{
                  System.out.println("Not Complementary Angles!");
                }
                break;
      case 's':
                if(s==180){
                  System.out.println("Supplementary Angles!");
                  double cos01=0.0d, cos02=0.0d;
                  cos01=Math.cos((22.0/(7.0*180.0))*a);
                  cos02=Math.cos(Math.toRadians(b));
                  System.out.println("cos01="+cos01);
                  System.out.println("cos02="+cos02);
                }else{
                  System.out.println("Not Supplementary Angles!");
                }
                break;
      default:
                System.out.println("Invalid Choice!");
    }
    sc.close();
  }
}