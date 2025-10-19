public class Multiple_Catch{
  
  public void RE1(){
    try{
      int ar[] = {1, 2, 3};
      ar[3] = 4;
    }
    catch(ArithmeticException e){
      System.out.println("\nArithmetic Exception");
      System.out.println("String: "+e.toString());
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }
    catch(ArrayIndexOutOfBoundsException e){
      System.out.println("\nArray Index Out Of Bounds Exception");
      System.out.println("String: "+e.toString());
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void RE2(){
    try{
      @SuppressWarnings("unused")
      int a = 10/0;
    }catch(ArrayIndexOutOfBoundsException e){
      System.out.println("\nArray Index Out Of Bounds Exception");
      System.out.println("String: "+e.toString());
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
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
  }

  public static void main(String[] args){
    Multiple_Catch ob = new Multiple_Catch(); 
    ob.RE1();
    ob.RE2();
  }
}