package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrReqcutting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrReqcuttingRepo extends JpaRepository<GrReqcutting, Long> {

}