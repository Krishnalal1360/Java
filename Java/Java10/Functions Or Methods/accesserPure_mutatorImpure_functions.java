public class accesserPure_mutatorImpure_functions {

  private void Accesser(int a){
    a = a+10;
  }

  private void Mutator(int ar[]){
    for(int i=0;i<ar.length;i++){
      ar[i] = ar[i]+10;
    }
  }
  public static void main(String[] args) {
    int a=5;
    int ar[] = {1,2,3};
    System.out.println("\nBefore Call: ");
    System.out.println("a="+a);
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    accesserPure_mutatorImpure_functions ob = new accesserPure_mutatorImpure_functions();
    System.out.println("\nAfter Call: ");
    ob.Accesser(a);
    System.out.println("a="+a);
    ob.Mutator(ar);
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }
}