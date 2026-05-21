package com.pridesyserp.pr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.pr.jpa.entity.PrFabAnalysis;

@Repository
public interface PrFabAnalysisRepo extends JpaRepository<PrFabAnalysis, Long> {

}