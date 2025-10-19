import java.util.Scanner;
public class Menu {
  public static void main(String[] args) {
    int ch;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 1 to check Palindrome number");
    System.out.println("Enter 2 to check Perfect number");
    System.out.println("Enter your choice: ");
    ch = sc.nextInt();
    switch(ch) {
      case 1:
              int n, d, r=0, rev=0;
              System.out.println("Enter a number: ");
              n = sc.nextInt();
              d=n;
              while(d>0){
                r=d%10;
                rev=rev*10+r;
                d=d/10;
              }
              if(rev==n){
                System.out.println("n="+n+" is palindome!");
              }else{
                System.out.println("n="+n+" is not palindrome!");
              }
              break;
      case 2:
              int s=0;
              System.out.println("Enter a number: ");
              n = sc.nextInt();
              for(int i=1;i<n;i++){
                if(n%i==0){
                  s=s+i;
                }
              }
              if(s==n){
                System.out.println("n="+n+" is perfect number");
              }else{
                System.out.println("n="+n+" is not perfect number");
              }
              break;
      default:
        System.out.println("Invalid choice");
    }
    sc.close();
  }
}
