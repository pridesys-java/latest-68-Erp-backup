package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InCsAdditionalCharge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InCsAdditionalChargeRepo extends JpaRepository<InCsAdditionalCharge, Long> {
}
