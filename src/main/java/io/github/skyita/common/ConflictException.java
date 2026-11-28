package io.github.skyita.common;

/** Conflito de regra de negócio, como e-mail já cadastrado (HTTP 409). */
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}
