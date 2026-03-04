package peaksoft.rest_api_lesson.service.impl;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import peaksoft.rest_api_lesson.config.jwt.JwtService;
import peaksoft.rest_api_lesson.dto.auth.AuthResponse;
import peaksoft.rest_api_lesson.dto.auth.SignInRequest;
import peaksoft.rest_api_lesson.dto.auth.SignUpRequest;
import peaksoft.rest_api_lesson.entity.User;
import peaksoft.rest_api_lesson.enums.Role;
import peaksoft.rest_api_lesson.repository.UserRepository;
import peaksoft.rest_api_lesson.service.AuthService;

import java.util.NoSuchElementException;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostConstruct
    public void saveAdmin(){
        User user = new User();
        user.setFirstName("Admin");
        user.setLastName("Admin");
        user.setEmail("admin@gmail.com");
        user.setPassword(passwordEncoder.encode("admin123"));
        user.setRole(Role.ADMIN);
        if(!userRepository.existsUserByEmail(user.getEmail())){
            userRepository.save(user);
        }
    }

    @Override
    public AuthResponse signUp(SignUpRequest signUpRequest) {
        if(userRepository.getUserByEmail(signUpRequest.email()).isPresent()){
            throw new BadCredentialsException(
                    String.format("User with email: %s already exists", signUpRequest.email()));
        }
        User user = User.builder()
                .firstName(signUpRequest.firstName())
                .lastName(signUpRequest.lastName())
                .email(signUpRequest.email())
                .password(passwordEncoder.encode(signUpRequest.password()))
                .role(signUpRequest.role())
                .build();
        userRepository.save(user);
        String token = jwtService.generateToken(user);
        return AuthResponse.builder()
                .email(user.getEmail())
                .token(token)
                .role(user.getRole())
                .build();
    }

    @Override
    public AuthResponse signIn(SignInRequest signInRequest) {
        User user = userRepository.getUserByEmail(signInRequest.email()).orElseThrow(
                () -> new NoSuchElementException(
                        String.format("User with email: %s doesn't exists", signInRequest.email())
                ));
        if(passwordEncoder.matches(signInRequest.password(), user.getPassword())){
            throw new BadCredentialsException("Wrong username or password");
        }
        String token = jwtService.generateToken(user);
        return AuthResponse.builder()
                .email(user.getEmail())
                .role(user.getRole())
                .token(token)
                .build();
    }
}
