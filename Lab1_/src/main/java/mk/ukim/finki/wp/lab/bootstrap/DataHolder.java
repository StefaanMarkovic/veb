package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import lombok.extern.apachecommons.CommonsLog;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Book> books =null;
    public static List<BookReservation> reservations =null;


    @PostConstruct
    public void init() {
        books = new ArrayList<>();
        books.add(new Book("The Hobbit","Fantasy",4.8));
        books.add(new Book("1984", "Dystopia", 4.6));
        books.add(new Book("Clean Code", "Programming", 4.7));
        books.add(new Book("Effective Java", "Programming", 4.5));
        books.add(new Book("Harry Potter and the Philosopher's Stone", "Fantasy", 4.6));
        books.add(new Book("The Pragmatic Programmer", "Programming", 4.4));
        books.add(new Book("The Lord of the Rings", "Fantasy", 4.9));
        books.add(new Book("To Kill a Mockingbird", "Classic", 4.3));
        books.add(new Book("The Alchemist", "Fiction", 4.0));
        books.add(new Book("Sapiens", "Non-fiction", 4.2));
    }

}
