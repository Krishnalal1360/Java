import java.util.Scanner;
public class electricBill {

  static private float bill(int u){
    float a=0.0f;
    if(u <= 100){
      a = (float)(u*1.25);
    }else if((u > 100) && (u <= 200)){
      a = (float)((100*1.25)+((u-100)*1.50));
    }else{
      a = (float)((100*1.25)+(100*1.50)+((u-200)*1.80));
    }
    return a;
  }

  public static void main(String[] args) {
    String st1="", st2="";
    int u=0;
    float a=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Consumer Number: ");
    st1 = sc.next();
    sc.nextLine();
    System.out.println("\nEnter Consumer Name: ");
    st2 = sc.nextLine();
    System.out.println("\nEnter number of units consumed: ");
    u = sc.nextInt();
    a = bill(u);
    System.out.println("\nElectricity Bill");
    System.out.println("Consumer Number: "+st1);
    System.out.println("Consumer Name: "+st2);
    System.out.println("Units Consumed: "+u);
    System.out.println("Bill Amount: Rs."+a);
    sc.close();
  }
}