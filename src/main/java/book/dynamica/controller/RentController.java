package book.dynamica.controller;


import book.dynamica.entity.jpa.RentBookView;
import book.dynamica.entity.jpa.TakenBookId;
import book.dynamica.service.TakenBookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/renting")
@RequiredArgsConstructor
public class RentController {
    private final TakenBookService rentService;

    @PutMapping("/rentBook")
    public ResponseEntity<?> rentBook(@RequestBody TakenBookId takenBook) {
        try {
            rentService.putTakenBook(takenBook);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getRentedBooks")
    public ResponseEntity<?> getTakenBooks(@RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        try {
            List<RentBookView> books = rentService.getRentBooks(page, size);
            return new ResponseEntity<>(books, HttpStatus.OK);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
