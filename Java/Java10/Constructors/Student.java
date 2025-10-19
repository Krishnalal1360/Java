import java.util.Scanner;

public class Student {

  static private String n="";
  static private int a=0, m1=0, m2=0, m3=0, hm=0;
  static private double avg=0.0d;

  private Student(String n, int a, int m1, int m2, int m3){
    Student.n = n;
    Student.a = a;
    Student.m1 = m1;
    Student.m2 = m2;
    Student.m3 = m3;
  }

  private void compute(){
    avg = (m1+m2+m3)/3.0;
    if((m1 > m2) && (m1 > m3)){
      hm = m1;
    }else if((m2 > m1) && (m2 > m3)){
      hm = m2;
    }else if((m3 > m1) && (m3 > m2)){
      hm = m3;
    }
  }

  private void display(){
    System.out.println("\nName: "+n);
    System.out.println("Age: "+a);
    System.out.println("Average Marks: "+avg);
    System.out.println("Highest Marks: "+hm);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Name: ");
    n = sc.nextLine();
    System.out.println("Enter Age: ");
    a = sc.nextInt();
    System.out.println("Enter marks for Subject 1: ");
    m1 = sc.nextInt();
    System.out.println("Enter marks for Subject 2: ");
    m2 = sc.nextInt();
    System.out.println("Enter marks for Subject 3: ");
    m3 = sc.nextInt();
    Student ob1 = new Student(n, a, m1, m2, m3);
    ob1.compute();
    ob1.display();
    sc.close();
  }
}