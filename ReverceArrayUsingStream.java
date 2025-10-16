
import java.util.*;
import java.util.stream.Stream;
public class ReverceArrayUsingStream {
    public static void main(String[] args) {
        Integer[] arr = {1,2,3,10,4,5,6,7,8};

        Integer[] arr1 =Arrays.stream(arr)
        .sorted(Collections.reverseOrder())
        .toArray(Integer[]::new);

        for(int i : arr1){
            System.out.println(i);
        }
    }
}
