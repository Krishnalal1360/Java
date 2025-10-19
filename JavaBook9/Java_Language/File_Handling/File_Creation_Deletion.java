import java.io.File;
import java.util.Scanner;

public class File_Creation_Deletion{

  public void createNewFile(){
    System.out.println("\nCreate New File");
    try{
      File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
      if(file.createNewFile() == false){
        System.out.println("\nFile file1.txt already exists!!");
      }else{
        System.out.println("\nFile file1.txt is created!");
        System.out.println("Absolute Path: "+file.getAbsolutePath());
      }
    }catch(Exception e){
      System.out.println("\nFile Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());

    }finally{
      System.out.println("try-catch block executed!");
    }
    try{
      File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file2.txt");
      if(file.createNewFile() == false){
        System.out.println("\nFile file2.txt already exists!!");
      }else{
        System.out.println("\nFile file2.txt is created!");
        System.out.println("Absolute Path: "+file.getAbsolutePath());
      }
    }catch(Exception e){
      System.out.println("\nFile Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());

    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void delete(){
    System.out.println("\nDelete");
    try{
      File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
      if(file.delete() == true){
        System.out.println("\nFile file1.txt is deleted!");
      }else{
        System.out.println("\nFile file1.txt does not exists!!");
      }
    }catch(Exception e){
      System.out.println("\nFile Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
    try{
      File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file2.txt");
      if(file.delete() == true){
        System.out.println("\nFile file2.txt is deleted!");
      }else{
        System.out.println("\nFile file2.txt does not exists!!");
      }
    }catch(Exception e){
      System.out.println("\nFile Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void deleteOnExit(){
    System.out.println("\nDelete On Exit");
    try{
      File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file3.txt");
      if(file.createNewFile() == true){
        System.out.println("\nFile file3.txt created!");
      }else{
        System.out.println("\nFile file3.txt already exists!!");
      }
      @SuppressWarnings("resource")
      Scanner sc = new Scanner(System.in);
      System.out.println("\nEnter true to delete on exit: ");
      boolean enter = sc.nextBoolean();
      if(enter == true){
        file.deleteOnExit();
        System.out.println("\nFile file3.txt will be deleted after JVM exits!!");
      }else{
        System.out.println("\nFile file3.txt will not be deleted after JVM exits!!");
      }
    }catch(Exception e){
      System.out.println("\nFile Exception Handling");
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }
  
  public static void main(String[] args){
    File_Creation_Deletion ob = new File_Creation_Deletion();
    ob.createNewFile();
    ob.delete();
    ob.delete();
    ob.deleteOnExit();
  }
}