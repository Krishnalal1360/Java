import java.util.Scanner;
public class While_hasNextBoolean {
  public static void main(String[] args) {
    //boolean bool;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNextBoolean()){
      System.out.println("Input: "+sc.nextBoolean());
    }
    sc.close();
  }
}
