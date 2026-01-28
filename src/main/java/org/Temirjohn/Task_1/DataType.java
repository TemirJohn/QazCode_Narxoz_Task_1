package org.Temirjohn.Task_1;


import java.time.LocalDate;
import java.util.function.Function;

public enum DataType {
    INT(Integer::parseInt),
    DOUBLE(Double::parseDouble),
    BOOLEAN(DataType::BooleanNeed),
    LOCALDATE(LocalDate::parse),
    STRING(str -> str);

    private Function<String, Object> parses;

    DataType(Function<String, Object> parses) {
        this.parses = parses;
    }

    public Object parse(String value) {
        try {
            return parses.apply(value);
        } catch (Exception e) {
            return null;
        }
    }

    public static Boolean BooleanNeed(String str) {
        if ("true".equalsIgnoreCase(str)) return true;
        if ("false".equalsIgnoreCase(str)) return false;
        throw new IllegalArgumentException("Not a boolean");
    }
}
