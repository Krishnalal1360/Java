import java.io.File;

public class File_Permission{
  
  public void canRead(){
    System.out.println("\nCan Read");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Can Read: "+file.canRead());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Can Read: "+file.canRead());
  }

  public void canWrite(){
    System.out.println("\nCan Write");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Can Write: "+file.canWrite());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Can Write: "+file.canWrite());
  }

  public void canExecute(){
    System.out.println("\nCan Execute");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    System.out.println("File Can Execute: "+file.canExecute());
    file = new File("File_Handling\\file2.txt");
    System.out.println("File Can Execute: "+file.canExecute());
  }

  public void setReadable(boolean readable){
    System.out.println("\nSet Readable");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    if(file.setReadable(readable) == false){
      System.out.println("Permission to Read: "+readable);
      System.out.println("File Readable: "+file.canRead());
    }
    if(file.setReadable(readable) == true){
      System.out.println("Permission to Read: "+readable);
      System.out.println("File Readable: "+file.canRead());
    }
  }

  public void setWritable(boolean writable){
    System.out.println("\nSet Writable");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    if(file.setWritable(writable) == false){
      System.out.println("Permission to Write: "+writable);
      System.out.println("File Writable: "+file.canWrite());
    }
    if(file.setWritable(writable) == true){
      System.out.println("Permission to Write: "+writable);
      System.out.println("File Writable: "+file.canWrite());
    }
  }

  public void setReadable(boolean readable, boolean owner){
    System.out.println("\nSet Readable");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    if(file.setReadable(readable, owner) == false){
      System.out.println("Permission to Read: "+readable);
      System.out.println("Permission only for Owner: "+owner);
      System.out.println("File Readable: "+file.canRead());
    }
    if(file.setReadable(readable, owner) == true){
      System.out.println("Permission to Read: "+readable);
      System.out.println("Permission only for Owner: "+owner);
      System.out.println("File Readable: "+file.canRead());
    }
  }

  public void setWritable(boolean writable, boolean owner){
    System.out.println("\nSet Writable");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    if(file.setReadable(writable, owner) == false){
      System.out.println("Permission to Write: "+writable);
      System.out.println("Permission only for Owner: "+owner);
      System.out.println("File Writable: "+file.canRead());
    }
    if(file.setReadable(writable, owner) == true){
      System.out.println("Permission to Read: "+writable);
      System.out.println("Permission only for Owner: "+owner);
      System.out.println("File Writable: "+file.canRead());
    }
  }

  public void setExecutable(boolean executable){
    System.out.println("\nSet Executable");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    if(file.setExecutable(executable) == false){
      System.out.println("Permission to Execute: "+executable);
      System.out.println("File Executable: "+file.canExecute());
    }
    if(file.setExecutable(executable) == true){
      System.out.println("Permission to Execute: "+executable);
      System.out.println("File Executable: "+file.canExecute());
    }
  }

  public void setExecutable(boolean executable, boolean owner){
    System.out.println("\nSet Executable");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    if(file.setExecutable(executable, owner) == false){
      System.out.println("Permission to Execute: "+executable);
      System.out.println("Permission only for Owner: "+owner);
      System.out.println("File Executable: "+file.canExecute());
    }
    if(file.setExecutable(executable, owner) == true){
      System.out.println("Permission to Execute: "+executable);
      System.out.println("Permission only for Owner: "+owner);
      System.out.println("File Executable: "+file.canExecute());
    }
  }

  public void setReadOnly(){
    System.out.println("\nSet Read Only");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\file1.txt");
    if(file.setReadOnly() == true){
      System.out.println("File Read Only: "+true);
      System.out.println("File Readable: "+file.canRead());
      System.out.println("File Writable: "+file.canWrite());
    }
  }

  public void renameTo(){
    System.out.println("\nRename To");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\Text_File1.txt");
    File file1 = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\FileText1.txt");
    if(file.renameTo(file1) == true){
      System.out.println("File Renamed to: "+file1.getName());
    }
  }

  public static void main(String[] args){
    File_Permission ob = new File_Permission();
    ob.canRead();
    ob.canWrite();
    ob.canExecute();
    ob.setReadable(false);
    ob.setReadable(true);
    ob.setWritable(false);
    ob.setWritable(true);
    ob.setReadable(false, false);
    ob.setReadable(false, true);
    ob.setReadable(true, false);
    ob.setReadable(true, true);
    ob.setWritable(false, false);
    ob.setWritable(false, true);
    ob.setWritable(true, false);
    ob.setWritable(true, true);
    ob.setExecutable(false);
    ob.setExecutable(true);
    ob.setExecutable(false, false);
    ob.setExecutable(false, true);
    ob.setExecutable(true, false);
    ob.setExecutable(true, true);
    ob.setReadOnly();
    ob.renameTo();
  }
}