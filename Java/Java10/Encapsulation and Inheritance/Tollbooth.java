class car{

  private static int ncars, amount;

  public void goodcars(){
    ncars = ncars+1;
    amount = amount+5;
  }

  public void badcars(){
    ncars = ncars+1;
    amount = amount-5;
  }

  public void display(){
    System.out.println("\nNumber of cars: "+ncars);
    System.out.println("Amount: Rs."+amount);
  }

}


public class Tollbooth {
  public static void main(String[] args) {
    car ob1 = new car();
    ob1.goodcars();
    ob1.display();
    car ob2 = new car();
    ob2.goodcars();
    ob2.display();
    car ob3 = new car();
    ob3.badcars();
    ob3.display();
  }
}