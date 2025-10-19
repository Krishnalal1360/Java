import java.util.Scanner;
public class Ticket_Fare {
  public static void main(String[] args) {
    int n=0, a=0, c1=0, c2=0, c3=0, t=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n for total number of passengers: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      System.out.println("Enter age: ");
      a = sc.nextInt();
      if(a<5){
        t=0;
        System.out.println("Ticket Price: Rs."+t);
        c1=c1+1;
      }else if(a>=5 && a<18){
        t=3;
        System.out.println("Ticket Price: Rs."+t);
        c2=c2+1;
      }else{
        t=5;
        System.out.println("Ticket Price: Rs."+t);
        c3=c3+1;
      }
    }
    System.out.println("Total number of children: "+c1);
    System.out.println("Total number of teenagers: "+c2);
    System.out.println("Total number of adults: "+c3);
    sc.close();
  }
}