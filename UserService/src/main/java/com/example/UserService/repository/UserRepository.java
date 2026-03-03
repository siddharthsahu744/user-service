package com.example.UserService.repository;

import com.example.UserService.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    @Query("""
           SELECT u FROM User u
           WHERE (:createdAfter IS NULL OR u.createdAt > :createdAfter)
           AND (:status IS NULL OR u.status = :status)
           """)
    List<User> searchUsers(LocalDateTime createdAfter, String status);
}
