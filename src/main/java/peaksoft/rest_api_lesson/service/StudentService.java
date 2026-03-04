package peaksoft.rest_api_lesson.service;

import peaksoft.rest_api_lesson.dto.SimpleResponse;
import peaksoft.rest_api_lesson.dto.student.StudentRequest;
import peaksoft.rest_api_lesson.dto.student.StudentResponse;

import java.util.List;

public interface StudentService {

    SimpleResponse saveStudent(StudentRequest studentRequest);

    List<StudentResponse> getAllStudent();

    StudentResponse getById(Long id);

    SimpleResponse updateStudent(Long id, StudentRequest studentRequest);

    SimpleResponse deleteStudent(Long id);

}
