import java.io.File;

public class Directory_Handling {
  
  public void listOfFilesFolders(){
    System.out.println("\nList Of Files and Folders");
    File file = new File("E:\\"); 
    String ar[] = file.list();
    System.out.println("\nList of Folders in E drive: ");
    for(String i: ar){
      System.out.println(i);
    }

    System.out.println("\nList of Files in File_Handling Folder of E drive: ");
    file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling");
    ar = file.list();
    for(String i: ar){
      System.out.println(i);
    }

    System.out.println("\nList of Folders in C drive: ");
    file = new File("C:\\");
    ar = file.list();
    for(String i: ar){
      System.out.println(i);
    }

    System.out.println("\nList of Files in MySQL Folder of D drive: ");
    file = new File("D:\\MySQL");
    ar = file.list();
    for(String i: ar){
      System.out.println(i);
    }
  }

  public void listOfFilterFilesFolders(){
    System.out.println("\nList Of Filter Files Folders");
    File folder = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling");
    String filterFile = "File_Creation_Deletion.java";
    String ar[] = folder.list();
    System.out.println("\nList of files in Folder File_Handling of E drive: ");
    for(String i: ar){
      System.out.println(i);
    }
    System.out.println("Filter File name: "+filterFile);
    int flag = 0;
    if(ar == null){
      System.out.println("Empty Folder!");
    }else{
      for(String i: ar){
        if(i.equals(filterFile) == true){
          System.out.println("Filter File name: "+filterFile+" exists!");
          flag = 1;
        }
      }
    }
    if(flag == 0){
      System.out.println("Filter File name: "+filterFile+" does not exists!!");
    }

    flag = 0;
    folder = new File("E:\\");
    String filterFolder = "Java";
    ar = folder.list();
    System.out.println("\nList of Folders in E drive: ");
    for(String i: ar){
      System.out.println(i);
    }
    System.out.println("Filter Folder name: "+filterFolder);
    if(ar == null){
      System.out.println("Empty Directory!");
    }else{
      for(String i: ar){
        if(i.equals(filterFolder) == true){
          System.out.println("Filter Folder name: "+filterFolder+" exists!");
          flag = 1;
        }
      }
    }
    if(flag == 0){
      System.out.println("Filter Folder name: "+filterFolder+" does not exists!!");
    }
  }

  public void listOfFilesFolders1(){
    System.out.println("\nList Of Files and Folders");
    File file = new File("E:\\"); 
    File ar[] = file.listFiles();
    System.out.println("\nList of Folders in E drive: ");
    for(File i: ar){
      System.out.println(i);
    }

    System.out.println("\nList of Files in File_Handling Folder of E drive: ");
    file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling");
    ar = file.listFiles();
    for(File i: ar){
      System.out.println(i);
    }

    System.out.println("\nList of Folders in C drive: ");
    file = new File("C:\\");
    ar = file.listFiles();
    for(File i: ar){
      System.out.println(i);
    }

    System.out.println("\nList of Files in MySQL Folder of D drive: ");
    file = new File("D:\\MySQL");
    ar = file.listFiles();
    for(File i: ar){
      System.out.println(i);
    }
  }

  public void listOfFilterFilesFolders1(){
    System.out.println("\nList Of Filter Files Folders");
    File folder = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling");
    File filterFile = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\File_Creation_Deletion.java");

    File ar[] = folder.listFiles();
    System.out.println("\nList of files in Folder File_Handling of E drive: ");
    for(File i: ar){
      System.out.println(i);
    }
    System.out.println("Filter File name: "+filterFile);
    int flag = 0;
    if(ar == null){
      System.out.println("Empty Folder!");
    }else{
      for(File i: ar){
        if(i.equals(filterFile) == true){
          System.out.println("Filter File name: "+filterFile+" exists!");
          flag = 1;
        }
      }
    }
    if(flag == 0){
      System.out.println("Filter File name: "+filterFile+" does not exists!!");
    }

    flag = 0;
    folder = new File("E:\\");
    File filterFolder = new File("E:\\Java");
    ar = folder.listFiles();
    System.out.println("\nList of Folders in E drive: ");
    for(File i: ar){
      System.out.println(i);
    }
    System.out.println("Filter Folder name: "+filterFolder);
    if(ar == null){
      System.out.println("Empty Directory!");
    }else{
      for(File i: ar){
        if(i.equals(filterFolder) == true){
          System.out.println("Filter Folder name: "+filterFolder+" exists!");
          flag = 1;
        }
      }
    }
    if(flag == 0){
      System.out.println("Filter Folder name: "+filterFolder+" does not exists!!");
    }
  }

  public void mkdir(){
    System.out.println("\nMkdir");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\MKDIR");
    if(file.mkdir() == true){
      System.out.println("Directory created!");
      System.out.println("Directory name: "+file.getName());
    }else{
      System.out.println("Directory already exists!!");
      System.out.println("Directory name: "+file.getName());
    }
  }

  public void mkdirs(){
    System.out.println("\nMkdirs");
    File file = new File("E:\\Java\\JavaBook9\\Java_Language\\File_Handling\\MKDIRS\\SUB_MKDIR1");
    if(file.mkdirs() == true){
      System.out.println("Directories created!");
      System.out.println("Directory name: "+file.getName());
    }else{
      System.out.println("Directories already exists!!");
      System.out.println("Directory name: "+file.getName());
    }
  }

  public static void main(String[] args){
    Directory_Handling ob = new Directory_Handling();
    ob.listOfFilesFolders();
    ob.listOfFilterFilesFolders();
    ob.listOfFilesFolders1();
    ob.listOfFilterFilesFolders1();
    ob.mkdir();
    ob.mkdirs();
  }
}