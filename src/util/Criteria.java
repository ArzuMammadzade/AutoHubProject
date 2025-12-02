package util;

@FunctionalInterface
public interface Criteria<T> {
    boolean test(T t);
}
