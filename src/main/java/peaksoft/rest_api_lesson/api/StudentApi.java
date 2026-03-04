package peaksoft.rest_api_lesson.api;

import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import peaksoft.rest_api_lesson.dto.SimpleResponse;
import peaksoft.rest_api_lesson.dto.student.StudentRequest;
import peaksoft.rest_api_lesson.dto.student.StudentResponse;
import peaksoft.rest_api_lesson.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("api/students")
@RequiredArgsConstructor
public class StudentApi {

    private final StudentService studentService;

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public SimpleResponse saveStudent(@RequestBody StudentRequest studentRequest) {
        return studentService.saveStudent(studentRequest);
    }

    @PermitAll
    @GetMapping
    public List<StudentResponse> getAll() {
        return studentService.getAllStudent();
    }

    //    @GetMapping("/{id}")
//    public Student getStudentById(@PathVariable Long id) {
//        return studentService.getById(id);
//    }
    @PermitAll
    @GetMapping("/getById")
    public StudentResponse getStudentById(@RequestParam Long id) {
        return studentService.getById(id);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN','STUDENT')")
    @PutMapping("/{id}")
    public SimpleResponse updateStudent(@PathVariable Long id, @RequestBody StudentRequest studentRequest) {
        return studentService.updateStudent(id, studentRequest);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public SimpleResponse deleteStudent(@PathVariable Long id)  {
        return studentService.deleteStudent(id);
    }




}
