package peaksoft.rest_api_lesson.service;

import peaksoft.rest_api_lesson.dto.auth.AuthResponse;
import peaksoft.rest_api_lesson.dto.auth.SignInRequest;
import peaksoft.rest_api_lesson.dto.auth.SignUpRequest;

public interface AuthService {

    AuthResponse signUp(SignUpRequest signUpRequest);
    AuthResponse signIn(SignInRequest signInRequest);
}
