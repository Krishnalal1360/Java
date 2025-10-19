public class Using_try_catch{

  public static void main(String[] args){
    @SuppressWarnings("unused")
    int a, b, c;
    a = 10;
    b = 0;
    try{
      c = a/b;
      System.out.println("This will not be executed.");
    }catch(Exception e){
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("String: "+e.toString());
      //e.printStackTrace();
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }
}