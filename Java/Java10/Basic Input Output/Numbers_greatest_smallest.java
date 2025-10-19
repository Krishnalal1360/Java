import java.util.Scanner;
public class Numbers_greatest_smallest {
  public static void main(String[] args) {
    int i=1, num=0, max=0, min=0, first=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of numbers: ");
    int n = sc.nextInt();

    System.out.println("\nEnter first positive number: ");
    first = sc.nextInt();
    max = min = first;

    if(first > 0){

      while(i<n){
        System.out.println("\nEnter a positive number to continue or character to terminate: ");
        if(sc.hasNextInt() == true){
          num = sc.nextInt();
          if(num > 0){
            if(num > max){
              max = num;
            }
            if(num < min){
              min = num;
            }
          }else{
            System.out.println("\nEnter positive number!");
            break;
          }
        }else if(sc.hasNext() == true){
          break;
        }
        i = i+1;
      }
  
      System.out.println("\nGreatest Number is "+max);
      System.out.println("Smallest Number is "+min);;

    }else{
      System.out.println("\nEnter positive number!");
    }
    sc.close();
  }
}