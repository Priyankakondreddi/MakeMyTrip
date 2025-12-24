package com.main.globalExceptionHandling;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.main.responseDto.ErrorResponseDto;
import com.main.utility.Constants;

@RestControllerAdvice
public class GlobalExceptionHandling {

	@ExceptionHandler(InvalidUserDetailsException.class)
	public ResponseEntity<ErrorResponseDto> invalidUserDetailsException(InvalidUserDetailsException ex){
		List<String> list=new ArrayList<>();
		list.add("Error : Invalid Details");
		list.add("Error Message: "+ex.getLocalizedMessage());
		return ResponseEntity.ok(new ErrorResponseDto(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILURE,"Not Valid ",list));
	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponseDto> userNotFoundException(UserNotFoundException ex){
		List<String> list=new ArrayList<>();
		list.add("Error : Wrong userName");
		list.add("Error Message: "+ex.getLocalizedMessage());
		return ResponseEntity.ok(new ErrorResponseDto(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILURE,"Not Valid userName ",list));
	}
}
