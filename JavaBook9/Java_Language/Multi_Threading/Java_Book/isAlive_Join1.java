import java.lang.Thread;

public class isAlive_Join1 extends Thread{

  isAlive_Join1(String name){
    super(name);
    start();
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
    isAlive_Join1 ob1 = new isAlive_Join1("Child_1_Thread");
    isAlive_Join1 ob2 = new isAlive_Join1("Child_2_Thread");
    isAlive_Join1 ob3 = new isAlive_Join1("Child_3_Thread");
    System.out.println("\nChild_1_Thread is alive: "+ob1.isAlive());
    System.out.println("Child_2_Thread is alive: "+ob2.isAlive());
    System.out.println("Child_3_Thread is alive: "+ob3.isAlive());
    try{
      System.out.println("\nWaiting for child threads to finish.");
      ob1.join();
      ob2.join();
      ob3.join();
    }catch(InterruptedException e){
      System.out.println("Exception message: "+e.getMessage());
      System.out.println("Exception cause: "+e.getCause());
      System.out.println("Exception class: "+e.getClass());
      System.out.println("Exception stackTrace: "+e.getStackTrace());
    }
    System.out.println("\nChild_1_Thread is alive: "+ob1.isAlive());
    System.out.println("Child_2_Thread is alive: "+ob2.isAlive());
    System.out.println("Child_3_Thread is alive: "+ob3.isAlive());
  }
}