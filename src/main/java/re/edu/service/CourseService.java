package re.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import re.edu.enity.Courses;
import re.edu.repository.ICourseRepository;
import re.edu.repository.IInstructorsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final ICourseRepository courseRepository;

    public Page<Courses> getAllCourseByPage(Pageable pageable){
        return courseRepository.findAll(pageable);
    }


//    public List<Courses> getAllCourseBySort(String sortBy, String direction){
//        Sort sort;
//        if(direction.equalsIgnoreCase("asc")){
//            sort = Sort.by(sortBy).ascending();
//        }else {
//            sort = Sort.by(sortBy).descending();
//        }
//        return courseRepository.findAll(sort);
//    }
}
