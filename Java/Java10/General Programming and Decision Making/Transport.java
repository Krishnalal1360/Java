import java.util.Scanner;
public class Transport {
  public static void main(String[] args) {
    char c='\u0000';
    int w=0;
    double p=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter K for Kolkata");
    System.out.println("Enter D for Delhi");
    System.out.println("Enter M for Mumbai");
    System.out.println("Enter C for Chennai");
    System.out.println("Enter your choice: ");
    c = sc.next().charAt(0);
    System.out.println("Enter weight of parcel in kg: ");
    w = sc.nextInt();
    switch(c){
      case 'K':
                if(w <= 100){
                  p=45.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }else{
                  p=75.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }
                break;
      case 'D':
                if(w <= 100){
                  p=90.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }else{
                  p=125.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }
                break;
      case 'M':
                if(w <= 100){
                  p=65.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }else{
                  p=95.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }
                break;
      case 'C':
                if(w <= 100){
                  p=75.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }else{
                  p=115.0*w;
                  System.out.println("Cost of parcel: Rs."+p);
                }
                break;
      default:
                System.out.println("Invalid choice");
    }
    sc.close();
  }
}
