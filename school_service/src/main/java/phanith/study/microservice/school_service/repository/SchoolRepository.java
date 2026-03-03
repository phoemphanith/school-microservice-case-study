package phanith.study.microservice.school_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import phanith.study.microservice.school_service.entity.School;

@Repository
public interface SchoolRepository extends JpaRepository<School,Integer> {
}
