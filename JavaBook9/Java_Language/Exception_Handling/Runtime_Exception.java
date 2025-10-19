public class Runtime_Exception{

  public void RE1(){
    try{
      @SuppressWarnings("unused")
      int a, b, c;
      a = 10;
      b = 0;
      c = a/b;
    }catch(ArithmeticException e){
      System.out.println("\nArithmetic Exception");
      System.out.println("String: "+e.toString());
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
    System.out.println("Object->Throwable->Exception->RuntimeException->ArithmeticException");
  }

  public void RE2(){
    try{
      int ar[] = {1, 2, 3, 4, 5};
      System.out.println("ar[5]="+ar[5]);
    }catch(ArrayIndexOutOfBoundsException e){
      System.out.println("\nArray Index Out Of Bounds Exception");
      System.out.println("String: "+e.toString());
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
    System.out.println("Object->Throwable->Exception->RuntimeException->ArrayIndexOutOfBoundsException");
  }

  @SuppressWarnings("null")
  public void RE3(){
    String st = "null";
    Throw ob = new Throw();
    ob = null;
    try{
      System.out.println("st="+st);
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
    Runtime_Exception ob = new Runtime_Exception();
    ob.RE1();
    ob.RE2();
    ob.RE3();
  }
}