package org.Temirjohn.Task_1;

import java.util.Scanner;

public class Main {
    public static Object Input(String input) {
        for (DataType type : DataType.values()) {
            Object res = type.parse(input);

            if (res != null) {
                return res;
            }
        }
        return input;
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String line = scanner.nextLine();
            Object res = Input(line);
            System.out.println(res.getClass().getSimpleName());
        }
    }
}