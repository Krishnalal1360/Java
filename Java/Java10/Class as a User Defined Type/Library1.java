import java.util.Scanner;
public class Library1 {

  private String n="";
  private int p=0, d=0;
  private double f=0.0d;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter name of the book: ");
    n = sc.nextLine();
    System.out.println("Enter price of the book: ");
    p = sc.nextInt();
    System.out.println("Enter number of days late: ");
    d = sc.nextInt();
  }

  private void cal(){
    if(d <= 7){
      f = 0.25*d;
    }else if((d > 7) && (d <= 15)){
      f = (0.25*7)+((d-7)*0.40);
    }else if((d > 15) && (d <= 30)){
      f = (0.25*7)+(0.40*8)+((d-15)*0.60);
    }else{
      f = (0.25*7)+(0.40*8)+(0.80*15)+((d-30)*0.80);
    }
  }

  private void display(){
    System.out.println("\nName of the book: "+n);
    System.out.println("Price of the book: Rs."+p);
    System.out.println("Number of days late: "+d);
    System.out.println("Fine: Rs."+f);
  }

  public static void main(String[] args) {
    Library1 ob1 = new Library1();
    ob1.input();
    ob1.cal();
    ob1.display();
    Library1 ob2 = new Library1();
    ob2.input();
    ob2.cal();
    ob2.display();
    Library1 ob3 = new Library1();
    ob3.input();
    ob3.cal();
    ob3.display();
    Library1 ob4 = new Library1();
    ob4.input();
    ob4.cal();
    ob4.display();
  }
}