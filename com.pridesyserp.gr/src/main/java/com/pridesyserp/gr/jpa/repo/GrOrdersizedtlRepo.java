package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrOrdersizedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrOrdersizedtlRepo extends JpaRepository<GrOrdersizedtl, Long> {

}