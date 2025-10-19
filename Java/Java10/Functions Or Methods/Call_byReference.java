public class Call_byReference {

  private void Objects(String st1, String st2, int ar1[], int ar2[]){
    //st1[0] = "L";
    System.out.println("\nInside Objects Method: ");
    st1 = "JavaScript";
    st2 = "Django";
    ar1[0] = 10;
    ar1[1] = 20;
    ar1[2] = 30;
    ar2[0] = 40;
    ar2[1] = 50;
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    System.out.println("Address of ar1 is "+ar1);
    System.out.println("Address of ar2 is "+ar2);
    for(int i=0;i<ar1.length;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    for(int i=0;i<ar2.length;i++){
      System.out.println("ar2["+i+"]="+ar2[i]);
    }
  }
  public static void main(String[] args) {
    String st1="", st2="";
    st1="Java";
    st2="Python";
    int ar1[] = {1,2,3};
    int ar2[] = {4,5};
    System.out.println("\nInside Main Method Before Call: ");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    System.out.println("Address of ar1 is "+ar1);
    System.out.println("Address of ar2 is "+ar2);
    for(int i=0;i<ar1.length;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    for(int i=0;i<ar2.length;i++){
      System.out.println("ar2["+i+"]="+ar2[i]);
    }
    Call_byReference ob = new Call_byReference();
    ob.Objects(st1, st2, ar1, ar2);
    System.out.println("\nInside Main Method After Call: ");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    System.out.println("Address of ar1 is "+ar1);
    System.out.println("Address of ar2 is "+ar2);
    for(int i=0;i<ar1.length;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    for(int i=0;i<ar2.length;i++){
      System.out.println("ar2["+i+"]="+ar2[i]);
    }
  }
}