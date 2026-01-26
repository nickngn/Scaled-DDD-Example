package com.nickngn.hexa2.core.result;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * A Result type inspired by Rust's Result<T, E>.
 * Represents either success (Ok) or failure (Err).
 *
 * @param <T> the type of the success value
 * @param <E> the type of the error value
 */
public sealed interface Result<T, E> permits Ok, Err {

    // Factory methods
    static <T, E> Result<T, E> ok(T value) {
        return new Ok<>(value);
    }

    static <T, E> Result<T, E> err(E error) {
        return new Err<>(error);
    }

    // Query methods
    boolean isOk();

    boolean isErr();

    // Unwrap methods
    T unwrap();

    T unwrapOr(T defaultValue);

    T unwrapOrElse(Supplier<? extends T> supplier);

    T expect(String message);

    E unwrapErr();

    E expectErr(String message);

    // Conversion to Optional
    Optional<T> ok();

    Optional<E> err();

    // Transformation methods
    <U> Result<U, E> map(Function<? super T, ? extends U> mapper);

    <F> Result<T, F> mapErr(Function<? super E, ? extends F> mapper);

    <U> Result<U, E> andThen(Function<? super T, ? extends Result<U, E>> mapper);

    <F> Result<T, F> orElse(Function<? super E, ? extends Result<T, F>> mapper);

    // Side-effect methods
    Result<T, E> inspect(Consumer<? super T> consumer);

    Result<T, E> inspectErr(Consumer<? super E> consumer);

    // Pattern matching helper
    <U> U match(Function<? super T, ? extends U> okMapper, Function<? super E, ? extends U> errMapper);
}
