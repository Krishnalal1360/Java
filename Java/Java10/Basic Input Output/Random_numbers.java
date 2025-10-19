import java.util.Scanner;
import java.lang.Math;
public class Random_numbers {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    System.out.println("\nEnter Lower Limit: ");
    int n = sc.nextInt();
    System.out.println("Enter Upper Limit: ");
    int m = sc.nextInt();

    int i=n, num=0, rn=0;
    while(i <= m){
      System.out.println("\nEnter a random number inclusive between "+n+" and "+m+": ");
      if(sc.hasNextInt() == true){
        num = sc.nextInt();
        if(num >= n && num <= m){
          System.out.println("Number: "+num);
        }else{
          System.out.println("Number: "+num+" is not in the range!");
          break;
        }
      }
      i = i+1;
    }

    System.out.println("\nEnter number of numbers: ");
    int l = sc.nextInt();

    for(i=0;i<=l;i++){
      rn = (int)(Math.random()*(m+1));
      System.out.println("Number: "+rn);
    }

    sc.close();

  }
}