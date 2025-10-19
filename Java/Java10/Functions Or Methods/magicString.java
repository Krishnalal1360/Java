import java.util.Scanner;
public class magicString {

  static private void Magic(String st){
    int f=0;
    System.out.println("\nString: "+st);
    for(int i=0;i<st.length()-1;i++){
      if(st.charAt(i) == st.charAt(i+1)){
        f = 1;
      }
    }
    if(f == 1){
      System.out.println("String "+st+" is Magic String!");
    }else{
      System.out.println("String "+st+" is not a Magic String!");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = new String(sc.next());
    Magic(st);
    sc.close();
  }
}