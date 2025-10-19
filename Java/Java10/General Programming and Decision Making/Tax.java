import java.util.Scanner;
public class Tax {
  public static void main(String[] args) {
    byte age;
    char gender;
    double ti, tax=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your age:");
    age=sc.nextByte();
    System.out.println("Enter your gender(M/F): ");
    gender=sc.next().charAt(0);
    System.out.println("Enter taxable income: ");
    ti=sc.nextDouble();
    if(age>65 || gender=='F'){
      System.out.println("Wrong Category!");
    }else{
      if((age>0 && age<=65)&&(gender=='M')){
        if(ti<=160000){
          tax=0;
        }else if(ti>160000 && ti<=500000){
          tax=(ti-160000)*0.10;
        }else if(ti>500000 && ti<=800000){
          tax=((ti-500000)*0.20)+34000.0;
        }else{
          tax=((ti-800000)*0.30)+94000.0;
        }
      }
    }
    System.out.println("Tax: "+tax);
    sc.close();
  } 
}
