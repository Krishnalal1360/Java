package Multilevel_Inheritance;

public class Target2 extends Target1{
  public static void main(String[] args) {
    Target2 ob1 = new Target2();
    System.out.println("\nob1.a="+ob1.a);
    System.out.println("ob1.b="+ob1.b);
    //System.out.println("ob1.c="+ob1.c);
    ob1.method1();
    ob1.method2();
    //ob1.method3();
    System.out.println("\nob1.d="+ob1.d);
    System.out.println("ob1.e="+ob1.e);
    //System.out.println("ob1.f="+ob1.f);
    ob1.method4();
    ob1.method5();
    //ob1.method6();
  }
}
