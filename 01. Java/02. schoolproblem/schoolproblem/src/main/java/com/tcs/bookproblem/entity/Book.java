package com.tcs.bookproblem.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int bookId;
	private int price;
	private String bookName;
	
	@ManyToOne
	private Genre genre;
	@ManyToOne
	private Publisher publisher;
	
	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Book(int bookId, int price, String bookName, Genre genre, Publisher publisher) {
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

	public Genre getGenre() {
		return genre;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}

	public Publisher getPublisher() {
		return publisher;
	}

	public void setPublisher(Publisher publisher) {
		this.publisher = publisher;
	}

	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", price=" + price + ", bookName=" + bookName + ", genre=" + genre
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
		Book other = (Book) obj;
		return bookId == other.bookId && Objects.equals(bookName, other.bookName) && Objects.equals(genre, other.genre)
				&& price == other.price && Objects.equals(publisher, other.publisher);
	}

}
