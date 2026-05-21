package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrSampleDyingTestreport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrSampleDyingTestreportRepo extends JpaRepository<PrSampleDyingTestreport, Long> {

}