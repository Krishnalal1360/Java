public class My_Thread implements Runnable{
  
  My_Thread(){
    Thread ob = new Thread(this, "My_Thread");
    ob.start();
  }

  public void run(){
    System.out.println("\nMy Thread is running.");
    for(int i=5;i>=1;i--){
      System.out.println("Thread name: "+Thread.currentThread().getName()+", Loop value: "+i);
      try{
        Thread.sleep(10000, 1000);
      }catch(InterruptedException e){
        System.out.println("Exception message: "+e.getMessage());
        System.out.println("Exception cause: "+e.getCause());
        System.out.println("Exception class: "+e.getClass());
        System.out.println("Exception stackTrace: "+e.getStackTrace());
      }
    }
  }

  public static void main(String[] args){
    new My_Thread();
  }
}