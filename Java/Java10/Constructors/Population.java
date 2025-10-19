import java.util.Scanner;
import java.lang.Math;

public class Population {

  private float p, r;

  private Population(float a, float b){
    this.p = a;
    this.r = b;
  }

  private void print(){
    float pg=0.0f;
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Current year: ");
    int cy = sc.nextInt();
    System.out.println("Enter Final year: ");
    int fy = sc.nextInt();
    int n = fy-cy;
    pg = (float)(Math.pow((1.0+(0.01*r)), n));
    System.out.println("\nInitial Population: "+p);
    System.out.println("Rate of Growth: "+r);
    System.out.println("Current Year: "+cy);
    System.out.println("Final Year: "+fy);
    System.out.println("Final Population: "+(p*pg));
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter initial population: ");
    float p = sc.nextFloat();
    System.out.println("Enter rate of growth: ");
    float r = sc.nextFloat();
    Population ob1 = new Population(p, r);
    ob1.print();
    sc.close();
  }
}