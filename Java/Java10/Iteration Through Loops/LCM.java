import java.util.Scanner;
public class LCM {
  public static void main(String[] args) {
    int a=0, b=0, hcf=1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number: ");
    a = sc.nextInt();
    System.out.println("Enter second number: ");
    b = sc.nextInt();
    if(a<=0 || b<=0 || a>=b){
      System.out.println("Invalid input!");
      System.out.println("First number must be less than Second number!");
      System.out.println("Both must be greater than or equal to 0!");
    }else{
      for(int i=2;i<=a/2;i++){
        if(a%i==0 && b%i==0){
          hcf=i;
          break;
        }
      }
      System.out.println("First number="+a);
      System.out.println("Second number="+b);
      System.out.println("HCF="+hcf);
      System.out.println("LCM="+((a*b)/hcf));
    }
    sc.close();
  }
}
