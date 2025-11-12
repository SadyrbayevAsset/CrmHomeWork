package kz.Asset.CRM.repository;

import jakarta.transaction.Transactional;
import kz.Asset.CRM.modal.Course;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface CourseRepository extends CrudRepository<Course, Long> {
}
