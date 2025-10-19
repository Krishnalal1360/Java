import java.util.Scanner;
public class ISBN1 {
  public static void main(String[] args) {
    int n, d, r=0, s=0;
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter ISBN number: ");
    n = sc.nextInt();
    st=Integer.toString(n);
    if(st.length()==10){
      d=n;
      for(int i=10;i>=1;i--){
        r=d%10;
        s+=r*i;
        d=d/10;
      }
      if(s%11==0){
        System.out.println("ISBN number="+n+" is valid!");
      }else{
        System.out.println("ISBN number="+n+" is not valid!");
      }
    }else{
      System.out.println("Enter 10-digit ISBN number!");
    }
    sc.close();
  }
}