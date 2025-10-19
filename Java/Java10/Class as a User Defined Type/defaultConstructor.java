public class defaultConstructor{

  static private String n="";
  private int a=0;
  private char g='\u0000';
  private boolean ms=false;
  private float w=0.0f;

  public static void main(String[] args) {
    defaultConstructor ob1 = new defaultConstructor();
    System.out.println("\nIdentity of Person 1: ");
    System.out.println("Name: "+n);
    System.out.println("Age: "+ob1.a);
    System.out.println("Gender: "+ob1.g);
    System.out.println("Marital Status: "+ob1.ms);
    System.out.println("Weight: "+ob1.w);
    defaultConstructor ob2 = new defaultConstructor();
    System.out.println("\nIdentity of Person 2: ");
    n="Alex Christ";
    System.out.println("Name: "+n);
    ob2.a=23;
    System.out.println("Age: "+ob2.a);
    ob2.g='M';
    System.out.println("Gender: "+ob2.g);
    ob2.ms=false;
    System.out.println("Marital Status: "+ob2.ms);
    ob2.w=45.54f;
    System.out.println("Weight: "+ob2.w);
  }
}