package demo.exam1.service;

import demo.exam1.dto.BookDto;
import demo.exam1.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Page<Book> getAllBooks(Pageable pageable);
    void saveBook(BookDto book);
    void updateBook(Long id, Book book);
    void deleteBook(Long id);
    Book getBookById(Long id);
    Page<Book> search(String keyword, Pageable pageable);
}
