
package ticketmanager.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import ticketmanager.entity.Bus;
import ticketmanager.repository.BusRepository;
import java.util.List;

@RestController
@RequestMapping("/api/buses")
@CrossOrigin(origins = "*")
public class BusController {

    @Autowired
    private BusRepository busRepository;

    @GetMapping
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    @PostMapping
    public Bus addBus(@RequestBody Bus bus) {
        return busRepository.save(bus);
    }

    @GetMapping("/{id}")
    public Bus getBusById(@PathVariable Integer id) {
        return busRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteBus(@PathVariable Integer id) {
        busRepository.deleteById(id);
        return "Bus deleted successfully";
    }
}


