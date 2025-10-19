import java.util.Scanner;
public class Static_nonStatic {

  final static private String st1="Static";
  final private String st2="Non-Static";

  static private void staticMethod(){
    System.out.println("st1="+st1);
    //System.out.println("st2="+st2);
  }

  private void nonStaticMethod(){
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Static_nonStatic ob = new Static_nonStatic();
    Static_nonStatic.staticMethod();
    ob.nonStaticMethod();
    sc.close();
  }
}