package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrOrderprocesstemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrOrderprocesstemplateRepo extends JpaRepository<GrOrderprocesstemplate, Long>{}