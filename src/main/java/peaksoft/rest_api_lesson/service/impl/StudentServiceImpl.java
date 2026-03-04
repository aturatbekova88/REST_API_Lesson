package peaksoft.rest_api_lesson.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import peaksoft.rest_api_lesson.dto.SimpleResponse;
import peaksoft.rest_api_lesson.dto.student.StudentRequest;
import peaksoft.rest_api_lesson.dto.student.StudentResponse;
import peaksoft.rest_api_lesson.entity.Student;
import peaksoft.rest_api_lesson.entity.User;
import peaksoft.rest_api_lesson.enums.Role;
import peaksoft.rest_api_lesson.repository.StudentRepository;
import peaksoft.rest_api_lesson.repository.UserRepository;
import peaksoft.rest_api_lesson.service.StudentService;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public SimpleResponse saveStudent(StudentRequest studentRequest) {
        User user = User.builder()
                .firstName(studentRequest.getFirstName())
                .lastName(studentRequest.getLastName())
                .email(studentRequest.getEmail())
                .password(passwordEncoder.encode(studentRequest.getPassword()))
                .role(Role.STUDENT)
                .build();
        userRepository.save(user);

        Student student = new Student();
        student.setAge(studentRequest.getAge());
        student.setRegistrationDate(LocalDate.now());
        studentRepository.save(student);
        return SimpleResponse
                .builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Student wit id %d saved", student.getId()))
                .build();
    }

    @Override
    public List<StudentResponse> getAllStudent() {
        return studentRepository.getAllStudent();
    }

    @Override
    public StudentResponse getById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(
                () -> new NoSuchElementException(
                        String.format("Student with id %d is not found", id)
                )
        );
        return StudentResponse
                .builder()
                .id(student.getId())
//                .firstName(student.getFirstName())
//                .lastName(student.getLastName())
//                .age(student.getAge())
//                .email(student.getEmail())
//                .blocked(student.isBlocked())
                .build();


    }

    @Override
    public SimpleResponse updateStudent(Long id, StudentRequest studentRequest) {
        Student student1 = studentRepository.findById(id).orElseThrow(
                () -> new NoSuchElementException(
                        String.format("Student with id %d is not found", id)
                )
        );

        User user = userRepository.findById(student1.getUser().getId()).orElseThrow(
                () -> new NoSuchElementException(
                        String.format("User with id %d is not found", id)
                )
        );

        user.setFirstName(studentRequest.getFirstName());
        user.setLastName(studentRequest.getLastName());
        user.setEmail(studentRequest.getEmail());
        user.setPassword(passwordEncoder.encode(studentRequest.getPassword()));
        student1.setAge(studentRequest.getAge());
        student1.setRegistrationDate(LocalDate.now());
        studentRepository.save(student1);
        userRepository.save(user);
        return SimpleResponse
                .builder()
                .httpStatus(HttpStatus.OK)
                .message("Student updated successfully")
                .build();

    }

    @Override
    public SimpleResponse deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new NoSuchElementException(String.format("Student with id %d is not found", id));
        }
        studentRepository.deleteById(id);
        return SimpleResponse
                .builder()
                .httpStatus(HttpStatus.OK)
                .message("Student with id: " + id + " is deleted")
                .build();

    }
}
