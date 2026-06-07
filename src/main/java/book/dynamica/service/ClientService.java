package book.dynamica.service;


import book.dynamica.entity.jpa.Client;
import book.dynamica.repository.ClientRepository;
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
public class ClientService {

    private final ClientRepository ClientRepository;


    public List<Client> getClients(int page, int size) {
        log.debug("to getClients");
        long start = startServiceTDimeCalculation();

        List<Client> Clients = ClientRepository.getClientsWithPagination(size, page);

        log.info("from getClients: timeElapsedMs=[{}]", endServiceTimeCalculation(start));
        return Clients;
    }


    @Transactional
    public void updateClient(Client Client) {
        log.debug("to updateClient");
        long start = startServiceTDimeCalculation();
        Client existingClient =
                ClientRepository.findById(Client.getId()).orElseThrow(() -> new IllegalArgumentException("Client is not found"));

        existingClient.setName(Client.getName());
        existingClient.setSurname(Client.getSurname());
        existingClient.setPatronymic(Client.getPatronymic());
        existingClient.setDateOfBirth(Client.getDateOfBirth());

        log.info("from updateClient: timeElapsedMs=[{}]", endServiceTimeCalculation(start));

    }

    public void putClient(Client Client) {
        log.debug("to putClient");
        long start = startServiceTDimeCalculation();

        ClientRepository.save(Client);

        log.info("from putClient: timeElapsedMs=[{}]", endServiceTimeCalculation(start));
    }
}
