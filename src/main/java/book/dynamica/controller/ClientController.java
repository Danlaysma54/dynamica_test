package book.dynamica.controller;


import book.dynamica.entity.jpa.Client;
import book.dynamica.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @GetMapping("getClients")
    public ResponseEntity<?> getClients(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size) {
        try {
            List<Client> clients = clientService.getClients(page, size);
            return new ResponseEntity<>(clients, HttpStatus.OK);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("putClient")
    public ResponseEntity<?> putClient(@RequestBody Client ClientReq) {
        try {
            clientService.putClient(ClientReq);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PatchMapping("editClient")
    public ResponseEntity<?> editClient(@RequestBody Client ClientReq) {
        try {
            clientService.updateClient(ClientReq);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            log.warn("Client is not found, isbn=[{}]", ClientReq.getId());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            log.error("unknown error=[{}]", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
