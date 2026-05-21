package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrOrderprocess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrOrderprocessRepo extends JpaRepository<GrOrderprocess, Long>{}