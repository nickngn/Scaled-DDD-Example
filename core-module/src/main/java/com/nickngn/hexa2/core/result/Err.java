package com.nickngn.hexa2.core.result;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Represents a failed Result containing an error.
 *
 * @param <T> the type of the success value
 * @param <E> the type of the error value
 */
public record Err<T, E>(E error) implements Result<T, E> {

    @Override
    public boolean isOk() {
        return false;
    }

    @Override
    public boolean isErr() {
        return true;
    }

    @Override
    public T unwrap() {
        throw new ResultException("Called unwrap on an Err value: " + error);
    }

    @Override
    public T unwrapOr(T defaultValue) {
        return defaultValue;
    }

    @Override
    public T unwrapOrElse(Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier must not be null");
        return supplier.get();
    }

    @Override
    public T expect(String message) {
        throw new ResultException(message + ": " + error);
    }

    @Override
    public E unwrapErr() {
        return error;
    }

    @Override
    public E expectErr(String message) {
        return error;
    }

    @Override
    public Optional<T> ok() {
        return Optional.empty();
    }

    @Override
    public Optional<E> err() {
        return Optional.ofNullable(error);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <U> Result<U, E> map(Function<? super T, ? extends U> mapper) {
        return (Result<U, E>) this;
    }

    @Override
    public <F> Result<T, F> mapErr(Function<? super E, ? extends F> mapper) {
        Objects.requireNonNull(mapper, "mapper must not be null");
        return new Err<>(mapper.apply(error));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <U> Result<U, E> andThen(Function<? super T, ? extends Result<U, E>> mapper) {
        return (Result<U, E>) this;
    }

    @Override
    public <F> Result<T, F> orElse(Function<? super E, ? extends Result<T, F>> mapper) {
        Objects.requireNonNull(mapper, "mapper must not be null");
        return mapper.apply(error);
    }

    @Override
    public Result<T, E> inspect(Consumer<? super T> consumer) {
        return this;
    }

    @Override
    public Result<T, E> inspectErr(Consumer<? super E> consumer) {
        Objects.requireNonNull(consumer, "consumer must not be null");
        consumer.accept(error);
        return this;
    }

    @Override
    public <U> U match(Function<? super T, ? extends U> okMapper, Function<? super E, ? extends U> errMapper) {
        Objects.requireNonNull(errMapper, "errMapper must not be null");
        return errMapper.apply(error);
    }
}
