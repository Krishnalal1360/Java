import java.util.Scanner;
import java.lang.Math;
public class Dice_Roll {
  public static void main(String[] args) {
    int n=0, v=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of times: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      v=((int)(Math.random()*6)+1);
      System.out.println("Dice Roll "+i+" : "+v);
    }
    sc.close();
  }
}