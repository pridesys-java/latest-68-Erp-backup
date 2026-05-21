package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrItemreturndtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrItemreturndtlRepo extends JpaRepository<GrItemreturndtl, Long> {

}