import java.util.Scanner;
public class Sum {
  public static void main(String[] args) {
    int ch=1, n, s1=0, s2=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter signed numbers!");
    while(ch==1){
      System.out.println("Enter number: ");
      n = sc.nextInt();
      if(n>0){
        if(n%2==0){
          s1=s1+n;
        }
      }else if(n<0){
        if(n%2!=0){
          s2=s2+n;
        }
      }else{
        s1=s1+n;
      }
      System.out.println("Enter 1/0 for continuation/termination: ");
      ch = sc.nextInt();
    }
    System.out.println("Sum of positive even numbers is "+s1);
    System.out.println("Sum of negative odd numbers is "+s2);
    sc.close();
  }
}
