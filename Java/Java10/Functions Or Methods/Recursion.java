public class Recursion {

  private int sum(int n){
    if(n == 0){
      return 0;
    }
    return n+sum(n-1);
  }

  public static void main(String[] args) {
    int n=5;
    Recursion ob = new Recursion();
    System.out.println("Sum of first "+n+" natural numbers is: "+ob.sum(n));
  }
}