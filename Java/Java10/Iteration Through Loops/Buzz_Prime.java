import java.util.Scanner;
public class Buzz_Prime {
  public static void main(String[] args) {
    int ch=0, n=0, c=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 1 for Buzz");
    System.out.println("Enter 2 for Prime");
    System.out.println("Enter your choice: ");
    ch = sc.nextInt();
    switch(ch){
      case 1: 
              System.out.println("Enter number: ");
              n = sc.nextInt();
              if(n%7==0 || n%10==7){
                System.out.println("n="+n+" is Buzz!");
              }else{
                System.out.println("n="+n+" is not Buzz!");
              }
              break;
      case 2:
              System.out.println("Enter number: ");
              n = sc.nextInt();
              if(n<2){
                System.out.println("n="+n+" is not Prime!");
              }else{
                for(int i=2;i<=n/2;i++){
                  if(n%i==0){
                    c=c+1;
                    break;
                  }
                }
                if(c==0){
                  System.out.println("n="+n+" is Prime!");
                }else{
                  System.out.println("n="+n+" is not Prime!");
                }
              }
              break;
      default:
              System.out.println("Invalid Choice");
    }
    sc.close();
  }
}
