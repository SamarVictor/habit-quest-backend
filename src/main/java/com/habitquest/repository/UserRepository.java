
package com.habitquest.repository;

import com.habitquest.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<User> findAllByOrderByPointsDesc();
    
    @Query("SELECT SUM(u.points) FROM User u")
    Long sumAllPoints();
    
    @Query("SELECT AVG(u.points) FROM User u")
    Double getAveragePoints();
}
