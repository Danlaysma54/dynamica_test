package book.dynamica.repository;

import book.dynamica.entity.jpa.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, String> {

    @Query(value = "SELECT * FROM book_dynamica.book ORDER BY name LIMIT :limit OFFSET :offset", nativeQuery = true)
    List<Book> getBooksWithPagination(@Param("limit") int size, @Param("offset") int page);
}
