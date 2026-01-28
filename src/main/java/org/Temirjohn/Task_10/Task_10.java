package org.Temirjohn.Task_10;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LongSummaryStatistics;
import java.util.stream.Stream;

public class Task_10 {
    private static final String UTF8_BOM = "\uFEFF";

    public static void main(String[] args) {
        String filePath = "large_data.csv";
        processFile(filePath);
    }

    public static void processFile(String filePath) {
        Path path = Paths.get(filePath);

        try (Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
            long startTime = System.currentTimeMillis();

            LongSummaryStatistics stats = lines
                    .map(line -> line.startsWith(UTF8_BOM) ? line.substring(1) : line)
                    .filter(line -> line != null && !line.trim().isEmpty())
                    .filter(line -> !line.startsWith("#"))
                    .mapToLong(String::length)
                    .summaryStatistics();

            long endTime = System.currentTimeMillis();

            System.out.println("Total lines processed: " + stats.getCount());
            System.out.println("Total length of characters: " + stats.getSum());
            System.out.println("Maximum string length: " + stats.getMax());
            System.out.println("Maximum string length: " + stats.getAverage());
            System.out.println("Execution time: " + (endTime - startTime) + " мs");
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}
