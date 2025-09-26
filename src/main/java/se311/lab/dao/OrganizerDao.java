package se311.lab.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se311.lab.entity.Organizer;

public interface OrganizerDao {
//    Integer getOrganizerSize();
    Page<Organizer> getOrganizers(Pageable pageRequest);
//    Organizer getOrganizer(Long id);
//    Organizer save(Organizer organizer);
}
