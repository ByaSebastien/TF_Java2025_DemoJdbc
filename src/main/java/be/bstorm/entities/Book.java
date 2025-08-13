package be.bstorm.entities;

import be.bstorm.annotations.QueryIgnore;

import java.util.Objects;

public class Book {

    private String isbn;
    private String title;
    private String description;
    private Integer author_id;
    // Navigation property
    @QueryIgnore
    private Author author;

    public Book() {}

    public Book(String isbn, String title, String description, Integer authorId) {
        this.isbn = isbn;
        this.title = title;
        this.description = description;
        this.author_id = authorId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getAuthor_id() {
        return author_id;
    }

    public void setAuthor_id(Integer author_id) {
        this.author_id = author_id;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author_id = author.getId();
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn) && Objects.equals(title, book.title) && Objects.equals(description, book.description) && Objects.equals(author_id, book.author_id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, title, description, author_id);
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", authorId=" + author_id +
                ", author=" + author +
                '}';
    }
}
