package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLoanadvledger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrLoanadvledgerRepo extends JpaRepository<HrLoanadvledger, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVLEDGER  WHERE LOANADV_NO=:LOANADV_NO", nativeQuery = true)
    public void delete(@Param("LOANADV_NO") Long loanAdvNo);

}
