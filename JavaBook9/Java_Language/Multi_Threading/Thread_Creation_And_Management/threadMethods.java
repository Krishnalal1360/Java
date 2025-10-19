package Thread_Creation_And_Management;
import java.lang.Thread;

public class threadMethods extends Thread{
  
  public threadMethods(String thread_name){
    super(thread_name);
    System.out.println("Thread "+Thread.currentThread().getName()+" is created.");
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
    boolean flag = false;
    threadMethods ob1 = new threadMethods("Thread_1");
    ob1.start();
    ob1.run();
    try{
      System.out.println("Thread "+ob1.getName()+" is joining.");
      ob1.join();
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
      System.out.println("Thread "+ob1.getName()+" is interrupted.");
      ob1.interrupt();
    }catch(SecurityException e){
      System.out.println("\nSecurity Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    //System.out.println("Thread "+ob1.getName()+" is again interrupted.");
    flag = Thread.interrupted();
    if(flag == true){
      System.out.println("Thread "+ob1.getName()+" status is checked and interruption is cleared.");
    }else{
      System.out.println("Thread "+ob1.getName()+" status is checked and no interruption is caught.");
    }
    try{
      System.out.println("Thread "+ob1.getName()+" is sleeping.");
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
      System.out.println("Thread "+ob1.getName()+" is dead.");
    }

    threadMethods ob2 = new threadMethods("Thread_2");
    ob2.start();
    ob2.run();
    try{
      System.out.println("Thread "+ob2.getName()+" is joining.");
      ob2.join(10000);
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
      System.out.println("Thread "+ob2.getName()+" is sleeping.");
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
      System.out.println("Thread "+ob2.getName()+" is interrupted.");
      ob2.interrupt();
    }catch(SecurityException e){
      System.out.println("\nSecurity Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }
    //System.out.println("Thread "+ob2.getName()+" is again interrupted.");
    flag = Thread.interrupted();
    if(flag == true){
      System.out.println("Thread "+ob2.getName()+" status is checked and interruption is cleared.");
    }else{
      System.out.println("Thread "+ob2.getName()+" status is checked and no interruption is caught.");
    }
    System.out.println("Thread "+ob2.getName()+" is dead.");

    threadMethods ob3 = new threadMethods("Thread_3");
    ob3.start();
    ob3.run();
    try{
      System.out.println("Thread "+ob3.getName()+" is joining.");
      ob3.join(10000, 1000);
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
      System.out.println("Thread "+ob3.getName()+" is sleeping.");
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
      System.out.println("Thread "+ob3.getName()+" is dead.");
    }

    threadMethods ob4 = new threadMethods("Thread_4");
    ob4.start();
    ob4.run();
    flag = ob4.isInterrupted();
    if(flag == true){
      System.out.println("Thread "+ob4.getName()+" is checked and interrupted.");
    }else{
      System.out.println("Thread "+ob4.getName()+" is checked and not interrupted.");
    }
    flag = ob4.isAlive();
    if(flag == true){
      System.out.println("Thread "+ob4.getName()+" is checked and alived.");
    }else{
      System.out.println("Thread "+ob4.getName()+" is checked and not alived.");
      System.out.println("Thread "+ob4.getName()+" is dead.");
    }

    threadMethods ob5 = new threadMethods("Thread_5");
    ob5.start();
    flag = ob5.isInterrupted();
    if(flag == true){
      System.out.println("Thread "+ob5.getName()+" is checked and interrupted.");
    }else{
      System.out.println("Thread "+ob5.getName()+" is checked and not interrupted.");
    }
    flag = ob5.isAlive();
    if(flag == true){
      System.out.println("Thread "+ob5.getName()+" is checked and alived.");
    }else{
      System.out.println("Thread "+ob5.getName()+" is checked and not alived.");
    }
    ob5.run();
    flag = ob5.isAlive();
    if(flag == false){
      System.out.println("Thread "+ob5.getName()+" is checked and not alived.");
      System.out.println("Thread "+ob5.getName()+" is dead.");
    }

    threadMethods ob6 = new threadMethods("Thread6");
    System.out.println("Thread name: "+ob6.getName());
    System.out.println("Thread state: "+ob6.getState());
    System.out.println("Thread priority: "+ob6.getPriority());
    ob6.setName("Thread_6");
    System.out.println("Thread new name: "+ob6.getName());
    ob6.setPriority(MIN_PRIORITY);
    System.out.println("Thread new priority: "+ob6.getPriority());
    ob6.start();
    ob6.run();
    System.out.println("Thread: "+ob6.getName()+" is paused.");
    Thread.yield();
    try{
      System.out.println("Thread: "+ob6.getName()+" is joined.");
      ob6.join(10000);
    }catch(InterruptedException e){
      System.out.println("\nInterrupted Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }

    threadMethods ob7 = new threadMethods("Thread7");
    System.out.println("Thread name: "+ob7.getName());
    System.out.println("Thread state: "+ob7.getState());
    System.out.println("Thread priority: "+ob7.getPriority());
    ob7.setName("Thread_7");
    System.out.println("Thread new name: "+ob7.getName());
    ob7.setPriority(NORM_PRIORITY);
    System.out.println("Thread new priority: "+ob7.getPriority());
    ob7.start();
    ob7.run();
    System.out.println("Thread: "+ob7.getName()+" is paused.");
    Thread.yield();
    try{
      System.out.println("Thread: "+ob7.getName()+" is joined.");
      ob7.join(10000, 10000);
    }catch(InterruptedException e){
      System.out.println("\nInterrupted Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Exception Message: "+e.getMessage());
      System.out.println("Exception Cause: "+e.getCause());
      System.out.println("Exception Class: "+e.getClass());
    }finally{
      System.out.println("try-catch block executed!");
    }

    threadMethods ob8 = new threadMethods("Thread8");
    System.out.println("Thread name: "+ob8.getName());
    System.out.println("Thread state: "+ob8.getState());
    System.out.println("Thread priority: "+ob8.getPriority());
    ob8.setName("Thread_8");
    System.out.println("Thread new name: "+ob8.getName());
    ob8.setPriority(MAX_PRIORITY);
    System.out.println("Thread new priority: "+ob8.getPriority());
    ob8.start();
    System.out.println("Thread state: "+ob8.getState());
    ob8.run();
    System.out.println("Thread state: "+ob8.getState());
    System.out.println("Thread: "+ob8.getName()+" is paused.");
    Thread.yield();

    if(ob6.isAlive() == false){
      System.out.println("Thread: "+ob6.getName()+" is dead.");
    }
    if(ob7.isAlive() == false){
      System.out.println("Thread: "+ob7.getName()+" is dead.");
    }
    if(ob8.isAlive() == false){
      System.out.println("Thread: "+ob8.getName()+" is dead.");
    }
    System.out.println("Thread state: "+ob8.getState());
  }
}