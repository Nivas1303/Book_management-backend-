package com.js.book_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.js.book_management.DTO.AuthorUpdateDTO;
import com.js.book_management.DTO.BookDTO;
import com.js.book_management.DTO.BookUpdateDTO;
import com.js.book_management.Service.BookService;
import com.js.book_management.model.Author;
import com.js.book_management.model.Book;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/books")
@PreAuthorize("isAuthenticated()")
@CrossOrigin(origins="*")
@SecurityRequirement(name = "bearerAuth")
public class BookController {

    @Autowired
    private BookService bookservice;

    @GetMapping("/getall")
    public List<Book> getAllBooks() {
        return bookservice.getallbooks();
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody BookDTO dto) {
        Book savedBook = bookservice.createBook(dto);
        return ResponseEntity.ok(savedBook);
    }

    @PutMapping("/update/book/{id}")
    public ResponseEntity<Book> updateBookDetails(@PathVariable Long id, @RequestBody BookUpdateDTO dto) {
        Book updatedBook = bookservice.updateBookOnly(id, dto);
        return ResponseEntity.ok(updatedBook);
    }

    @PutMapping("/update/author/{id}")
    public ResponseEntity<Author> updateAuthorDetails(@PathVariable Long id, @RequestBody AuthorUpdateDTO dto) {
        Author updatedAuthor = bookservice.updateAuthorOnly(id, dto);
        return ResponseEntity.ok(updatedAuthor);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookservice.delete(id);
    }

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String keyword) {
        return bookservice.searchBook(keyword);
    }

    @GetMapping("/sort")
    public List<Book> sortBooksByPriceAsc() {
        return bookservice.sortBookByPrice();
    }

    @GetMapping("/filter")
    public List<Book> filterBooksByGenre(@RequestParam String genre) {
        return bookservice.filterByGenre(genre);
    }

    @PostMapping("/author")
    public ResponseEntity<Author> createAuthor(@RequestBody Author author) {
        Author savedAuthor = bookservice.createAuthor(author);
        return ResponseEntity.ok(savedAuthor);
    }
}
