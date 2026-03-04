package peaksoft.rest_api_lesson.dto.auth;
import peaksoft.rest_api_lesson.enums.Role;

public record SignUpRequest(
        String firstName,
        String lastName,
        String email,
        String password,
        Role role
) {
}
