package se311.lab.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se311.lab.entity.Organizer;
import se311.lab.repository.OrganizeRepository;

@Repository
@RequiredArgsConstructor
public class OrganizerDaoDbImpl implements OrganizerDao {
    final OrganizeRepository organizeRepository;

    @Override
    public Page<Organizer> getOrganizer(Pageable pageRequest){
        return organizeRepository.findAll(pageRequest);
    }
//
//    @Override
//    public Integer getOrganizerSize() {
//        return Math.toIntExact(organizeRepository.count());
//    }
//
//    @Override
//    public Page<Organizer> getOrganizers(Integer pageSize, Integer page) {
//        return organizeRepository.findAll(PageRequest.of(page - 1, pageSize));
//    }
//
//    @Override
//    public Organizer getOrganizer(Long id) {
//        return organizeRepository.findById(id).orElse(null);
//    }
//
//    @Override
//    public Organizer save(Organizer organizer) {
//        return organizeRepository.save(organizer);
//    }
}
