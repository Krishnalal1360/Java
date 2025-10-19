import AccessModifier_Class.Protected;

public class Accessing_Protected extends Protected {

  public static void main(String[] args) {
    Accessing_Protected ob1 = new Accessing_Protected();
    System.out.println("Public String: "+ob1.st1);
    System.out.println("Protected String: "+ob1.st2);
    //System.out.println("Private String: "+ob1.st3);
    ob1.publicMethod();
    ob1.protectedMethod();
    //ob1.privateMethod();
    
  }
}