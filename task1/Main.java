package hw_streamapi.task1;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    static void main(String[] args) {
        {
            MathOperation add = (a, b) -> a + b;
            MathOperation subtract = (a, b) -> a - b;
            MathOperation multiplay = (a, b) -> a * b;
            MathOperation divide = (a, b) -> a / b;

            System.out.println(add.operate(10.1, 1.2));
            System.out.println(subtract.operate(10.1, 1.2));
            System.out.println(multiplay.operate(10.1, 1.2));
            System.out.println(divide.operate(10.1, 1.2));
        }
        {
            Runnable r = new Runnable() {
                @Override
                public void run() {
                    System.out.println("Привет");
                }
            };
            r.run();
        }
        {
            Predicate<Integer> isPositive = x -> x % 2 == 0;
            System.out.println(isPositive.test(2));
            System.out.println(isPositive.test(3));
            System.out.println(isPositive.test(4));
        }
        {
            Function<String, Integer> isEven = String::length;
            System.out.println(isEven.apply("строка"));
        }
        {
            Consumer<String> challengeString = System.out::println;
            challengeString.accept("Привет");
        }
    }
}
