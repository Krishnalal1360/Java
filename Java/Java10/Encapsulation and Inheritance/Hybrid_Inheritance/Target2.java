package Hybrid_Inheritance;

public class Target2 extends Base{

  public int g=7;
  protected int h=8;
  private int i=9;

  public void method7(){
    System.out.println("\nInside public method7 of Target2 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of g: "+g);
    System.out.println("Value of h: "+h);
    System.out.println("Value of i: "+i);
  }

  protected void method8(){
    System.out.println("\nInside protected method8 of Target2 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of g: "+g);
    System.out.println("Value of h: "+h);
    System.out.println("Value of i: "+i);
  }

  private void method9(){
    System.out.println("\nInside private method9 of Target2 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of g: "+g);
    System.out.println("Value of h: "+h);
    System.out.println("Value of i: "+i);
  }

  public static void main(String[] args) {
    Target2 ob1 = new Target2();
    System.out.println("\nob1.a="+ob1.a);
    System.out.println("ob1.b="+ob1.b);
    //System.out.println("ob1.c="+ob1.c);
    ob1.method1();
    ob1.method2();
    //ob1.method3();
    System.out.println("\nob1.g="+ob1.g);
    System.out.println("ob1.h="+ob1.h);
    System.out.println("ob1.i="+ob1.i);
    ob1.method7();
    ob1.method8();
    ob1.method9();
  }
}
