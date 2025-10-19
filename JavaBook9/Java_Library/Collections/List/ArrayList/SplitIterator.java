import java.util.ArrayList;
import java.util.List;
import java.util.Spliterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class SplitIterator{
  
  public void splitIterator_method(){
    ArrayList<String> ob1 = new ArrayList<String>(List.of("Java", "Python", "C++", "JavaScript"));
    Spliterator<String> ob2 = ob1.spliterator();
    Stream<String> stream = StreamSupport.stream(ob2, true); // true = parallel
    stream.forEach(System.out::println);
  }

  public static void main(String[] args){
    SplitIterator ob = new SplitIterator();
    ob.splitIterator_method();
  }
}