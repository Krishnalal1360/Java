import java.util.Scanner;
public class armstrongNumber {

  static private int Armstrong(int n){
    int scd=0, dup=n, r=0;
    while(dup > 0){
      r = dup%10;
      scd = scd+(r*r*r);
      dup = dup/10;
    }
    if(scd == n){
      return 1;
    }else{
      return 0;
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    int r = Armstrong(n);
    if(r == 1){
      System.out.println("\nNumber "+n+" is Armstrong!");
    }else{
      System.out.println("\nNumber "+n+" is not Armstrong!");
    }
    sc.close();
  }
}