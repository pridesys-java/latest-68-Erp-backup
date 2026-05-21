package com.pridesyserp.gr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.gr.jpa.entity.InTrndtl;

@Repository
public interface GrInTrndtlRepo extends JpaRepository<InTrndtl, Long> {

}