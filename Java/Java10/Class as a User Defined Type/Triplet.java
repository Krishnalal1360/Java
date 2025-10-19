import java.util.Scanner;
public class Triplet {

  private int a=0, b=0, c=0;

  private void getData(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter value of a: ");
    a = sc.nextInt();
    System.out.println("Enter value of b: ");
    b = sc.nextInt();
    System.out.println("Enter value of c: ");
    c = sc.nextInt();
  }

  private void findprint(){
    int sa=0, sb=0, sc=0;
    sa = a*a;
    sb = b*b;
    sc = c*c;
    System.out.println("\na="+a);
    System.out.println("b="+b);
    System.out.println("c="+c);
    if((sa+sb == sc) || (sb+sc == sa) || (sc+sa == sb)){
      System.out.println("Pythagorean Triplet!");
    }else{
      System.out.println("Not a Pythagorean Triplet!");
    }
  }

  public static void main(String[] args) {
    Triplet ob1 = new Triplet();
    ob1.getData();
    ob1.findprint();
    Triplet ob2 = new Triplet();
    ob2.getData();
    ob2.findprint();
  }
}