import java.util.Scanner;
public class Scanner_buzz_factorsExceptNumberItself {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter A for Buzz!");
    System.out.println("Enter B for Factors!");
    System.out.println("Enter your choice: ");
    char c = sc.next().charAt(0);

    switch(c){
      case 'A':
      System.out.println("\nEnter a number: ");
      int num = sc.nextInt();
      if((num%7 == 0) || (num%10 == 7)){
        System.out.println("Number "+num+" is Buzz!");
      }else{
        System.out.println("Number "+num+" is not Buzz!");
      }
      break;

      case 'B':
      System.out.println("\nEnter a number: ");
      int n = sc.nextInt();
      if(n == 1){
        System.out.println("\n1 cannot be the factor of itself as it violates the condition!");
      }else{
        int f=0;
        for(int i=1;i<n;i++){
          f = 0;
          if(n%i == 0){
            f = 1;
          }
          if(f == 1){
          System.out.println(i+" is factor of "+n);
          }
        }   
      }
      break;

      default: 
      System.out.println("\nInvalid Choice!");
    }
    sc.close();
  }
}