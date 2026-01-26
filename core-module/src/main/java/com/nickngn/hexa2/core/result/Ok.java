package com.nickngn.hexa2.core.result;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Represents a successful Result containing a value.
 *
 * @param <T> the type of the success value
 * @param <E> the type of the error value
 */
public record Ok<T, E>(T value) implements Result<T, E> {

    @Override
    public boolean isOk() {
        return true;
    }

    @Override
    public boolean isErr() {
        return false;
    }

    @Override
    public T unwrap() {
        return value;
    }

    @Override
    public T unwrapOr(T defaultValue) {
        return value;
    }

    @Override
    public T unwrapOrElse(Supplier<? extends T> supplier) {
        return value;
    }

    @Override
    public T expect(String message) {
        return value;
    }

    @Override
    public E unwrapErr() {
        throw new ResultException("Called unwrapErr on an Ok value: " + value);
    }

    @Override
    public E expectErr(String message) {
        throw new ResultException(message + ": " + value);
    }

    @Override
    public Optional<T> ok() {
        return Optional.ofNullable(value);
    }

    @Override
    public Optional<E> err() {
        return Optional.empty();
    }

    @Override
    public <U> Result<U, E> map(Function<? super T, ? extends U> mapper) {
        Objects.requireNonNull(mapper, "mapper must not be null");
        return new Ok<>(mapper.apply(value));
    }

    @Override
    public <F> Result<T, F> mapErr(Function<? super E, ? extends F> mapper) {
        return new Ok<>(value);
    }

    @Override
    public <U> Result<U, E> andThen(Function<? super T, ? extends Result<U, E>> mapper) {
        Objects.requireNonNull(mapper, "mapper must not be null");
        return mapper.apply(value);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <F> Result<T, F> orElse(Function<? super E, ? extends Result<T, F>> mapper) {
        return (Result<T, F>) this;
    }

    @Override
    public Result<T, E> inspect(Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "consumer must not be null");
        consumer.accept(value);
        return this;
    }

    @Override
    public Result<T, E> inspectErr(Consumer<? super E> consumer) {
        return this;
    }

    @Override
    public <U> U match(Function<? super T, ? extends U> okMapper, Function<? super E, ? extends U> errMapper) {
        Objects.requireNonNull(okMapper, "okMapper must not be null");
        return okMapper.apply(value);
    }
}
