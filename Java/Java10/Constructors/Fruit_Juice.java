import java.util.Scanner;

public class Fruit_Juice {

  private String f="", pt="", pc="";
  private int ps=0, pp=0;
  private double dp=0.0d, dc=0.0, amt=0.0d;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Pack Type: ");
    pt = sc.nextLine();
    System.out.println("Enter Flavour: ");
    f = sc.next();
    System.out.println("Enter Pack Size in ml: ");
    ps = sc.nextInt();
    System.out.println("Enter Product Code: ");
    pc = sc.next();
    System.out.println("Enter Product Price: ");
    pp = sc.nextInt();
    System.out.println("Enter Discount Percent: ");
    dp = sc.nextDouble();
    //sc.close();
  }

  private void discount(){
    dc = (dp*pp)/100.0;
    amt = pp-dc;
  }

  private void display(){
    System.out.println("\nPack Type: "+pt);
    System.out.println("Flavour: "+f);
    System.out.println("Pack Size: "+ps+" ml");
    System.out.println("Product Code: "+pc);
    System.out.println("Product Price: Rs."+pp);
    System.out.println("Discount Percent: "+dp+"%");
    System.out.println("Discount Cost: Rs."+dc);
    System.out.println("Amount to be Paid: Rs."+amt);
  }

  public static void main(String[] args) {
   Fruit_Juice ob1 = new Fruit_Juice();
   ob1.input();
   ob1.discount();
   ob1.display();
  }
}