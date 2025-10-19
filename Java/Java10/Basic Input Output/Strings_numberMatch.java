import java.util.Scanner;
import java.io.PrintWriter;
import java.io.IOException;
import java.lang.String;
public class Strings_numberMatch {
  public static void main(String[] args) throws IOException{

    Scanner sc = new Scanner(System.in);

    PrintWriter pw = new PrintWriter(System.out, true);

    while(true){
      System.out.println("\nEnter string or full stop to terminate: ");
      if(sc.hasNextInt() == true){
        pw.println("You entered integer: "+sc.nextInt()+" ");
      }
      /*if(sc.hasNextDouble() == true){
        pw.println("You entered double: "+sc.nextDouble()+" ");
      }
      if(sc.hasNext() == true){
        pw.println("You entered string: "+sc.next()+" ");
      }*/
      if(sc.next().equals(".")){
        break;
      }
    }
    sc.close();
  }
}