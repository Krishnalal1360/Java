import java.util.Scanner;
import java.lang.Math;
public class Grade {
  public static void main(String[] args) {
    float g;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter grade upto 2 correct decimal place: ");
    g=sc.nextFloat();
    System.out.println("Your grade: "+g);
    g=Math.round(g);
    System.out.println("Your rounded grade: "+g);
    if(g>=80){
      System.out.println("Distinction");
    }else if(g>=60 && g<80){
      System.out.println("First Division");
    }else if(g>=45 && g<60){
      System.out.println("Second Division");
    }else if(g>=40 && g<45){
      System.out.println("Pass");
    }else{
      System.out.println("No Grade!");
    }
    sc.close();
  }
}
