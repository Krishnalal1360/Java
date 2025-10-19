import java.util.Scanner;
public class Array_1D_name_graduationYear {
  public static void main(String[] args) {
    int by=0, ey=0, y=0, f=0, temp=0, fi=0, li=0, mi=0, f1=0, sy=0;
    String temp1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for both Name and GraduationYear Array");
    System.out.println("Enter size for Name Array: ");
    int n = sc.nextInt();
    System.out.println("Enter size for GraduationYear Array: ");
    int m = sc.nextInt();

    if(n != m){
      System.out.println("\nEnter equal size!");
    }else{
      String ar[] = new String[n];
      int ar1[] = new int[m];

      System.out.println("\nEnter Names: ");
      sc.nextLine();
      for(int i=0;i<ar.length;i++){
        ar[i] = sc.nextLine();
      }
      System.out.println("\nName Array: ");
      for(int i=0;i<ar.length;i++){
        System.out.println("ar["+i+"]="+ar[i]);
      }

      System.out.println("\nEnter range for Graduation Years");
      System.out.println("Enter Beginning Year for Graduation: ");
      by = sc.nextInt();
      System.out.println("Enter Ending Year for Graduation: ");
      ey = sc.nextInt();
      System.out.println("\nEnter Graduation Years: ");
      for(int i=0;i<ar1.length;i++){
        y = sc.nextInt();
        if((y>=by) && (y<=ey)){
          ar1[i] = y;
        }else{
          f = 1;
          break;
        }
      }

      if(f == 1){
        System.out.println("\nEnter Graduation Year within inclusive range!");
      }else{
        for(int i=0;i<ar1.length-1;i++){
          for(int j=i+1;j<ar1.length;j++){
            if(ar1[i] == ar1[j]){
              f1 = 1;
              break;
            }
          }
          if(f1 == 1){
            break;
          }
        }

        if(f1 == 1){
           System.out.println("\nEnter Unique Graduation Year!");
        }else{
          System.out.println("\nGraduationYear Array: ");
          for(int i=0;i<ar1.length;i++){
            System.out.println("ar1["+i+"]="+ar1[i]);
          }
          
          //sorting
          for(int i=0;i<ar1.length-1;i++){
            temp = ar1[i];
            temp1 = ar[i];
            for(int j=i+1;j<ar1.length;j++){
              if(ar1[j] < ar1[i]){
                ar1[i] = ar1[j];
                ar1[j] = temp;
                temp = ar1[i];

                ar[i] = ar[j];
                ar[j] = temp1;
                temp1 = ar[i];
              }
            }
          }
          
          System.out.println("\nSorted Name and GraduationYear Array");
          System.out.println();
          for(int i=0;i<ar.length;i++){
            System.out.println("Name: "+ar[i]+", Graduation Year: "+ar1[i]);
          }
  
          //binary search
          fi = 0;
          li = ar1.length-1;
          System.out.println("\nEnter Graduation Year to search: ");
          sy = sc.nextInt();
          while(fi <= li){
            mi = (fi+li)/2;
            if(ar1[mi] == sy){
              System.out.println("\nGraduation Year "+sy+" is found at index "+mi);
              System.out.println("Name: "+ar[mi]);
              break;
            }else if(sy < ar1[mi]){
              li = mi-1;
            }else if(sy > ar1[mi]){
              fi = mi+1;
            }
          }          
  
        }
      }
    }
    sc.close();
  }
}