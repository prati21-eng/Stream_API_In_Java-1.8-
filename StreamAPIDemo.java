import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class StreamAPIDemo {

    public static void main(String[] args) {

        // Sample List
        List<String> names = Arrays.asList("Pratik", "Sanket", "Aniket", "Pratik", "Rahul");

        // ========================================
        // INTERMEDIATE OPERATIONS
        // ========================================

        // 1. filter
        // Stream<T> filter(Predicate<? super T> predicate)
        System.out.println("Filter names starting with 'P':");
        names.stream()
                .filter(name -> name.startsWith("P"))
                .forEach(System.out::println); // terminal operation to trigger stream

        // 2. map
        // <R> Stream<R> map(Function<? super T, ? extends R> mapper)
        System.out.println("\nConvert names to uppercase:");
        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // 3. flatMap
        // <R> Stream<R> flatMap(Function<? super T, ? extends Stream<? extends R>> mapper)
        System.out.println("\nFlatMap example - split characters:");
        names.stream()
                .flatMap(name -> Arrays.stream(name.split("")))
                .forEach(System.out::print);
        System.out.println();

        // 4. distinct
        // Stream<T> distinct()
        System.out.println("\nDistinct names:");
        names.stream()
                .distinct()
                .forEach(System.out::println);

        // 5. sorted
        // Stream<T> sorted()  OR  Stream<T> sorted(Comparator<? super T> comparator)
        System.out.println("\nSorted names:");
        names.stream()
                .sorted()
                .forEach(System.out::println);

        // 6. limit
        // Stream<T> limit(long maxSize)
        System.out.println("\nLimit first 3 names:");
        names.stream()
                .limit(3)
                .forEach(System.out::println);

        // 7. skip
        // Stream<T> skip(long n)
        System.out.println("\nSkip first 2 names:");
        names.stream()
                .skip(2)
                .forEach(System.out::println);

        // 8. peek
        // Stream<T> peek(Consumer<? super T> action)
        System.out.println("\nPeek example (debug):");
        names.stream()
                .peek(name -> System.out.println("Processing: " + name))
                .forEach(name -> System.out.println("Final: " + name));

        // ========================================
        // TERMINAL OPERATIONS
        // ========================================

        // 1. forEach
        // void forEach(Consumer<? super T> action)
        System.out.println("\nforEach example:");
        names.stream()
                .forEach(System.out::println);

        // 2. toArray
        // Object[] toArray() OR <A> A[] toArray(IntFunction<A[]> generator)
        System.out.println("\nConvert to array:");
        String[] arr = names.stream().toArray(String[]::new);
        System.out.println(Arrays.toString(arr));

        // 3. reduce
        // Optional<T> reduce(BinaryOperator<T> accumulator)
        // T reduce(T identity, BinaryOperator<T> accumulator)
        System.out.println("\nReduce example (concatenate names):");
        String reduced = names.stream()
                .reduce("", (a, b) -> a + "-" + b);
        System.out.println(reduced);

        // 4. collect
        // <R, A> R collect(Collector<? super T, A, R> collector)
        System.out.println("\nCollect to List example:");
        List<String> collected = names.stream()
                .filter(n -> n.length() > 5)
                .collect(Collectors.toList());
        System.out.println(collected);

        // 5. min and max
        // Optional<T> min(Comparator<? super T> comparator)
        // Optional<T> max(Comparator<? super T> comparator)
        System.out.println("\nMin and Max by length:");
        Optional<String> min = names.stream()
                .min(Comparator.comparingInt(String::length));
        Optional<String> max = names.stream()
                .max(Comparator.comparingInt(String::length));
        System.out.println("Min length: " + min.orElse("None"));
        System.out.println("Max length: " + max.orElse("None"));

        // 6. count
        // long count()
        System.out.println("\nCount of names starting with 'P':");
        long count = names.stream()
                .filter(n -> n.startsWith("P"))
                .count();
        System.out.println(count);

        // 7. anyMatch, allMatch, noneMatch
        // boolean anyMatch(Predicate<? super T> predicate)
        // boolean allMatch(Predicate<? super T> predicate)
        // boolean noneMatch(Predicate<? super T> predicate)
        System.out.println("\nanyMatch, allMatch, noneMatch:");
        boolean anyP = names.stream().anyMatch(n -> n.startsWith("P"));
        boolean allP = names.stream().allMatch(n -> n.startsWith("P"));
        boolean noneZ = names.stream().noneMatch(n -> n.startsWith("Z"));
        System.out.println("anyMatch P? " + anyP);
        System.out.println("allMatch P? " + allP);
        System.out.println("noneMatch Z? " + noneZ);

        // 8. findFirst, findAny
        // Optional<T> findFirst()
        // Optional<T> findAny()
        System.out.println("\nfindFirst and findAny:");
        Optional<String> first = names.stream().findFirst();
        Optional<String> any = names.stream().findAny();
        System.out.println("First: " + first.orElse("None"));
        System.out.println("Any: " + any.orElse("None"));

        // ========================================
        // PRIMITIVE STREAM EXAMPLES
        // ========================================
        IntStream intStream = IntStream.of(1, 2, 3, 4, 5);

        System.out.println("\nPrimitive Stream sum: " + intStream.sum());

        DoubleStream doubleStream = DoubleStream.of(1.5, 2.5, 3.5);
        System.out.println("Primitive Stream average: " + doubleStream.average().orElse(0));

    }
}
