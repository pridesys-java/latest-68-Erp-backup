package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.SlNegotiationMlc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrSlNegotiationMlcRepo extends JpaRepository<SlNegotiationMlc, Long> {

}