package com.it211_ss10_04.controller;


import com.it211_ss10_04.model.BusinessException;
import com.it211_ss10_04.model.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler({BusinessException.class, MethodArgumentNotValidException.class})
    public ResponseEntity<?> handleBusinessAndValidation(Exception ex) {
        if (ex instanceof MethodArgumentNotValidException) {
            MethodArgumentNotValidException manv = (MethodArgumentNotValidException) ex;
            String message = manv.getBindingResult().getFieldErrors().stream()
                    .map(e -> e.getField() + ": " + e.getDefaultMessage())
                    .collect(Collectors.joining("; "));
            log.warn("Validation failed: {}", message);
            ErrorResponse er = new ErrorResponse()
                    .with("status", 400)
                    .with("errorCode", "PROMO_INVALID")
                    .with("message", message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(er.getBody());
        } else {
            BusinessException be = (BusinessException) ex;
            log.warn("Business error: {}", be.getMessage());
            ErrorResponse er = new ErrorResponse()
                    .with("status", 400)
                    .with("errorCode", "PROMO_INVALID")
                    .with("message", be.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(er.getBody());
        }
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAll(Exception e) {
        log.error("Lỗi hệ thống nghiêm trọng: ", e);
        ErrorResponse er = new ErrorResponse()
                .with("status", 500)
                .with("message", "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(er.getBody());
    }

}
