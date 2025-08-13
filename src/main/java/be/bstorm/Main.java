package be.bstorm;

import be.bstorm.entities.Author;
import be.bstorm.entities.Book;
import be.bstorm.repositories.BookRepository;

public class Main {
    public static void main(String[] args) {

        BookRepository bookRepository = new BookRepository();

        Book book = new Book("123","Toto à la playa","...",1);

        Integer id = bookRepository.add(book);

        bookRepository.findAll().forEach(System.out::println);

        book.setTitle("Toto au café");

        bookRepository.update(id, book);

        System.out.println(bookRepository.findById(id));

        DemoGenerique<Book> demo = new DemoGenerique<>();

        DemoGenerique<Author> demo2 = new DemoGenerique<>();

        DemoGenerique<Integer> demo3 = new DemoGenerique<>();

        demo.add(book);

        demo2.add(new Author());

        demo3.add(1);
    }
}