import java.util.Scanner;
public class Commission {
  public static void main(String[] args) {
    int n;
    double r=0.0, d=0.0, s=0.0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter total number of representatives: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      System.out.println("Enter sales: ");
      s = sc.nextDouble();
      if(s<=10000){
        r=0.05*s;
        d=0.02*s;
        System.out.println("***********************************************************************");
        System.out.println("S.No."+"\tSale"+"\t\tRepresentative Commission"+"\tDistributor Commission");
        System.out.println(i+"\t"+s+"\t\t"+r+"\t\t\t\t"+d);
      }else if(s>10000 && s<=20000){
        r=0.08*s;
        d=0.03*s;
        System.out.println("***********************************************************************");
        System.out.println("S.No."+"\tSale"+"\t\tRepresentative Commission"+"\tDistributor Commission");
        System.out.println(i+"\t"+s+"\t\t"+r+"\t\t\t\t"+d);
      }else if(s>20000 && s<=30000){
        r=0.10*s;
        d=0.04*s;
        System.out.println("***********************************************************************");
        System.out.println("S.No."+"\tSale"+"\t\tRepresentative Commission"+"\tDistributor Commission");
        System.out.println(i+"\t"+s+"\t\t"+r+"\t\t\t\t"+d);
      }else{
        r=0.12*s;
        d=0.05*s;
        System.out.println("***********************************************************************");
        System.out.println("S.No."+"\tSale"+"\t\tRepresentative Commission"+"\tDistributor Commission");
        System.out.println(i+"\t"+s+"\t\t"+r+"\t\t\t\t"+d);
      }
    }
    sc.close();
  }
}
