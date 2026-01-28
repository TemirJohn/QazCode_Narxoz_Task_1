package org.Temirjohn.Task_2;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Task_3 {
    public static void main(String[] args) {
        List<String> data = List.of("  10  ", "23", "  ", "abc", " 42 ", "100");

        Function<String, String> trim = String::trim;
        Predicate<String> isNotEmty = s -> !s.isEmpty();
        Predicate<Integer> isEven = i -> i % 2 == 0;

        Function<String, Result<Integer>> parseSafe = s -> {
            try {
                return Result.succses(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                return Result.fault("Not number: " + s);
            }
        };

        Function<String, Result<Integer>> pipline = input ->
                Result.succses(input)
                        .map(trim)
                        .filter(isNotEmty, "Empty Input")
                        .flatMap(parseSafe)
                        .filter(isEven, "Not Even");


        List<Integer> result = data.stream()
                .map(pipline)
                .filter(Result::isSuccess)
                .map(Result::getValue)
                .collect(Collectors.toList());

        int sum = result.stream().mapToInt(Integer::intValue).sum();

        System.out.println(result);
        System.out.println(sum);

    }
}
