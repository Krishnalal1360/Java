import java.util.Scanner;
public class Triangle1 {
  public static void main(String[] args) {
    int a, b, c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first angle: ");
    a=sc.nextInt();
    System.out.println("Enter second angle: ");
    b=sc.nextInt();
    System.out.println("Enter third angle: ");
    c=sc.nextInt();
    System.out.println("First angle: "+a+"\nSecond angle: "+b+"\nThird angle: "+c);
    if((a>0 && a<180)&&(b>0 && b<180)&&(c>0 && c<180)){
      if(a+b+c==180){
        System.out.println("Triangle is valid");
        if((a>0 && a<90)&&(b>0 && b<90)&&(c>0 && c<90)){
          System.out.println("Triangle is acute");
        }else if(a==90 || b==90 || c==90){
          System.out.println("Triangle is right-angled");
        }else if((a>90 && a<180)||(b>90 && b<180)||(c>90 && c<180)){
          System.out.println("Triangle is obtuse");
        }
      }else{
        System.out.println("Triangle is not valid");
      }
    }else{
      System.out.println("Triangle is not valid");
    }
    sc.close();
  }
}
