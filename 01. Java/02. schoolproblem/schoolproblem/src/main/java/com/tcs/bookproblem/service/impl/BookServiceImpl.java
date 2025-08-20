package com.tcs.bookproblem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.bookproblem.dto.BookDto;
import com.tcs.bookproblem.repository.BookRepository;
import com.tcs.bookproblem.repository.GenreRepository;
import com.tcs.bookproblem.repository.PublisherRepository;
import com.tcs.bookproblem.service.BookService;

@Service
public class BookServiceImpl implements BookService{
	
	@Autowired
	BookRepository bookRepository;
	@Autowired
	GenreRepository genreRepository;
	@Autowired
	PublisherRepository publisherRepository;
	
	@Override
	public BookDto addBook(BookDto bookDto) {
		// TODO Auto-generated method stub
		return null;
	}

}
