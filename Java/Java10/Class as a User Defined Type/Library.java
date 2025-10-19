import java.util.Scanner;
public class Library {

  private int acc_num=0, days=0;
  private String title="", author="";
  private float fine=0.0f;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter accession number of book: ");
    acc_num = sc.nextInt();
    System.out.println("Enter title of book: ");
    sc.nextLine();
    title = sc.nextLine();
    System.out.println("Enter author of book: ");
    author = sc.nextLine();
  }

  private void compute(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of days late: ");
    days = sc.nextInt();
    fine = (float)(days*2.0);
  }

  private void display(){
    System.out.println("\nAccession number: "+acc_num);
    System.out.println("Title: "+title);
    System.out.println("Author: "+author);
    System.out.println("Fine: Rs."+fine);
  }

  public static void main(String[] args) {
    Library Library = new Library();
    Library.input();
    Library.compute();
    Library.display();
    Library ob1 = new Library();
    ob1.input();
    ob1.compute();
    ob1.display();
  }
}