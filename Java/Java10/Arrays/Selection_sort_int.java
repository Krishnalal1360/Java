import java.util.Scanner;
public class Selection_sort_int {
  public static void main(String[] args) {
    int l=0, min=0, temp=0, max=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];
    System.out.println("Enter elements: ");
    l = ar.length;
    l = l-1;
    for(int i=0;i<=l;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("Elements are: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    for(int i=0;i<=l-1;i++){
      min = i;
      for(int j=i+1;j<=l;j++){
        if(ar[j] < ar[min]){
          min = j;
        }
      }
      temp = ar[i];
      ar[i] = ar[min];
      ar[min] = temp;
    }
    System.out.println("Elements sorted in ascending order: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    for(int i=0;i<=l-1;i++){
      max = i;
      for(int j=i+1;j<=l;j++){
        if(ar[j] > ar[max]){
          max = j;
        }
      }
      temp = ar[i];
      ar[i] = ar[max];
      ar[max] = temp;
    }
    System.out.println("Elements sorted in descending order: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    sc.close();
  }
}