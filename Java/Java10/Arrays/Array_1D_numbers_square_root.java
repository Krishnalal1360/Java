import java.util.Scanner;
import java.lang.String;
//import java.lang.Math;
import java.lang.Integer;
public class Array_1D_numbers_square_root {
  public static void main(String[] args) {
    int num=0, pn=0, f=0, count=0, f1=0;
    char c='\u0000';
    String st="", st1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for Number Array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];

    System.out.println("\nEnter positive numbers: ");
    for(int i=0;i<ar.length;i++){
      pn = sc.nextInt();
      if(pn > 0){
        ar[i] = pn;
      }else{
        f = 1;
        System.out.println("\nEnter positive numbers!!");
        break;
      }
    }

    if(f == 0){
      System.out.println("\nNumber Array: ");
      for(int i=0;i<ar.length;i++){
        System.out.println("ar["+i+"]="+ar[i]);
      }

      for(int i=0;i<ar.length;i++){
        num = ar[i];
        if(num == 1){
          st = st.concat(Integer.toString(num));
          st = st.concat(" ");
          f1 = 1;
        }else if((num == 2) || (num == 3)){
          continue;
        }else{
          count = 0;
          for(int j=2;j<=num/2;j++){
            if(num%j == 0){
              count = count+1;
            }
          }

          if(count == 1){
            st = st.concat(Integer.toString(num));
            st = st.concat(" ");
            f1 = 1;
          }
        }
      }

      if(f1 == 0){
        System.out.println("\nNo number is perfect square!");
      }else{
        System.out.println("\nPerfect square number/s is/are: ");
        for(int i=0;i<st.length();i++){
          c = st.charAt(i);
          if(c != ' '){
            st1 = st1.concat(Character.toString(c));
          }else{
            num = Integer.parseInt(st1);
            System.out.println(num);
            st1 = "";
          }
        }
      }

    }
    sc.close();
  }
}