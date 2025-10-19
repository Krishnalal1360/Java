import java.lang.Runnable;

public class SetPriority implements Runnable{

  Thread t;

  SetPriority(String name){
    t = new Thread(this, name);
    t.start();
  }

  public void run(){
    System.out.println("\nChild Thread is running.");
    for(int i=5;i>=0;i--){
      System.out.println("Thread name: "+Thread.currentThread().getName()+", Priority: "+Thread.currentThread().getPriority()+", Group: "+Thread.currentThread().getThreadGroup()+", Loop value: "+i);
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
  
  public static void main(String[] args){
    SetPriority ob1 = new SetPriority("Child_1_Thread");
    SetPriority ob2 = new SetPriority("Child_2_Thread");
    ob1.t.setPriority(Thread.NORM_PRIORITY);
    ob2.t.setPriority(Thread.MAX_PRIORITY);
    Thread.currentThread().setPriority(Thread.MIN_PRIORITY);
    System.out.println("\nMain Thread is running.");
    for(int i=5;i>=0;i--){
      System.out.println("Thread name: "+Thread.currentThread().getName()+", Priority: "+Thread.currentThread().getPriority()+", Group: "+Thread.currentThread().getThreadGroup()+", Loop value: "+i);
      try{
        Thread.sleep(10000);
      }catch(InterruptedException e){
        System.out.println("Exception message: "+e.getMessage());
        System.out.println("Exception cause: "+e.getCause());
        System.out.println("Exception class: "+e.getClass());
        System.out.println("Exception stackTrace: "+e.getStackTrace());
      }
    }
  }
}