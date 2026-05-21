package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrAdditionalMerchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnAdditionalMerchantRepo extends JpaRepository<GrAdditionalMerchant, Long>{}