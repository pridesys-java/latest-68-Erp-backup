package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPensionBankBranch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrPensionBankBranchRepo extends JpaRepository<HrPensionBankBranch, Long>{}
//{@Modifying
//     @Query(value = "DELETE FROM HR_PENSION_BANK_BRANCH  WHERE PENSION_BANK_NO=:PENSION_BANK_NO",nativeQuery = true)
//     public void delete(@Param("PENSION_BANK_NO") Long pensionBankNo);
//}