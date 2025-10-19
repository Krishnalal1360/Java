package Hierarchical_Inheritance;

public class Base {

  public int a=1;
  protected int b=2;
  private int c=3;

  public void method1(){
    System.out.println("\nInside public method1 of Base class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of c: "+c);
  }

  protected void method2(){
    System.out.println("\nInside protected method2 of Base class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of c: "+c);
  }

  private void method3(){
    System.out.println("\nInside private method3 of Base class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of c: "+c);
  }

  public static void main(String[] args) {
    Base ob1 = new Base();
    System.out.println("\nob1.a="+ob1.a);
    System.out.println("ob1.b="+ob1.b);
    System.out.println("ob1.c="+ob1.c);
    ob1.method1();
    ob1.method2();
    ob1.method3();
  }
}
