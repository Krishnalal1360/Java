import java.lang.Math;
public class Series9 {
  public static void main(String[] args) {
    int i1=0, i2=0, c1=0, c2=1;
    for(int i=1;i<=10;i++){
      if(i%2!=0){
        System.out.print(c1+" ");
        i1=i1+1;
        c1=c1+(int)(Math.pow(2,i1));
      }else{
        System.out.print(c2+" ");
        i2=i2+1;
        c2=c2+(int)(Math.pow(2, i2));
      }
    }
  }
}