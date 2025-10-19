public class String_Concat{
  
  public static void main(String[] args){
    String st1 = "", st2 = "1";
    System.out.println("st1="+st1);
    System.out.println("st1.length="+st1.length());
    System.out.println("st2="+st2);
    System.out.println("st2.length="+st2.length());
    st1 = st1.concat(st2);
    System.out.println("st1.concat(st2)="+st1);
    System.out.println("st1.length="+st1.length());
    st1 = "";
    int num = Integer.parseInt(st1);
    System.out.println("num="+num);
  }
}