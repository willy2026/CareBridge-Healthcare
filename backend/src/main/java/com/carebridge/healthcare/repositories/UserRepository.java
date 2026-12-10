package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Page<User> findByRole(User.UserRole role, Pageable pageable);
    Page<User> findByActive(Boolean active, Pageable pageable);
    List<User> findByRoleAndActive(User.UserRole role, Boolean active);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
