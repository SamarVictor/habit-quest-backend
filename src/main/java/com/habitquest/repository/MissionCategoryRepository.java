
package com.habitquest.repository;

import com.habitquest.model.MissionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MissionCategoryRepository extends JpaRepository<MissionCategory, String> {
    
    Optional<MissionCategory> findByName(String name);
    
    boolean existsByName(String name);
}
