package org.Temirjohn.Task_2;

import java.util.function.Function;
import java.util.function.Predicate;

public class Result<T> {
    private final T value;
    private final String errorMessage;

    private Result(T value, String errorMessage) {
        this.value = value;
        this.errorMessage = errorMessage;
    }

    public static <T> Result<T> succses(T value) {
        return new Result<>(value, null);
    }

    public static <T> Result<T> fault(String message) {
        return new Result<>(null, message);
    }

    public boolean isSuccess() {return errorMessage == null;}
    public T getValue() {return value;}

    public <R> Result<R> map(Function<T, R> mapper) {
        if (!isSuccess()) return Result.fault(errorMessage);
        return Result.succses(mapper.apply(value));
    }

    public <R> Result<R> flatMap(Function<T, Result<R>> mapper) {
        if (!isSuccess()) return Result.fault(errorMessage);
        return mapper.apply(value);
    }

    public Result<T> filter(Predicate<T> predicate, String error) {
        if (!isSuccess()) return this;
        if (predicate.test(value)) return this;
        return Result.fault(error);
    }
}
