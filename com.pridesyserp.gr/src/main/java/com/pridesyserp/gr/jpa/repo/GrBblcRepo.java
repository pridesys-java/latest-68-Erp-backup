package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrBblc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrBblcRepo extends JpaRepository<GrBblc, Long>{}