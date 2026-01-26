package com.nickngn.hexa2.core.result;

/**
 * Exception thrown when attempting to unwrap a Result in an invalid state.
 * Similar to Rust's panic when unwrapping None or Err.
 */
public class ResultException extends RuntimeException {

    public ResultException(String message) {
        super(message);
    }

    public ResultException(String message, Throwable cause) {
        super(message, cause);
    }
}
