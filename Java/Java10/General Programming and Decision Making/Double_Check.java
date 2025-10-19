public class Double_Check {
  public static void main(String[] args) {
    double a=6.0d, b=5.0d;
    System.out.println(a/b);
    System.out.println(a%b);
    int c = (int)(a/b);
    System.out.println(c);
  }
}
