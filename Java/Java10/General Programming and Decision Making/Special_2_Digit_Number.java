import java.util.Scanner;
public class Special_2_Digit_Number {
  public static void main(String[] args) {
    int n=0, rem=0, sum=0, prod=1, dup=0;
    String s="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a 2-digit number: ");
    n = sc.nextInt();
    s=Integer.toString(n);
    dup=n;
    if(s.length()==2){
      System.out.println("You can proceed!");
      while(dup>0){
        rem=dup%10;
        sum=sum+rem;
        prod=prod*rem;
        dup=dup/10;
      }
      System.out.println("Sum of digits: "+sum);
      System.out.println("Product of digits: "+prod);
      sum=sum+prod;
      if(sum==n){
        System.out.println("Special 2 digit number!!");
      }else{
        System.out.println("Not a special 2 digit number!!");
      }
    }else{
      System.out.println("Enter 2 digit number!!");
    }
    sc.close();
  }
}
