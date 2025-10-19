import java.util.Scanner;
public class Prime {
  public static void main(String[] args) {
    String st="Y";
    int n, c=0;
    Scanner sc = new Scanner(System.in);
    while(st.equals("Y")){
      System.out.println("Enter a number: ");
      n = sc.nextInt();
      for(int i=2;i<=n/2;i++){
        if(n%i==0){
          c=c+1;
        }
      }
      if(c==0){
        System.out.println("n="+n+" is prime");
      }else{
        System.out.println("n="+n+" is not prime");
      }
      System.out.println("Enter Y/N for continuation/termination: ");
      st=sc.next();
    }
    sc.close();
  }
}