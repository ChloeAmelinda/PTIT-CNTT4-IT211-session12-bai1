package project.bai1.service;

import org.springframework.stereotype.Service;
import project.bai1.enity.Book;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    private Long idCounter = 1L;

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {

        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));
    }

    public Book createBook(Book book) {

        book.setId(idCounter++);

        books.add(book);

        return book;
    }

    public Book updateBook(Long id, Book updatedBook) {

        Book book = getBookById(id);

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setPrice(updatedBook.getPrice());

        return book;
    }

    public void deleteBook(Long id) {

        Book book = getBookById(id);

        books.remove(book);
    }
}
