package re.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.edu.enity.Courses;

@Repository
public interface ICourseRepository extends JpaRepository<Courses, Long> {
}
