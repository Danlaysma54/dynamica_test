package book.dynamica.service;

import book.dynamica.entity.jpa.RentBookView;
import book.dynamica.entity.jpa.TakenBookId;
import book.dynamica.repository.BookRepository;
import book.dynamica.repository.ClientRepository;
import book.dynamica.repository.RentBookRepository;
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
public class TakenBookService {

    private final RentBookRepository rentBookRepository;
    private final ClientRepository clientRepository;
    private final BookRepository bookRepository;

    @Transactional
    public void putTakenBook(TakenBookId takenBook) {
        log.debug("to putTakenBook");
        long start = startServiceTDimeCalculation();

        clientRepository.findById(takenBook.getClientId()).orElseThrow(() -> new IllegalArgumentException("Client not foud"));

        bookRepository.findById(takenBook.getBookId()).orElseThrow(() -> new IllegalArgumentException("no book found"));

        rentBookRepository.insertIntoRentBook(takenBook);

        log.info("from putTakenBook: timeElapsedMs=[{}]", endServiceTimeCalculation(start));
    }

    public List<RentBookView> getRentBooks(int page, int size) {
        log.debug("to getRentBooks");
        long start = startServiceTDimeCalculation();

        List<RentBookView> rentBookViews = rentBookRepository.getRentBookView(page, size);

        log.info("from getRentBooks: timeElapsedMs=[{}]", endServiceTimeCalculation(start));

        return rentBookViews;
    }
}
