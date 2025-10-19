import java.util.Scanner;
public class hasNextBoolean_trueFalseFrequency {
  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter total number of questions: ");
    int n = sc.nextInt();

    int i = 1, tc=0, fc=0;
    boolean bool=false;

    while(i <= n){
      System.out.println("\nEnter true/false as result: ");
      if(sc.hasNextBoolean() == true){
        bool = sc.nextBoolean();
        if(bool == true){
          tc = tc+1;
        }else{
          fc = fc+1;
        }
      }
      i = i+1;
    }

    System.out.println("\nTotal number of questions: "+n);
    System.out.println("Total number of true: "+tc);
    System.out.println("Total number of false: "+fc);
    sc.close();
  }
}