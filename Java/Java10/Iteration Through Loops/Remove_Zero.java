import java.util.Scanner;
public class Remove_Zero {
  public static void main(String[] args) {
    int n=0, d=0, r=0, rev=0, rev1=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    System.out.println("Original number: "+n);
    d=n;
    while(d>0){
      r=d%10;
      if(r!=0){
        rev=rev*10+r;
      }
      d=d/10;
    }
    System.out.println("Number after removing zeros but in reverse order: "+rev);
    d=rev;
    while(d>0){
      r=d%10;
      rev1=rev1*10+r;
      d=d/10;
    }
    System.out.println("Number after removing zeros in the correct order: "+rev1);
    sc.close();
  }
}