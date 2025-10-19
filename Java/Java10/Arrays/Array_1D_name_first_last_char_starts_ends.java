import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class Array_1D_name_first_last_char_starts_ends {
  public static void main(String[] args) {
    int f=0;
    char c1='\u0000';
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];
    System.out.println("Enter character for name to begin and end: ");
    char c = sc.next().charAt(0);

    System.out.println("\nEnter names: ");
    sc.nextLine();
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextLine();
    }
    System.out.println("\nName Array: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    for(int i=0;i<ar.length;i++){
      if(ar[i].startsWith(Character.toString(c)) == true){
        if(ar[i].endsWith(Character.toString(Character.toLowerCase(c))) == true){
          st1 = st1.concat(ar[i]);
          st1 = st1.concat(" ");
          f = 1;
        }
      }
    }

    if(f == 0){
      System.out.println("\nNo Name starts or ends with character "+c+"!");
    }else{
      System.out.println("\nName/s starting and ending with character "+c+": ");
      for(int i=0;i<st1.length();i++){
        c1 = st1.charAt(i);
        if(c1 != ' '){
          st2 = st2.concat(Character.toString(c1));
        }else{
          System.out.println(st2);
          st2 = "";
        }
      }
    }
    sc.close();
  }
}