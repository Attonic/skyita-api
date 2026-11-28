package io.github.skyita.common;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.http.ProblemDetail;

/** Exemplo de teste unitário simples (sem subir o Spring). Use como modelo. */
class ApiExceptionHandlerTest {

    private final ApiExceptionHandler handler = new ApiExceptionHandler();

    @Test
    void notFoundVira404() {
        ProblemDetail pd = handler.notFound(new NotFoundException("Local não encontrado"));

        assertEquals(404, pd.getStatus());
        assertEquals("Local não encontrado", pd.getDetail());
    }

    @Test
    void conflitoVira409() {
        ProblemDetail pd = handler.conflict(new ConflictException("E-mail já cadastrado"));

        assertEquals(409, pd.getStatus());
        assertEquals("E-mail já cadastrado", pd.getDetail());
    }
}
