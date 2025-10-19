package Thread_Creation_And_Management;
import java.lang.Runnable;

public class runnableMethods implements Runnable{

  public String Thread_Name;

  public runnableMethods(String thread_name){
    this.Thread_Name = thread_name;
    System.out.println("Thread "+Thread.currentThread().getName()+" is created.");
  }

  public void run(){
    System.out.println("Thread "+Thread.currentThread().getName()+" is running.");
    for(int i=10;i>=0;i--){
      System.out.println("Thread: "+Thread.currentThread().getName()+", State: "+i);
    }
  }

  public static void main(String[] args){
    boolean flag = false;
    runnableMethods ob1 = new runnableMethods("Thread_1");
    Thread thread1 = new Thread(ob1);
    thread1.start();
    try{
      System.out.println("Thread "+thread1.getName()+" is joining.");
      thread1.join();
    }catch(InterruptedException e){
      System.out.println("\nInterrupted Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }catch(IllegalMonitorStateException e){
      System.out.println("\nIllegal Monitor State Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    try{
      System.out.println("Thread "+thread1.getName()+" is interrupted.");
      thread1.interrupt();
    }catch(SecurityException e){
      System.out.println("\nSecurity Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    flag = Thread.interrupted();
    if(flag == true){
      System.out.println("Thread "+thread1.getName()+" status is checked and interruption is cleared.");
    }else{
      System.out.println("Thread "+thread1.getName()+" status is checked and no interruption is caught.");
    }
    try{
      System.out.println("Thread "+thread1.getName()+" is sleeping.");
      Thread.sleep(10000);
    }catch(InterruptedException e){
      System.out.println("\nInterrupted Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }catch(IllegalArgumentException e){
      System.out.println("\nIllegal Argument Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    
    runnableMethods ob2 = new runnableMethods("Thread_2");
    Thread thread2 = new Thread(ob2);
    thread2.start();
    try{
      System.out.println("Thread "+thread2.getName()+" is joining.");
      thread2.join(10000);
    }catch(InterruptedException e){
      System.out.println("\nInterrupted Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }catch(IllegalMonitorStateException e){
      System.out.println("\nIllegal Monitor State Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    try{
      System.out.println("Thread "+thread2.getName()+" is sleeping.");
      Thread.sleep(10000);
    }catch(InterruptedException e){
      System.out.println("\nInterrupted Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }catch(IllegalArgumentException e){
      System.out.println("\nIllegal Argument Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    try{
      System.out.println("Thread "+thread2.getName()+" is interrupted.");
      thread2.interrupt();
    }catch(SecurityException e){
      System.out.println("\nSecurity Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    flag = Thread.interrupted();
    if(flag == true){
      System.out.println("Thread "+thread2.getName()+" status is checked and interruption is cleared.");
    }else{
      System.out.println("Thread "+thread2.getName()+" status is checked and no interruption is caught.");
    }

    runnableMethods ob3 = new runnableMethods("Thread_3");
    Thread thread3 = new Thread(ob3);
    thread3.start();
    
    runnableMethods ob4 = new runnableMethods("Thread_4");
    Thread thread4 = new Thread(ob4);
    thread4.start();

    runnableMethods ob5 = new runnableMethods("Thread_5");
    Thread thread5 = new Thread(ob5);
    thread5.start();

    System.out.println("Thread: "+thread1.getName()+", State: "+thread1.getState());
    System.out.println("Thread: "+thread1.getName()+", Class: "+thread1.getClass());
    System.out.println("Thread: "+thread1.getName()+", Priority: "+thread1.getPriority());
    System.out.println("Thread: "+thread2.getName()+", State: "+thread2.getState());
    System.out.println("Thread: "+thread2.getName()+", Class: "+thread2.getClass());
    System.out.println("Thread: "+thread2.getName()+", Priority: "+thread2.getPriority());
    System.out.println("Thread: "+thread3.getName()+", State: "+thread3.getState());
    System.out.println("Thread: "+thread3.getName()+", Class: "+thread3.getClass());
    System.out.println("Thread: "+thread3.getName()+", Priority: "+thread3.getPriority());
    System.out.println("Thread: "+thread4.getName()+", State: "+thread4.getState());
    System.out.println("Thread: "+thread4.getName()+", Class: "+thread4.getClass());
    System.out.println("Thread: "+thread4.getName()+", Priority: "+thread4.getPriority());
    System.out.println("Thread: "+thread5.getName()+", State: "+thread5.getState());
    System.out.println("Thread: "+thread5.getName()+", Class: "+thread5.getClass());
    System.out.println("Thread: "+thread5.getName()+", Priority: "+thread5.getPriority());

    if(thread1.isAlive() == true){
      System.out.println("Thread "+thread1.getName()+" is alive.");
    }else{
      System.out.println("Thread "+thread1.getName()+" is dead.");
    }
    if(thread2.isAlive() == true){
      System.out.println("Thread "+thread2.getName()+" is alive.");
    }else{
      System.out.println("Thread "+thread2.getName()+" is dead.");
    }
    if(thread3.isAlive() == true){
      System.out.println("Thread "+thread3.getName()+" is alive.");
    }else{
      System.out.println("Thread "+thread3.getName()+" is dead.");
    }
    if(thread4.isAlive() == true){
      System.out.println("Thread "+thread4.getName()+" is alive.");
    }else{
      System.out.println("Thread "+thread4.getName()+" is dead.");
    }
    if(thread5.isAlive() == true){
      System.out.println("Thread "+thread5.getName()+" is alive.");
    }else{
      System.out.println("Thread "+thread5.getName()+" is dead.");
    }
  }
}