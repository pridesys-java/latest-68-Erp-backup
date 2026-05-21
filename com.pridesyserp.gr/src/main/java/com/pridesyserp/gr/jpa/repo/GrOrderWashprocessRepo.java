package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrOrderWashprocess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrOrderWashprocessRepo extends JpaRepository<GrOrderWashprocess, Long>{}