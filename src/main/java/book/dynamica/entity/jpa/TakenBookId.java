package book.dynamica.entity.jpa;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TakenBookId implements Serializable {

    @Column(name = "book_id")
    private String bookId;

    @Column(name = "client_id")
    private Long clientId;
}
