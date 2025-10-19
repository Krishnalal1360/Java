import java.io.InputStreamReader;
//import java.io.DataInputStream;
import java.io.BufferedReader;
import java.io.IOException;
public class Try_Catch_Finally {
  public static void main(String[] args) throws IOException {
    int a, b;
    InputStreamReader read = new InputStreamReader(System.in);
    BufferedReader in = new BufferedReader(read);
    /*try{
      System.out.println("Enter a: ");
      a = Integer.parseInt(in.readLine());
      System.out.println("Enter b: ");
      b = Integer.parseInt(in.readLine());
      System.out.println("a="+a+" and b="+b);
    }catch(Exception e){
      System.out.println("Message: "+e.getMessage());
    }finally{
      System.out.println("Try-Catch Block Executed!");
    }*/
    System.out.println("Enter a: ");
    a = Integer.parseInt(in.readLine());
    System.out.println("Enter b: ");
    b = Integer.parseInt(in.readLine());
    System.out.println("a="+a+" and b="+b);
    System.out.println("a="+Integer.valueOf(a));
    System.out.println("b="+Integer.valueOf(b));
  }
}