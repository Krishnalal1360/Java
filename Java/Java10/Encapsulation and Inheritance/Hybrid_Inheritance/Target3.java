package Hybrid_Inheritance;

public class Target3 extends Target1{

  public int j=10;
  protected int k=11;
  private int l=12;

  public void method10(){
    System.out.println("\nInside public method10 of Target3 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of j: "+j);
    System.out.println("Value of k: "+k);
    System.out.println("Value of l: "+l);
  }

  protected void method11(){
    System.out.println("\nInside protected method11 of Target3 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of j: "+j);
    System.out.println("Value of k: "+k);
    System.out.println("Value of l: "+l);
  }

  private void method12(){
    System.out.println("\nInside private method12 of Target3 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of j: "+j);
    System.out.println("Value of k: "+k);
    System.out.println("Value of l: "+l);
  }

  public static void main(String[] args) {
    Target3 ob1 = new Target3();
    System.out.println("\nob1.a="+ob1.a);
    System.out.println("ob1.b="+ob1.b);
    //System.out.println("ob1.c="+ob1.c);
    ob1.method1();
    ob1.method2();
    //ob1.method3();
    System.out.println("\nob1.j="+ob1.j);
    System.out.println("ob1.k="+ob1.k);
    System.out.println("ob1.l="+ob1.l);
    ob1.method10();
    ob1.method11();
    ob1.method12();
  }
}
