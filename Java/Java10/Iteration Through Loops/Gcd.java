import java.util.Scanner;
public class Gcd {
  public static void main(String[] args) {
    int a, b, i, gcd=0;
    String st="Yes";
    Scanner sc = new Scanner(System.in);
    while(st.equals("Yes")){
      System.out.println("Enter first number: ");
      a = sc.nextInt();
      System.out.println("Enter second number: ");
      b = sc.nextInt();
      if(a<b){
        for(i=2;i<=a;i++){
          if(a%i==0 && b%i==0){
            gcd=i;
            System.out.println("GCD of a="+a+" and b="+b+" is "+gcd);
            break;
          }
        }
        if(gcd==0){
          if((a%2==0 && b%2!=0)||(a%2!=0 && b%2==0)||(a%2!=0 && b%2!=0)){
            System.out.println("GCD of a="+a+" and b="+b+" is 1");
          }
          //System.out.println("GCD of a="+a+" and b="+b+" is 1");
        }
      }else{
        System.out.println("First number must be less than or equal to Second number!");
      }
    System.out.println("Enter Yes/No for continuation/termination: ");
    st=sc.next();
    }
    sc.close();
  }
}