import java.util.Scanner;
public class Increment {

  static private String nm="";
  static private double bp=0.0d;
  static private int a=0;
  private double in=0.0d, am=0.0d;


  private void getdata(String nm, double bp, int a){
    Increment.nm = nm;
    Increment.bp = bp;
    Increment.a = a;
  }

  private void calculate(){
    if(a <= 45){
      in = 0.10*bp;
    }else if((a > 45) && (a <= 55)){
      in = 0.15*bp;
    }else{
      in = 0.20*bp;
    }
    am = bp+in;
  }

  private void display(){
    System.out.println("\nName: "+nm);
    System.out.println("Basic Pay: Rs."+bp);
    System.out.println("Age: "+a);
    System.out.println("Increment: Rs."+in);
    System.out.println("Amount: Rs."+am);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of employees: ");
    int n = sc.nextInt();
    for(int i=1;i<=n;i++){
      sc.nextLine();
      System.out.println("\nEnter your name: ");
      nm = sc.nextLine();
      System.out.println("Enter basic pay: ");
      bp = sc.nextDouble();
      System.out.println("Enter age: ");
      a = sc.nextInt();
      Increment ob = new Increment();
      ob.getdata(nm, bp, a);
      ob.calculate();
      ob.display();
    }
    sc.close();
  }
}