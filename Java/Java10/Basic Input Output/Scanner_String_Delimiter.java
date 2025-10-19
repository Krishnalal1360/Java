import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Scanner_String_Delimiter {
  public static void main(String[] args) {

    char c='\u0000';
    String st="";

    Scanner sc1 = new Scanner(System.in);

    System.out.println("\nChoose delimiter (, ; !) for separation of Tokens:");
    c = sc1.next().charAt(0);
    System.out.println("\nEnter Name,Gender(M/F),Age,Weight separated by "+c+": ");
    sc1.nextLine();
    st = sc1.nextLine();

    Scanner sc = new Scanner(st).useDelimiter(Character.toString(c));
    //sc.useDelimiter(",");
    System.out.println("Name: "+sc.next());
    System.out.println("Gender: "+sc.next().charAt(0));
    System.out.println("Age: "+sc.nextInt());
    System.out.println("Weight: "+sc.nextFloat());
    System.out.println();

    Scanner sc2 = new Scanner(st);
    sc2.useDelimiter(Character.toString(c));
    /*System.out.println("Weight: "+sc2.nextFloat());
    System.out.println("Age: "+sc2.nextInt());
    System.out.println("Gender: "+sc2.next().charAt(0));
    System.out.println("Name: "+sc2.next());*/
    System.out.println("Identity Info: \n"+sc2.nextLine());

    sc1.close();
    sc.close();
    sc2.close();
  }
}
