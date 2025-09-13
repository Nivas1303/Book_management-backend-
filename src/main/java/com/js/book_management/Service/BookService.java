package com.js.book_management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.js.book_management.DTO.AuthorUpdateDTO;
import com.js.book_management.DTO.BookDTO;
import com.js.book_management.DTO.BookUpdateDTO;
import com.js.book_management.Repository.AuthorRepository;
import com.js.book_management.Repository.BookRepository;
import com.js.book_management.exception.BookNotFoundException;
import com.js.book_management.model.Author;
import com.js.book_management.model.Book;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    @Autowired
    private AuthorRepository authorRepository;
    
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    public List<Book> getallbooks() {
        return repo.findAll();
    }

    public Book createBook(BookDTO dto) {
        Author author = authorRepository.findById(dto.getAuthorId())
            .orElseThrow(() -> new RuntimeException("Author not found"));

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(author);
        book.setGenre(dto.getGenre());
        book.setPublishyear(dto.getPublishyear());
        book.setPrice(dto.getPrice());

        return repo.save(book);
    }

    public Book updateBookOnly(Long id, BookUpdateDTO dto) {
        Book existingBook = repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));

        existingBook.setTitle(dto.getTitle());
        existingBook.setGenre(dto.getGenre());
        existingBook.setPublishyear(dto.getPublishyear());
        existingBook.setPrice(dto.getPrice());

        return repo.save(existingBook);
    }

    public Author updateAuthorOnly(Long id, AuthorUpdateDTO dto) {
        Author existingAuthor = authorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Author not found"));

        existingAuthor.setName(dto.getName());
        existingAuthor.setEmailId(dto.getEmailId());
        existingAuthor.setAbout(dto.getAbout());

        return authorRepository.save(existingAuthor);
    }



    public void delete(Long Id) {
        repo.deleteById(Id);
    }


    public List<Book> searchBook(String keyword) {
        logger.info("Searching books with keyword: {}", keyword);
        List<Book> books = repo.findByTitleContainingIgnoreCase(keyword);
        if (books.isEmpty()) {
            logger.warn("No books found for keyword: {}", keyword);
            throw new BookNotFoundException("No books found with keyword: " + keyword);
        }
        return books;
    }


    public List<Book> sortBookByPrice() {
        return repo.findAll(Sort.by("price").ascending());
    }

    public List<Book> filterByGenre(String genre) {
        return repo.findByGenre(genre);
    }

    public Author createAuthor(Author author) {
        return authorRepository.save(author);
    }
}
