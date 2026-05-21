package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrSampleDying;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrSampleDyingRepo extends JpaRepository<PrSampleDying, Long> {

}