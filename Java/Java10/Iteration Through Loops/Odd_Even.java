import java.util.Scanner;
public class Odd_Even {
  public static void main(String[] args) {
    String st="Yes";
    int n;
    Scanner sc = new Scanner(System.in);
    while(st.equals("Yes")){
      System.out.println("Enter a number: ");
      n = sc.nextInt();
      if(n%2==0){
        System.out.println("n="+n+" is even!");
      }else{
        System.out.println("n="+n+" is odd!");
      }
      System.out.println("Enter Yes/No for continuation or termination: ");
      st=sc.next();
    }
    sc.close();
  }
}
