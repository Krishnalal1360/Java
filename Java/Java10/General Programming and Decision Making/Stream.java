import java.util.Scanner;
public class Stream {
  public static void main(String[] args) {
    double e, m, p, c, cs, b, s=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter marks in English: ");
    e=sc.nextDouble();
    System.out.println("Enter marks in Maths: ");
    m=sc.nextDouble();
    System.out.println("Enter marks in Physics: ");
    p=sc.nextDouble();
    System.out.println("Enter marks in Chemistry: ");
    c=sc.nextDouble();
    System.out.println("Enter marks in Computer Science: ");
    cs=sc.nextDouble();
    System.out.println("Enter marks in Biology: ");
    b=sc.nextDouble();
    s=(p+c+cs+b)/4.0;
    System.out.println("Average Science:"+s);
    if(((e+s+m)/3.0)>=80.0){
      System.out.println("Pure Science!");
    }else if(((e+s)/2.0)>=80.0 && m>=60.0){
      System.out.println("Bio Science");
    }else if(((e+s+m)/3.0)>=60.0){
      System.out.println("Commerce");
    }else{
      System.out.println("Arts");
    }
    sc.close();
  }
}
