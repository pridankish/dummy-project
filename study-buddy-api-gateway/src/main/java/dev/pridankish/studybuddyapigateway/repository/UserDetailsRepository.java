package dev.pridankish.studybuddyapigateway.repository;

import dev.pridankish.studybuddyapigateway.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDetailsRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
