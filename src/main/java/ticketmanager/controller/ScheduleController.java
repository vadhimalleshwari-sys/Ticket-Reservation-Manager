
package ticketmanager.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import ticketmanager.entity.Schedule;
import ticketmanager.repository.ScheduleRepository;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "*")
public class ScheduleController {

    @Autowired
    private ScheduleRepository scheduleRepository;

    // 1. Get all schedules
    @GetMapping
    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    // 2. Add a new schedule
    @PostMapping
    public Schedule addSchedule(@RequestBody Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    // 3. Get schedule by ID
    @GetMapping("/{id}")
    public Schedule getScheduleById(@PathVariable Integer id) {
        return scheduleRepository.findById(id).orElse(null);
    }

    // 4. Update schedule
    @PutMapping("/{id}")
    public Schedule updateSchedule(
            @PathVariable Integer id,
            @RequestBody Schedule newSchedule) {

        Schedule schedule = scheduleRepository.findById(id).orElse(null);

        if (schedule == null) {
            return null;
        }

        schedule.setSource(newSchedule.getSource());
        schedule.setDestination(newSchedule.getDestination());
        schedule.setJourneyDate(newSchedule.getJourneyDate());
        schedule.setDepartureTime(newSchedule.getDepartureTime());
        schedule.setArrivalTime(newSchedule.getArrivalTime());
        schedule.setTicketPrice(newSchedule.getTicketPrice());
        schedule.setBusId(newSchedule.getBusId());

        return scheduleRepository.save(schedule);
    }

    // 5. Delete schedule
    @DeleteMapping("/{id}")
    public String deleteSchedule(@PathVariable Integer id) {
        scheduleRepository.deleteById(id);
        return "Schedule deleted successfully";
    }
}


