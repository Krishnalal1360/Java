import java.util.Scanner;
public class dayNumber {

  static private void Day(int n){
    switch(n){
      case 1:
        System.out.println("\nIt is Monday!");
        break;
      case 2:
        System.out.println("\nIt is Tuesday!");
        break;
      case 3:
        System.out.println("\nIt is Wednesday!");
        break;
      case 4:
        System.out.println("\nIt is Thursday!");
        break;
      case 5:
        System.out.println("\nIt is Friday!");
        break;
      case 6:
        System.out.println("\nIt is Saturday!");
        break;
      case 7:
        System.out.println("\nIt is Sunday!");
        break;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number(1 - 7): ");
    int n = sc.nextInt();
    if((n < 1) || (n > 7)){
      System.out.println("\nInvalid Day Number!");
    }else{
      Day(n);
    }
    sc.close();
  }
}