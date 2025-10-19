import AccessModifier_Class.Private;
public class Accessing_Private {
  public static void main(String[] args) {
    Private ob1 = new Private();
    System.out.println("\nPublic String: "+ob1.st1);
    //System.out.println("Protected String: "+ob1.st2);
    //System.out.println("Private String: "+ob1.st3);
    ob1.publicMethod();
    //ob1.protectedMethod();
    //ob1.privateMethod();
  }
}