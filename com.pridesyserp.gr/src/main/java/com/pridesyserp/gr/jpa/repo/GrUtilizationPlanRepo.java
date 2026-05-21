package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrUtilizationPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrUtilizationPlanRepo extends JpaRepository<GrUtilizationPlan, Long> {

}