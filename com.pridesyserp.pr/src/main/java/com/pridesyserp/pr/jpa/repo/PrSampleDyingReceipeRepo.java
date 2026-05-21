package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrSampleDyingReceipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrSampleDyingReceipeRepo extends JpaRepository<PrSampleDyingReceipe, Long> {

}