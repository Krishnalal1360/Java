import java.util.Scanner;
public class While_hasNextShort {
  public static void main(String[] args) {
    //short s;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNextShort()){
      System.out.println("Input: "+sc.nextShort());
    }
    sc.close();
  }
}
