import java.util.Scanner;
public class Array_strings_char_match {
  public static void main(String[] args) {
    char c='\u0000';
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size for array: ");
    int n = sc.nextInt();
    String st[] = new String[n];

    sc.nextLine();
    System.out.println("Enter strings: ");
    for(int i=0;i<st.length;i++){
      st[i] = sc.nextLine();
    }
    System.out.println("Strings are: ");
    for(int i=0;i<st.length;i++){
      System.out.println("st["+i+"]="+st[i]);
    }

    System.out.println("\nEnter a character to list out the names: ");
    c = sc.next().charAt(0);

    System.out.println("\nNames: ");
    for(int i=0;i<st.length;i++){
      if(st[i].charAt(0) == c){
        System.out.println(st[i]);
      }
    }
    sc.close();
  }
}