import java.util.Scanner;
public class Stock {

  static private String t="", a="", p="";
  static private int nc=0;

  private void getData(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter title of the book: ");
    t = sc.nextLine();
    System.out.println("Enter author of the book: ");
    a = sc.nextLine();
    System.out.println("Enter publisher of the book: ");
    p = sc.nextLine();
    System.out.println("Enter total number of copies: ");
    nc = sc.nextInt();
    //sc.close();
  }

  private void purchase(int n){
    System.out.println("\nTotal number of copies: "+nc);
    System.out.println("Number of copies needed: "+n);
    if(n > nc){
      System.out.println("Only "+nc+" copies available in the stock!");
    }else{
      System.out.println("Copies left in the stock is "+(nc-n));
    }
  }

  private void display(){
    System.out.println("\nTitle: "+t);
    System.out.println("Author: "+a);
    System.out.println("Publisher: "+p);
  }
  
  public static void main(String[] args) {
    int n=0;
    Scanner sc = new Scanner(System.in);
    Stock ob1 = new Stock();
    ob1.getData();
    System.out.println("\nEnter number of copies needed: ");
    n = sc.nextInt();
    ob1.purchase(n);
    ob1.display();
    sc.close();
  }
}