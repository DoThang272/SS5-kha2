package re.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import re.edu.dto.InstructorDto;
import re.edu.dto.ResponeInstructorDto;
import re.edu.enity.Instructor;
import re.edu.repository.IInstructorsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorService {
    private final IInstructorsRepository instructorsRepository;

    public ResponeInstructorDto<InstructorDto> getInstructorByPaginate(Pageable pageable){
        Page<InstructorDto> pageData =  instructorsRepository.getAllInstructorDTO(pageable);
        return ResponeInstructorDto.fromPage(pageData);
    }

//    public Page<ResponeInstructorDto> instructorResponseDto =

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

