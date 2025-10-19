import java.util.Scanner;
public class Menu1 {
  public static void main(String[] args) {
    int ch;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 1 for Composite number");
    System.out.println("Enter 2 for min and max digit from a number");
    System.out.println("Enter your choice: ");
    ch = sc.nextInt();
    switch(ch){
      case 1:
              int n, c=0;
              System.out.println("Enter number: ");
              n = sc.nextInt();
              for(int i=2;i<=n/2;i++){
                if(n%i==0){
                  c=c+1;
                }
              }
              if(c>0){
                System.out.println("n="+n+" is composite");
              }
              else{
                System.out.println("n="+" is not composite");
              }
              break;
      case 2:
              int min=0, max=0, d=0, r=0;
              System.out.println("Enter a number: ");
              n = sc.nextInt();
              min=n%10;
              d=n;
              while(d>0){
                r=d%10;
                if(r<min){
                  min=r;
                }
                d=d/10;
              }
              d=n;
              while(d>0){
                r=d%10;
                if(r>max){
                  max=r;
                }
                d=d/10;
              }
              System.out.println("Number="+n);
              System.out.println("Min digit="+min);
              System.out.println("Max digit="+max);
              break;
      default:
              System.out.println("Invalid choice");
    }
    sc.close();
  }
}
