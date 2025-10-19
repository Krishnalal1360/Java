import java.util.Scanner;
import java.lang.Math;
public class Head_Tail {
  public static void main(String[] args) {
    short n, t, hc=0, tc=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter value of n to toss coin how many times: ");
    n = sc.nextShort();
    for(int i=1;i<=n;i++){
      t = (short)(Math.random()*2);
      if(t==1){
        hc=(short)(hc+1);
      }else{
        tc=(short)(tc+1);
      }
    }
    System.out.println("Number of heads: "+hc);
    System.out.println("Number of tails: "+tc);
    sc.close();
  }
}
