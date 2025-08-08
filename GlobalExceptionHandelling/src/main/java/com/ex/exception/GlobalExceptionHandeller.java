package com.ex.exception;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandeller {
	
	
	@ExceptionHandler(exception =Exception.class)
	public ResponseEntity<Map<String ,Object>>globalEx(Exception ex){
		
		Map<String,Object>map=new ConcurrentHashMap<>();
		map.put("timestamp",LocalDateTime.now());
		map.put("HttpStatus",HttpStatus.BAD_REQUEST);
		map.put("Exception",ex.getLocalizedMessage());
		
		
		return new ResponseEntity<Map<String,Object>>(map,HttpStatus.BAD_REQUEST);
		
	}
	@ExceptionHandler(exception =StudentNotFound.class)
	public ResponseEntity<Map<String ,Object>>sNotFound(Exception ex){
		
		Map<String,Object>map=new ConcurrentHashMap<>();
		map.put("timestamp",LocalDateTime.now());
		map.put("HttpStatus",HttpStatus.BAD_REQUEST);
		map.put("Exception",ex.getLocalizedMessage());
		
		
		return new ResponseEntity<Map<String,Object>>(map,HttpStatus.BAD_REQUEST);
		
	}

}
