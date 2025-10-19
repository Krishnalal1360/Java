import java.util.Scanner;
import java.lang.String;

public class Arrange {

  private String st="";

  private Arrange(String st){
    this.st = st;
  }

  private void sort(){
    char temp='\u0000';
    String st1="";
    st = st.toUpperCase();
    System.out.println("\nOriginal string: "+st);
    char ar[] = st.toCharArray();
    for(int i=0;i<ar.length-1;i++){
      temp = ar[i];
      for(int j=i+1;j<ar.length;j++){
        if(ar[j] <= ar[i]){
          ar[i] = ar[j];
          ar[j] = temp;
          temp = ar[i];
        }
      }
    }
    for(int i=0;i<ar.length;i++){
      st1 = st1+ar[i];
    }
    System.out.println("Sorted string: "+st1);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string");
    String st = sc.next();
    Arrange ob1 = new Arrange(st);
    ob1.sort();
    sc.close();
  }
}