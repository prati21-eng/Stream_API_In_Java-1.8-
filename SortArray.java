import java.util.stream.Stream;

//remove duplicates and sort array

public class SortArray {
    public static void main(String[] args){
        Integer[] arr = new Integer[10];
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter Elements in the array : ");

        for(int i =0 ;i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }

        arr = java.util.Arrays.stream(arr)
        .distinct()
        .sorted()
        .toArray(Integer[]::new);


        System.out.println("SOrted array");
        for(int i : arr){
            System.err.println(i);
        }
    }
}
