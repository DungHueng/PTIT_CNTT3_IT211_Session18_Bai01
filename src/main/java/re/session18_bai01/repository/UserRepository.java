package re.session18_bai01.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.session18_bai01.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
}