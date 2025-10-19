import java.util.Scanner;
public class Honda {

  private int t=0, c=0;
  private double nc=0.0d;

  private void gettype(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEngine 1: Type 2 stroke");
    System.out.println("Engine 2: Type 4 stroke");
    System.out.println("Enter type of engine: ");
    t = sc.nextInt();
    System.out.println("Enter previous cost of Hero Honda: ");
    c = sc.nextInt();
  }

  private void find(){
    if(t == 2){
      nc = c+(0.10*c);
    }else if(t == 4){
      nc = c+(0.12*c);
    }
  }

  private void printcost(){
    System.out.println("\nHero Honda");
    System.out.println("Previous cost: "+c);
    System.out.println("Type of engine: "+t);
    System.out.println("New cost: "+nc);
  }

  public static void main(String[] args) {
    Honda ob1 = new Honda();
    ob1.gettype();
    ob1.find();
    ob1.printcost();
    Honda ob2 = new Honda();
    ob2.gettype();
    ob2.find();
    ob2.printcost();
  }
}