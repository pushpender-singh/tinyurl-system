
package com.example.tinyurl.exception;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<String> handle() {
        return ResponseEntity.status(404).body("Short URL not found");
    }

}
