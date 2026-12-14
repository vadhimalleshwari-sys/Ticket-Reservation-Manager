
package ticketmanager.service;

import org.springframework.stereotype.Service;
import ticketmanager.entity.Checkin;
import ticketmanager.repository.CheckinRepository;
import java.util.List;
import java.util.Optional;

@Service
public class CheckinService {

    private final CheckinRepository checkinRepository;

    public CheckinService(CheckinRepository checkinRepository) {
        this.checkinRepository = checkinRepository;
    }

    public List<Checkin> getAllCheckins() {
        return checkinRepository.findAll();
    }

    public Optional<Checkin> getCheckinById(Integer id) {
        return checkinRepository.findById(id);
    }

    public Checkin saveCheckin(Checkin checkin) {
        return checkinRepository.save(checkin);
    }

    public void deleteCheckin(Integer id) {
        checkinRepository.deleteById(id);
    }
}


