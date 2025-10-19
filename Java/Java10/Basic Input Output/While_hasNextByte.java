import java.util.Scanner;
public class While_hasNextByte {
  public static void main(String[] args) {
    //byte b;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNextByte()){
      System.out.println("Input: "+sc.nextByte());
    }
    sc.close();
  }
}
