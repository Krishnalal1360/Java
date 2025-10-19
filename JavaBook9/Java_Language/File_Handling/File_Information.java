import java.io.File;
import java.io.IOException;
public class File_Information{

  public void getName(){
    System.out.println("\nGet Name");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Name: "+file.getName());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Name: "+file.getName());
  }

  public void getParent(){
    System.out.println("\nGet Parent");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Parent: "+file.getParent());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Parent: "+file.getParent());
  }

  public void getParentFile(){
    System.out.println("\nGet Parent File");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Parent File: "+file.getParentFile());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Parent File: "+file.getParentFile());
  }

  public void getPath(){
    System.out.println("\nGet Path");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Path: "+file.getPath());
    file = new File("file2.txt");
    System.out.println("File Path: "+file.getPath());
  }

  public void getAbsolutePath(){
    System.out.println("\nGet Absolute Path");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Absolute Path: "+file.getAbsolutePath());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Absolute Path: "+file.getAbsolutePath());
  }

  public void getAbsoluteFile(){
    System.out.println("\nGet Absolute File");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Absolute File: "+file.getAbsoluteFile());
    file = new File("file2.txt");
    System.out.println("File Absolute File: "+file.getAbsoluteFile());
  }

  public void getCanonicalPath()throws IOException{
    System.out.println("\nGet Canonical Path");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Canonical Path: "+file.getCanonicalPath());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Canonical Path: "+file.getCanonicalPath());
  }

  public void getCanonicalFile()throws IOException{
    System.out.println("\nGet Canonical File");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Canonical File: "+file.getCanonicalFile());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Canonical File: "+file.getCanonicalFile());
  }

  public void length(){
    System.out.println("\nLength");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Length: "+file.length());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Length: "+file.length());
  }

  public void exists(){
    System.out.println("\nExists");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Exists: "+file.exists());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Exists: "+file.exists());
  }

  public void isFile(){
    System.out.println("\nIs File");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Is File: "+file.isFile());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Is File: "+file.isFile());
  }

  public void isDirectory(){
    System.out.println("\nIs Directory");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Is Directory: "+file.isDirectory());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Is Directory: "+file.isDirectory());
    file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling");
    System.out.println("File Is Directory: "+file.isDirectory());
  }

  public void isAbsolute(){
    System.out.println("\nIs Absolute");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Is Absolute: "+file.isAbsolute());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Is Absolute: "+file.isAbsolute());
    file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file2.txt");
    System.out.println("File Is Absolute: "+file.isAbsolute());
  }

  public void isHidden(){
    System.out.println("\nIs Hidden");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Is Hidden: "+file.isHidden());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Is Hidden: "+file.isHidden());
    file = new File("E:\\$RECYCLE.BIN");
    System.out.println("File Is Hidden: "+file.isHidden());
    file = new File("E:\\System Volume Information");
    System.out.println("File Is Hidden: "+file.isHidden());
  }

  public void lastModified(){
    System.out.println("\nLast Modified");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Last Modified: "+file.lastModified());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Last Modified: "+file.lastModified());
  }

  public static void main(String[] args){
    File_Information ob = new File_Information();
    ob.getName();
    ob.getParent();
    ob.getParentFile();
    ob.getPath();
    ob.getAbsolutePath();
    ob.getAbsoluteFile();
    try{
      ob.getCanonicalPath();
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
      ob.getCanonicalFile();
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
    ob.length();
    ob.exists();
    ob.isFile();
    ob.isDirectory();
    ob.isAbsolute();
    ob.isHidden();
    ob.lastModified();
  }
}