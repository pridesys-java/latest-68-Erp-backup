package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrAppsetdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrAppsetdtlRepo extends JpaRepository<GrAppsetdtl, Long> {

}