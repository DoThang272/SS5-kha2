package re.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.dto.ApiResponse;
import re.edu.dto.InstructorDto;
import re.edu.dto.ResponeInstructorDto;
import re.edu.service.InstructorService;

@RestController
@RequestMapping("/api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {
    private final InstructorService instructorService;

    @GetMapping
    public ResponseEntity<ApiResponse<ResponeInstructorDto<InstructorDto>>> getAllByPage(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "5") int size
            @PageableDefault(page = 0, size = 2, sort = "id", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        ResponeInstructorDto<InstructorDto> data = instructorService.getInstructorByPaginate(pageable);

        ApiResponse<ResponeInstructorDto<InstructorDto>> response = ApiResponse.<ResponeInstructorDto<InstructorDto>>builder()
                .status(200)
                .message("Lấy danh sách thành công.")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

//    @GetMapping("/sort")
//    public ResponseEntity<?> getInstructorBySort(
//            @RequestParam(defaultValue = "id") String field,
//            @RequestParam(defaultValue = "ASC") String order
//    ){
//        return  new ResponseEntity<>(instructorService.getInstructorBySort(field, order), HttpStatus.OK);
//    }
}
