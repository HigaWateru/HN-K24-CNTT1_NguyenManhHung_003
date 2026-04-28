package demo.exam1.controller;

import demo.exam1.dto.BookDto;
import demo.exam1.model.Book;
import demo.exam1.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    @GetMapping
    public String listBooks(@PageableDefault(size = 5) Pageable pageable, Model model) {
        Page<Book> bookPage = bookService.getAllBooks(pageable);
        model.addAttribute("bookPage", bookPage);
        return "list-books";
    }

    @GetMapping("/add-book")
    public String showFormAddBook(Model model) {
        model.addAttribute("book", new BookDto());
        model.addAttribute("formAction", "/add-book");
        return "form-book";
    }

    @PostMapping("/add-book")
    public String saveBook(@Valid @ModelAttribute("book") BookDto book, BindingResult bindingResult, Model model) {
        if(bindingResult.hasErrors()) {
            model.addAttribute("book", book);
            model.addAttribute("formAction", "/add-book");
            return "form-book";
        }
        bookService.saveBook(book);
        return "redirect:/";
    }

    @GetMapping("/edit-book/{id}")
    public String showFormEditBook(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id);
        BookDto bookDto = new BookDto(book.getTitle(), book.getAuthor(), book.getDate());
        model.addAttribute("book", bookDto);
        model.addAttribute("formAction", "/edit-book/" + id);
        return "form-book";
    }

    @PostMapping("/edit-book/{id}")
    public String updateBook(@PathVariable Long id, @Valid @ModelAttribute("book") BookDto book, BindingResult bindingResult, Model model) {
        if(bindingResult.hasErrors()) {
            model.addAttribute("book", book);
            model.addAttribute("formAction", "/edit-book/" + id);
            return "form-book";
        }

        Book bookToUpdate = bookService.getBookById(id);
        bookToUpdate.setTitle(book.getTitle());
        bookToUpdate.setAuthor(book.getAuthor());
        bookToUpdate.setDate(book.getDate());
        bookService.updateBook(id, bookToUpdate);

        return "redirect:/";
    }

    @GetMapping("/delete-book/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/";
    }

    @GetMapping("/search-book")
    public String search(@RequestParam("keyword") String keyword, @PageableDefault(size = 5) Pageable pageable, Model model) {
        Page<Book> bookPage = bookService.search(keyword, pageable);
        model.addAttribute("bookPage", bookPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("isSearch", true);
        return "list-books";
    }
}
