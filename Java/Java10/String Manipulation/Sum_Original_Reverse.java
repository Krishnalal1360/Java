import java.util.Scanner;
import java.lang.Integer;
import java.lang.String;
public class Sum_Original_Reverse {
  public static void main(String[] args) {
    int n, n1;
    String s, rs="", s1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    s = Integer.toString(n);
    for(int i=s.length()-1;i>=0;i--){
      s1 = Character.toString(s.charAt(i));
      rs = rs.concat(s1);
    }
    System.out.println("Original number: "+s);
    System.out.println("Reversed number: "+rs);
    //System.out.println("Sum="+(s+rs));
    n = Integer.parseInt(s);
    n1 = Integer.parseInt(rs);
    System.out.println("Sum="+(n+n1));
    sc.close();
  }
}