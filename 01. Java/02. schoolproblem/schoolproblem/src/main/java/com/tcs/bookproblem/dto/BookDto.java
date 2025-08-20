package com.tcs.bookproblem.dto;

import java.util.Objects;

public class BookDto {
	private int bookId;
	private int price;
	private String bookName;
	
	private GenreDto genre;
	private PublisherDto publisher;
	
	public BookDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BookDto(int bookId, int price, String bookName, GenreDto genre, PublisherDto publisher) {
		super();
		this.bookId = bookId;
		this.price = price;
		this.bookName = bookName;
		this.genre = genre;
		this.publisher = publisher;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public GenreDto getGenre() {
		return genre;
	}

	public void setGenre(GenreDto genre) {
		this.genre = genre;
	}

	public PublisherDto getPublisher() {
		return publisher;
	}

	public void setPublisher(PublisherDto publisher) {
		this.publisher = publisher;
	}

	@Override
	public String toString() {
		return "BookDto [bookId=" + bookId + ", price=" + price + ", bookName=" + bookName + ", genre=" + genre
				+ ", publisher=" + publisher + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(bookId, bookName, genre, price, publisher);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BookDto other = (BookDto) obj;
		return bookId == other.bookId && Objects.equals(bookName, other.bookName) && Objects.equals(genre, other.genre)
				&& price == other.price && Objects.equals(publisher, other.publisher);
	}
	
}
