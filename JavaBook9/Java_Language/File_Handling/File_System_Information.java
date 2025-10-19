import java.io.File;

public class File_System_Information{
  
  public void listRoots(){
    System.out.println("\nList Roots");
    File ar[] = File.listRoots();
    for(File i: ar){
      System.out.println(i);
    }
  }

  public void getTotalSpace(){
    double gb = 0.0d;
    System.out.println("\nGet Total Space");
    File ar[] = File.listRoots();
    for(File i: ar){
      System.out.println("Root: "+i+"\nTotal Space: "+i.getTotalSpace()+" Bytes");
      gb = i.getTotalSpace()/(1024*1024*1024);
      System.out.println("Total Space: "+gb+" GB");
    }
  }

  public void getFreeSpace(){
    double gb = 0.0d;
    System.out.println("\nGet Free Space");
    File ar[] = File.listRoots();
    for(File i: ar){
      System.out.println("Root: "+i+"\nFree Space: "+i.getFreeSpace());
      gb = i.getFreeSpace()/(1024*1024*1024);
      System.out.println("Free Space: "+gb+" GB");
    }
  }

  public void getUsableSpace(){
    double gb = 0.0d;
    System.out.println("\nGet Usable Space");
    File ar[] = File.listRoots();
    for(File i: ar){
      System.out.println("Root: "+i+"\nUsable Space: "+i.getUsableSpace());
      gb = i.getUsableSpace()/(1024*1024*1024);
      System.out.println("Usable Space: "+gb+" GB");
    }
  }

  public static void main(String[] args){
    File_System_Information ob = new File_System_Information();
    ob.listRoots();
    ob.getTotalSpace();
    ob.getFreeSpace();
    ob.getUsableSpace();
  }
}
