package peaksoft.rest_api_lesson.dto.student;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class StudentRequest {

    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String password;

}
