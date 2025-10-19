import java.util.Scanner;
public class Parcel {
  public static void main(String[] args) {
    double tw=0, cw=0, kgc=0.0d, tg=0.0, tc=0.0d;
    int kg=0, g=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the weight of the parcel in kg: ");
    tw=sc.nextDouble();
    cw=tw-1.0;
    kg=(int)(cw);
    kgc=18.0*kg;
    tg=cw*1000.0;
    g=(int)(tg%1000.0);
    tc=kgc;
    while(g>500){
      g=g-500;
      tc=tc+8.0;
    }
    if(g<500){
      tc=tc+8.0;
    }
    System.out.println("Total weight: "+tw);
    System.out.println("Current weight: "+cw);
    System.out.println("Number of Kgs: "+kg);
    System.out.println("Kg charge: "+kgc);
    System.out.println("Total grams: "+tg);
    System.out.println("Total charge: "+tc);
    sc.close();
  }
}
