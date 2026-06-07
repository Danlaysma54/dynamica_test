package book.dynamica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/books-page")  // Другой путь
    public String books() {
        return "books";
    }

    @GetMapping("/clients-page")  // Другой путь
    public String clients() {
        return "clients";
    }

    @GetMapping("/rents-page")  // Другой путь
    public String rents() {
        return "rents";
    }
}