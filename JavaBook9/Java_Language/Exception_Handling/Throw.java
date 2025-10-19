/*
 * The general form of throw is shown here:
throw ThrowableInstance;
Here, ThrowableInstance must be an object of type Throwable or a subclass of Throwable.
Primitive types, such as int or char, as well as non-Throwable classes, such as String and
Object, cannot be used as exceptions. There are two ways you can obtain a Throwable
object: using a parameter in a catch clause or creating one with the new operator.
The flow of execution stops immediately after the throw statement; any subsequent
statements are not executed. The nearest enclosing try block is inspected to see if it has
a catch statement that matches the type of exception. If it does find a match, control is
transferred to that statement. If not, then the next enclosing try statement is inspected, and
so on. If no matching catch is found, then the default exception handler halts the program
and prints the stack trace.
 */

public class Throw{

  public String st;

  public Throw(){
    this.st = "";
  }

  public void RE1(Throw ob){
    try{
      System.out.println("ob.st="+ob.st);
    }catch(Exception e){
      System.out.println("\nNull Pointer Exception");
      System.out.println("String: "+e.toString());
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("Object->Throwable->Exception->RuntimeException->NullPointerException");
    }
  }

  @SuppressWarnings("null")
  public void RE2(){
    Throw ob = new Throw();
    ob = null;
    try{
      System.out.println("ob.st="+ob.st);
      throw new NullPointerException("You cannot address st because ob is null!!");
    }catch(NullPointerException e){
      System.out.println("\nNull Pointer Exception");
      //System.out.println("Object e: "+e);
      System.out.println("String: "+e.toString());
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("Object->Throwable->Exception->RuntimeException->NullPointerException");
    }
  }
  
  public static void main(String[] args){
    Throw ob = new Throw();
    ob = null;
    System.out.println("ob instanceof Throw: "+(ob instanceof Throw));
    //System.out.println("ob.st="+ob.st);
    //ob.RE1(ob);
    Throw ob1 = new Throw();
    ob1.RE1(ob);
    ob1.RE2();
  }
}
