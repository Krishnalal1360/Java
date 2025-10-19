import java.lang.Thread;

public class newStartRun_Thread extends Thread{

  public newStartRun_Thread(String thread_name){
    super(thread_name);
    System.out.println("Thread "+Thread.currentThread().getName()+" is created.");
  }

  public void start(){
    System.out.println("Thread "+Thread.currentThread().getName()+" is started.");
    super.start();
  }

  public void run(){
    System.out.println("Thread "+Thread.currentThread().getName()+" is running.");
    for(int i=10;i>=0;i--){
      System.out.println("Thread: "+Thread.currentThread().getName()+", State: "+i);
      try{
        Thread.sleep(1);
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
    System.out.println("Thread "+Thread.currentThread().getName()+" is Dead.");
  }
  
  public static void main(String[] args){
    newStartRun_Thread thread1 = new newStartRun_Thread("Thread_1");
    thread1.start();
    thread1.run();
    newStartRun_Thread thread2 = new newStartRun_Thread("Thread_2");
    thread2.start();
    thread2.run();
    newStartRun_Thread thread3 = new newStartRun_Thread("Thread_3");
    thread3.start();
    thread3.run();
    newStartRun_Thread thread4 = new newStartRun_Thread("Thread_4");
    thread4.start();
    thread4.run();
    newStartRun_Thread thread5 = new newStartRun_Thread("Thread_5");
    thread5.start();
    thread5.run();
  }
}
