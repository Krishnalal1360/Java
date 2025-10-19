import java.lang.Thread;

public class threadMethods extends Thread{

  public threadMethods(String thread_name){
    super(thread_name);
    System.out.println("Thread "+thread_name+" is created.");
  }

  public void start(){
    System.out.println("Thread "+Thread.currentThread().getName()+" is started."); 
    super.start();
  }

  public void run(){
    System.out.println("Thread "+Thread.currentThread().getName()+" is running.");
    for(int i=10;i>=0;i--){
      System.out.println("Thread: "+Thread.currentThread().getName()+", State: "+i);
    }
  }

  public static void main(String[] args){
  }
}