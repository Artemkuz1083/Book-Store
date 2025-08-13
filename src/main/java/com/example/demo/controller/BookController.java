package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import java.util.Set;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping("/")
    public String mainWindow(Model model){
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        Set<String> genres = bookService.getAllGenres();
        model.addAttribute("genres", genres);
        return "main";
    }

    @GetMapping("/books")
    public String books(Model model){
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        Set<String> genres = bookService.getAllGenres();
        model.addAttribute("genres", genres);
        return "books";
    }

    @GetMapping("/book/{id}")
    public String productInfo(@PathVariable Long id, Model model){
        Book book = bookService.getBookById(id);
        model.addAttribute("bookById", book);
        Set<String> genres = bookService.getAllGenres();
        model.addAttribute("genres", genres);
        return "book_info";
    }

    @GetMapping("/genre/{genre}")
    public String productInfo(@PathVariable String genre, Model model){
        List<Book> books = bookService.getBookByGenre(genre);
        model.addAttribute("genre", genre);
        model.addAttribute("books", books);
        Set<String> genres = bookService.getAllGenres();
        model.addAttribute("genres", genres);
        return "genre";
    }
}
