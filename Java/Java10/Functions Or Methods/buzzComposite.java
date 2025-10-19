import java.util.Scanner;
public class buzzComposite {

  static private void Buzz(int n){
    System.out.println("\nNumber: "+n);
    if((n%7 == 0) || (n*10 == 7)){
      System.out.println("Number "+n+" is Buzz!");
    }else{
      System.out.println("Number "+n+" is not Buzz!");
    }
  }

  static private void Composite(int n){
    int c=0;
    System.out.println("\nNumber: "+n);
    if(n < 4){
      System.out.println("Number "+n+" is not Composite!");
    }else{
      for(int i=2;i<=n/2;i++){
        if(n%i == 0){
          c = c+1;
        }
      }
      if(c > 0){
        System.out.println("Number "+n+" is Composite!");
      }else{
        System.out.println("Number "+n+" is not Composite!");
      }
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    Buzz(n);
    Composite(n);
    sc.close();
  }
}