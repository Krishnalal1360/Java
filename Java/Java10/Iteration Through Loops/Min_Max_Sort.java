import java.util.Scanner;
public class Min_Max_Sort {
  public static void main(String[] args) {
    int n, min=0, max=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 10 sorted numbers");
    System.out.println("Enter number: ");
    n = sc.nextInt();
    max=min=n;
    for(int i=1;i<10;i++){
      System.out.println("Enter number: ");
      n = sc.nextInt();
      if(n<min){
        min=n;
      }else{
        max=n;
      }
    }
    System.out.println("Minimum number is "+min);
    System.out.println("Maximum number is "+max);
    sc.close();
  }
}
