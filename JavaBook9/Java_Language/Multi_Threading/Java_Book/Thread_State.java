import java.lang.Thread;

public class Thread_State extends Thread{
  
  Thread_State(String name){
    super(name);
    System.out.println("Thread name: "+Thread.currentThread().getName()+", State: "+Thread.currentThread().getState());
    start();
  }

  synchronized public void run(){
    System.out.println("Thread name: "+Thread.currentThread().getName()+", State: "+Thread.currentThread().getState());
    for(int i=5;i>=0;i--){
      try{
        System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
        Thread.sleep(1000);
        System.out.println("Thread name: "+Thread.currentThread().getName()+", State: "+Thread.currentThread().getState());
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
    for(int i=5;i>=0;i--){
      try{
        System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
        Thread.currentThread().wait(1000);
        System.out.println("Thread name: "+Thread.currentThread().getName()+", State: "+Thread.currentThread().getState());
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
    for(int i=5;i>=0;i--){
      try{
        System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
        Thread.currentThread().join(1000);
        System.out.println("Thread name: "+Thread.currentThread().getName()+", State: "+Thread.currentThread().getState());
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
    dead_alive();
  }

  public static void dead_alive(){
    System.out.println("Thread name: "+Thread.currentThread().getName()+", Alive: "+Thread.currentThread().isAlive());
  }

  public static void main(String[] args){
    new Thread_State("Child_Thread_1");
  }
}