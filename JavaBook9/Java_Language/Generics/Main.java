import java.util.List;
import java.util.LinkedList;

class Data{

  private Object object;

  public Data(Object object){
    this.object = object;
  }

  @Override
  public String toString(){
    return object.toString();
  }
}

class Name{
  
  private String name;

  public Name(String name){
    this.name = name;
  }

  @Override
  public String toString(){
    return name;
  }
}

public class Main{

  public static void main(String[] args){
    List<Data> list = new LinkedList<Data>();
    list.add(new Data(true));
    list.add(new Data(127));
    list.add(new Data(32767));
    list.add(new Data(2147483647));
    list.add(new Data((long)9223372036854775807L));
    list.add(new Data(3.0E9));
    list.add(new Data(3.154d));  
    list.add(new Data("Hello World"));
    list.add(new Data('A'));
    System.out.println(list);
    //
    List<Name> list1 = new LinkedList<Name>();
    list1.add(new Name("Alex Christ"));
    list1.add(new Name("24"));
    list1.add(new Name("M"));
    list1.add(new Name("false"));
    list1.add(new Name("45.56f"));
    list1.add(new Name("5.6d"));
    System.out.println(list1);
  }
}