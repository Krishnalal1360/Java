import java.util.Scanner;
public class Sortsearch {

  private int ar[], n=0, e=0;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    n = sc.nextInt();
    ar = new int[n];
    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("Enter element at index: "+i);
      ar[i] = sc.nextInt();
    }
  }

  private void sort(){
    int min=0, temp=0;
    for(int i=0;i<ar.length-1;i++){
      min = i;
      for(int j=i+1;j<ar.length;j++){
        if(ar[j] < ar[min]){
          min = j;
        }
      }
      temp = ar[i];
      ar[i] = ar[min];
      ar[min] = temp;
    }
    System.out.println("\nSorted array: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }

  private void search(){
    int f=0, l=0, m=0;
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter element to search: ");
    e = sc.nextInt();
    f = 0;
    l = ar.length-1;
    while(f <= l){
      if(f == l){
        if(ar[f] == e){
          System.out.println("\nElement "+e+" is found at index "+f);
        }else{
          System.out.println("\nElement "+e+" is not found");
        }
      }
      m = (f+l)/2;
      if(ar[m] == e){
        System.out.println("\nElement "+e+" is found at index "+m);
        break;
      }else if(e < ar[m]){
        l = m-1;
      }else if(e > ar[m]){
        f = m+1;
      }
    }
  }

  public static void main(String[] args) {
    Sortsearch ob1 = new Sortsearch();
    ob1.input();
    ob1.sort();
    ob1.search();
  }
}