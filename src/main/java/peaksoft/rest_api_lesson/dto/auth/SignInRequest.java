package peaksoft.rest_api_lesson.dto.auth;

public record SignInRequest(
        String email,
        String password
) {
}
