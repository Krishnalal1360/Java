import java.lang.Thread;

public class Multiple_Thread1 extends Thread{

  Multiple_Thread1(String name){
    super(name);
    start();
  }

  public void run(){
    System.out.println("\nLocal Thread is running.");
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
  
  public static void main(String args[]){
    new Multiple_Thread1("Child_Thread_1");
    new Multiple_Thread1("Child_Thread_2");
    new Multiple_Thread1("Child_Thread_3");
    System.out.println("\nMain Thread is running.");
    try{
      for(int i=5;i>=0;i--){
        System.out.println("Thread name: "+Thread.currentThread().getName()+", Priority: "+Thread.currentThread().getPriority()+", Group: "+Thread.currentThread().getThreadGroup()+", Loop value: "+i);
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