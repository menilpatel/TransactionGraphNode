package com.graph.exception;

import com.graph.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(NodeNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNodeNotFound(NodeNotFoundException ex) {

    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(new ErrorResponse("NODE_NOT_FOUND", ex.getMessage()));
  }

  @ExceptionHandler(CycleDetectedException.class)
  public ResponseEntity<ErrorResponse> handleCycle(CycleDetectedException ex) {

    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(new ErrorResponse("CYCLE_DETECTED", ex.getMessage()));
  }
}
