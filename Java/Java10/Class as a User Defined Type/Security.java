import java.util.Scanner;
public class Security {
  
  private String n="";
  private int h=0;
  private double r=0.0d;
  private double w=0.0d;

  private void get(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter your name: ");
    n = sc.nextLine();
    System.out.println("Enter number of hours worked: ");
    h = sc.nextInt();
    System.out.println("Enter hourly rate: ");
    r = sc.nextDouble();
  }

  private void calwage(){
    if(h <= 40){
      w = h*r;
    }else if((h > 40) && (h <= 60)){
      w = (40*r)+(h-40)*1.5; 
    }else if((h > 60) && (h <= 80)){
      w = (40*r)+(20*1.5)+(h-60)*2;
    }
  }

  private void display(){
    System.out.println("\nName: "+n);
    System.out.println("Hours worked: "+h+" hours");
    System.out.println("Hourly rate: "+r+"%");
    System.out.println("Wage: Rs."+w);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of employees: ");
    int n = sc.nextInt();
    for(int i=1;i<=n;i++){
      Security ob = new Security();
      ob.get();
      ob.calwage();
      ob.display();
    }
    sc.close();
  }
}
