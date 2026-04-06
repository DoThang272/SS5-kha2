package re.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.edu.repository.IInstructorsRepository;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestSearchByName {
    private final IInstructorsRepository instructorsRepository;

    @GetMapping("/search")
    public ResponseEntity<?> getAllByName(@Param("key") String name, Pageable pageable){
        return new ResponseEntity<>(instructorsRepository.findByName(name, pageable), HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteInstructorByEmail(@Param("key") String email){
        instructorsRepository.deleteInstructorByEmail(email);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
