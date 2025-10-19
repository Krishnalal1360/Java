import java.util.Scanner;
public class Scanner_has {
  public static void main(String[] args) {
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a Token: ");
    st = sc.next();
    System.out.println("After "+st+" token enter another token for verification!");
    if(sc.hasNextBoolean() == true){
      System.out.println("It's a boolean token!");
      System.out.println(sc.nextBoolean());
    }else if(sc.hasNextByte() == true){
      System.out.println("It's a byte token!");
      System.out.println(sc.nextByte());
    }else if(sc.hasNextShort() == true){
      System.out.println("It's a short token!");
      System.out.println(sc.nextShort());
    }else if(sc.hasNextInt() == true){
      System.out.println("It's a integer token!");
      System.out.println(sc.nextInt());
    }else if(sc.hasNextLong() == true){
      System.out.println("It's a long token!");
      System.out.println(sc.nextLong());
    }else if(sc.hasNextFloat() == true){
      System.out.println("It's a float token!");
      System.out.println(sc.nextFloat());
    }else if(sc.hasNextDouble() == true){
      System.out.println("It's a double token!");
      System.out.println(sc.nextDouble());
    }else if(sc.hasNextLine() == true){
      System.out.println("It's a string token!");
      System.out.println(sc.nextLine());
    }else{
      System.out.println("It's a character token!");
      System.out.println(sc.next().charAt(0));
    }
    sc.close();
  }
}