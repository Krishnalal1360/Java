import java.util.Scanner;
public class mixedcaseLowerUpper {

  static private void LowerUpper(String st){
    int nl=0, nu=0;
    char c='\u0000';
    System.out.println("\nString: "+st);
    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      if(Character.isUpperCase(c)){
        nu = nu+1;
      }else if(Character.isLowerCase(c)){
        nl = nl+1;
      }else{
        continue;
      }
    }
    System.out.println("Number of LowerCase Characters: "+nl);
    System.out.println("Number of UpperCase Characters: "+nu);
  }

  public static void main(String[] args) {

    int f1=0, f2=0;
    char c='\u0000';

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter a string in mixed case: ");
    String st = sc.next();

    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      if(Character.isUpperCase(c)){
        f1 = 1;
      }else if(Character.isLowerCase(c)){
        f2 = 1;
      }else{
        continue;
      }
    }

    if((f1 == 1) && (f2 == 1)){
      LowerUpper(st);
    }else{
      System.out.println("\nEnter string in mixed case!");
    }

    sc.close();
  }
}