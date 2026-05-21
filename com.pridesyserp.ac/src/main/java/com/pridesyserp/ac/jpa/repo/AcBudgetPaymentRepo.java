
package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcBudgetPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcBudgetPaymentRepo extends JpaRepository<AcBudgetPayment, Long> {

}
