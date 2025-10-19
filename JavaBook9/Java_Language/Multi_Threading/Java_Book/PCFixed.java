import java.lang.Runnable;

class Q{

  int n;
  boolean valueSet = false;

  public synchronized int get(){
  while(!valueSet){
    try{
      wait();
    }catch(InterruptedException e){
      System.out.println("InterruptedException caught");
    }
  }
  System.out.println("Got: " + n);
  valueSet = false;
  notify();
  if(n == 10){
    System.exit(0);
  }
  return n;
  }

  public synchronized void put(int n){
    while(valueSet){
      try{
        wait();
      }catch(InterruptedException e){
        System.out.println("InterruptedException caught");
      }
    }
    this.n = n;
    valueSet = true;
    System.out.println("Put: " + n);
    notify();
  }
}

class Producer implements Runnable{

  Q q;

  Producer(Q q){
    this.q = q;
    Thread t = new Thread(this, "Producer");
    t.start();
  }

  @Override
  public void run(){
    int i=0;
    while(true){
      this.q.put(i++);
    }
  }
}

class Consumer implements Runnable{

  Q q;

  Consumer(Q q){
    this.q = q;
    Thread t = new Thread(this, "Consumer");
    t.start();
  }

  @Override
  public void run(){
    while(true){
      this.q.get();
    }
  }
}

public class PCFixed{
  public static void main(String args[]){
    Q q = new Q();
    new Producer(q);
    new Consumer(q);
    System.out.println("Press Control-C to stop.");
  }
}