
package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcBudgetPaymentDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcBudgetPaymentDtlRepo extends JpaRepository<AcBudgetPaymentDtl, Long> {

}
