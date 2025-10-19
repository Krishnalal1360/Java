import java.lang.Runnable;

public class Main_Local_Thread implements Runnable{

  Main_Local_Thread(){
    Thread ob = new Thread(this, "Local_Thread");
    ob.start();
  }

  public void run(){
    System.out.println("\nLocal Thread is running.");
    for(int i=5;i>=0;i--){
      System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
      try{
        Thread.sleep(1000);
      }catch(InterruptedException e){
        System.out.println("Exception message: "+e.getMessage());
        System.out.println("Exception cause: "+e.getCause());
        System.out.println("Exception class: "+e.getClass());
        System.out.println("Exception stackTrace: "+e.getStackTrace());
      }
    }
  }
  
  public static void main(String args[]){
    new Main_Local_Thread();
    System.out.println("\nMain Thread is running.");
    try{
      for(int i=5;i>=0;i--){
        System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
        Thread.sleep(10000);
      }
    }catch(InterruptedException e){
      System.out.println("Exception message: "+e.getMessage());
      System.out.println("Exception cause: "+e.getCause());
      System.out.println("Exception class: "+e.getClass());
      System.out.println("Exception stackTrace: "+e.getStackTrace());
    }
  }
}