import java.util.Scanner;
public class Array_1D_2D_name_subjectRoll_average {
  public static void main(String[] args) {
    float sum=0.0f, avg=0.0f, av=0.0f, percent=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for both Name and Roll_Subject Array: ");
    System.out.println("Enter size for Name Array: ");
    int n = sc.nextInt();
    System.out.println("Enter size for Roll_Subject Array: ");
    int m = sc.nextInt();

    if(n != m){
      System.out.println("\nEnter equal size!!");
    }else{
      String ar[] = new String[n];
      System.out.println("\nEnter number of subject: ");
      int n1 = sc.nextInt();
      float ar1[][] = new float[m][n1+1];

      System.out.println("\nEnter Names: ");
      sc.nextLine();
      for(int i=0;i<ar.length;i++){
        ar[i] = sc.nextLine();
      }
      System.out.println("\nName Array: ");
      for(int i=0;i<ar.length;i++){
        System.out.println("ar["+i+"]="+ar[i]);
      }

      System.out.println("\nEnter Roll and Subject Marks: ");
      for(int i=0;i<ar1.length;i++){
        System.out.println("Enter Roll Number and Marks for "+n1+" Subjects: ");
        for(int j=0;j<ar1[i].length;j++){
          ar1[i][j] = sc.nextFloat();
        }
        System.out.println();
      }

      System.out.println("\nRoll Number and Subject Marks: ");
      for(int i=0;i<ar1.length;i++){
        System.out.println("Student: "+ar[i]+", Roll Number: "+ar1[i][0]);
        System.out.println("Subject Marks: ");
        for(int j=1;j<ar1[i].length;j++){
          System.out.println("ar1["+i+"]["+j+"]="+ar1[i][j]);
        }
        System.out.println();
      }

      System.out.println("\nEnter the average marks to list the name/s of Student: ");
      av = sc.nextFloat();
      for(int i=0;i<ar1.length;i++){
        for(int j=1;j<ar1[i].length;j++){
          sum = sum+ar1[i][j];
        }
        avg = (float)(sum*1.0/n1);
        percent = (float)(((sum*1.0)/(n1*100.0))*100.0);
        if(avg > av){
          System.out.println("Student who got above Average: "+av);
          System.out.println("Student "+ar[i]+", Roll Number: "+ar1[i][0]);
          System.out.println("Average Marks: "+avg);
          System.out.println("Percentage: "+percent+"%");
          System.out.println();
        }else if(avg < av){
          System.out.println("Student who got below Average: "+av);
          System.out.println("Student "+ar[i]+", Roll Number: "+ar1[i][0]);
          System.out.println("Average Marks: "+avg);
          System.out.println("Percentage: "+percent+"%");
          System.out.println();
        }else{
          System.out.println("Student who got equal to Average: "+av);
          System.out.println("Student "+ar[i]+", Roll Number: "+ar1[i][0]);
          System.out.println("Average Marks: "+avg);
          System.out.println("Percentage: "+percent+"%");
          System.out.println();
        }
        sum = 0;
      }
    }
    sc.close();
  }
}
