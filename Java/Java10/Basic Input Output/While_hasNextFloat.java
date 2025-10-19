import java.util.Scanner;
public class While_hasNextFloat {
  public static void main(String[] args) {
    //float f;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNextFloat()){
      System.out.println("Input: "+sc.nextFloat());
    }
    sc.close();
  }
}
