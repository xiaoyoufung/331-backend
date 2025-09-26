package se311.lab.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se311.lab.entity.Organizer;
import se311.lab.repository.OrganizeRepository;

@Repository
@RequiredArgsConstructor
public class OrganizerDaoImpl implements OrganizerDao{
    final OrganizeRepository organizeRepository;

    @Override
    public Page<Organizer> getOrganizers(Pageable pageRequest) {
        return organizeRepository.findAll(pageRequest);
    }
}
