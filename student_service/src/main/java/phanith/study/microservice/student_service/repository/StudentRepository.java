package phanith.study.microservice.student_service.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import phanith.study.microservice.student_service.model.Student;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
}
