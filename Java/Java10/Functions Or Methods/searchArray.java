import java.util.Scanner;
public class searchArray {

  static private void linearSearch(int ar[], int e){
    System.out.println("\nLinear Search");
    System.out.println("Searching element: "+e);
    for(int i=0;i<ar.length;i++){
      if(ar[i] == e){
        System.out.println("Element "+e+" is found at index "+i);
        break;
      }
      if(i == ar.length-1){
        if(ar[i] != e){
          System.out.println("Element "+e+" is not found in the array!");
        }
      }
    }
  }

  static private void binarySearch(int ar[], int e){
    System.out.println("\nBinary Search");
    System.out.println("Searching element: "+e);

    int temp=0;
    for(int i=0;i<ar.length-1;i++){
      temp = ar[i];
      for(int j=i+1;j<ar.length;j++){
        if(ar[j] < ar[i]){
          ar[i] = ar[j];
          ar[j] = temp;
          temp = ar[i];
        }
      }
    }
    System.out.println("\nArray sorted in ascending order: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    int f, l, m=0;
    f = 0;
    l = ar.length-1;
    while(f <= l){
      if((f == l) || (l == f)){
        if(ar[f] == e){
          System.out.println("Element "+e+" is found at index "+f);
          break;
        }else{
          System.out.println("Element "+e+" is not found in the array!");
          break;
        }
      }
      m = (f+l)/2;
      if(ar[m] == e){
        System.out.println("Element "+e+" is found at index "+m);
        break;
      }else if(e > ar[m]){
        f = m+1;
      }else if(e < ar[m]){
        l = m-1;
      }
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for Array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];
    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    System.out.println("\nEnter element to search: ");
    int e = sc.nextInt();
    linearSearch(ar, e);
    System.out.println("\nEnter element to search: ");
    e = sc.nextInt();
    binarySearch(ar, e);
    sc.close();
  }
}