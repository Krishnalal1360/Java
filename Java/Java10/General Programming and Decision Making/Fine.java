import java.util.Scanner;
public class Fine {
  public static void main(String[] args) {
    int n;
    double f=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter of days lated: ");
    n=sc.nextInt();
    if(n>0 && n<=5){
      f = 0.40*n;
    }else if(n>5 && n<=10){
      f = 0.65*n;
    }else if(n>10){
      f = 0.80*n;
    }else{
      System.out.println("Invalid input");
    }
    System.out.println("Fine: Rs."+f);
    sc.close();
  }
}
