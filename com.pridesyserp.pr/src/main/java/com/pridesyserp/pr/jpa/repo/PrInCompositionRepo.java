package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrInComposition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrInCompositionRepo extends JpaRepository<PrInComposition, Long> {

}