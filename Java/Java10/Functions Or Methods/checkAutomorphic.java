import java.util.Scanner;
import java.lang.String;
import java.lang.Integer;
import java.lang.Math;
public class checkAutomorphic {

  static private boolean check(int n){
    int sq=0, l=0, ld=0;
    String st="";
    st = Integer.toString(n);
    l = st.length();
    sq = n*n;
    ld = (sq)%((int)(Math.pow(10,l)));
    if(n == ld){
      return true;
    }else{
      return false;
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    boolean r = check(n);
    if(r == true){
      System.out.println("Number "+n+" is Automorphic!");
    }else{
      System.out.println("Number "+n+" is not Automorphic!");
    }
    sc.close();
  }
}