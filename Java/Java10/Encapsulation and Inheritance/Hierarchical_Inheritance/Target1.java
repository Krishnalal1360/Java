package Hierarchical_Inheritance;

public class Target1 extends Base{
  public static void main(String[] args) {
    Target1 ob1 = new Target1();
    System.out.println("\nob1.a="+ob1.a);
    System.out.println("ob1.b="+ob1.b);
    //System.out.println("ob1.c="+ob1.c);
    ob1.method1();
    ob1.method2();
    //ob1.method3();
  }
}
