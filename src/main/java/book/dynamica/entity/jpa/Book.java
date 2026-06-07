package book.dynamica.entity.jpa;

import lombok.Data;
import org.springframework.data.domain.Persistable;

import javax.persistence.*;
import javax.validation.constraints.Pattern;


@Entity
@Table(name = "book", schema = "book_dynamica")
@Data
public class Book implements Persistable<String> {

    @Id
    @Pattern(regexp = "^\\d{13}$", message = "ISBN должен состоять ровно из 13 цифр")
    @Column(name = "isbn", length = 13)
    private String id;

    @Column(nullable = false, columnDefinition = "text")
    private String name;

    @Column(nullable = false, columnDefinition = "text")
    private String author;


    @Transient
    private boolean isNew = true;


    @Override
    public boolean isNew() {
        return this.isNew;
    }
}
