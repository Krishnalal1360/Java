import java.util.Scanner;
public class Array_1D_farenheit_to_celsius {
  public static void main(String[] args) {
    int f=0;
    float c=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    float ar[] = new float[n];

    System.out.println("\nEnter farenheit temperatures: ");
    for(int i=0;i<ar.length;i++){
      c = sc.nextFloat();
      if(c>=32 && c<=212){
        ar[i] = c;
      }else{
        System.out.println("Enter temperature from inclusive range of 32 to 212!");
        f = 1;
        break;
      }
    }

    if(f == 0){
      System.out.println("\nFarenheit Array: ");
      for(int i=0;i<ar.length;i++){
        System.out.println("ar["+i+"]="+ar[i]);
      }

      for(int i=0;i<ar.length;i++){
        c = (float)((5.0*(ar[i]-32.0))/9.0);
        ar[i] = c;
      }

      System.out.println("\nCelsius Array: ");
      for(int i=0;i<ar.length;i++){
        System.out.println(ar[i]);
      }
    }
    sc.close();
  }
}