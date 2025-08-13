package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getBookById(Long id){
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Книга не найдена"));
    }

    public List<Book> getBookByGenre(String genre){
        return bookRepository.findByGenre(genre);
    }

    public Set<String> getAllGenres(){
        Set<String> genres = new HashSet<>();
        List<Book> books = bookRepository.findAll();
        for(Book book : books){
            genres.add(book.getGenre());
        }
        return genres;
    }
}
