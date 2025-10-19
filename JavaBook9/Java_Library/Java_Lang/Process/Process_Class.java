import java.lang.ProcessBuilder;
import java.lang.Process;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.util.Scanner;

public class Process_Class{
  
  public void outputStream_inputStream()throws IOException{
    System.out.println("\nOutputStream");
    ProcessBuilder pb = new ProcessBuilder("findstr", "hello");
    Process p = pb.start();

    OutputStream os = p.getOutputStream();
    os.write("hello world\nhow are you?\nhello again".getBytes());
    os.close();
    //os.flush();

    InputStream is = p.getInputStream();
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(is);

    while(sc.hasNextLine()){
      System.out.println("Findstr Output: "+sc.nextLine());
    }
  }

  public void errorStream()throws IOException{
    System.out.println("\nErrorStream");
    ProcessBuilder pb = new ProcessBuilder("findstr");
    Process p = pb.start();

    InputStream is = p.getErrorStream();
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(is);

    while(sc.hasNextLine()){
      System.out.println("Error: "+sc.nextLine());
    }

    pb = new ProcessBuilder("findstr");
    pb.redirectErrorStream(true);
    p = pb.start();

    is = p.getInputStream();
    @SuppressWarnings("resource")
    Scanner sc1 = new Scanner(is);

    while(sc1.hasNextLine()){
      System.out.println("Findstr Output: "+sc1.nextLine());
    }
  }

  public static void main(String args[]){
    Process_Class ob = new Process_Class();
    try{
      ob.outputStream_inputStream();
    }catch(Exception e){
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
    }
    try{
      ob.errorStream();
    }catch(Exception e){
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
    }
  }
}