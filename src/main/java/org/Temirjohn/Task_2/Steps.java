package org.Temirjohn.Task_2;

import java.util.function.Function;
import java.util.function.Predicate;

public class Steps {
    public static Function<String, String> trim() {
        return String::trim;
    }

    public static Function<String, Integer> toInt() {
        return Integer::parseInt;
    }

    public static Predicate<String> notEmpty() {
        return s -> !s.isEmpty();
    }

    public static Predicate<String> isNum() {
        return s -> s.matches("-?\\d+");
    }

    public static Predicate<Integer> even() {
        return s -> s % 2 == 0;
    }
}
