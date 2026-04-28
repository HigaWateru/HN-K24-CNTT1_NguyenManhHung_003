package demo.exam1.service.impl;

import demo.exam1.dto.BookDto;
import demo.exam1.model.Book;
import demo.exam1.repository.BookRepository;
import demo.exam1.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    private void DtoToEntity(BookDto bookDto, Book book) {
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setDate(bookDto.getDate());
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Page<Book> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    @Override
    public void saveBook(BookDto book) {
        Book newBook = new Book();
        DtoToEntity(book, newBook);
        bookRepository.save(newBook);
    }

    @Override
    public void updateBook(Long id, Book book) {
        bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public Page<Book> search(String keyword, Pageable pageable) {
        return bookRepository.search(keyword, pageable);
    }

}
