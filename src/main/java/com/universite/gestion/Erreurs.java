package com.universite.gestion;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class Erreurs {
    @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String,String> invalide(MethodArgumentNotValidException e) {
        return Map.of("message", e.getFieldErrors().get(0).getDefaultMessage());
    }
    @ExceptionHandler(DataIntegrityViolationException.class) @ResponseStatus(HttpStatus.CONFLICT)
    Map<String,String> conflit() { return Map.of("message", "Doublon ou donnee liee"); }
}
