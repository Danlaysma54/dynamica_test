package book.dynamica.repository;

import book.dynamica.entity.jpa.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {


    @Query(value = "SELECT * FROM book_dynamica.client ORDER BY name LIMIT :limit OFFSET :offset", nativeQuery = true)
    List<Client> getClientsWithPagination(@Param("limit") int size, @Param("offset") int page);
}
