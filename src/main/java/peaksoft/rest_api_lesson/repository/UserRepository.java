package peaksoft.rest_api_lesson.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.rest_api_lesson.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> getUserByEmail(String email);

    boolean existsUserByEmail(String email);
}
