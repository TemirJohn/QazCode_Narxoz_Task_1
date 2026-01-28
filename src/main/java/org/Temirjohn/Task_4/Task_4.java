package org.Temirjohn.Task_4;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task_4 {
    public static void main(String[] args) {
        String template = "Hello ${name}, balance = ${balance:0.00}";

        Map<String, Object> context = new HashMap<>();
        context.put("name", "John");
        context.put("balance", 100.2412123);

        String res = render(template, context);
        System.out.println(res);
    }

    public static String render(String template, Map<String, Object> data) {
        Pattern pattern = Pattern.compile("\\$\\{(.*?)\\}");
        Matcher matcher = pattern.matcher(template);

        StringBuilder builder = new StringBuilder();

        while (matcher.find()) {
            String content = matcher.group(1);

            String key = content;
            String formatMask = null;

            if (content.contains(":")) {
                String[] parts = content.split(":", 2);
                key = parts[0];
                formatMask = parts[1];
            }

            Object value = data.get(key);
            String replacement = "";

            if (value != null) {
                if (formatMask != null && value instanceof Number) {
                    DecimalFormat df = new DecimalFormat(formatMask);
                    replacement = df.format(value);
                } else {
                    replacement = value.toString();
                }
            }

            matcher.appendReplacement(builder, Matcher.quoteReplacement(replacement));
        }

        matcher.appendTail(builder);
        return builder.toString();
    }

}
