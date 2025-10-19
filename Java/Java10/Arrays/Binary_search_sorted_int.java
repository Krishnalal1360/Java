import java.util.Scanner;
public class Binary_search_sorted_int {
  public static void main(String[] args) {
    int f, l, m, flag=0, temp=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];
    System.out.println("Enter elements: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("Elements are: ");
    for(int i=0;i<n;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    l = ar.length;
    l = l-1;
    for(int i=0;i<=l-1;i++){
      temp = ar[i];
      for(int j=i+1;j<=l;j++){
        if(ar[j] < ar[i]){
          ar[i] = ar[j];
          ar[j] = temp;
          temp = ar[i];
        }
      }
    }
    System.out.println("Sorted elements are: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    f = 0;
    l = ar.length-1;
    System.out.println("Enter element to search: ");
    int e = sc.nextInt();
    while(f<=l){
      m = (f+l)/2;
      if(e == ar[m]){
        System.out.println("Element "+e+" is found at index "+m);
        flag = 1;
        break;
      }else if(e < ar[m]){
        l = m-1;
      }else if(e > ar[m]){
        f = m+1;
      }
    }
    if(flag == 0){
      System.out.println("Element "+e+" is not found!");
    }
    sc.close();
  }
}