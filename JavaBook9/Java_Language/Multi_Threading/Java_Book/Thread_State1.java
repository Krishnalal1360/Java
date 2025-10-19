import java.lang.Runnable;

public class Thread_State1 implements Runnable{
  
  Thread t;

  Thread_State1(String name){
    t = new Thread(this, name);
    System.out.println("Thread name: "+t.getName()+", State: "+t.getState());
    t.start();
  }

  synchronized public void run(){
    System.out.println("Thread name: "+t.getName()+", State: "+t.getState());
    for(int i=5;i>=0;i--){
      try{
        System.out.println("Thread name: "+t.getName()+", Loop value: "+i+", State: "+t.getState());
        Thread.sleep(1000);
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
    for(int i=5;i>=0;i--){
      try{
        System.out.println("Thread name: "+t.getName()+", Loop value: "+i+", State: "+t.getState());
        t.wait(1000);
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
    for(int i=5;i>=0;i--){
      try{
        System.out.println("Thread name: "+t.getName()+", Loop value: "+i+", State: "+t.getState());
        t.join(1000);
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
    System.out.println("Thread name: "+t.getName()+", Alive: "+t.isAlive());
  }

  public static void main(String[] args){
    new Thread_State1("Child_Thread_1");
    new Thread_State1("Child_Thread_2");
    new Thread_State1("Child_Thread_3");
  }
}