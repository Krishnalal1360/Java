import java.util.Scanner;
public class squareDraw_rectangleDraw {

  static private void Draw(int s, char c){
    System.out.println("\nSide: "+s);
    System.out.println("Character: "+c);
    System.out.println("\nSquare shape: ");
    for(int i=1;i<=s;i++){
      for(int j=1;j<=s;j++){
        System.out.print(c+" ");
      }
      System.out.println();
    }
  }

  static private void Draw(int l, int b, char c){
    System.out.println("\nLength: "+l);
    System.out.println("Breadth: "+b);
    System.out.println("Character: "+c);
    System.out.println("\nRectangle shape: ");
    for(int i=1;i<=b;i++){
      for(int j=1;j<=l;j++){
        System.out.print(c+" ");
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nSquare");
    System.out.println("Enter side: ");
    int s = sc.nextInt();
    System.out.println("Enter any character: ");
    char c = sc.next().charAt(0);
    Draw(s, c);
    System.out.println("\nRectangle");
    System.out.println("Enter length: ");
    int l = sc.nextInt();
    System.out.println("Enter breadth: ");
    int b = sc.nextInt();
    System.out.println("Enter any character: ");
    c = sc.next().charAt(0);
    Draw(l, b, c);
    sc.close();
  }
}