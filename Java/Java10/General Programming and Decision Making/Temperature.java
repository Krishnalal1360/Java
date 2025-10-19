import java.util.Scanner;
public class Temperature {
  public static void main(String[] args) {
    String c="";
    double far=0.0d, cel=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter F-C to convert Farenheit to Celsius");
    System.out.println("Enter C-F to convert Celsius to Farenheit");
    System.out.println("Enter your choice: ");
    c=sc.next();
    switch(c){
      case "F-C":
                  System.out.println("Enter the temperature in Farenheit: ");
                  far=sc.nextDouble();
                  cel=(5.0/9.0)*(far-32.0);
                  System.out.println("Farenheit: "+far);
                  System.out.println("Celsius: "+cel);
                  break;
      case "C-F":
                  System.out.println("Enter the temperature in Celsius: ");
                  cel=sc.nextDouble();
                  far=((9.0/5.0)*cel)+32.0;
                  System.out.println("Celsius: "+cel);
                  System.out.println("Farenheit: "+far);
                  break;
      default:
                  System.out.println("Invalid choice");
    }
    sc.close();
  }
}
