package peaksoft.rest_api_lesson.dto.auth;

import lombok.Builder;
import peaksoft.rest_api_lesson.enums.Role;

@Builder
public record AuthResponse(
        String email,
        String token,
        Role role
) {
}
