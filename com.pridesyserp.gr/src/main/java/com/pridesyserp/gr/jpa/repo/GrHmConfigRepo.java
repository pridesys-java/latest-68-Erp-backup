package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrHmConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrHmConfigRepo extends JpaRepository<GrHmConfig, Long> {
}