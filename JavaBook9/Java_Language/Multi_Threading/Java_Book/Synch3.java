import java.lang.Thread;

public class Synch3 extends Thread{

  Synch3(String name){
    super(name);
    start();
  }

  @Override
  public synchronized void run(){
    System.out.println("\nThread name: "+Thread.currentThread().getName()+" is running.");
    for(int i=5;i>=0;i--){
      System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
      try{
        Thread.sleep(1000);
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
  }

  public static void main(String[] args){
    new Synch3("Child_1_Thread");
    new Synch3("Child_2_Thread");
    new Synch3("Child_3_Thread");
    System.out.println("\nMain Thread is running.");
    for(int i=5;i>=0;i--){
      System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
      try{
        Thread.sleep(10000);
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
  }
}