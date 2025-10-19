import java.util.Scanner;
public class Fibonacci_Check {
  public static void main(String[] args) {
    int n=0, a=0, b=1, num=0, c=0, flag=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of terms: ");
    n = sc.nextInt();
    System.out.println("Enter a number: ");
    num = sc.nextInt();
    if(n==1){
      System.out.println("Series: "+a);
      if(num==a){
        flag=1;
        System.out.println("Number="+num+" is present!");
      }
    }else if(n==2){
      System.out.println("Series: "+a+" "+b+" ");
      if(num==a || num==b){
        flag=1;
        System.out.println("Number="+num+" is present!");
      }
    }else{
      System.out.print("Series: "+a+" "+b+" ");
      for(int i=1;i<=n-2;i++){
        c=a+b;
        System.out.print(c+" ");
        if(num==c || num==a || num==b){
          flag=1;
          System.out.println("\nNumber="+num+" is present!");
          break;
        }
        a=b;
        b=c;
      }
    }
    if(flag==0){
      System.out.println("\nNumber="+num+" is not present!");
    }
    sc.close();
  }
}
