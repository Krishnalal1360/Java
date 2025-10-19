public class Stream2{
  public static void main(String[] args) {
    int i=0;
    try{
      System.out.println("Enter a integer: ");
      i = System.in.read();
      System.out.println("i="+i);
    }catch(Exception e){
      System.out.println("Message is: "+e.getMessage());
    }
  }
}