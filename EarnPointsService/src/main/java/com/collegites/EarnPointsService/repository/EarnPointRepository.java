package com.collegites.EarnPointsService.repository;


import com.collegites.EarnPointsService.entity.EarnPoints;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EarnPointRepository extends JpaRepository<EarnPoints, UUID> {
}
