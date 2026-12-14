
package ticketmanager.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import ticketmanager.entity.Workshop;
import ticketmanager.repository.WorkshopRepository;

import java.util.List;

@RestController
@RequestMapping("/api/workshops")
@CrossOrigin(origins = "*")
public class WorkshopController {

    @Autowired
    private WorkshopRepository workshopRepository;

    // Get all workshops
    @GetMapping
    public List<Workshop> getAllWorkshops() {
        return workshopRepository.findAll();
    }

    // Add workshop
    @PostMapping
    public Workshop addWorkshop(@RequestBody Workshop workshop) {
        return workshopRepository.save(workshop);
    }

    // Get workshop by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getWorkshopById(@PathVariable Integer id) {
        return workshopRepository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update workshop
    @PutMapping("/{id}")
    public ResponseEntity<?> updateWorkshop(
            @PathVariable Integer id,
            @RequestBody Workshop newWorkshop) {

        Workshop workshop = workshopRepository.findById(id).orElse(null);

        if (workshop == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Workshop not found");
        }

        workshop.setWorkshopName(newWorkshop.getWorkshopName());
        workshop.setDescription(newWorkshop.getDescription());
        workshop.setWorkshopDate(newWorkshop.getWorkshopDate());
        workshop.setStartTime(newWorkshop.getStartTime());
        workshop.setEndTime(newWorkshop.getEndTime());
        workshop.setLocation(newWorkshop.getLocation());
        workshop.setCapacity(newWorkshop.getCapacity());
        workshop.setPrice(newWorkshop.getPrice());
        workshop.setStatus(newWorkshop.getStatus());

        return ResponseEntity.ok(workshopRepository.save(workshop));
    }

    // Delete workshop
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWorkshop(@PathVariable Integer id) {

        if (!workshopRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Workshop not found");
        }

        workshopRepository.deleteById(id);

        return ResponseEntity.ok("Workshop deleted successfully");
    }
}

