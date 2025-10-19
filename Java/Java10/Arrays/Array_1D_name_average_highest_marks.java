import java.util.Scanner;
public class Array_1D_name_average_highest_marks {
  public static void main(String[] args) {
    float temp1=0.0f, sum=0.0f, avg=0.0f;
    String temp2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for both array: ");
    System.out.println("Enter size for Name array: ");
    int n = sc.nextInt();
    System.out.println("Enter size for Marks array: ");
    int m = sc.nextInt();

    if(n != m){
      System.out.println("Enter equal size!");
    }else{
      String ar1[] = new String[n];
      float ar2[] = new float[m];

      System.out.println("\nEnter names: ");
      sc.nextLine();
      for(int i=0;i<ar1.length;i++){
        ar1[i] = sc.nextLine();
      }
      System.out.println("\nName Array: ");
      for(int i=0;i<ar1.length;i++){
        System.out.println("ar1["+i+"]="+ar1[i]);
      }

      System.out.println("\nEnter marks: ");
      for(int i=0;i<ar2.length;i++){
        ar2[i] = sc.nextFloat();
      }
      System.out.println("\nMarks Array: ");
      for(int i=0;i<ar2.length;i++){
        System.out.println("ar2["+i+"]="+ar2[i]);
      }

      //sorting
      for(int i=0;i<ar2.length-1;i++){
        temp1 = ar2[i];
        temp2 = ar1[i];
        for(int j=i+1;j<ar2.length;j++){
          if(ar2[j] > ar2[i]){
            ar2[i] = ar2[j];
            ar2[j] = temp1;
            temp1 = ar2[i];

            ar1[i] = ar1[j];
            ar1[j] = temp2;
            temp2 = ar1[i];
          }
        }
      }

      //average marks
      for(int i=0;i<ar2.length;i++){
        sum = sum+ar2[i];
      } 
      avg = (float)(sum*1.0/m);
      System.out.println("\nAverage Marks of "+m+" Students is "+avg);
      System.out.println("Student "+ar1[0]+" has scored "+ar2[0]+" which is the highest marks!!");

      System.out.println("\nSorted Names based on Marks: ");
      for(int i=0;i<ar1.length;i++){ 
        System.out.println("Name: "+ar1[i]+" and Marks: "+ar2[i]);
      }
    }
    sc.close();
  }
}