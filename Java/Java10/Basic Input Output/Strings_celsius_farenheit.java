import java.util.Scanner;
public class Strings_celsius_farenheit {
  public static void main(String[] args) {
    int c=0;
    double f=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nCelsius temperature scale is 0-100");
    while(true){
      System.out.println("\nEnter integer or full stop to terminate: ");
      if(sc.hasNextInt() == true){
        c = sc.nextInt();
        if(c>=0 && c<=100){
          System.out.println("Celsius: "+c);
          f = (1.8*c)+32.0;
          System.out.println("Farenheit: "+f);
        }else{
          System.out.println("\nEnter Celsius within range!");
          break;
        }
      }else{
        break;
      }
    }
    sc.close();
  }
}