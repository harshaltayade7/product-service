package product_service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Test {
    public static void main() {

        Map<String, Integer> student = new HashMap<>();
        student.put( "harshal", 100);
        student.put( "h1", 98);
        student.put( "h2",99);
        student.put("h3", 91);

        Map<String, Integer> sorted = student.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(
                        LinkedHashMap::new,
                        (m, e) -> m.put(e.getKey(), e.getValue()),
                        LinkedHashMap::putAll
                );
//        System.out.println(sorted);


        List<Integer> numbers = Arrays.asList(2,3,2,5,8,9);
//        System.out.println(numbers.stream().sorted(Comparator.reverseOrder()).toList().stream().skip(1).findFirst());


        Map<Integer, Long> frequency = numbers.stream().collect(Collectors.groupingBy(a-> a, Collectors.counting()));
        System.out.println(frequency);
    }
}
