package com.cts.com.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHadler {
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity <?> handleResourceNotFoundException(ResourceNotFoundException exception, WebRequest request){
     ErrorDetails ed =  new ErrorDetails(new Date(),exception.getMessage(),request.getDescription(false));
     log.info("ResourceNotFoundException");
     return  new ResponseEntity <>(ed,HttpStatus.NOT_FOUND);
	}
}
