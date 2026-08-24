package hw_streamapi.task2;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

public class Main {
    static void main(String[] args) {
        {
            List<String> words = List.of("Собака", "Слон", "Кошка", "Бык");
            List<String> result = words.stream()
                    .filter(s -> s.length() > 5)
                    .collect(toList());
            System.out.println(result);
        }
        {
            List<Integer> numbers = List.of(10, 11, 15, 13);
            List<Integer> result = numbers.stream()
                    .filter(n -> n % 5 == 0)
                    .collect(toList());
            System.out.println(result);
        }
        {
            List<String> words = List.of("Собака", "Слон", "Кошка", "Крокодил");
            List<Integer> result = words.stream()
                    .map(String::length)
                    .collect(toList());
            System.out.println(result);
        }
        {
            List<Integer> numbers = List.of(10, 10, 11, 15, 13, 15);
            List<Integer> result = numbers.stream()
                    .distinct()
                    .collect(toList());
            System.out.println(result);
        }
        {
            List<Integer> numbers = List.of(10, 10, 11, 15, 13, 15);
            Integer result = numbers.stream()
                    .max(Comparator.naturalOrder())
                    .get();
            System.out.println(result);
        }
        {
            List<String> words = List.of("Бабуин", "Собака", "Кошка", "Крокодил");
            Optional<String> result = words.stream()
                    .filter(s -> s.startsWith("Б"))
                    .findFirst();
            System.out.println(result);
        }
        {
            List<Integer> numbers = List.of(10, 11, 15, 13);
            boolean result = numbers.stream()
                    .anyMatch(n -> n % 2 == 0);
            System.out.println(result);
        }
        {
            List<String> words = List.of("Анаконда", "Собака", "Кошка", "Белка");
            Map<Character, List<String>> result = words.stream()
                    .collect(groupingBy(s -> s.charAt(0)));
            System.out.println(result);
        }
        {
            List<Integer> numbers = List.of(10, 11, 12, 17, 15);
            Map<Boolean, List<Integer>> result = numbers.stream()
                    .collect(groupingBy(n -> n % 2 == 0));
            System.out.println(result);
        }
        {
            List<Integer> numbers = List.of(10, 11, 12, 13, 15);
            Double result = numbers.stream()
                    .collect(Collectors.averagingInt(n -> n));
            System.out.println(result);
        }
    }
}
