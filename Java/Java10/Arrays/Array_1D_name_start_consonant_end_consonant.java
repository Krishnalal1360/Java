import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Array_1D_name_start_consonant_end_consonant {
  public static void main(String[] args) {
    int f=0;
    char c1='\u0000', c2='\u0000';
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for Name array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];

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
      c1 = ar[i].charAt(0);
      c2 = ar[i].charAt(ar[i].length()-1);
      if((c1 != 'A') && (c1 != 'E') && (c1 != 'I') && (c1 != 'O') && (c1 != 'U')){
        if((c2 != 'A') && (c2 != 'E') && (c2 != 'I') && (c2 != 'O') && (c2 != 'U')){
          if((c2 != 'a') && (c2 != 'e') && (c2 != 'i') && (c2 != 'o') && (c2 != 'u')){
            st1 = st1.concat(ar[i]);
            st1 = st1.concat(" ");
            f = 1;
          }
        }
      }
    }

    if(f == 0){
      System.out.println("\n No name starts with a consonant and ends with a consonant!");
    }else{
      System.out.println("\nNames which starts with a consonant and ends with a consonant are: ");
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