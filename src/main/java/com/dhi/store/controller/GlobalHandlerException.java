//package com.dhi.store.controller;
//
//import org.springframework.context.support.DefaultMessageSourceResolvable;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.FieldError;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@ControllerAdvice
//public class GlobalHandlerException {
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, String>> handleValidationError(MethodArgumentNotValidException exception) {
//        Map<String, String> errors = exception.getBindingResult()
//                .getFieldErrors()
//                .stream()
//                .collect(Collectors.toMap(
//                        FieldError::getField,
//                        DefaultMessageSourceResolvable::getDefaultMessage
//                ));
//
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//}
