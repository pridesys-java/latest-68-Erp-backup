package com.pridesyserp.pr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.pr.jpa.entity.PrSampleReq;

@Repository
public interface PrSampleReqRepo extends JpaRepository<PrSampleReq, Long> {

}