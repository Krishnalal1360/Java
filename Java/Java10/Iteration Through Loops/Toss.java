import java.lang.Math;
public class Toss {
  public static void main(String[] args) {
    int t, p1=0, p2=0;
    for(int i=1;i<=10;i++){
      t=(int)(Math.random()*2);
      if(t==1){
        p1=p1+1;
      }else{
        p2=p2+1;
      }
    }
    if(p1==p2){
      System.out.println("It's a draw!");
    }else if(p1>p2){
      System.out.println("Player1 won the toss!");
    }else{
      System.out.println("Player2 won the toss!");
    }
  }
}
