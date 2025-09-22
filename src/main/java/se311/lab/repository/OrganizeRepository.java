package se311.lab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se311.lab.entity.Organizer;
import java.util.List;

public interface OrganizeRepository extends JpaRepository<Organizer, Long> {
    List<Organizer> findAll();
}