package book.dynamica.service;


import book.dynamica.entity.jpa.Book;
import book.dynamica.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

import static book.dynamica.util.TimeUtil.endServiceTimeCalculation;
import static book.dynamica.util.TimeUtil.startServiceTDimeCalculation;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;


    public List<Book> getBooks(int page, int size) {
        log.debug("to getBooks");
        long start = startServiceTDimeCalculation();

        List<Book> books = bookRepository.getBooksWithPagination(size, page);

        log.info("from getBooks: timeElapsedMs=[{}]", endServiceTimeCalculation(start));
        return books;
    }


    @Transactional
    public void updateBook(Book book) {
        log.debug("to updateBook");
        long start = startServiceTDimeCalculation();
        Book existingBook =
                bookRepository.findById(book.getId()).orElseThrow(() -> new IllegalArgumentException("Book is not found"));

        existingBook.setAuthor(book.getAuthor());
        existingBook.setName(book.getName());

        log.info("from updateBook: timeElapsedMs=[{}]", endServiceTimeCalculation(start));

    }

    public void putBook(Book book) {
        log.debug("to putBook");
        long start = startServiceTDimeCalculation();

        bookRepository.save(book);

        log.info("from putBook: timeElapsedMs=[{}]", endServiceTimeCalculation(start));
    }

}
