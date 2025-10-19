import java.lang.StringBuffer;
import java.lang.String;
import java.lang.Character;
import java.util.Scanner;
public class StringBuffer_Functions {
  public static void main(String[] args) {
    String st1, st2;
    char c;
    int i, j;
    Scanner sc = new Scanner(System.in);
    /*StringBuffer sb1 = new StringBuffer();
    StringBuffer sb2 = new StringBuffer();
    System.out.println("sb1="+sb1);
    System.out.println("sb2="+sb2);
    sb1.setLength(5);
    sb1.append("Hello World");
    sb2.setLength(5);
    sb2.append("Hello World");
    System.out.println("sb1="+sb1);
    System.out.println("sb2="+sb2);
    sb1.setLength(3);
    sb1.append(sb2);
    System.out.println("sb1="+sb1);
    sb1.setLength(3);
    sb1.append("Java World");
    System.out.println("sb1="+sb1);*/
    System.out.println("Enter a string: ");
    st1 = sc.next();
    System.out.println("Enter a string: ");
    st2 = sc.next();
    StringBuffer sb1 = new StringBuffer(st1);
    StringBuffer sb2 = new StringBuffer(st2);
    System.out.println("sb1="+sb1);
    System.out.println("sb2="+sb2);
    System.out.println("\nappend(string)");
    sb1.append(sb2);
    System.out.println("sb1="+sb1);
    System.out.println("sb2="+sb2);
    System.out.println("\nlength()");
    System.out.println("sb1.length="+sb1.length());
    System.out.println("sb2.length="+sb2.length());
    System.out.println("\nsetCharAt(index,character)");
    System.out.println("Enter a index: ");
    i = sc.nextInt();
    System.out.println("Enter a character: ");
    c = sc.next().charAt(0);
    sb1.setCharAt(i,c);
    System.out.println("sb1="+sb1);
    System.out.println("\ninsert(index,character/s)");
    System.out.println("Enter 1 to insert a character");
    System.out.println("Enter 2 to insert a string");
    System.out.println("Enter your choice: ");
    i = sc.nextInt();
    switch(i){
      case 1:
              System.out.println("Enter a character: ");
              c = sc.next().charAt(0);
              st1 = Character.toString(c);
              break;
      case 2:
              System.out.println("Enter a string: ");
              st1 = sc.next();
              break;
      default:
              System.out.println("Invalid choice");
    }
    System.out.println("Enter a index: ");
    i = sc.nextInt();
    sb1.insert(i,st1);
    System.out.println("At index="+i+", Character/s inserted is: "+st1);
    System.out.println("sb1="+sb1);
    System.out.println("\ndelete(start_index, end_index)");
    System.out.println("Enter a start_index(inclusive): ");
    i = sc.nextInt();
    System.out.println("Enter a end_index(exclusive): ");
    j = sc.nextInt();
    sb1.delete(i,j);
    System.out.println("sb1="+sb1);
    System.out.println("\nsetLength(integer)");
    System.out.println("Enter new length: ");
    i = sc.nextInt();
    sb1.setLength(i);
    System.out.println("sb1.length="+sb1.length());
    System.out.println("sb1="+sb1);
    System.out.println("\nreverse()");
    sb1.reverse();
    System.out.println("sb1="+sb1);
    sc.close();
  }
}
