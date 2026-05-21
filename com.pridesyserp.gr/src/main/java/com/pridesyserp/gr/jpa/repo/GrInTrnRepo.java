package com.pridesyserp.gr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.gr.jpa.entity.InTrn;

@Repository
public interface GrInTrnRepo extends JpaRepository<InTrn, Long> {

}
