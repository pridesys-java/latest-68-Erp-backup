
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaFinancialPolicyDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaFinancialPolicyDtlRepo extends JpaRepository<SaFinancialPolicyDtl, Long>{} 