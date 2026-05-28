package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        log.debug("Getting all books");

        List<Book> books = bookRepository.findAll();

        log.info("Found {} books", books.size());

        return books;
    }

    public Book getBookById(Long id) {
        log.debug("Getting book with id {}", id);

        return bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book not found with id {}", id);
                    return new BookNotFoundException("Book not found");
                });
    }

    public Book createBook(Book book) {
        log.debug("Creating book {}", book);

        Book savedBook = bookRepository.save(book);

        log.info("Created book with id {}", savedBook.getId());

        return savedBook;
    }

    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = getBookById(id);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setCategory(updatedBook.getCategory());
        existingBook.setQuantity(updatedBook.getQuantity());

        return bookRepository.save(existingBook);
    }

    public Book patchBook(Long id, Map<String, Object> updates) {

        Book existingBook = getBookById(id);

        if (updates.containsKey("title")) {
            existingBook.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("author")) {
            existingBook.setAuthor((String) updates.get("author"));
        }

        if (updates.containsKey("category")) {
            existingBook.setCategory((String) updates.get("category"));
        }

        if (updates.containsKey("quantity")) {
            existingBook.setQuantity((Integer) updates.get("quantity"));
        }

        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {

        Book existingBook = getBookById(id);

        bookRepository.delete(existingBook);

        log.info("Deleted book with id {}", id);
    }
}