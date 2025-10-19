import java.util.Scanner;
import java.lang.String;
public class Sentences_strings_replaceString {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, n1=0, f=0;
    String st="", st1="", st2="";

    while(i <= n){

      System.out.println("\nEnter sentence "+i+": ");

      if(sc.hasNextLine() == true){

        sc.nextLine();
        st = sc.nextLine();
        System.out.println("Sentence is: \n"+st);
        System.out.println("Enter number of times to replace: ");
        n1 = sc.nextInt();

        for(int j=1;j<=n1;j++){
          System.out.println("Enter string to replace: ");
          st1 = sc.next();
          System.out.println("Enter replaceable string: ");
          st2 = sc.next();
          if(st.contains(st1) == true){
            st = st.replace(st1, st2);
          }else{
            System.out.println("\nString not found!");
            f = 1;
            break;
          }
        }

      }

      if(f == 1){
        System.out.println("\nEnter correct string to replace!");
      }else{
        System.out.println("\nNew sentence is: \n"+st);
      }

      i = i+1;

    }
    sc.close();
  }
}