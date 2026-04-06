package re.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import re.edu.enity.Courses;

import java.util.List;

@Repository
public interface ICourseRepository extends JpaRepository<Courses, Long> {

    @Query(value = "select C from Courses C where C.status like :key")
    Page<Courses> findCoursesByStatus(@Param("key") String status, Pageable pageable);

    @Query(value = "SELECT count(C) from Courses C where C.status = :status")
    int countAllCourseByStatus(@Param("status") String status);

}
