import java.util.Scanner;

class array{

  private int ar1[], ar2[], sum=0, max=0, min=0;

  public void getlist(){
    int n, m;
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array 1: ");
    n = sc.nextInt();
    System.out.println("Enter size for array 2: ");
    m = sc.nextInt();
    ar1 = new int[n];
    ar2 = new int[m];
    System.out.println("\nEnter "+n+" elements for array1: ");
    for(int i=0;i<ar1.length;i++){
      ar1[i] = sc.nextInt();
    }
    System.out.println("\nEnter "+m+" elements for array2: ");
    for(int i=0;i<ar2.length;i++){
      ar2[i] = sc.nextInt();
    }
  }

  public void sum(){
    for(int i=0;i<ar1.length;i++){
      sum = sum+ar1[i];
    }
    for(int i=0;i<ar2.length;i++){
      sum = sum+ar2[i];
    }
  }

  public void max(){
    max = ar1[0];
    for(int i=1;i<ar1.length;i++){
      if(ar1[i] > max){
        max = ar1[i];
      }
    }
    for(int i=0;i<ar2.length;i++){
      if(ar2[i] > max){
        max = ar2[i];
      }
    }
  }

  public void min(){
    min = ar1[0];
    for(int i=1;i<ar1.length;i++){
      if(ar1[i] < min){
        min = ar1[i];
      }
    }
    for(int i=0;i<ar2.length;i++){
      if(ar2[i] < min){
        min = ar2[i];
      }
    }
  }

  public void display(){
    System.out.println("\nArray 1: ");
    for(int i=0;i<ar1.length;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    System.out.println("\nArray 2: ");
    for(int i=0;i<ar2.length;i++){
      System.out.println("ar2["+i+"]="+ar2[i]);
    }
    System.out.println("\nSum of array 1 and 2: "+sum);
    System.out.println("Maximum element: "+max);
    System.out.println("Minimum element: "+min);
  }
}

public class Arrays_sum_max extends array{
  public static void main(String[] args) {
    Arrays_sum_max ob1 = new Arrays_sum_max();
    ob1.getlist();
    ob1.sum();
    ob1.max();
    ob1.min();
    ob1.display();
  }
}