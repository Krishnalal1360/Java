import java.lang.Runnable;

public class isAlive_Join implements Runnable{

  Thread t;

  isAlive_Join(String name){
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
    isAlive_Join ob1 = new isAlive_Join("Child_1_Thread");
    isAlive_Join ob2 = new isAlive_Join("Child_2_Thread");
    isAlive_Join ob3 = new isAlive_Join("Child_3_Thread");
    System.out.println("\nChild_1_Thread is alive: "+ob1.t.isAlive());
    System.out.println("Child_2_Thread is alive: "+ob2.t.isAlive());
    System.out.println("Child_3_Thread is alive: "+ob3.t.isAlive());
    try{
      System.out.println("\nWaiting for child threads to finish.");
      ob1.t.join();
      ob2.t.join();
      ob3.t.join();
    }catch(InterruptedException e){
      System.out.println("Exception message: "+e.getMessage());
      System.out.println("Exception cause: "+e.getCause());
      System.out.println("Exception class: "+e.getClass());
      System.out.println("Exception stackTrace: "+e.getStackTrace());
    }
    System.out.println("\nChild_1_Thread is alive: "+ob1.t.isAlive());
    System.out.println("Child_2_Thread is alive: "+ob2.t.isAlive());
    System.out.println("Child_3_Thread is alive: "+ob3.t.isAlive());
  }
}