package be.bstorm;

import be.bstorm.entities.Author;
import be.bstorm.entities.Book;
import be.bstorm.repositories.AuthorRepository;
import be.bstorm.repositories.BookRepository;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        AuthorRepository authorRepository = new AuthorRepository();

        Author author = new Author("truc","muche", LocalDate.now());

        Integer authorId = authorRepository.save(author);

        BookRepository bookRepository = new BookRepository();

        Book book = new Book("123","Toto à la playa","...",authorId);

        String isbn = bookRepository.save(book);

        bookRepository.findAllWithAuthor().forEach(System.out::println);

        book.setTitle("Toto au café");

        bookRepository.update(isbn, book);

        System.out.println(bookRepository.findById(isbn));
    }
}