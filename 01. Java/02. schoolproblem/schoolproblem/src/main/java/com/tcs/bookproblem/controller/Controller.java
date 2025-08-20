package com.tcs.bookproblem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.bookproblem.dto.BookDto;
import com.tcs.bookproblem.dto.ResponseDto;
import com.tcs.bookproblem.exception.BookProblemApplicationException;
import com.tcs.bookproblem.service.BookService;
import com.tcs.bookproblem.service.GenreService;
import com.tcs.bookproblem.service.PublisherService;


@CrossOrigin
@RestController
@RequestMapping("/bookproblem")
public class Controller {
	@Autowired
	BookService bookService;
	@Autowired
	GenreService genreService;
	@Autowired
	PublisherService publisherService;
	
//	API's
	
	@PostMapping("/addBook")
	public ResponseEntity<ResponseDto<BookDto>> addFlight(@RequestBody BookDto bookDto) throws BookProblemApplicationException{
		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto<BookDto>(bookService.addBook(bookDto), null, "Book Successfully Added", true));
		
	}
	
	
	
}
