package com.tcs.bookproblem.dto;

import java.util.Objects;

public class GenreDto {
	private int genreId;
	private String genreName;
	
	private BookDto book;

	public GenreDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GenreDto(int genreId, String genreName, BookDto book) {
		super();
		this.genreId = genreId;
		this.genreName = genreName;
		this.book = book;
	}

	public int getGenreId() {
		return genreId;
	}

	public void setGenreId(int genreId) {
		this.genreId = genreId;
	}

	public String getGenreName() {
		return genreName;
	}

	public void setGenreName(String genreName) {
		this.genreName = genreName;
	}

	public BookDto getBook() {
		return book;
	}

	public void setBook(BookDto book) {
		this.book = book;
	}

	@Override
	public String toString() {
		return "GenreDto [genreId=" + genreId + ", genreName=" + genreName + ", book=" + book + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(book, genreId, genreName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		GenreDto other = (GenreDto) obj;
		return Objects.equals(book, other.book) && genreId == other.genreId
				&& Objects.equals(genreName, other.genreName);
	}
	
}
