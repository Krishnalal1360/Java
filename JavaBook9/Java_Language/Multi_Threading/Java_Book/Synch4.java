import java.lang.Runnable;

public class Synch4 implements Runnable{
  
  Thread t;

  Synch4 obj_ref;

  Synch4(){
  }

  Synch4(String name, Synch4 obj_ref){
    t = new Thread(this, name);
    this.obj_ref = obj_ref;
    t.start();
  }

  @Override
  public void run(){
    System.out.println("\nThread name: "+Thread.currentThread().getName()+" is running.");
    synchronized(obj_ref){
      obj_ref.loop();
    }
  }

  public void loop(){
    for(int i=5;i>=0;i--){
      System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
      try{
        Thread.sleep(1000);
      }catch(InterruptedException e){
        System.out.println(e);
      }
    }
  }

  @SuppressWarnings("unused")
  public static void main(String[] args){
    Synch4 ob = new Synch4();
    Synch4 ob1 = new Synch4("Child_1_Thread", ob);
    Synch4 ob2 = new Synch4("Child_2_Thread", ob);
    Synch4 ob3 = new Synch4("Child_3_Thread", ob);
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