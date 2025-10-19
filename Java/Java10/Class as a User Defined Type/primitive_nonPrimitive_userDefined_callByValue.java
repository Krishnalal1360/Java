class Data{

  public void Primitive(int a){
    System.out.println("\na="+a);
  }

  public void NonPrimitive(int ar[]){
    System.out.println("\nArray elements are: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }

  public void UserDefined(Data ob1, Data ob2){
    System.out.println("ob1="+ob1);
    System.out.println("ob2="+ob2);
  }

}

public class primitive_nonPrimitive_userDefined_callByValue {
  public static void main(String[] args) {
    int a=5;
    int ar[]={1,2,3,4,5};
    Data ob1 = new Data();
    ob1.Primitive(a);
    ob1.NonPrimitive(ar);
    ob1.UserDefined(ob1, ob1);
  }
}