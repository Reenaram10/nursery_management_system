package com.nursery.management.repository;

import com.nursery.management.model.Plant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PlantRepository extends JpaRepository<Plant, Long> {
    @Query("SELECT DISTINCT p.category FROM Plant p")
    List<String> findDistinctCategory();

    List<Plant> findByQuantityLessThan(Integer threshold);
}
