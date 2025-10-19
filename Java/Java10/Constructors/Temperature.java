import java.util.Scanner;

public class Temperature {

  private int max, min;
  private double tf1=0.0d, tf2=0.0d;

  private Temperature(int max, int min){
    this.max = max;
    this.min = min;
  }

  private void compute(){
    tf1 = (max*1.8)+32.0;
    tf2 = (min*1.8)+32.0;
  }

  private void display(){
    System.out.println("\nMaximum temperature in Celsius: "+max+"C");
    System.out.println("Minimum temperature in Celsius: "+min+"C");
    System.out.println("Maximum temperature in Fahrenheit: "+tf1+"F");
    System.out.println("Minimum temperature in Fahrenheit: "+tf2+"F");
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Temperature in Celsius");
    System.out.println("Enter the maximum temperature: ");
    int max = sc.nextInt();
    System.out.println("Enter the minimum temperature: ");
    int min = sc.nextInt();
    Temperature ob1 = new Temperature(max, min);
    ob1.compute();
    ob1.display();
    sc.close();
  }
}