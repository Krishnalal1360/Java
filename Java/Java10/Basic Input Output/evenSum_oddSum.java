import java.util.Scanner;
import java.lang.Character;
import java.lang.Integer;
public class evenSum_oddSum {
  public static void main(String[] args) {

    int num=0, es=0, os=0;
    char c='0';

    Scanner sc = new Scanner(System.in);

    while(Character.isDigit(c)){
      System.out.println("Enter a number or non-numeric to terminate: ");
      c = sc.next().charAt(0);
      if(Character.isDigit(c) == false){
        break;
      }
      num = Integer.parseInt(Character.toString(c));
      if(num%2 == 0){
        es = es+num;
      }else{
        os = os+num;
      }
    }

    System.out.println("\nSum of even numbers: "+es);
    System.out.println("Sum of odd numbers: "+os);

    sc.close();
  }
}