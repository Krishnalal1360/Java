public class String_split{
  
  public static void main(String[] args) {
    String st = "00 01 10 11";
    String ar[] = st.split(" ");
    System.out.println("Array elements: ");
    for(int i=0;i<ar.length;i++){
      System.out.println(ar[i]);
    }
  }
}
