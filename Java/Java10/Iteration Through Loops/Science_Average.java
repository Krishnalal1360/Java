import java.util.Scanner;
public class Science_Average {
  public static void main(String[] args) {
    int n=0, c1=0;
    float p=0.0f, c=0.0f, b=0.0f, s=0.0f, a=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of students: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      System.out.println("Enter Physics marks: ");
      p = sc.nextFloat();
      System.out.println("Enter Chemistry marks: ");
      c = sc.nextFloat();
      System.out.println("Enter Biology marks: ");
      b = sc.nextFloat();
      s=(float)(p+c+b);
      a=(float)(s/3);
      System.out.println("Physics: "+p);
      System.out.println("Chemistry: "+c);
      System.out.println("Biology: "+b);
      System.out.println("Total: "+s);
      System.out.println("Average: "+a);
      if(a>=90){
        c1=c1+1;
      }
    }
    System.out.println("Number of students with average above 90%: "+c1);
    sc.close();
  }
}
