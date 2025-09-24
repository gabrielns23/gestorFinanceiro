package com.example.gestao_financeira.repositories.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.gestao_financeira.models.user.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.email = :email AND u.name = :name")
    Optional<User> findByEmailAndName(@Param("email") String email, @Param("name") String name);
    
    @Query(value = "SELECT * FROM user WHERE email ILIKE %:email%", nativeQuery = true)
    Optional<User> findByEmailContaining(@Param("email") String email);
} 