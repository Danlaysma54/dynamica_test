package book.dynamica.repository;

import book.dynamica.entity.jpa.RentBookView;
import book.dynamica.entity.jpa.TakenBookId;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.List;

import static book.dynamica.util.TimeUtil.endServiceTimeCalculation;
import static book.dynamica.util.TimeUtil.startServiceTDimeCalculation;

@Slf4j
@Component
@RequiredArgsConstructor
public class RentBookRepository {

    private final EntityManager entityManager;

    private final String RENT_BOOKS_SQL = "SELECT \n" +
            "    c.surname AS surname,\n" +
            "    c.name AS name,\n" +
            "    c.patronymic AS patronymic,\n" +
            "    c.date_of_birth AS client_date_of_birth,\n" +
            "    b.name AS book_name,\n" +
            "    b.author AS book_author,\n" +
            "    b.isbn AS book_isbn,\n" +
            "    tb.wtime AS taken_date\n" +
            "FROM book_dynamica.taken_book tb\n" +
            "JOIN book_dynamica.client c ON tb.client_id = c.id\n" +
            "JOIN book_dynamica.book b ON tb.book_id = b.isbn\n" +
            "ORDER BY c.surname ASC, tb.wtime DESC\n" +
            "LIMIT :limit OFFSET :offset";


    private final String INSERT_INTO_TAKEN_BOOKS = "INSERT INTO book_dynamica.taken_book (book_id,client_id)" +
            "VALUES (:bookId, :clientId) ON CONFLICT DO NOTHING";

    public List<RentBookView> getRentBookView(int page, int size) {
        log.debug("to getRentBookView");
        long start = startServiceTDimeCalculation();

        Query query = entityManager.createNativeQuery(RENT_BOOKS_SQL, RentBookView.class);
        query.setParameter("limit", size);
        query.setParameter("offset", page);

        List result = query.getResultList();

        log.info("from getRentBookView,timeElapsedMs=[{}]", endServiceTimeCalculation(start));

        return result;
    }


    public void insertIntoRentBook(TakenBookId takenBookId) {
        log.debug("to insertIntoRentBook");
        long start = startServiceTDimeCalculation();

        Query query = entityManager.createNativeQuery(INSERT_INTO_TAKEN_BOOKS);
        query.setParameter("bookId", takenBookId.getBookId());
        query.setParameter("clientId", takenBookId.getClientId());

        int res = query.executeUpdate();

        if (res == 0) {
            throw new DataIntegrityViolationException("Already Insert");
        }

        log.info("from insertIntoRentBook,timeElapsedMs=[{}]", endServiceTimeCalculation(start));
    }
}
