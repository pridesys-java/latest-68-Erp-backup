package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrOrderWashsupplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrOrderWashsupplierRepo extends JpaRepository<GrOrderWashsupplier, Long>{}