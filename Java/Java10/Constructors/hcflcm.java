import java.util.Scanner;

public class hcflcm {

  static private int a, b;

  private hcflcm(int x, int y){
    hcflcm.a = x;
    hcflcm.b = y;
  }

  private void calculate(){
    int hcf=1, lcm=0;
    if(a < b){
      for(int i=2;i<=a;i++){
        if((a%i == 0) && (b%i == 0)){
          hcf = i;
        }
      }
    }else{
      for(int i=2;i<=b;i++){
        if((b%i == 0) && (a%i == 0)){
          hcf = i;
        }
      }
    }
    lcm = (a*b)/hcf;
    System.out.println("\nValue of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("HCF: "+hcf);
    System.out.println("LCM: "+lcm);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter value for a: ");
    a = sc.nextInt();
    System.out.println("Enter value for b: ");
    b = sc.nextInt();
    hcflcm ob1 = new hcflcm(a, b);
    ob1.calculate();
    sc.close();
  }
}