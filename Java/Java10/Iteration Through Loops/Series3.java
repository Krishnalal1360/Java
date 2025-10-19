import java.util.Scanner;
public class Series3 {
  public static void main(String[] args) {
    int n;
    float s=0.0f, s1=0.0f, s2=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      if(i%2!=0){
        s1+=((i)/(i+1.0));
      }else{
        s2+=-((i)/(i+1.0));
      }
    }
    s=s1+s2;
    System.out.println("sum="+s);
    sc.close();
  }
}
