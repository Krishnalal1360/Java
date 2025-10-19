import java.util.Scanner;
public class While_hasNext {
  public static void main(String[] args) {
    //String st;
    Scanner sc = new Scanner(System.in);
    while(sc.hasNext()){
      System.out.println("Input: "+sc.next());
    }
    sc.close();
  }
}
