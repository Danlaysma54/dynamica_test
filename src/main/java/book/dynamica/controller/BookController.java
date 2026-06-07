package book.dynamica.controller;


import book.dynamica.entity.jpa.Book;
import book.dynamica.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;


@Slf4j
@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
@Validated
public class BookController {

    private final BookService bookService;

    @GetMapping("/getBooks")
    public ResponseEntity<?> getBooks(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        try {
            List<Book> books = bookService.getBooks(page, size);
            return new ResponseEntity<>(books, HttpStatus.OK);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/putBook")
    public ResponseEntity<?> putBook(@Valid @RequestBody Book bookReq) {
        try {
            bookService.putBook(bookReq);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (DataIntegrityViolationException e) {
            log.warn("book has already been added, isbn=[{}]", bookReq.getId());
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PatchMapping("/editBook")
    public ResponseEntity<?> editBook(@Valid @RequestBody Book bookReq) {
        try {
            bookService.updateBook(bookReq);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            log.warn("book is not found, isbn=[{}]", bookReq.getId());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
