package com.tcs.bookproblem.dto;

import java.util.Objects;

public class PublisherDto {
	private int publisherId;
	private String publisherName;
	
	private BookDto book;

	public PublisherDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PublisherDto(int publisherId, String publisherName, BookDto book) {
		super();
		this.publisherId = publisherId;
		this.publisherName = publisherName;
		this.book = book;
	}

	public int getPublisherId() {
		return publisherId;
	}

	public void setPublisherId(int publisherId) {
		this.publisherId = publisherId;
	}

	public String getPublisherName() {
		return publisherName;
	}

	public void setPublisherName(String publisherName) {
		this.publisherName = publisherName;
	}

	public BookDto getBook() {
		return book;
	}

	public void setBook(BookDto book) {
		this.book = book;
	}

	@Override
	public String toString() {
		return "PublisherDto [publisherId=" + publisherId + ", publisherName=" + publisherName + ", book=" + book + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(book, publisherId, publisherName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PublisherDto other = (PublisherDto) obj;
		return Objects.equals(book, other.book) && publisherId == other.publisherId
				&& Objects.equals(publisherName, other.publisherName);
	}
	
}
