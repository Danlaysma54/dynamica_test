package book.dynamica.entity.jpa;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class RentBookView implements Serializable {

    private String name;

    private String surname;

    private String patronymic;

    @Column(name = "client_date_of_birth")
    private LocalDate dateOfBirth;

    @Id
    @Column(name = "book_isbn")
    private String id;

    @Column(name = "book_name")
    private String bookName;

    @Column(name = "book_author", nullable = false, columnDefinition = "text")
    private String author;

    @Column(name = "taken_date", nullable = false, updatable = false)
    private LocalDateTime wtime;

    @PrePersist
    protected void onCreate() {
        wtime = LocalDateTime.now();
    }
}
