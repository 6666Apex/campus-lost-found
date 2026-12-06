package com.example.campuslostfound.exception;

import com.example.campuslostfound.common.Result;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 处理参数不合法的异常
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Result> handleIllegalArgument(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest().body(
                Result.error(400, exception.getMessage())
        );
    }

    // 处理资源不存在的异常
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Result> handleNotFound(
            NotFoundException exception) {

        return ResponseEntity.status(404).body(
                Result.error(404, exception.getMessage())
        );
    }

    // 处理权限不足的异常
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<Result> handleForbidden(
            ForbiddenException exception) {

        return ResponseEntity.status(403).body(
                Result.error(403, exception.getMessage())
        );
    }

    // 处理参数校验失败的异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result> handleValidation(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return ResponseEntity.badRequest().body(
                Result.error(400, message)
        );
    }
}