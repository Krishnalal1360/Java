import java.lang.Runnable;

class Q{

  int n;

  public synchronized void put(int n){
    this.n = n;
    System.out.println("Put: "+n);
    if(n == 10){
      System.exit(0);
    }
  }

  public synchronized int get(){
    System.out.println("Get: "+this.n);
    if(n == 10){
      System.exit(0);
    }
    return this.n;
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

public class PC{

  public static void main(String[] args){
    Q q = new Q();
    new Producer(q);
    new Consumer(q);
  }
}