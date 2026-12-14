
package ticketmanager.service;

import org.springframework.stereotype.Service;
import ticketmanager.entity.Bus;
import ticketmanager.repository.BusRepository;
import java.util.List;
import java.util.Optional;

@Service
public class BusService {

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    public Optional<Bus> getBusById(Integer id) {
        return busRepository.findById(id);
    }

    public Bus saveBus(Bus bus) {
        return busRepository.save(bus);
    }

    public void deleteBus(Integer id) {
        busRepository.deleteById(id);
    }
}
