import java.util.Scanner;
public class While_hasNextDouble {
  public static void main(String[] args) {
    //double d;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNextDouble()){
      System.out.println("Input: "+sc.nextDouble());
    }
    sc.close();
  }
}
