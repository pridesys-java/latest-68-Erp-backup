package com.pridesyserp.pr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.pr.jpa.entity.PrSampleReqdtl;

@Repository
public interface PrSampleReqdtlRepo extends JpaRepository<PrSampleReqdtl, Long> {

}