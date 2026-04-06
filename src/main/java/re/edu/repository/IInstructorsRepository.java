package re.edu.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import re.edu.dto.InstructorDto;
import re.edu.dto.ResponeInstructorDto;
import re.edu.enity.Instructor;

import java.util.List;

@Repository
public interface IInstructorsRepository extends JpaRepository<Instructor,Long> {

    //Co che phan trang va sap xep trong repository

    //Phan trang: PageAble
    @Query(value = "select I from Instructor I where I.name ilike concat('%',:key,'%') ")
    Page<Instructor> findByName(@Param("key") String name, Pageable pageable);

    @Transactional
    @Modifying
    @Query(value = "delete from Instructor where email = :key")
    void deleteInstructorByEmail(@Param("key") String email);

    //ktra khoa hoc ton tai theo email
    @Query(value = "select I from Instructor I where I.email like :key")
    Page<Instructor> findInstructorByEmail(@Param("key") String email, Pageable pageable);

    @Query(value = "SELECT new re.edu.dto.InstructorDto(I.name, I.email) from Instructor I")
    Page<InstructorDto> getAllInstructorDTO(Pageable pageable);

}
