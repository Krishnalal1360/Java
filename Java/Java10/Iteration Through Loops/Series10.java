import java.lang.Math;
public class Series10 {
  public static void main(String[] args) {
    int s=0;
    for(int i=1;i<=10;i++){
      s=(int)(Math.pow(i,2))-1;
      System.out.print(s+"\t");
    }
  }
}