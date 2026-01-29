package org.Temirjohn.Task_2;

import java.util.List;
import java.util.stream.Collectors;


public class Task_3 {
    public static void main(String[] args) {
        List<String> data = List.of("  28  ", "72", "  ", "qweqweqwe", " 53 ", "100");

        List<Integer> res = data.stream()
                .map(Steps.trim())
                .filter(Steps.notEmpty())
                .filter(Steps.isNum())
                .map(Steps.toInt())
                .filter(Steps.even())
                .toList();


        int sum = data.stream()
                .map(Steps.trim())
                .filter(Steps.notEmpty())
                .filter(Steps.isNum())
                .map(Steps.toInt())
                .filter(Steps.even())
                .mapToInt(Integer::intValue)
                .sum();

        double avr = data.stream()
                .map(Steps.trim())
                .filter(Steps.notEmpty())
                .filter(Steps.isNum())
                .map(Steps.toInt())
                .filter(Steps.even())
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);


        System.out.println(res);
        System.out.println(sum);
        System.out.println(avr);

    }
}
