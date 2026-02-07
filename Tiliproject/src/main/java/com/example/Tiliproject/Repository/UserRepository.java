package com.example.Tiliproject.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Tiliproject.Entity.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByUsername(String username);
	Boolean existsByUsername(String username);
	Boolean existsByEmail(String email);
    User findById(long id);
    boolean existsByPassword(String password);
    User findByResetToken(String resetToken);
    User findByEmail(String email);

}