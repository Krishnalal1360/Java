import AccessModifier_Class.Default;
public class Accessing_Default {
  public static void main(String[] args) {
    Default ob1 = new Default();
    System.out.println("Public String: "+ob1.st1);
    //System.out.println("Protected String: "+ob1.st2);
    //System.out.println("Private String: "+ob1.st3);
    ob1.publicMethod();
    //ob1.protectedMethod();
    //ob1.privateMethod();
  }
}