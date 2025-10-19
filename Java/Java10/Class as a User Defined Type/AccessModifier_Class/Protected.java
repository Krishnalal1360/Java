package AccessModifier_Class;

public class Protected {

  public String st1="Public String";
  protected String st2="Protected String";
  private String st3="Private String";

  public void publicMethod(){
    System.out.println("\nIn Protected class");
    System.out.println("Inside Public Method!");
  }

  protected void protectedMethod(){
    System.out.println("\nIn Protected class");
    System.out.println("Inside Protected Method!");
  }

  private void privateMethod(){
    System.out.println("\nIn Protected class");
    System.out.println("Inside Private Method!");
  }

  protected Protected(){
    System.out.println("\nIn Protected class");
    System.out.println("Inside Constructor!");
    /*this.st1=st1;
    this.st2=st2;
    this.st3=st3;*/
  }

  public static void main(String[] args) {
    Protected ob = new Protected();
    System.out.println("Public String: "+ob.st1);
    System.out.println("Protected String: "+ob.st2);
    System.out.println("Private String: "+ob.st3);
    ob.publicMethod();
    ob.protectedMethod();
    ob.privateMethod();
  }
}