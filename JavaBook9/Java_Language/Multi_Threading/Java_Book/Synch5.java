import java.lang.Thread;

public class Synch5 extends Thread{

  Synch5 obj_ref;

  Synch5(){
  }

  Synch5(String name, Synch5 obj_ref){
    super(name);
    this.obj_ref = obj_ref;
    start();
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
    Synch5 ob = new Synch5();
    Synch5 ob1 = new Synch5("Child_1_Thread", ob);
    Synch5 ob2 = new Synch5("Child_2_Thread", ob);
    Synch5 ob3 = new Synch5("Child_3_Thread", ob);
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