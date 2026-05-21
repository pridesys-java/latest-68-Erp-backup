
package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.InPurcontractLoan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InPurcontractLoanRepo extends JpaRepository<InPurcontractLoan, Long> {

}
