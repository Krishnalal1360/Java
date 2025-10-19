import java.util.Scanner;
public class Array_floorRoom_nameSearch {
  public static void main(String[] args) {
    int k=0, f=0; 
    String n="";

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter number of customer: ");
    int nc = sc.nextInt();
    String c[] = new String[nc];

    System.out.println("\nEnter number of floor: ");
    int nf = sc.nextInt();
    System.out.println("Enter number of room for each floor: ");
    int nr = sc.nextInt();
    String h[][] = new String[nf][nr];

    System.out.println("\nEnter Customer Full Name: ");
    sc.nextLine();
    for(int i=0;i<c.length;i++){
      c[i] = sc.nextLine();
    }
    System.out.println("\nCustomer Names: ");
    for(int i=0;i<c.length;i++){
      System.out.println("c["+i+"]="+c[i]);
    }

    for(int i=0;i<h.length;i++){
      for(int j=0;j<h[i].length;j++){
        if(k == nc){
          System.out.println("Rooms booked by all customers!");
          System.out.println("Number of rooms left to book: "+((nf*nr)-nc));
          break;
        }
        h[i][j] = c[k];
        k = k+1;
      }
      if(k == nc){
        break;
      }
    }

    if(k != nc){
      System.out.println("\nLast "+(nc-k)+" customer can't book because of no rooms left!!");
    }

    System.out.println("\nEnter customer name to search: ");
    n = sc.nextLine();
    k = 0;
    for(int i=0;i<h.length;i++){
      for(int j=0;j<h[i].length;j++){
        if(k == nc){
          System.out.println("Customer "+n+" is not found!!");
          f = 1;
          break;
        }
        if(h[i][j].equals(n)){
          System.out.println("Customer "+n+" is found at floor "+i+" and room number "+j);
          f = 1;
          break;
        }
        k = k+1;
      }
      if(k == nc){
        break;
      }
    }
    if(f == 0){
      System.out.println("\nCustomer "+n+" is not found!");
    }
    sc.close();
  }
}