import java.util.Scanner;
public class Array_1D_2D_name_rollNumber_marks {
  public static void main(String[] args) {
    float sum=0.0f, avg=0.0f, percent=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for three array: ");
    System.out.println("Enter size for Name array: ");
    int n1 = sc.nextInt();
    System.out.println("Enter size for Roll_Number array: ");
    int n2 = sc.nextInt();
    System.out.println("Enter size for Marks array: ");
    int n3 = sc.nextInt();

    if((n1 != n2) || (n2 != n3) || (n3 != n1)){
      System.out.println("\nEnter equal size!");
    }else{
      String ar1[] = new String[n1];
      int ar2[] = new int[n2];
      System.out.println("Enter number of subjects: ");
      int n4 = sc.nextInt();
      float ar3[][] = new float[n3][n4];

      System.out.println("\nEnter names: ");
      sc.nextLine();
      for(int i=0;i<ar1.length;i++){
        ar1[i] = sc.nextLine();
      }
      System.out.println("\nName Array: ");
      for(int i=0;i<ar1.length;i++){
        System.out.println("ar1["+i+"]="+ar1[i]);
      }

      System.out.println("\nEnter roll numbers: ");
      for(int i=0;i<ar2.length;i++){
        ar2[i] = sc.nextInt();
      }
      System.out.println("\nRoll Number Array: ");
      for(int i=0;i<ar2.length;i++){
        System.out.println("ar2["+i+"]="+ar2[i]);
      }

      System.out.println("\nEnter marks: ");
      for(int i=0;i<ar3.length;i++){
        System.out.println("Enter marks for Student "+ar1[i]);
        for(int j=0;j<ar3[i].length;j++){
          ar3[i][j] = sc.nextFloat();
        }
        System.out.println();
      }
      System.out.println("\nMarks Array: ");
      for(int i=0;i<ar3.length;i++){
        System.out.println("Student: "+ar1[i]+", Roll Number: "+ar2[i]);
        System.out.println("Marks of "+n4+" subject:");
        for(int j=0;j<ar3[i].length;j++){
          System.out.println("ar3["+i+"]["+j+"]="+ar3[i][j]);
        }
        System.out.println();
      }

      for(int i=0;i<ar3.length;i++){
        sum = 0.0f;
        System.out.println("\nStudent "+ar1[i]+", Roll Number "+ar2[i]);
        for(int j=0;j<ar3[i].length;j++){
          sum = sum+ar3[i][j];
        }
        avg = (float)(sum*1.0/ar3.length);
        percent = (float)(((sum*1.0)/(n4*100.0))*100.0);
        System.out.println("Total Marks: "+sum);
        System.out.println("Average Marks: "+avg);
        System.out.println("Percentage: "+percent+"%");
        if(percent < 40){
          System.out.println("Grade: D");
        }else if((percent >= 40) && (percent < 60)){
          System.out.println("Grade: C");
        }else if((percent >= 60) && (percent < 80)){
          System.out.println("Grade: B");
        }else if((percent >= 80) && (percent <=100)){
          System.out.println("Grade: A");
        }
      }
    }
    sc.close();
  }
}