package se311.lab.service;

import org.springframework.data.domain.Page;
import se311.lab.entity.Organizer;
import java.util.List;

public interface OrganizerService {
    List<Organizer> getAllOrganizers();
    Page<Organizer> getOrganizers(Integer pageSize, Integer page);
}
