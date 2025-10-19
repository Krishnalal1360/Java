package Multilevel_Inheritance;

public class Target1 extends Base{

  public int d=4;
  protected int e=5;
  private int f=6;

  public void method4(){
    System.out.println("\nInside public method4 of Target1 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of d: "+d);
    System.out.println("Value of e: "+e);
    System.out.println("Value of f: "+f);
  }

  protected void method5(){
    System.out.println("\nInside public method5 of Target1 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of d: "+d);
    System.out.println("Value of e: "+e);
    System.out.println("Value of f: "+f);
  }

  private void method6(){
    System.out.println("\nInside protected method5 of Target1 class");
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of d: "+d);
    System.out.println("Value of e: "+e);
    System.out.println("Value of f: "+f);
  }

  public static void main(String[] args) {
    Target1 ob1 = new Target1();
    System.out.println("\nob1.a="+ob1.a);
    System.out.println("ob1.b="+ob1.b);
    //System.out.println("ob1.c="+ob1.c);
    ob1.method1();
    ob1.method2();
    //ob1.method3();
    System.out.println("\nob1.d="+ob1.d);
    System.out.println("ob1.e="+ob1.e);
    System.out.println("ob1.f="+ob1.f);
    ob1.method4();
    ob1.method5();
    ob1.method6();
  }
}
