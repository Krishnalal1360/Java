import java.util.Scanner;
public class Array_2D_name_subjectMarks {
  public static void main(String[] args) {
    int sum=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of records: ");
    int n = sc.nextInt();
    System.out.println("Enter number of subjects: ");
    int m = sc.nextInt();

    String ar[][] = new String[n][m+1];
    System.out.println("\nEnter Name and Subject Marks");
    sc.nextLine();
    for(int i=0;i<ar.length;i++){
      System.out.println("Enter Name for Student "+i);
      System.out.println("Enter Marks for Subjects "+m);
      for(int j=0;j<ar[i].length;j++){
        ar[i][j] = sc.nextLine();
      }
      System.out.println();
    }

    System.out.println("\nName and Subject Marks Array: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("Student: "+ar[i][0]);
      System.out.println("Subject Marks: ");
      for(int j=1;j<ar[i].length;j++){
        System.out.println("ar["+i+"]["+j+"]="+ar[i][j]);
      }
      System.out.println();
    }

    System.out.println("\nStudent and Total Marks: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("Student: "+ar[i][0]);
      System.out.print("Total Marks: ");
      for(int j=1;j<ar[i].length;j++){
        sum = sum+(Integer.parseInt(ar[i][j]));
      }
      System.out.print(sum);
      sum = 0;
      System.out.println();
    }

    sc.close();
  }
}
