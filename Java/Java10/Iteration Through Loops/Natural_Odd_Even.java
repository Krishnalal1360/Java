import java.util.Scanner;
public class Natural_Odd_Even {
  public static void main(String[] args) {
    int n=0, s1=0, s2=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value for first n natural numbers: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      if(i%2!=0){
        s1+=i;
      }else{
        s2+=i;
      }
    }
    System.out.println("Sum of odd numbers: "+s1);
    System.out.println("Sum of even numbers: "+s2);
    sc.close();
  }
}