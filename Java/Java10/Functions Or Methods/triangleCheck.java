import java.util.Scanner;
public class triangleCheck {

  static private String Triangle(int x, int y, int z){
    if((x == y) && (y == z) && (z == x)){
      return "Equilateral";
    }else if(((x == y) && (z != x) && (z != y)) || ((y == z) && (x != y) && (x != z)) || ((z == x) && (y != z) && (y != x))){
      return "Isosceles";
    }else if((x != y) && (y != z) && (z != x)){
      return "Scalene";
    }else{
      return "Invalid";
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter first side: ");
    int x = sc.nextInt();
    System.out.println("Enter second side: ");
    int y = sc.nextInt();
    System.out.println("Enter third side: ");
    int z = sc.nextInt();
    String st = Triangle(x, y, z);
    if(st.contains("Equilateral")){
      System.out.println("\nTriangle is Equilateral!");
    }else if(st.contains("Isosceles")){
      System.out.println("\nTriangle is Isosceles!");
    }else if(st.contains("Scalene")){
      System.out.println("\nTriangle is Scalene!");
    }else{
      System.out.println("\nTriangle is Invalid!");
    }
    sc.close();
  }
}