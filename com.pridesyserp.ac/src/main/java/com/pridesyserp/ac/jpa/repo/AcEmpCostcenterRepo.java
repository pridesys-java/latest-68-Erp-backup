package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcEmpCostcenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface AcEmpCostcenterRepo extends JpaRepository<AcEmpCostcenter, Long>{}