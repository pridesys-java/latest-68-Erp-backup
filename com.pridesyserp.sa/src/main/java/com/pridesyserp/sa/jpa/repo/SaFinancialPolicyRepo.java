
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaFinancialPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaFinancialPolicyRepo extends JpaRepository<SaFinancialPolicy, Long>{} 