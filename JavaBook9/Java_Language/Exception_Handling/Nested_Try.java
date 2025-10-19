public class Nested_Try{
  
  public void RE1(){
    System.out.println("\nRE1 Method");
    try{
      @SuppressWarnings("unused")
      int a = 10/0;
      try{
        int ar[] = {1, 2, 3, 4, 5};
        System.out.println("ar[5]="+ar[5]);
      }catch(Exception e){
        System.out.println("\nException 1");
        System.out.println("String: "+e.toString());
        System.out.println("Message: "+e.getMessage());
        System.out.println("Cause: "+e.getCause());
        System.out.println("Class: "+e.getClass());
        System.out.println("Stack Trace: "+e.getStackTrace());
      }finally{
        System.out.println("try-catch block executed!");
      }
    }catch(Exception e){
      System.out.println("\nException 2");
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
    System.out.println("\nRE2 Method");
    try{
      int ar[] = {1, 2, 3, 4, 5};
      System.out.println("ar[5]="+ar[5]);
      try{
        @SuppressWarnings("unused")
        int a = 10/0;
      }catch(Exception e){
        System.out.println("\nException 1");
        System.out.println("String: "+e.toString());
        System.out.println("Message: "+e.getMessage());
        System.out.println("Cause: "+e.getCause());
        System.out.println("Class: "+e.getClass());
        System.out.println("Stack Trace: "+e.getStackTrace());
      }finally{
        System.out.println("try-catch block executed!");
      }
    }catch(Exception e){
      System.out.println("\nException 2");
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
    Nested_Try ob = new Nested_Try();
    ob.RE1();
    ob.RE2();
  }
}