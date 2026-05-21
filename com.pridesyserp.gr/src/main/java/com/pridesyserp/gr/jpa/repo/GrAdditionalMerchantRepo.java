package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrAdditionalMerchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface GrAdditionalMerchantRepo extends JpaRepository<GrAdditionalMerchant, Long>{}