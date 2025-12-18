package dev.said.gcp.repository;

import dev.said.gcp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("select u from User u where u.pinfl = :pinfl")
    Optional<User> findByPinfl(@Param("pinfl") String pinfl);
}
