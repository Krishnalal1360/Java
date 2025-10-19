import java.util.Scanner;
public class Sum_Num {
  public static void main(String[] args) {
    int n=0, s1=0, s2=0, s3=0, num=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value for list of numbers: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      System.out.println("Enter number: ");
      num = sc.nextInt();
      if(num>0){
        if(num%2!=0){
          s1=s1+num;
        }else{
          s2=s2+num;
        }
      }else{
        s3=s3+num;
      }
      System.out.println("Enter 1/0 for continuation/termination!");
      num = sc.nextInt();
      if(num==0){
        break;
      }
    }
    System.out.println("Sum of all positive odd numbers: "+s1);
    System.out.println("Sum of all positive even numbers: "+s2);
    System.out.println("Sum of all negative numbers: "+s3);
    sc.close();
  }
}