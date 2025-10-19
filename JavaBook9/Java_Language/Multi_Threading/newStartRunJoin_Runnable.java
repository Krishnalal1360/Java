import java.lang.Thread;
import java.lang.Runnable;
//import java.lang.InterruptedException;
//import java.lang.IllegalArgumentException;

public class newStartRunJoin_Runnable implements Runnable{

  private String Thread_Name;

  public newStartRunJoin_Runnable(String thread_name){
    this.Thread_Name = thread_name;
  }

  public void run(){
    System.out.println("Thread "+Thread_Name+" is Running.");
    for(int i=10;i>=0;i--){
      System.out.println("Thread: "+Thread_Name+", State: "+i);
      try{
        Thread.sleep(10000);
      }catch(InterruptedException e){
        System.out.println("Exception: "+e);
        System.out.println("Message: "+e.getMessage());
        System.out.println("Cause: "+e.getCause());
        System.out.println("Class: "+e.getClass());
        System.out.println("StackTrace: "+e.getStackTrace());
      }catch(IllegalArgumentException e){
        System.out.println("Exception: "+e);
        System.out.println("Message: "+e.getMessage());
        System.out.println("Cause: "+e.getCause());
        System.out.println("Class: "+e.getClass());
        System.out.println("StackTrace: "+e.getStackTrace());
      }finally{
        System.out.println("try-catch block executed!");
      }
    }
    System.out.println("Thread "+Thread_Name+" is Dead.");
  }

  public static void main(String[] args)throws InterruptedException{
    newStartRunJoin_Runnable ob1 = new newStartRunJoin_Runnable("Thread_1");
    Thread thread1 = new Thread(ob1);
    thread1.start();
    thread1.join();
    newStartRunJoin_Runnable ob2 = new newStartRunJoin_Runnable("Thread_2");
    Thread thread2 = new Thread(ob2);
    thread2.start();
    thread2.join();
    newStartRunJoin_Runnable ob3 = new newStartRunJoin_Runnable("Thread_3");
    Thread thread3 = new Thread(ob3); 
    thread3.start();
    thread3.join(10000);
    newStartRunJoin_Runnable ob4 = new newStartRunJoin_Runnable("Thread_4");
    Thread thread4 = new Thread(ob4);
    thread4.start();
    thread4.join(10000, 10000);
    newStartRunJoin_Runnable ob5 = new newStartRunJoin_Runnable("Thread_5");
    Thread thread5 = new Thread(ob5);
    thread5.start();
  }
}