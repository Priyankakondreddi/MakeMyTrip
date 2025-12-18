package com.main.responseDto;

import java.util.List;

import com.main.model.Users;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class ResponseDto {
	private Integer statusCode;
	private String status;
	private String message;
	private Object user;
	private List<Users> users;

	public ResponseDto(Integer statusCode, String status, String message, Object user) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.user = user;
	}

	public ResponseDto(Integer statusCode, String status, String message, List<Users> users) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.users = users;
	}

	public ResponseDto(Integer statusCode, String status, String message) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
	}

}
