package se311.lab.dao;

import org.springframework.data.domain.Page;
import se311.lab.entity.Organizer;

public interface OrganizerDao {
    Integer getOrganizerSize();
    Page<Organizer> getOrganizers(Integer pageSize, Integer page);
    Organizer getOrganizer(Long id);
    Organizer save(Organizer organizer);
}
