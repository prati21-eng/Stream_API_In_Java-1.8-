import java.util.stream.Stream;
import java.util.Arrays;
class Main{
    public static void main(String[] args) {
        
        Integer[] arr = {1,3,4,5,6,7,8,3,4,5,1,2,3,4};
       Stream<Integer> stream = Arrays.stream(arr);
       stream.sorted()
       .distinct()
       .filter(n->n>=3)
       .map(n->n*n)
       .forEach(System.out::println);

    }
}