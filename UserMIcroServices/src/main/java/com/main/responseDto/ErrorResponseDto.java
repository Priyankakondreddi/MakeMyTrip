package com.main.responseDto;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponseDto {
	private Integer statusCode;
	private String status;
	private String message;
	private List<String> listOfdetails;
	private Map<String, String> details;

	public ErrorResponseDto(Integer statusCode, String status, String message, List<String> listOfdetails) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.listOfdetails = listOfdetails;
	}

	public ErrorResponseDto(Integer statusCode, String status, String message, Map<String, String> details) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.details = details;
	}

	public ErrorResponseDto(Integer statusCode, String status, String message) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
	}

}
