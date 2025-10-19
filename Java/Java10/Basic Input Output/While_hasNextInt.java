import java.util.Scanner;
public class While_hasNextInt {
  public static void main(String[] args) {
    //int i;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNextInt()){
      System.out.println("Input: "+sc.nextInt());
    }
    sc.close();
  }
}
