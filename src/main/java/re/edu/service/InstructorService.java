package re.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import re.edu.enity.Instructor;
import re.edu.repository.IInstructorsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorService {
    private final IInstructorsRepository instructorsRepository;

    public Page<Instructor> getInstructorByPaginate(Pageable pageable){
        return instructorsRepository.findAll(pageable);
    }

//    public List<Instructor> getInstructorBySort(String field, String order){
//        Sort sort ;
//        if (order.equalsIgnoreCase("asc")){
//            sort = Sort.by(field).ascending();
//        }else{
//            sort = Sort.by(field).descending();
//        }
//        return instructorsRepository.findAll(sort);
//    }

}

