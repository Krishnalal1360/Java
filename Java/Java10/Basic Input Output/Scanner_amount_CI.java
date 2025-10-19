import java.util.Scanner;
import java.lang.String;
import java.lang.Integer;
import java.lang.Byte;
import java.lang.Float;
import java.lang.Math;
public class Scanner_amount_CI {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter number of times: ");
    int n1 = sc.nextInt();

    int i=1, p=0, bsi1=0, bsi2=0;
    byte n=0;
    float r=0.0f, a=0.0f, ci=0.0f;
    String st="";
    sc.nextLine();
    while(i <= n1){
      System.out.println("\nEnter Principal Rate Time with BlankSpace: ");
      if(sc.hasNextLine() == true){
        st = sc.nextLine();
        //System.out.println("st="+st);
        bsi1 = st.indexOf(' ');
        bsi2 = st.lastIndexOf(' ');
        //System.out.println("bsi1="+bsi1);
        //System.out.println("bsi2="+bsi2);
        p = Integer.parseInt(st.substring(0, bsi1));
        r = Float.parseFloat(st.substring(bsi1+1, bsi2));
        n = Byte.parseByte(st.substring(bsi2+1, st.length()));
        a = (float)(p*Math.pow((1.0+(r*0.01)), n));
        ci = a-p;
        System.out.println("Principal: Rs."+p);
        System.out.println("Rate: "+r+"%");
        System.out.println("Time: "+n+" years");
        System.out.println("Amount: Rs."+a);
        System.out.println("Compound Interest: Rs."+ci);
      }
      i = i+1;
    }
    
    sc.close();

  }
}