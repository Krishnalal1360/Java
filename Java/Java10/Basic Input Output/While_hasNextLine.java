import java.util.Scanner;
public class While_hasNextLine {
  public static void main(String[] args) {
    //String st;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNextLine()){
      System.out.println("Input: "+sc.nextLine());
    }
    sc.close();
  }
}
