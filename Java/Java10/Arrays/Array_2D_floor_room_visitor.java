import java.util.Scanner;
public class Array_2D_floor_room_visitor {
  public static void main(String[] args) {
    int f=0;
    String s="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of Floor: ");
    int n = sc.nextInt();
    System.out.println("Enter number of Room for each Floor: ");
    int m = sc.nextInt();
    String ar[][] = new String[n][m];

    System.out.println("\nEnter Visitor Names");
    sc.nextLine();
    for(int i=0;i<ar.length;i++){
      System.out.println("Floor Number "+i);
      for(int j=0;j<ar[i].length;j++){
        System.out.println("Room Number "+i+j);
        ar[i][j] = sc.nextLine();
      }
      System.out.println();
    }

    System.out.println("\nVisitor Names: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("Floor Number "+i);
      for(int j=0;j<ar[i].length;j++){
        System.out.println("Room Number "+i+j);
        System.out.println("Visitor: "+ar[i][j]);
      }
      System.out.println();
    }

    System.out.println("\nEnter Visitor Name to search: ");
    s = sc.nextLine();
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        if(ar[i][j].equals(s)){
          System.out.println("\nVisitor "+s+" is searched successfully!");
          System.out.println("Floor number "+i+", Room number "+i+j);
          f = 1;
          break;
        }
      }
    }

    if(f == 0){
      System.out.println("\nVisitor "+s+" is not found!");
    }
    sc.close();
  }
}