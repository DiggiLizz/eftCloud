package cl.duoc.cdy2204.eventos_servicio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class ManejadorGlobalErrores {

    // devolver 400 claro para evidencias
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> errorArgumentoInvalido(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
        Map.of(
            "codigo", "ARGUMENTO_INVALIDO",
            "mensaje", ex.getMessage(),
            "timestamp", Instant.now().toString()
        )
        );
    }
}