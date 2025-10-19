//import java.util.Scanner;

public class Fascinating_Number{

  public static void main(String[] args) {
    String st = "", st1 = "123456789";
    char ch, ch1;
    int flag = 0, num = 0, n = 100;
    st = st.concat(String.valueOf(n));
    num = n*2;
    st = st.concat(String.valueOf(num));
    num = n*3;
    st = st.concat(String.valueOf(num));
    outer:
    for(int i=0;i<st.length();i++){
      ch = st.charAt(i);
      flag = 0;
      inner:
      for(int j=0;j<st1.length();j++){
        ch1 = st1.charAt(j);
        if(ch == ch1){
          flag = 0;
          break inner;
        }else{
          flag = 1;
        }
      }
      if(flag == 1){
        break outer;
      }
    }
    if(flag == 1){
      System.out.println("Number: "+n+" is not fascinating!");
    }else{
      System.out.println("Number: "+n+" is fascinating!");
    }
  }
}
