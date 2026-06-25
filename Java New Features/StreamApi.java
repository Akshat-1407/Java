import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
public class StreamApi {
    public static void main(String[] args) {
        // /* Method 1 */
        // List<String> names = List.of("Akshar", "Sumedha", "Ankit", "Priyanshi");
        // Stream<String> nameStream = names.stream();

        // List<String> result = nameStream.filter(name -> name.startsWith("A"))
        //           .map(String::toUpperCase)  // .map(name -> name.toUpperCase())
        //           .collect(Collectors.toList());
        
        // System.out.println(result);

        /* Method 2 */
        List<String> names = List.of("Akshar", "Sumedha", "Ankit", "Priyanshi");
        names.forEach(System.out::println);
        // names.stream()
        //      .filter(name -> name.startsWith("A"))
        //      .map(name -> name.toUpperCase())
        //      .forEach(System.out::println);

        // Write a program to print sum of all even numbers form an ArrayList<Integer> containing all integers from 1 to 10.
        // ArrayList<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        // Optional<Integer> result = list.stream()
        //     .filter(x -> x % 2 == 0)
        //     .reduce((x, y) -> x + y);
            
        // result.ifPresent(System.out::println);
        
        // int res = list.stream()
        //               .filter(n -> n % 2 == 0) // Keep only even numbers
        //               .mapToInt(Integer::intValue)
        //               .sum(); // Calculate the total sum
        
        // System.out.println("Sum using Streams: " + res);

    }
}
