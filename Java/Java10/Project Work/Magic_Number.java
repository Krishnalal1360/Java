import java.util.Scanner;
import java.lang.String;
import java.lang.Integer;

public class Magic_Number {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    String st = Integer.toString(n);
    int sum = 0;
    while(st.length() != 1){
      for(int i=0;i<st.length();i++){
        sum = sum+Integer.parseInt(Character.toString(st.charAt(i)));
      }
      st = Integer.toString(sum);
      sum = 0;
    }
    if(st.equals("1")){
      System.out.println("\nNumber "+n+" is magic!");
    }else{
      System.out.println("\nNumber "+n+" is not magic!");
    }
    sc.close();
  }
}