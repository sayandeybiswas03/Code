package com.tcs.flightproblem.controller.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.tcs.flightproblem.controller.Controller;
import com.tcs.flightproblem.dto.ErrorDto;
import com.tcs.flightproblem.dto.ResponseDto;
import com.tcs.flightproblem.exception.FlightProblemApplicationException;

@RestControllerAdvice(assignableTypes= {Controller.class})
public class ControllerExceptionHandler {
	@ExceptionHandler(FlightProblemApplicationException.class)
	public ResponseEntity<ResponseDto<ErrorDto>> ApplicationExceptionHandler(Exception e, Throwable cause) {
		ResponseDto<ErrorDto> response = new ResponseDto<ErrorDto>(null, new ErrorDto(e.getMessage(), e.getCause()),
				"Exception Occured", false);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}
}
