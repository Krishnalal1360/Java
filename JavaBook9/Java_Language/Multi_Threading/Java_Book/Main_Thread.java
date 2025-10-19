import java.lang.Thread;

public class Main_Thread extends Thread{

  public void current_thread(){
    System.out.println("\nMain Thread");
    Thread ob1 = new Thread();
    System.out.println("Local Thread: "+ob1);
    Thread ob2 = Thread.currentThread();
    System.out.println("Main Thread: "+ob2);
    //
    ob2.setName("Main_Thread");
    //System.out.println("Main Thread ID: "+ob2.getId());
    System.out.println("Main Thread New Name: "+ob2.getName());
    System.out.println("Main Thread Priority: "+ob2.getPriority());
    System.out.println("Main Thread Group: "+ob2.getThreadGroup());
    //
    try{
      for(int i=5;i>=0;i--){
        System.out.println("Thread name: "+ob2.getName()+", Loop value: "+i);
        Thread.sleep(10000);
      }
    }catch(InterruptedException e){
      System.out.println("Exception message: "+e.getMessage());
      System.out.println("Exception cause: "+e.getCause());
      System.out.println("Exception class: "+e.getClass());
      System.out.println("Exception stackTrace: "+e.getStackTrace());
    }
  }

  public static void main(String[] args){
    Main_Thread ob = new Main_Thread();
    ob.current_thread();
  }
}